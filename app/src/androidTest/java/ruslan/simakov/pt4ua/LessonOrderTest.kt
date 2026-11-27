package ruslan.simakov.pt4ua

import android.content.Context
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ruslan.simakov.pt4ua.data.Progress
import ruslan.simakov.pt4ua.data.Sentence
import ruslan.simakov.pt4ua.data.lessons.Lessons

// The real app, every lesson: it opens on its lowest-id sentence, and after one answer it reopens on the next one
@RunWith(AndroidJUnit4::class)
class LessonOrderTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private val prefs = InstrumentationRegistry.getInstrumentation().targetContext
        .getSharedPreferences(Progress.PREFS_NAME, Context.MODE_PRIVATE)
    private val lessonNumbers = 1..Lessons.all.size
    private val touchedKeys = listOf(Progress.KEY_LAST_LESSON) + lessonNumbers.map { Progress.progressKey(it) }
    private lateinit var keptValues: Map<String, Int?>

    private val prompt = hasTestTag(PROMPT_TAG)
    private val freeChip = hasAnyAncestor(hasTestTag(WORD_BANK_TAG)) and hasClickAction() and isEnabled()

    @Before
    fun startEveryLessonFromTheTop() {
        // This is the app's real progress file: on a phone, the learner's own progress is put back afterwards
        keptValues = touchedKeys.associateWith { if (prefs.contains(it)) prefs.getInt(it, 0) else null }
        val editor = prefs.edit()
        lessonNumbers.forEach { editor.remove(Progress.progressKey(it)) }
        editor.commit()
    }

    @After
    fun putProgressBack() {
        val editor = prefs.edit()
        keptValues.forEach { (key, value) -> if (value == null) editor.remove(key) else editor.putInt(key, value) }
        editor.commit()
    }

    @Test
    fun everyLessonOpensOnLowestIdAndReopensOnTheNextSentence() {
        lessonNumbers.forEach { number ->
            val title = Lessons.all[number - 1].title
            // Worked out from the data itself, not taken from the app's own sorting
            val (first, second) = Lessons.all[number - 1].sentences().sortedBy { it.id }

            openLesson(title)
            assertEquals("Lesson $number opened on", first.ukrainianSentence, shownSentence())

            answer(first)
            composeRule.onNodeWithText("Далі").performClick()
            assertEquals("Lesson $number, after one answer", second.ukrainianSentence, shownSentence())

            leaveLesson(title)
            openLesson(title)
            assertEquals("Lesson $number reopened on", second.ukrainianSentence, shownSentence())
            leaveLesson(title)
        }
    }

    private fun openLesson(title: String) {
        // The list is longer than the screen: bring the lesson's card into view first
        composeRule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(title))
        composeRule.onNodeWithText(title).performClick()
        composeRule.waitUntil(10_000) { count(prompt) == 1 }
    }

    private fun leaveLesson(title: String) {
        composeRule.onNodeWithContentDescription("Назад").performClick()
        // Back on the lesson list: no sentence on screen, and the lesson's card is there again
        composeRule.waitUntil(10_000) { count(prompt) == 0 && count(hasText(title)) == 1 }
    }

    // Only the screen in front is searched; while one activity hands over to the other there is
    // briefly none, which must count as zero matches instead of failing
    private fun count(matcher: SemanticsMatcher) =
        composeRule.onAllNodes(matcher).fetchSemanticsNodes(atLeastOneRootRequired = false).size

    // The sentence actually on screen
    private fun shownSentence(): String =
        composeRule.onNodeWithTag(PROMPT_TAG).fetchSemanticsNode().config[SemanticsProperties.Text]
            .joinToString { it.text }

    private fun answer(sentence: Sentence) {
        composeRule.onNodeWithText("👆 Торкніться, щоб побачити слова").performClick()
        sentence.correctPortugueseWords.forEach { word ->
            composeRule.onAllNodes(freeChip and hasText(word))[0].performScrollTo().performClick()
        }
        composeRule.onNodeWithText("Перевірити").performClick()
        composeRule.onNodeWithText("Чудово!").assertIsDisplayed()
    }
}
