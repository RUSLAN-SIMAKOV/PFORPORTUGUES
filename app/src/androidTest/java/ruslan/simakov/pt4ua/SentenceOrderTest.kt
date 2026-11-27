package ruslan.simakov.pt4ua

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ruslan.simakov.pt4ua.data.Sentence
import ruslan.simakov.pt4ua.ui.Pt4uaTheme

// The practice screen never reshuffles: not the lesson, not the round of mistakes, not "Пройти ще раз"
@RunWith(AndroidJUnit4::class)
class SentenceOrderTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val sentences = (1..5).map { n -> Sentence(n, "Речення $n", listOf("frase", "$n")) }

    private val freeChip = hasAnyAncestor(hasTestTag(WORD_BANK_TAG)) and hasClickAction() and isEnabled()

    @Before
    fun showLesson() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        // Its own file, so the test never touches the learner's real progress
        val prefs = context.getSharedPreferences("sentence-order-test", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()
        composeRule.setContent {
            Pt4uaTheme {
                SentencePracticeScreen(
                    originalSentences = sentences,
                    lesson = 1,
                    sharedPreferences = prefs,
                    onFinish = { _, _ -> },
                    onBack = {},
                    speak = {}
                )
            }
        }
    }

    @Test
    fun mistakesComeBackInLessonOrderAndRestartBeginsAtTheTop() {
        // First pass in the given order: only sentence 2 is answered right
        (1..5).forEach { answer(it, correct = it == 2) }
        // The mistakes, in the order they came up
        listOf(1, 3, 4, 5).forEach { answer(it, correct = true) }

        composeRule.onNodeWithText("Пройти ще раз").performClick()

        composeRule.onNodeWithText("Речення 1").assertIsDisplayed()
    }

    private fun answer(n: Int, correct: Boolean) {
        composeRule.onNodeWithText("Речення $n").assertIsDisplayed()
        composeRule.onNodeWithText("👆 Торкніться, щоб побачити слова").performClick()
        val words = if (correct) listOf("frase", "$n") else listOf("$n", "frase")
        words.forEach { composeRule.onNode(freeChip and hasText(it)).performScrollTo().performClick() }
        composeRule.onNodeWithText("Перевірити").performClick()
        composeRule.onNodeWithText(if (correct) "Далі" else "Зрозуміло, далі").performClick()
    }
}
