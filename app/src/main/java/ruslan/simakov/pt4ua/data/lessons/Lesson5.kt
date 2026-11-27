package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

object Lesson5 {

    val rules = listOf(
        RuleTable(
            "Теперішній час: -AR, -ER, -IR",
            listOf(
                listOf("", "-AR (falar)", "-ER (comer)", "-IR (abrir)"),
                listOf("eu", "falo", "como", "abro"),
                listOf("tu", "falas", "comes", "abres"),
                listOf("você, ele, ela", "fala", "come", "abre"),
                listOf("nós", "falamos", "comemos", "abrimos"),
                listOf("vocês, eles, elas", "falam", "comem", "abrem")
            ),
            note = "Відрізняється лише голосна: -a- для -AR, -e- для -ER та -IR (крім nós: -imos)."
        ),
        RuleTable(
            "Минулий час: -AR, -ER, -IR",
            listOf(
                listOf("", "-AR (falar)", "-ER (comer)", "-IR (abrir)"),
                listOf("eu", "falei", "comi", "abri"),
                listOf("tu", "falaste", "comeste", "abriste"),
                listOf("você, ele, ela", "falou", "comeu", "abriu"),
                listOf("nós", "falamos", "comemos", "abrimos"),
                listOf("vocês, eles, elas", "falaram", "comeram", "abriram")
            ),
            note = "Форма nós однакова в теперішньому і минулому часі: comemos, abrimos."
        ),
        RuleTable(
            "Дієслова уроку",
            listOf(
                listOf("Português", "Українською"),
                listOf("comer", "їсти"),
                listOf("beber", "пити"),
                listOf("partir", "від'їжджати"),
                listOf("abrir", "відкривати, відчиняти")
            )
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // VERBOS EM -ER (Presente)
            // COMER - їсти
            Sentence(12533, "Я їм суп на обід", listOf("Eu", "como", "sopa", "ao", "almoço")),
            Sentence(74699, "Ти їси м'ясо чи рибу?", listOf("Tu", "comes", "carne", "ou", "peixe?")),
            Sentence(65079, "Він їсть фрукти щоранку", listOf("Ele", "come", "fruta", "todas", "as", "manhãs")),
            Sentence(16376, "Ми їмо разом по неділях", listOf("Nós", "comemos", "juntos", "ao", "domingo")),
            Sentence(18217, "Вони їдять у ресторані по п'ятницях", listOf("Eles", "comem", "num", "restaurante", "às", "sextas-feiras")),

            // BEBER - пити
            Sentence(63641, "Я п'ю каву з молоком уранці", listOf("Eu", "bebo", "café", "com", "leite", "de", "manhã")),
            Sentence(52593, "Ти п'єш багато води влітку?", listOf("Tu", "bebes", "muita", "água", "no", "verão?")),
            Sentence(98024, "Вона п'є чай без цукру", listOf("Ela", "bebe", "chá", "sem", "açúcar")),
            Sentence(52974, "Ми п'ємо вино тільки на свята", listOf("Nós", "bebemos", "vinho", "só", "nas", "festas")),
            Sentence(78352, "Вони п'ють сік на сніданок", listOf("Eles", "bebem", "sumo", "ao", "pequeno-almoço")),

            // VERBOS EM -IR (Presente)
            // PARTIR - від'їжджати / розбивати
            Sentence(22533, "Я від'їжджаю до Порту завтра вранці", listOf("Eu", "parto", "para", "o", "Porto", "amanhã", "de", "manhã")),
            Sentence(66386, "Ти від'їжджаєш сьогодні ввечері?", listOf("Tu", "partes", "hoje", "à", "noite?")),
            Sentence(98528, "Він від'їжджає о сьомій годині", listOf("Ele", "parte", "às", "sete", "horas")),
            Sentence(12752, "Ми від'їжджаємо у відпустку в п'ятницю", listOf("Nós", "partimos", "de", "férias", "na", "sexta-feira")),
            Sentence(48045, "Вони від'їжджають зі станції Оріенте", listOf("Eles", "partem", "da", "estação", "do", "Oriente")),

            // ABRIR - відкривати
            Sentence(61422, "Я відчиняю вікно, бо тут жарко", listOf("Eu", "abro", "a", "janela", "porque", "está", "calor")),
            Sentence(88546, "Ти відчиняєш двері гостям?", listOf("Tu", "abres", "a", "porta", "aos", "convidados?")),
            Sentence(58810, "Вона відкриває магазин о дев'ятій", listOf("Ela", "abre", "a", "loja", "às", "nove")),
            Sentence(40544, "Ми відкриваємо подарунки на Різдво", listOf("Nós", "abrimos", "os", "presentes", "no", "Natal")),
            Sentence(31147, "Вони відкривають рахунок у банку", listOf("Eles", "abrem", "uma", "conta", "no", "banco")),

            // VERBOS EM -ER (Pretérito Perfeito - Минулий час)
            // COMER
            Sentence(17617, "Я з'їв увесь торт учора", listOf("Eu", "comi", "o", "bolo", "todo", "ontem")),
            Sentence(82690, "Ти вже з'їв сніданок?", listOf("Tu", "já", "comeste", "o", "pequeno-almoço?")),
            Sentence(56036, "Він з'їв дві тарілки супу", listOf("Ele", "comeu", "dois", "pratos", "de", "sopa")),
            Sentence(88811, "Ми їли рибу в ресторані на пляжі", listOf("Nós", "comemos", "peixe", "num", "restaurante", "na", "praia")),
            Sentence(41230, "Вони з'їли всі тістечка", listOf("Eles", "comeram", "todos", "os", "bolos")),

            // VERBOS EM -IR (Pretérito Perfeito - Минулий час)
            // ABRIR
            Sentence(92126, "Я відкрив лист від мами", listOf("Eu", "abri", "a", "carta", "da", "mãe")),
            Sentence(82743, "Ти відчинив вікно в спальні?", listOf("Tu", "abriste", "a", "janela", "do", "quarto?")),
            Sentence(38515, "Вона відкрила нове кафе в Лісабоні", listOf("Ela", "abriu", "um", "café", "novo", "em", "Lisboa")),
            Sentence(63104, "Ми відкрили пляшку вина на святі", listOf("Nós", "abrimos", "uma", "garrafa", "de", "vinho", "na", "festa")),
            Sentence(45085, "Вони відчинили двері й увійшли", listOf("Eles", "abriram", "a", "porta", "e", "entraram")),

            // FRASES ÚTEIS
            Sentence(87421, "Я п'ю каву щоранку перед роботою", listOf("Eu", "bebo", "café", "todas", "as", "manhãs", "antes", "do", "trabalho")),
            Sentence(85328, "Ми їмо хліб із сиром на вечерю", listOf("Nós", "comemos", "pão", "com", "queijo", "ao", "jantar")),
            Sentence(21439, "Він відчиняє двері своїм ключем", listOf("Ele", "abre", "a", "porta", "com", "a", "sua", "chave")),
            Sentence(41967, "Вони вже від'їхали до аеропорту", listOf("Eles", "já", "partiram", "para", "o", "aeroporto")),

            // BEBER – минулий час
            Sentence(81308, "Я випив дві склянки води", listOf("Eu", "bebi", "dois", "copos", "de", "água")),
            Sentence(97414, "Ти вже випив каву?", listOf("Tu", "já", "bebeste", "o", "café?")),
            Sentence(70658, "Вона випила чай з лимоном", listOf("Ela", "bebeu", "um", "chá", "com", "limão")),
            Sentence(36316, "Ми пили вино за вечерею", listOf("Nós", "bebemos", "vinho", "ao", "jantar")),
            Sentence(82394, "Вони нічого не пили в дорозі", listOf("Eles", "não", "beberam", "nada", "na", "viagem")),

            // PARTIR – минулий час
            Sentence(12040, "Я від'їхав о шостій ранку", listOf("Eu", "parti", "às", "seis", "da", "manhã")),
            Sentence(30730, "Ти поїхав без мене?", listOf("Tu", "partiste", "sem", "mim?")),
            Sentence(84228, "Потяг відправився вчасно", listOf("O", "comboio", "partiu", "a", "horas")),
            Sentence(97887, "Ми виїхали з Києва в березні", listOf("Nós", "partimos", "de", "Kyiv", "em", "março")),
            Sentence(55885, "Діти розбили вазу", listOf("As", "crianças", "partiram", "a", "jarra")),

            // VIVER – жити
            Sentence(27253, "Я живу в Португалії з родиною", listOf("Eu", "vivo", "em", "Portugal", "com", "a", "família")),
            Sentence(95384, "Ти живеш близько до моря?", listOf("Tu", "vives", "perto", "do", "mar?")),
            Sentence(98615, "Вона живе сама в маленькому будинку", listOf("Ela", "vive", "sozinha", "numa", "casa", "pequena")),
            Sentence(71579, "Ми живемо на другому поверсі", listOf("Nós", "vivemos", "no", "primeiro", "andar")),
            Sentence(17478, "Ви живете в Сінтрі? (множина)", listOf("Vocês", "vivem", "em", "Sintra?")),
            Sentence(97147, "Вони живуть разом уже десять років (чоловіки)", listOf("Eles", "vivem", "juntos", "há", "dez", "anos")),
            Sentence(62433, "Я жив у Харкові до війни", listOf("Eu", "vivi", "em", "Kharkiv", "antes", "da", "guerra")),
            Sentence(82238, "Ти жив за кордоном?", listOf("Tu", "viveste", "no", "estrangeiro?")),
            Sentence(50200, "Мій дідусь прожив дев'яносто років", listOf("O", "meu", "avô", "viveu", "noventa", "anos")),
            Sentence(62381, "Ми жили там два роки", listOf("Nós", "vivemos", "lá", "dois", "anos")),

            // ESCREVER – писати
            Sentence(90203, "Я пишу листа бабусі", listOf("Eu", "escrevo", "uma", "carta", "à", "avó")),
            Sentence(91721, "Ти пишеш дуже гарно", listOf("Tu", "escreves", "muito", "bem")),
            Sentence(69117, "Він пише книжку про Португалію", listOf("Ele", "escreve", "um", "livro", "sobre", "Portugal")),
            Sentence(17897, "Ми пишемо диктант на уроці", listOf("Nós", "escrevemos", "um", "ditado", "na", "aula")),
            Sentence(75341, "Вони весь час пишуть повідомлення (жінки)", listOf("Elas", "escrevem", "mensagens", "o", "tempo", "todo")),
            Sentence(98811, "Я написав тут своє ім'я", listOf("Eu", "escrevi", "o", "meu", "nome", "aqui")),
            Sentence(88531, "Ти написав мамі?", listOf("Tu", "escreveste", "à", "mãe?")),
            Sentence(49674, "Вона написала нам з Парижа", listOf("Ela", "escreveu-nos", "de", "Paris")),
            Sentence(31537, "Ми написали листа в банк", listOf("Nós", "escrevemos", "uma", "carta", "ao", "banco")),
            Sentence(70612, "Вони написали гарну пісню (чоловіки)", listOf("Eles", "escreveram", "uma", "canção", "bonita")),

            // APRENDER – вчити, навчатися
            Sentence(58637, "Я вчу нові слова щодня", listOf("Eu", "aprendo", "palavras", "novas", "todos", "os", "dias")),
            Sentence(10261, "Ти дуже швидко вчиш мову", listOf("Tu", "aprendes", "a", "língua", "muito", "depressa")),
            Sentence(94658, "Вона вчиться грати на піаніно", listOf("Ela", "aprende", "a", "tocar", "piano")),
            Sentence(23198, "Ми вчимося готувати португальські страви", listOf("Nós", "aprendemos", "a", "cozinhar", "pratos", "portugueses")),
            Sentence(82793, "Діти вчать португальську в школі", listOf("As", "crianças", "aprendem", "português", "na", "escola")),
            Sentence(51027, "Я навчився плавати влітку", listOf("Eu", "aprendi", "a", "nadar", "no", "verão")),
            Sentence(16960, "Що ти вивчив сьогодні?", listOf("O", "que", "aprendeste", "hoje?")),
            Sentence(21946, "Він навчився водити в Португалії", listOf("Ele", "aprendeu", "a", "conduzir", "em", "Portugal")),
            Sentence(57689, "Ми вивчили багато нових слів", listOf("Nós", "aprendemos", "muitas", "palavras", "novas")),
            Sentence(68856, "Вони швидко вивчили правила (жінки)", listOf("Elas", "aprenderam", "as", "regras", "depressa")),

            // VENDER – продавати
            Sentence(86210, "Я продаю свою стару машину", listOf("Eu", "vendo", "o", "meu", "carro", "velho")),
            Sentence(15272, "Ви продаєте тут квитки? (ввічливо)", listOf("Você", "vende", "bilhetes", "aqui?")),
            Sentence(97249, "Цей магазин продає українські продукти", listOf("Esta", "loja", "vende", "produtos", "ucranianos")),
            Sentence(97799, "Вони продають фрукти на ринку (чоловіки)", listOf("Eles", "vendem", "fruta", "no", "mercado")),
            Sentence(50895, "Ми продали квартиру в Україні", listOf("Nós", "vendemos", "o", "apartamento", "na", "Ucrânia")),
            Sentence(25397, "Ти продав свій велосипед?", listOf("Tu", "vendeste", "a", "tua", "bicicleta?")),
            Sentence(44936, "Вона продала все за тиждень", listOf("Ela", "vendeu", "tudo", "numa", "semana")),
            Sentence(89293, "Вони не продали будинок (жінки)", listOf("Elas", "não", "venderam", "a", "casa")),

            // PERCEBER – розуміти
            Sentence(99944, "Я розумію, коли ти говориш повільно", listOf("Eu", "percebo", "quando", "falas", "devagar")),
            Sentence(41228, "Ти розумієш, що я кажу?", listOf("Tu", "percebes", "o", "que", "eu", "digo?")),
            Sentence(47828, "Він не розуміє португальської", listOf("Ele", "não", "percebe", "português")),
            Sentence(61061, "Ми розуміємо майже все", listOf("Nós", "percebemos", "quase", "tudo")),
            Sentence(69792, "Ви розумієте правила? (множина)", listOf("Vocês", "percebem", "as", "regras?")),
            Sentence(82472, "Я не зрозумів питання", listOf("Eu", "não", "percebi", "a", "pergunta")),
            Sentence(68138, "Ти зрозумів пояснення вчителя?", listOf("Tu", "percebeste", "a", "explicação", "do", "professor?")),
            Sentence(30662, "Вони одразу все зрозуміли (чоловіки)", listOf("Eles", "perceberam", "tudo", "logo")),

            // DECIDIR – вирішувати
            Sentence(86708, "Я сам вирішую, що купити", listOf("Eu", "decido", "sozinho", "o", "que", "comprar")),
            Sentence(78262, "Хто вирішує у твоїй родині?", listOf("Quem", "decide", "na", "tua", "família?")),
            Sentence(73521, "Ми разом вирішуємо, куди їхати", listOf("Nós", "decidimos", "juntos", "para", "onde", "ir")),
            Sentence(98678, "Я вирішив залишитися в Португалії", listOf("Eu", "decidi", "ficar", "em", "Portugal")),
            Sentence(24790, "Вона вирішила вивчати медицину", listOf("Ela", "decidiu", "estudar", "medicina")),
            Sentence(38109, "Ви вже вирішили, коли переїжджати? (множина)", listOf("Vocês", "já", "decidiram", "quando", "mudar", "de", "casa?")),

            // RESPONDER – відповідати
            Sentence(55120, "Я відповідаю на листи щоранку", listOf("Eu", "respondo", "aos", "e-mails", "todas", "as", "manhãs")),
            Sentence(14017, "Ти не відповідаєш на дзвінки", listOf("Tu", "não", "respondes", "às", "chamadas")),
            Sentence(48378, "Вона відповіла дуже швидко", listOf("Ela", "respondeu", "muito", "depressa")),
            Sentence(27452, "Ми не відповіли на питання вчителя", listOf("Nós", "não", "respondemos", "à", "pergunta", "do", "professor"))
        )
    }
}
