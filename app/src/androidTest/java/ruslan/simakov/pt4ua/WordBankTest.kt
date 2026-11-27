package ruslan.simakov.pt4ua

import android.content.Context
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.isNotEnabled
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

// A word that occurs twice in a sentence has two chips in the bank, and each one is used up on its own
@RunWith(AndroidJUnit4::class)
class WordBankTest {

    @get:Rule
    val composeRule = createComposeRule()

    // Lesson 1, "Що тобі подобається робити у вихідні?": "de" occurs twice
    private val words = listOf("O", "que", "gostas", "de", "fazer", "ao", "fim", "de", "semana?")

    private val inBank = hasAnyAncestor(hasTestTag(WORD_BANK_TAG))
    private val inAnswer = hasAnyAncestor(hasTestTag(ANSWER_TAG))
    private val freeChip = inBank and hasClickAction() and isEnabled()

    @Before
    fun showSentence() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        // Its own file, so the test never touches the learner's real progress
        val prefs = context.getSharedPreferences("word-bank-test", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()
        composeRule.setContent {
            Pt4uaTheme {
                SentencePracticeScreen(
                    originalSentences = listOf(Sentence(1, "Що тобі подобається робити у вихідні?", words)),
                    lesson = 1,
                    sharedPreferences = prefs,
                    onFinish = { _, _ -> },
                    onBack = {},
                    speak = {}
                )
            }
        }
        composeRule.onNodeWithText("👆 Торкніться, щоб побачити слова").performClick()
    }

    private fun tap(word: String) {
        composeRule.onAllNodes(freeChip and hasText(word))[0].performScrollTo().performClick()
    }

    @Test
    fun usingOneOfTwoSameWordsGreysOutOnlyThatChip() {
        tap("de")

        composeRule.onAllNodes(inBank and hasText("de") and isNotEnabled()).assertCountEquals(1)
        composeRule.onAllNodes(freeChip and hasText("de")).assertCountEquals(1)
    }

    @Test
    fun bankOffersOnlyTheWordsStillMissing() {
        // The moment from the bug report: "O que gostas de fazer ao fim" placed, "de semana?" still to go
        words.take(7).forEach(::tap)

        composeRule.onAllNodes(freeChip).assertCountEquals(2)
        composeRule.onAllNodes(freeChip and hasText("de")).assertCountEquals(1)
        composeRule.onAllNodes(freeChip and hasText("semana?")).assertCountEquals(1)
    }

    @Test
    fun removedWordFreesTheChipItCameFrom() {
        tap("de") // the first "de" chip in the bank
        tap("de") // the second one
        composeRule.onAllNodes(freeChip and hasText("de")).assertCountEquals(0)

        composeRule.onAllNodes(inAnswer and hasText("de"))[0].performClick()

        composeRule.onAllNodes(inBank and hasText("de"))[0].assertIsEnabled()
        composeRule.onAllNodes(inBank and hasText("de"))[1].assertIsNotEnabled()
        composeRule.onAllNodes(inAnswer and hasText("de")).assertCountEquals(1)
    }

    @Test
    fun sentenceWithRepeatedWordCanBeCompletedAndIsCorrect() {
        words.forEach(::tap)
        composeRule.onAllNodes(freeChip).assertCountEquals(0)

        composeRule.onNodeWithText("Перевірити").performClick()

        composeRule.onNodeWithText("Чудово!").assertExists()
    }
}
