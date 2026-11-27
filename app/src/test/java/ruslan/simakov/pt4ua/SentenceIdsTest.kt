package ruslan.simakov.pt4ua

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ruslan.simakov.pt4ua.data.lessons.Lessons

// Every lesson plays in the order of its sentences' random ids: each id unique, each lesson shuffled, the order fixed
class SentenceIdsTest {

    @Test
    fun everyLessonIsShuffled() {
        Lessons.all.forEachIndexed { index, lesson ->
            val written = lesson.sentencesAsWritten()
            val played = lesson.sentences()
            val keptPlace = written.indices.count { written[it] == played[it] }

            // A random order leaves about one sentence where it is written; more than 10 means the ids follow the file
            assertTrue(
                "Lesson ${index + 1}: $keptPlace of ${written.size} sentences keep their written place",
                keptPlace <= 10
            )
        }
    }

    @Test
    fun everySentenceHasItsOwnId() {
        val duplicates = Lessons.all.flatMap { it.sentences() }
            .groupBy { it.id }
            .filterValues { it.size > 1 }
            .map { (id, sentences) -> "$id: " + sentences.joinToString(" / ") { it.ukrainianSentence } }

        assertTrue("Ids used more than once:\n" + duplicates.joinToString("\n"), duplicates.isEmpty())
    }

    @Test
    fun everyLessonComesInIdOrderEveryTime() {
        Lessons.all.forEachIndexed { index, lesson ->
            val ids = lesson.sentences().map { it.id }

            assertEquals("Lesson ${index + 1}", ids.sorted(), ids)
            assertEquals("Lesson ${index + 1}", ids, lesson.sentences().map { it.id })
        }
    }
}
