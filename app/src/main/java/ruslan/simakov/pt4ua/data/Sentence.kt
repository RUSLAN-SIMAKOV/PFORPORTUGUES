package ruslan.simakov.pt4ua.data

import java.io.Serializable

data class Sentence(
    // Random and unique across the course. A lesson is practised in id order, so it looks shuffled
    // but is the same on every phone. A new sentence takes any unused 5-digit number
    // (SentenceIdsTest catches duplicates); changing an id moves that sentence for everyone
    val id: Int,
    val ukrainianSentence: String,
    val correctPortugueseWords: List<String>
) : Serializable
