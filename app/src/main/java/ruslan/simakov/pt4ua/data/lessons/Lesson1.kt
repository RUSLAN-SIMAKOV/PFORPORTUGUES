package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

object Lesson1 {

    val rules = listOf(
        RuleTable(
            "Привітання та ввічливі слова",
            listOf(
                listOf("Українською", "Português"),
                listOf("Привіт", "Olá"),
                listOf("Доброго ранку (до обіду)", "Bom dia"),
                listOf("Добрий день (після обіду)", "Boa tarde"),
                listOf("Добрий вечір / На добраніч", "Boa noite"),
                listOf("Дякую (чоловік / жінка)", "Obrigado / Obrigada"),
                listOf("Будь ласка", "Por favor"),
                listOf("Вибачте", "Desculpe"),
                listOf("Перепрошую, дозвольте", "Com licença"),
                listOf("Дуже приємно", "Muito prazer"),
                listOf("До побачення / Бувай", "Adeus / Tchau"),
                listOf("До завтра", "Até amanhã")
            )
        ),
        RuleTable(
            "Хто?",
            listOf(
                listOf("Українською", "Português"),
                listOf("я", "eu"),
                listOf("ти", "tu"),
                listOf("Ви (ввічливо)", "você"),
                listOf("він / вона", "ele / ela"),
                listOf("ми", "nós"),
                listOf("ви (множина)", "vocês"),
                listOf("вони", "eles / elas")
            ),
            note = "Eles – чоловіки або змішана група, elas – тільки жінки."
        ),
        RuleTable(
            "Теперішній час: дієслова на -AR",
            listOf(
                listOf("", "Закінчення", "AMAR", "FALAR"),
                listOf("eu", "-o", "amo", "falo"),
                listOf("tu", "-as", "amas", "falas"),
                listOf("você, ele, ela", "-a", "ama", "fala"),
                listOf("nós", "-amos", "amamos", "falamos"),
                listOf("vocês, eles, elas", "-am", "amam", "falam")
            ),
            note = "Відкиньте -ar і додайте закінчення: trabalhar → trabalh + o = trabalho. " +
                "Заперечення – não перед дієсловом: Eu não falo inglês."
        ),
        RuleTable(
            "GOSTAR DE – подобатися",
            listOf(
                listOf("Українською", "Português"),
                listOf("Мені подобається", "Eu gosto de"),
                listOf("Тобі подобається", "Tu gostas de"),
                listOf("Йому / їй / Вам подобається", "Ele / ela / você gosta de"),
                listOf("Нам подобається", "Nós gostamos de"),
                listOf("Їм / вам подобається", "Eles / elas / vocês gostam de")
            ),
            note = "de + o = do, de + a = da: gosto do café, gosto da música, gosto de ler."
        )
    )
    fun getSentences(): List<Sentence> {
        return listOf(
            // ПРИВІТАННЯ ТА ВВІЧЛИВІ СЛОВА (GREETINGS & COURTESY)
            Sentence(73153, "Привіт, як ти сьогодні?", listOf("Olá,", "como", "estás", "hoje?")),
            Sentence(65495, "Доброго ранку, пане вчителю", listOf("Bom", "dia,", "senhor", "professor")),
            Sentence(75592, "Добрий день, як Ваші справи? (ввічливо)", listOf("Boa", "tarde,", "como", "está?")),
            Sentence(71054, "Добрий вечір усім", listOf("Boa", "noite", "a", "todos")),
            Sentence(27410, "На добраніч, до завтра", listOf("Boa", "noite,", "até", "amanhã")),
            Sentence(13568, "У мене все дуже добре, дякую (чоловік)", listOf("Estou", "muito", "bem,", "obrigado")),
            Sentence(78721, "Дуже приємно, я Марія", listOf("Muito", "prazer,", "eu", "sou", "a", "Maria")),
            Sentence(17554, "Дуже дякую за допомогу (чоловік)", listOf("Muito", "obrigado", "pela", "ajuda")),
            Sentence(75331, "Дуже дякую за все (жінка)", listOf("Muito", "obrigada", "por", "tudo")),
            Sentence(68531, "Одну каву, будь ласка", listOf("Um", "café,", "por", "favor")),
            Sentence(35277, "Вибачте, де тут туалет?", listOf("Desculpe,", "onde", "é", "a", "casa", "de", "banho?")),
            Sentence(87947, "Перепрошую, можна пройти?", listOf("Com", "licença,", "posso", "passar?")),
            Sentence(63687, "Так, я трохи розумію португальську", listOf("Sim,", "eu", "percebo", "um", "pouco", "de", "português")),
            Sentence(43303, "Ні, я не говорю англійською", listOf("Não,", "eu", "não", "falo", "inglês")),
            Sentence(74148, "До побачення, до наступного тижня", listOf("Adeus,", "até", "à", "próxima", "semana")),
            Sentence(25908, "Бувай, до завтра на роботі", listOf("Tchau,", "até", "amanhã", "no", "trabalho")),

            // AMAR – любити (Теперішній час)
            Sentence(81475, "Я люблю свою родину", listOf("Eu", "amo", "a", "minha", "família")),
            Sentence(63597, "Ти любиш свою маму", listOf("Tu", "amas", "a", "tua", "mãe")),
            Sentence(59023, "Ви любите свою роботу (ввічливо)", listOf("Você", "ama", "o", "seu", "trabalho")),
            Sentence(58919, "Він любить свою дружину", listOf("Ele", "ama", "a", "sua", "mulher")),
            Sentence(60888, "Вона любить свого чоловіка", listOf("Ela", "ama", "o", "seu", "marido")),
            Sentence(28381, "Ми любимо наших дітей", listOf("Nós", "amamos", "os", "nossos", "filhos")),
            Sentence(93302, "Ви любите це місто (множина)", listOf("Vocês", "amam", "esta", "cidade")),
            Sentence(26744, "Вони люблять свою країну (чоловіки)", listOf("Eles", "amam", "o", "seu", "país")),
            Sentence(42151, "Вони люблять португальську музику (жінки)", listOf("Elas", "amam", "a", "música", "portuguesa")),

            // FALAR – говорити
            Sentence(23886, "Я говорю українською і португальською", listOf("Eu", "falo", "ucraniano", "e", "português")),
            Sentence(84995, "Ти говориш дуже швидко", listOf("Tu", "falas", "muito", "depressa")),
            Sentence(50780, "Ви говорите португальською на роботі? (ввічливо)", listOf("Você", "fala", "português", "no", "trabalho?")),
            Sentence(29455, "Він говорить з мамою по телефону", listOf("Ele", "fala", "com", "a", "mãe", "ao", "telefone")),
            Sentence(88090, "Вона говорить трохи французькою", listOf("Ela", "fala", "um", "pouco", "de", "francês")),
            Sentence(26665, "Ми говоримо португальською вдома", listOf("Nós", "falamos", "português", "em", "casa")),
            Sentence(76109, "Ви говорите дуже голосно (множина)", listOf("Vocês", "falam", "muito", "alto")),
            Sentence(78358, "Вони завжди говорять про футбол (чоловіки)", listOf("Eles", "falam", "sempre", "de", "futebol")),
            Sentence(14681, "Вони говорять із сусідами щодня (жінки)", listOf("Elas", "falam", "com", "os", "vizinhos", "todos", "os", "dias")),

            // TRABALHAR – працювати
            Sentence(61515, "Я працюю в офісі з понеділка до п'ятниці", listOf("Eu", "trabalho", "no", "escritório", "de", "segunda", "a", "sexta")),
            Sentence(10116, "Ти працюєш сьогодні ввечері?", listOf("Tu", "trabalhas", "hoje", "à", "noite?")),
            Sentence(59892, "Ви працюєте в лікарні в Лісабоні? (ввічливо)", listOf("Você", "trabalha", "num", "hospital", "em", "Lisboa?")),
            Sentence(59990, "Він працює в ресторані щовечора", listOf("Ele", "trabalha", "num", "restaurante", "todas", "as", "noites")),
            Sentence(44831, "Вона працює вчителькою в школі", listOf("Ela", "trabalha", "como", "professora", "numa", "escola")),
            Sentence(95644, "Ми працюємо разом у магазині", listOf("Nós", "trabalhamos", "juntos", "numa", "loja")),
            Sentence(13140, "Ви працюєте у вихідні? (множина)", listOf("Vocês", "trabalham", "ao", "fim", "de", "semana?")),
            Sentence(50295, "Вони працюють на будівництві (чоловіки)", listOf("Eles", "trabalham", "na", "construção", "civil")),
            Sentence(91888, "Вони працюють вісім годин на день (жінки)", listOf("Elas", "trabalham", "oito", "horas", "por", "dia")),

            // MORAR – жити (проживати)
            Sentence(89509, "Я живу в Лісабоні вже два роки", listOf("Eu", "moro", "em", "Lisboa", "há", "dois", "anos")),
            Sentence(98301, "Ти живеш близько від роботи?", listOf("Tu", "moras", "perto", "do", "trabalho?")),
            Sentence(12198, "Ви живете в цьому будинку давно? (ввічливо)", listOf("Você", "mora", "neste", "prédio", "há", "muito", "tempo?")),
            Sentence(20538, "Він живе з батьками", listOf("Ele", "mora", "com", "os", "pais")),
            Sentence(77949, "Вона живе в маленькій квартирі", listOf("Ela", "mora", "num", "apartamento", "pequeno")),
            Sentence(40289, "Ми живемо в центрі міста", listOf("Nós", "moramos", "no", "centro", "da", "cidade")),
            Sentence(30846, "Ви живете далеко звідси? (множина)", listOf("Vocês", "moram", "longe", "daqui?")),
            Sentence(50277, "Вони живуть у Порту з родиною (чоловіки)", listOf("Eles", "moram", "no", "Porto", "com", "a", "família")),
            Sentence(51058, "Вони живуть на першому поверсі (жінки)", listOf("Elas", "moram", "no", "rés-do-chão")),

            // COMPRAR – купувати
            Sentence(84760, "Я купую хліб щоранку", listOf("Eu", "compro", "pão", "todas", "as", "manhãs")),
            Sentence(15364, "Ти купуєш фрукти на ринку?", listOf("Tu", "compras", "fruta", "no", "mercado?")),
            Sentence(45407, "Ви купуєте квитки в інтернеті? (ввічливо)", listOf("Você", "compra", "os", "bilhetes", "na", "internet?")),
            Sentence(58761, "Він купує квіти для своєї дівчини", listOf("Ele", "compra", "flores", "para", "a", "namorada")),
            Sentence(20552, "Вона купує одяг у торговому центрі", listOf("Ela", "compra", "roupa", "no", "centro", "comercial")),
            Sentence(60700, "Ми купуємо продукти в супермаркеті", listOf("Nós", "compramos", "comida", "no", "supermercado")),
            Sentence(70962, "Ви купуєте нову машину? (множина)", listOf("Vocês", "compram", "um", "carro", "novo?")),
            Sentence(33974, "Вони купують газету щонеділі (чоловіки)", listOf("Eles", "compram", "o", "jornal", "todos", "os", "domingos")),
            Sentence(31062, "Вони купують подарунки для дітей (жінки)", listOf("Elas", "compram", "presentes", "para", "as", "crianças")),

            // PERGUNTAR – питати
            Sentence(82445, "Я питаю дорогу до вокзалу", listOf("Eu", "pergunto", "o", "caminho", "para", "a", "estação")),
            Sentence(13726, "Ти питаєш учителя після уроку", listOf("Tu", "perguntas", "ao", "professor", "depois", "da", "aula")),
            Sentence(14363, "Ви питаєте ціну в продавця (ввічливо)", listOf("Você", "pergunta", "o", "preço", "ao", "vendedor")),
            Sentence(98485, "Він питає, котра година", listOf("Ele", "pergunta", "que", "horas", "são")),
            Sentence(32354, "Вона питає про мою родину", listOf("Ela", "pergunta", "pela", "minha", "família")),
            Sentence(71873, "Ми питаємо лікаря про результати", listOf("Nós", "perguntamos", "ao", "médico", "sobre", "os", "resultados")),
            Sentence(41427, "Ви завжди питаєте одне й те саме (множина)", listOf("Vocês", "perguntam", "sempre", "a", "mesma", "coisa")),
            Sentence(13359, "Вони питають, де зупинка автобуса (чоловіки)", listOf("Eles", "perguntam", "onde", "é", "a", "paragem", "do", "autocarro")),
            Sentence(19301, "Вони питають, скільки коштує квиток (жінки)", listOf("Elas", "perguntam", "quanto", "custa", "o", "bilhete")),

            // GOSTAR DE – подобатися
            Sentence(57953, "Мені подобається португальська кухня", listOf("Eu", "gosto", "da", "comida", "portuguesa")),
            Sentence(88883, "Мені не подобається холодна погода", listOf("Eu", "não", "gosto", "do", "tempo", "frio")),
            Sentence(83616, "Тобі подобається жити в Португалії?", listOf("Tu", "gostas", "de", "viver", "em", "Portugal?")),
            Sentence(51768, "Вам подобається ця кава? (ввічливо)", listOf("Você", "gosta", "deste", "café?")),
            Sentence(19359, "Йому подобається грати у футбол", listOf("Ele", "gosta", "de", "jogar", "futebol")),
            Sentence(58106, "Їй подобається читати книжки ввечері", listOf("Ela", "gosta", "de", "ler", "livros", "à", "noite")),
            Sentence(72767, "Нам подобається гуляти біля моря", listOf("Nós", "gostamos", "de", "passear", "junto", "ao", "mar")),
            Sentence(87271, "Вам подобається ваша нова школа? (множина)", listOf("Vocês", "gostam", "da", "vossa", "nova", "escola?")),
            Sentence(24344, "Їм подобається ходити в кіно (чоловіки)", listOf("Eles", "gostam", "de", "ir", "ao", "cinema")),
            Sentence(68125, "Їм подобається готувати разом (жінки)", listOf("Elas", "gostam", "de", "cozinhar", "juntas")),
            Sentence(46476, "Що тобі подобається робити у вихідні?", listOf("O", "que", "gostas", "de", "fazer", "ao", "fim", "de", "semana?")),
            Sentence(11723, "Мені подобається гуляти містом", listOf("Eu", "gosto", "de", "passear", "pela", "cidade")),
            Sentence(15085, "Тобі не подобається дощ?", listOf("Tu", "não", "gostas", "da", "chuva?")),

            // ЩЕ ДІЄСЛОВА НА -AR
            Sentence(49124, "Я вивчаю португальську щодня", listOf("Eu", "estudo", "português", "todos", "os", "dias")),
            Sentence(38850, "Ти готуєш вечерю сьогодні?", listOf("Tu", "cozinhas", "o", "jantar", "hoje?")),
            Sentence(77482, "Ми вечеряємо о восьмій", listOf("Nós", "jantamos", "às", "oito")),
            Sentence(42778, "Вона слухає музику в машині", listOf("Ela", "escuta", "música", "no", "carro")),
            Sentence(90648, "Він чекає на автобус щоранку", listOf("Ele", "espera", "pelo", "autocarro", "todas", "as", "manhãs")),
            Sentence(26254, "Ви платите карткою? (ввічливо)", listOf("Você", "paga", "com", "cartão?")),
            Sentence(32422, "Діти граються в парку", listOf("As", "crianças", "brincam", "no", "parque")),
            Sentence(80514, "Я не палю вже три роки", listOf("Eu", "não", "fumo", "há", "três", "anos")),
            Sentence(45789, "Ми не працюємо по неділях", listOf("Nós", "não", "trabalhamos", "ao", "domingo")),
            Sentence(42244, "Ти дзвониш батькам щотижня?", listOf("Tu", "ligas", "aos", "pais", "todas", "as", "semanas?")),
            Sentence(39153, "Вони танцюють на святі (жінки)", listOf("Elas", "dançam", "na", "festa")),
            Sentence(43555, "Ви розмовляєте англійською на роботі? (множина)", listOf("Vocês", "falam", "inglês", "no", "trabalho?")),
            Sentence(56954, "Я шукаю роботу в Лісабоні", listOf("Eu", "procuro", "trabalho", "em", "Lisboa")),
            Sentence(50204, "Він прибирає квартиру в суботу", listOf("Ele", "limpa", "a", "casa", "ao", "sábado")),
            Sentence(93557, "Ми гуляємо з собакою ввечері", listOf("Nós", "passeamos", "o", "cão", "à", "noite")),
            Sentence(15302, "Ти дуже гарно малюєш", listOf("Tu", "desenhas", "muito", "bem")),
            Sentence(47286, "Вона відпочиває після роботи", listOf("Ela", "descansa", "depois", "do", "trabalho"))
        )
    }
}
