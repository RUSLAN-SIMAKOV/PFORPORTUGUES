package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Умовний спосіб (falaria, se eu tivesse…) і порівняння (mais… do que, o melhor)
object Lesson16 {

    val rules = listOf(
        RuleTable(
            "Умовний спосіб – «б, би»",
            listOf(
                listOf("", "falar", "comer", "fazer"),
                listOf("eu", "falaria", "comeria", "faria"),
                listOf("tu", "falarias", "comerias", "farias"),
                listOf("você, ele, ela", "falaria", "comeria", "faria"),
                listOf("nós", "falaríamos", "comeríamos", "faríamos"),
                listOf("vocês, eles, elas", "falariam", "comeriam", "fariam")
            ),
            note = "Ввічливо: Poderia…? – Ви не могли б…? Gostaria de… – Я хотів би… " +
                "Неправильні: fazer – faria, dizer – diria, trazer – traria. " +
                "У розмові в Португалії часто кажуть gostava, podia, queria."
        ),
        RuleTable(
            "Якби… – se + …",
            listOf(
                listOf("Дієслово", "Якби…"),
                listOf("ter", "se eu tivesse"),
                listOf("ser", "se eu fosse"),
                listOf("estar", "se estivesse"),
                listOf("poder", "se tu pudesses"),
                listOf("saber", "se nós soubéssemos")
            ),
            note = "Se eu tivesse tempo, estudaria = Якби в мене був час, я б учився."
        ),
        RuleTable(
            "Порівняння",
            listOf(
                listOf("Українською", "Português", "Приклад"),
                listOf("більш… ніж", "mais… do que", "mais rápido do que"),
                listOf("менш… ніж", "menos… do que", "menos caro do que"),
                listOf("такий… як", "tão… como", "tão alto como"),
                listOf("най…", "o mais…", "o mais bonito")
            ),
            note = "Неправильні: bom – melhor – o melhor, mau – pior – o pior, grande – maior – o maior. " +
                "Дуже-дуже: -íssimo (lindíssimo, caríssimo)."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // УМОВНИЙ СПОСІБ – ввічливо та «б, би»
            Sentence(88307, "Я хотів би забронювати столик на двох", listOf("Eu", "gostaria", "de", "reservar", "uma", "mesa", "para", "dois")),
            Sentence(55500, "Ви могли б мені допомогти з валізою? (ввічливо)", listOf("Você", "poderia", "ajudar-me", "com", "a", "mala?")),
            Sentence(66132, "Ти міг би говорити тихіше?", listOf("Tu", "poderias", "falar", "mais", "baixo?")),
            Sentence(58609, "Було б добре відпочити тиждень", listOf("Seria", "bom", "descansar", "uma", "semana")),
            Sentence(37031, "На твоєму місці я б не купував цю машину", listOf("No", "teu", "lugar", "eu", "não", "compraria", "este", "carro")),
            Sentence(31029, "Я б охоче поїхав з вами (множина)", listOf("Eu", "iria", "convosco", "com", "todo", "o", "gosto")),
            Sentence(61338, "Ми б жили біля моря, але це дорого", listOf("Nós", "viveríamos", "perto", "do", "mar,", "mas", "é", "caro")),
            Sentence(54688, "Що б ти зробив на моєму місці?", listOf("O", "que", "farias", "no", "meu", "lugar?")),
            Sentence(96790, "Вони б прийшли, але вони працюють (чоловіки)", listOf("Eles", "viriam,", "mas", "estão", "a", "trabalhar")),
            Sentence(29043, "Вона б ніколи цього не сказала", listOf("Ela", "nunca", "diria", "isso")),
            Sentence(29446, "Ви не могли б зачинити двері? (множина)", listOf("Vocês", "não", "poderiam", "fechar", "a", "porta?")),
            Sentence(65903, "Я б дуже хотів відвідати Азорські острови", listOf("Eu", "gostaria", "muito", "de", "visitar", "os", "Açores")),
            Sentence(74638, "Я б зараз випив кави", listOf("Eu", "agora", "beberia", "um", "café")),
            Sentence(25215, "Було б краще поїхати потягом", listOf("Seria", "melhor", "ir", "de", "comboio")),
            Sentence(14992, "Я б не хотів працювати в неділю", listOf("Eu", "não", "gostaria", "de", "trabalhar", "ao", "domingo")),

            // ЯКБИ… – se + …
            Sentence(23273, "Якби в мене був час, я б вивчав італійську", listOf("Se", "eu", "tivesse", "tempo,", "estudaria", "italiano")),
            Sentence(76392, "Якби я був багатим, я б купив будинок у Сінтрі", listOf("Se", "eu", "fosse", "rico,", "compraria", "uma", "casa", "em", "Sintra")),
            Sentence(94129, "Якби ти міг, ти б приїхав?", listOf("Se", "tu", "pudesses,", "virias?")),
            Sentence(58662, "Якби ми знали, ми б прийшли раніше", listOf("Se", "nós", "soubéssemos,", "viríamos", "mais", "cedo")),
            Sentence(60654, "Якби було тепло, ми б пішли на пляж", listOf("Se", "estivesse", "calor,", "iríamos", "à", "praia")),

            // ПОРІВНЯННЯ
            Sentence(85178, "Лісабон більший за Порту", listOf("Lisboa", "é", "maior", "do", "que", "o", "Porto")),
            Sentence(76427, "Потяг швидший за автобус", listOf("O", "comboio", "é", "mais", "rápido", "do", "que", "o", "autocarro")),
            Sentence(86709, "Моя сестра молодша за мене", listOf("A", "minha", "irmã", "é", "mais", "nova", "do", "que", "eu")),
            Sentence(67960, "Тут дешевше, ніж у центрі", listOf("Aqui", "é", "mais", "barato", "do", "que", "no", "centro")),
            Sentence(21651, "Цей телефон менш дорогий, ніж той", listOf("Este", "telemóvel", "é", "menos", "caro", "do", "que", "aquele")),
            Sentence(47147, "Сьогодні холодніше, ніж учора", listOf("Hoje", "está", "mais", "frio", "do", "que", "ontem")),
            Sentence(23684, "Мій брат такий же високий, як батько", listOf("O", "meu", "irmão", "é", "tão", "alto", "como", "o", "meu", "pai")),
            Sentence(24405, "Португальська не така складна, як здається", listOf("O", "português", "não", "é", "tão", "difícil", "como", "parece")),
            Sentence(67322, "Ти говориш португальською краще за мене", listOf("Tu", "falas", "português", "melhor", "do", "que", "eu")),
            Sentence(29552, "Сьогодні погода гірша, ніж учора", listOf("Hoje", "o", "tempo", "está", "pior", "do", "que", "ontem")),
            Sentence(11767, "Це найкращий ресторан у місті", listOf("Este", "é", "o", "melhor", "restaurante", "da", "cidade")),
            Sentence(26852, "Це найгірший день тижня", listOf("Este", "é", "o", "pior", "dia", "da", "semana")),
            Sentence(92391, "Азорські острови – найгарніше місце в Португалії", listOf("Os", "Açores", "são", "o", "sítio", "mais", "bonito", "de", "Portugal")),
            Sentence(96314, "Вона найрозумніша учениця в класі", listOf("Ela", "é", "a", "aluna", "mais", "inteligente", "da", "turma")),
            Sentence(43909, "Яка найдовша річка в Португалії?", listOf("Qual", "é", "o", "rio", "mais", "longo", "de", "Portugal?")),
            Sentence(59673, "У мене менше часу, ніж у тебе", listOf("Eu", "tenho", "menos", "tempo", "do", "que", "tu")),
            Sentence(39503, "Він заробляє більше, ніж я", listOf("Ele", "ganha", "mais", "do", "que", "eu")),
            Sentence(89906, "У нас стільки ж дітей, скільки у вас (множина)", listOf("Nós", "temos", "tantos", "filhos", "como", "vocês")),
            Sentence(88285, "Ця сукня просто чудова", listOf("Este", "vestido", "é", "lindíssimo")),
            Sentence(19313, "Квитки були дуже-дуже дорогі", listOf("Os", "bilhetes", "eram", "caríssimos")),
            Sentence(11474, "Найкраще – прийти рано", listOf("O", "melhor", "é", "chegar", "cedo")),
            Sentence(95952, "Чим раніше, тим краще", listOf("Quanto", "mais", "cedo,", "melhor")),
            Sentence(32685, "Мені потрібна більша квартира", listOf("Eu", "preciso", "de", "um", "apartamento", "maior")),
            Sentence(62865, "Мій син уже вищий за мене", listOf("O", "meu", "filho", "já", "é", "mais", "alto", "do", "que", "eu")),
            Sentence(57884, "Життя тут спокійніше, ніж у великому місті", listOf("A", "vida", "aqui", "é", "mais", "calma", "do", "que", "numa", "cidade", "grande")),

            // ЩЕ УМОВНИЙ СПОСІБ
            Sentence(63571, "Я б з'їв щось солодке", listOf("Eu", "comeria", "um", "doce")),
            Sentence(82590, "Ти б хотів жити в Португалії?", listOf("Tu", "gostarias", "de", "viver", "em", "Portugal?")),
            Sentence(47819, "Було б чудово поїхати на пляж", listOf("Seria", "ótimo", "ir", "à", "praia")),
            Sentence(60577, "Ви не могли б повторити? (ввічливо)", listOf("Poderia", "repetir,", "por", "favor?")),
            Sentence(81835, "Я б цього не робив", listOf("Eu", "não", "faria", "isso")),
            Sentence(49741, "Ми б поїхали з вами, але працюємо (множина)", listOf("Nós", "iríamos", "convosco,", "mas", "trabalhamos")),
            Sentence(26401, "Він сказав, що прийде", listOf("Ele", "disse", "que", "viria")),
            Sentence(73946, "Вона сказала, що подзвонить", listOf("Ela", "disse", "que", "ligaria")),
            Sentence(90399, "Хто б міг подумати, що тут так гарно!", listOf("Quem", "diria", "que", "aqui", "é", "tão", "bonito!")),
            Sentence(14543, "Ти б міг позичити мені двадцять євро?", listOf("Poderias", "emprestar-me", "vinte", "euros?")),
            Sentence(65713, "Я б порадив цей ресторан", listOf("Eu", "recomendaria", "este", "restaurante")),
            Sentence(73455, "На твоєму місці я б вивчав португальську щодня", listOf("No", "teu", "lugar", "eu", "estudaria", "português", "todos", "os", "dias")),
            Sentence(75457, "Ми б купили будинок, якби мали гроші", listOf("Nós", "compraríamos", "uma", "casa", "se", "tivéssemos", "dinheiro")),
            Sentence(57478, "Вам би сподобалося це місто (ввічливо)", listOf("Você", "gostaria", "desta", "cidade")),
            Sentence(21165, "Вони б ніколи не переїхали без дітей (чоловіки)", listOf("Eles", "nunca", "se", "mudariam", "sem", "os", "filhos")),
            Sentence(14393, "Було б краще почекати до завтра", listOf("Seria", "melhor", "esperar", "até", "amanhã")),
            Sentence(83062, "Я хотів би розрахуватися, будь ласка", listOf("Eu", "gostaria", "de", "pagar,", "por", "favor")),
            Sentence(12059, "Ти не міг би мені допомогти?", listOf("Tu", "não", "poderias", "ajudar-me?")),
            Sentence(65714, "Що б Ви хотіли замовити? (ввічливо)", listOf("O", "que", "gostaria", "de", "pedir?")),
            Sentence(87858, "Було б цікаво побувати на Мадейрі", listOf("Seria", "interessante", "conhecer", "a", "Madeira")),

            // ЩЕ ЯКБИ…
            Sentence(10772, "Якби в мене була машина, я б поїхав до Порту", listOf("Se", "eu", "tivesse", "carro,", "iria", "ao", "Porto")),
            Sentence(10050, "Якби я краще знав португальську, я б знайшов кращу роботу", listOf("Se", "eu", "soubesse", "melhor", "português,", "encontraria", "um", "trabalho", "melhor")),
            Sentence(61133, "Якби ти був тут, ти б зрозумів", listOf("Se", "tu", "estivesses", "aqui,", "perceberias")),
            Sentence(30692, "Якби ми жили біля моря, ми б плавали щодня", listOf("Se", "nós", "morássemos", "perto", "do", "mar,", "nadaríamos", "todos", "os", "dias")),
            Sentence(45162, "Якби вона мала час, вона б вчилася", listOf("Se", "ela", "tivesse", "tempo,", "estudaria")),
            Sentence(41382, "Якби не було дощу, ми б пішли гуляти", listOf("Se", "não", "chovesse,", "iríamos", "passear")),
            Sentence(49521, "Якби я був тобою, я б погодився", listOf("Se", "eu", "fosse", "tu,", "aceitaria")),
            Sentence(53968, "Якби вони могли, вони б приїхали (чоловіки)", listOf("Se", "eles", "pudessem,", "viriam")),
            Sentence(66772, "Що б ти робив, якби виграв у лотерею?", listOf("O", "que", "farias", "se", "ganhasses", "a", "lotaria?")),
            Sentence(37904, "Якби в мене були гроші, я б подорожував", listOf("Se", "eu", "tivesse", "dinheiro,", "viajaria")),

            // ЩЕ ПОРІВНЯННЯ
            Sentence(84175, "Порту менше за Лісабон", listOf("O", "Porto", "é", "mais", "pequeno", "do", "que", "Lisboa")),
            Sentence(58831, "Літак швидший за потяг", listOf("O", "avião", "é", "mais", "rápido", "do", "que", "o", "comboio")),
            Sentence(22713, "Мій брат старший за мене", listOf("O", "meu", "irmão", "é", "mais", "velho", "do", "que", "eu")),
            Sentence(92901, "Сьогодні тепліше, ніж учора", listOf("Hoje", "está", "mais", "calor", "do", "que", "ontem")),
            Sentence(95550, "У Португалії життя дешевше, ніж у Франції", listOf("Em", "Portugal", "a", "vida", "é", "mais", "barata", "do", "que", "em", "França")),
            Sentence(77357, "Ця квартира менш простора, ніж та", listOf("Este", "apartamento", "é", "menos", "espaçoso", "do", "que", "aquele")),
            Sentence(99482, "Мій син такий же високий, як я", listOf("O", "meu", "filho", "é", "tão", "alto", "como", "eu")),
            Sentence(21012, "Тут не так шумно, як у центрі", listOf("Aqui", "não", "é", "tão", "barulhento", "como", "no", "centro")),
            Sentence(35592, "Вона готує краще, ніж у ресторані", listOf("Ela", "cozinha", "melhor", "do", "que", "no", "restaurante")),
            Sentence(75446, "Моя португальська гірша за твою", listOf("O", "meu", "português", "é", "pior", "do", "que", "o", "teu")),
            Sentence(47527, "Це найстаріший будинок на вулиці", listOf("Esta", "é", "a", "casa", "mais", "antiga", "da", "rua")),
            Sentence(31311, "Лісабон – найбільше місто Португалії", listOf("Lisboa", "é", "a", "maior", "cidade", "de", "Portugal")),
            Sentence(68789, "Це найкраща кава, яку я пив", listOf("Este", "é", "o", "melhor", "café", "que", "já", "bebi")),
            Sentence(75792, "Серпень – найспекотніший місяць", listOf("Agosto", "é", "o", "mês", "mais", "quente")),
            Sentence(41373, "Він найкращий учень у класі", listOf("Ele", "é", "o", "melhor", "aluno", "da", "turma")),
            Sentence(96592, "Яке місто найгарніше в Португалії?", listOf("Qual", "é", "a", "cidade", "mais", "bonita", "de", "Portugal?")),
            Sentence(95378, "У неї стільки ж роботи, скільки в мене", listOf("Ela", "tem", "tanto", "trabalho", "como", "eu")),
            Sentence(58308, "Я працюю менше, ніж раніше", listOf("Eu", "trabalho", "menos", "do", "que", "antes")),
            Sentence(28998, "Він їсть більше, ніж я", listOf("Ele", "come", "mais", "do", "que", "eu")),
            Sentence(46095, "Цей фільм надзвичайно цікавий", listOf("Este", "filme", "é", "interessantíssimo")),
            Sentence(29118, "Ця кава дуже-дуже гаряча", listOf("Este", "café", "está", "quentíssimo")),
            Sentence(96481, "Що швидше: метро чи автобус?", listOf("O", "que", "é", "mais", "rápido:", "o", "metro", "ou", "o", "autocarro?")),
            Sentence(53398, "Що більше практики, то краще", listOf("Quanto", "mais", "prática,", "melhor")),
            Sentence(68567, "Моя нова робота краща за стару", listOf("O", "meu", "novo", "trabalho", "é", "melhor", "do", "que", "o", "antigo")),
            Sentence(15967, "Він такий же розумний, як його батько", listOf("Ele", "é", "tão", "inteligente", "como", "o", "pai"))
        )
    }
}
