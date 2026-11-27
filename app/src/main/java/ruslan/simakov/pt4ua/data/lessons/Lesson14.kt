package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Тривалі дії: ESTAR A + інфінітив, імперфект (falava), TER + дієприкметник (tenho falado)
object Lesson14 {

    val rules = listOf(
        RuleTable(
            "ESTAR A + інфінітив – дія триває",
            listOf(
                listOf("", "Зараз", "Тоді (у минулому)"),
                listOf("eu", "estou a falar", "estava a falar"),
                listOf("tu", "estás a falar", "estavas a falar"),
                listOf("você, ele, ela", "está a falar", "estava a falar"),
                listOf("nós", "estamos a falar", "estávamos a falar"),
                listOf("vocês, eles, elas", "estão a falar", "estavam a falar")
            ),
            note = "Так кажуть у Португалії: estou a trabalhar = я (саме зараз) працюю."
        ),
        RuleTable(
            "Імперфект – звичка або опис у минулому",
            listOf(
                listOf("", "-AR (falar)", "-ER / -IR (comer)"),
                listOf("eu", "falava", "comia"),
                listOf("tu", "falavas", "comias"),
                listOf("você, ele, ela", "falava", "comia"),
                listOf("nós", "falávamos", "comíamos"),
                listOf("vocês, eles, elas", "falavam", "comiam")
            ),
            note = "Неправильні: ser – era, ter – tinha, ir – ia, vir – vinha, pôr – punha. " +
                "Falei – один раз (учора я говорив з ним). Falava – часто або довго (раніше я часто з ним говорив)."
        ),
        RuleTable(
            "TER + дієприкметник – останнім часом",
            listOf(
                listOf("Дієслово", "Дієприкметник", "Приклад"),
                listOf("-AR", "-ado", "tenho trabalhado"),
                listOf("-ER / -IR", "-ido", "tenho comido, tenho dormido"),
                listOf("ver, ler, ir", "visto, lido, ido", "temos ido ao cinema")
            ),
            note = "Tenho trabalhado muito = Останнім часом я багато працюю."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // ESTAR A + інфінітив – зараз
            Sentence(69501, "Зараз я працюю, передзвоню пізніше", listOf("Agora", "estou", "a", "trabalhar,", "ligo", "mais", "tarde")),
            Sentence(17263, "Що ти зараз робиш?", listOf("O", "que", "estás", "a", "fazer", "agora?")),
            Sentence(34190, "Діти дивляться мультфільми", listOf("As", "crianças", "estão", "a", "ver", "desenhos", "animados")),
            Sentence(92839, "Вона розмовляє по телефону з мамою", listOf("Ela", "está", "a", "falar", "ao", "telefone", "com", "a", "mãe")),
            Sentence(61679, "Ми чекаємо на автобус уже пів години", listOf("Nós", "estamos", "à", "espera", "do", "autocarro", "há", "meia", "hora")),
            Sentence(66336, "Ви зараз вивчаєте португальську? (ввічливо)", listOf("Você", "está", "a", "estudar", "português", "agora?")),
            Sentence(98050, "Я не сплю, я читаю", listOf("Eu", "não", "estou", "a", "dormir,", "estou", "a", "ler")),
            Sentence(74940, "Ти мене слухаєш?", listOf("Tu", "estás", "a", "ouvir-me?")),
            Sentence(89718, "Надворі йде дощ", listOf("Está", "a", "chover", "lá", "fora")),
            Sentence(36198, "Вони будують новий міст (чоловіки)", listOf("Eles", "estão", "a", "construir", "uma", "ponte", "nova")),
            Sentence(45551, "Що ви тут робите? (множина)", listOf("O", "que", "vocês", "estão", "a", "fazer", "aqui?")),
            Sentence(59428, "Він зараз не працює, він обідає", listOf("Ele", "não", "está", "a", "trabalhar", "agora,", "está", "a", "almoçar")),

            // ESTAVA A + інфінітив – тоді
            Sentence(82419, "Коли ти подзвонив, я спав", listOf("Quando", "ligaste,", "eu", "estava", "a", "dormir")),
            Sentence(65729, "Ми вечеряли, коли прийшли гості", listOf("Nós", "estávamos", "a", "jantar", "quando", "chegaram", "os", "convidados")),
            Sentence(27256, "Що ти робив учора о восьмій?", listOf("O", "que", "estavas", "a", "fazer", "ontem", "às", "oito?")),
            Sentence(40631, "Вона готувала, а він прибирав", listOf("Ela", "estava", "a", "cozinhar", "e", "ele", "estava", "a", "limpar")),
            Sentence(47970, "Ви не слухали вчителя (множина)", listOf("Vocês", "não", "estavam", "a", "ouvir", "o", "professor")),
            Sentence(13762, "Ішов сильний дощ, коли ми вийшли", listOf("Estava", "a", "chover", "muito", "quando", "saímos")),

            // ІМПЕРФЕКТ – як було раніше
            Sentence(47442, "Коли я був дитиною, я жив у селі", listOf("Quando", "eu", "era", "criança,", "eu", "morava", "numa", "aldeia")),
            Sentence(68449, "Раніше я працював у банку", listOf("Antes", "eu", "trabalhava", "num", "banco")),
            Sentence(83727, "Щоліта ми їздили до бабусі", listOf("Todos", "os", "verões", "nós", "íamos", "a", "casa", "da", "avó")),
            Sentence(34403, "У дитинстві ти любив морозиво?", listOf("Em", "criança", "tu", "gostavas", "de", "gelado?")),
            Sentence(62522, "Мій дідусь був лікарем", listOf("O", "meu", "avô", "era", "médico")),
            Sentence(11610, "Раніше в нас не було машини", listOf("Antes", "nós", "não", "tínhamos", "carro")),
            Sentence(71902, "Колись тут був великий ринок", listOf("Antigamente", "aqui", "havia", "um", "grande", "mercado")),
            Sentence(11877, "Вони завжди приходили пізно (чоловіки)", listOf("Eles", "chegavam", "sempre", "tarde")),
            Sentence(10819, "Коли ми жили в Києві, ми часто ходили в театр", listOf("Quando", "morávamos", "em", "Kyiv,", "íamos", "muitas", "vezes", "ao", "teatro")),
            Sentence(72848, "Вона щодня читала дітям казки", listOf("Ela", "lia", "histórias", "às", "crianças", "todos", "os", "dias")),
            Sentence(95555, "Що ти робив у вихідні, коли був студентом?", listOf("O", "que", "fazias", "ao", "fim", "de", "semana", "quando", "eras", "estudante?")),
            Sentence(35511, "Раніше я не пив кави", listOf("Antes", "eu", "não", "bebia", "café")),
            Sentence(99700, "Було холодно, і всі були втомлені", listOf("Estava", "frio", "e", "todos", "estavam", "cansados")),
            Sentence(38225, "Була десята година вечора", listOf("Eram", "dez", "horas", "da", "noite")),
            Sentence(64818, "Ви жили біля моря? (ввічливо)", listOf("Você", "morava", "perto", "do", "mar?")),
            Sentence(36139, "Мої батьки працювали на заводі", listOf("Os", "meus", "pais", "trabalhavam", "numa", "fábrica")),
            Sentence(50738, "Я хотів би каву, будь ласка", listOf("Eu", "queria", "um", "café,", "por", "favor")),
            Sentence(50208, "Коли я прийшов, вона вже спала", listOf("Quando", "eu", "cheguei,", "ela", "já", "estava", "a", "dormir")),

            // TER + дієприкметник – останнім часом
            Sentence(21099, "Останнім часом я багато працюю", listOf("Ultimamente", "eu", "tenho", "trabalhado", "muito")),
            Sentence(68343, "Останнім часом ти погано спиш?", listOf("Ultimamente", "tu", "tens", "dormido", "mal?")),
            Sentence(74710, "Цього тижня часто йде дощ", listOf("Esta", "semana", "tem", "chovido", "muito")),
            Sentence(86643, "Останнім часом вона вивчає багато нових слів", listOf("Ultimamente", "ela", "tem", "estudado", "muitas", "palavras", "novas")),
            Sentence(89312, "Останнім часом ми не ходимо в кіно", listOf("Ultimamente", "nós", "não", "temos", "ido", "ao", "cinema")),
            Sentence(60349, "Останнім часом вони багато подорожують (чоловіки)", listOf("Ultimamente", "eles", "têm", "viajado", "muito")),
            Sentence(74822, "Ви останнім часом багато читаєте? (ввічливо)", listOf("Ultimamente", "você", "tem", "lido", "muito?")),
            Sentence(36192, "Цього року ціни дуже зростають", listOf("Este", "ano", "os", "preços", "têm", "subido", "muito")),
            Sentence(99216, "Останнім часом я не їм м'яса", listOf("Ultimamente", "eu", "não", "tenho", "comido", "carne")),

            // ЩЕ ESTAR A + інфінітив – зараз
            Sentence(35096, "Я зараз готую вечерю", listOf("Estou", "a", "fazer", "o", "jantar", "agora")),
            Sentence(21732, "Ти зараз їдеш додому?", listOf("Estás", "a", "ir", "para", "casa", "agora?")),
            Sentence(66758, "Діти граються в саду", listOf("As", "crianças", "estão", "a", "brincar", "no", "jardim")),
            Sentence(96010, "Ми шукаємо нову квартиру", listOf("Nós", "estamos", "à", "procura", "de", "um", "apartamento", "novo")),
            Sentence(27239, "Вона вчиться водити машину", listOf("Ela", "está", "a", "aprender", "a", "conduzir")),
            Sentence(16608, "Що ти зараз читаєш?", listOf("O", "que", "estás", "a", "ler", "agora?")),
            Sentence(70056, "Він розмовляє з клієнтом", listOf("Ele", "está", "a", "falar", "com", "um", "cliente")),
            Sentence(74634, "Я не дивлюся, я працюю", listOf("Eu", "não", "estou", "a", "ver,", "estou", "a", "trabalhar")),
            Sentence(26919, "Ви записуєте? (множина)", listOf("Vocês", "estão", "a", "tomar", "notas?")),
            Sentence(68874, "Вода кипить", listOf("A", "água", "está", "a", "ferver")),
            Sentence(10610, "Ціни ростуть щомісяця", listOf("Os", "preços", "estão", "a", "subir", "todos", "os", "meses")),
            Sentence(45966, "Ти мене розумієш? Я говорю повільно", listOf("Estás", "a", "perceber-me?", "Estou", "a", "falar", "devagar")),
            Sentence(72823, "Хтось дзвонить у двері", listOf("Alguém", "está", "a", "tocar", "à", "campainha")),
            Sentence(61670, "Ми вечеряємо, подзвони пізніше", listOf("Estamos", "a", "jantar,", "liga", "mais", "tarde")),
            Sentence(56435, "Мій брат зараз працює в Німеччині", listOf("O", "meu", "irmão", "está", "a", "trabalhar", "na", "Alemanha")),
            Sentence(43041, "Вони дивляться футбол у вітальні (чоловіки)", listOf("Eles", "estão", "a", "ver", "o", "futebol", "na", "sala")),
            Sentence(35996, "Я вже йду!", listOf("Já", "estou", "a", "ir!")),
            Sentence(44406, "Ви на мене чекаєте? (ввічливо)", listOf("Está", "à", "minha", "espera?")),

            // ЩЕ ESTAVA A + інфінітив – тоді
            Sentence(80143, "Я спав, коли задзвонив телефон", listOf("Eu", "estava", "a", "dormir", "quando", "o", "telefone", "tocou")),
            Sentence(47842, "Що ви робили, коли я подзвонив? (множина)", listOf("O", "que", "vocês", "estavam", "a", "fazer", "quando", "eu", "liguei?")),
            Sentence(59389, "Ми гуляли, коли почався дощ", listOf("Nós", "estávamos", "a", "passear", "quando", "começou", "a", "chover")),
            Sentence(65503, "Вона готувала, коли прийшли гості", listOf("Ela", "estava", "a", "cozinhar", "quando", "chegaram", "as", "visitas")),
            Sentence(71380, "Ти слухав музику, коли я увійшов?", listOf("Estavas", "a", "ouvir", "música", "quando", "eu", "entrei?")),
            Sentence(49866, "Діти спали, коли ми повернулися", listOf("As", "crianças", "estavam", "a", "dormir", "quando", "voltamos")),

            // ЩЕ ІМПЕРФЕКТ
            Sentence(17959, "Коли я був малим, я боявся собак", listOf("Quando", "eu", "era", "pequeno,", "tinha", "medo", "de", "cães")),
            Sentence(95595, "Раніше ми жили в Харкові", listOf("Antes", "nós", "morávamos", "em", "Kharkiv")),
            Sentence(98868, "Моя бабуся пекла пироги щонеділі", listOf("A", "minha", "avó", "fazia", "bolos", "todos", "os", "domingos")),
            Sentence(66557, "Ким ти хотів стати в дитинстві?", listOf("O", "que", "querias", "ser", "em", "criança?")),
            Sentence(55484, "Я хотів бути пілотом", listOf("Eu", "queria", "ser", "piloto")),
            Sentence(15632, "Раніше в цьому будинку був магазин", listOf("Antes", "havia", "uma", "loja", "neste", "prédio")),
            Sentence(98032, "Улітку ми часто ходили на річку", listOf("Nós", "íamos", "muitas", "vezes", "ao", "rio", "no", "verão")),
            Sentence(23863, "Мій батько працював водієм", listOf("O", "meu", "pai", "trabalhava", "como", "motorista")),
            Sentence(74720, "Раніше квитки були дешевші", listOf("Antes", "os", "bilhetes", "eram", "mais", "baratos")),
            Sentence(18746, "Він завжди запізнювався на уроки", listOf("Ele", "chegava", "sempre", "atrasado", "às", "aulas")),
            Sentence(54262, "Ти жила в центрі чи на околиці?", listOf("Tu", "moravas", "no", "centro", "ou", "nos", "arredores?")),
            Sentence(40366, "Учора була гарна погода", listOf("Ontem", "estava", "bom", "tempo")),
            Sentence(64723, "Була північ, і всі спали", listOf("Era", "meia-noite", "e", "todos", "dormiam")),
            Sentence(56460, "Раніше я не любив риби", listOf("Antes", "eu", "não", "gostava", "de", "peixe")),
            Sentence(62752, "У дитинстві ми щодня грали у футбол", listOf("Em", "criança", "nós", "jogávamos", "futebol", "todos", "os", "dias")),
            Sentence(59576, "Мій дідусь розповідав цікаві історії", listOf("O", "meu", "avô", "contava", "histórias", "interessantes")),
            Sentence(15712, "Ви тоді працювали в Києві? (ввічливо)", listOf("Você", "nessa", "altura", "trabalhava", "em", "Kyiv?")),
            Sentence(58886, "Коли вони жили в селі, у них був собака (чоловіки)", listOf("Eles", "tinham", "um", "cão", "quando", "moravam", "na", "aldeia")),
            Sentence(66935, "Раніше я вставав о шостій", listOf("Antes", "eu", "levantava-me", "às", "seis")),
            Sentence(55033, "Будинок був старий, але гарний", listOf("A", "casa", "era", "velha,", "mas", "bonita")),

            // ЩЕ TER + дієприкметник
            Sentence(37261, "Останнім часом я погано почуваюся", listOf("Ultimamente", "eu", "tenho-me", "sentido", "mal")),
            Sentence(89758, "Цього місяця ми багато працюємо", listOf("Este", "mês", "nós", "temos", "trabalhado", "muito")),
            Sentence(32809, "Останнім часом ти багато подорожуєш", listOf("Ultimamente", "tu", "tens", "viajado", "muito")),
            Sentence(89648, "Цього тижня діти погано їдять", listOf("Esta", "semana", "as", "crianças", "têm", "comido", "mal")),
            Sentence(96109, "Останнім часом вона не виходить з дому", listOf("Ultimamente", "ela", "não", "tem", "saído", "de", "casa")),
            Sentence(72144, "Цього року ми часто ходимо на пляж", listOf("Este", "ano", "nós", "temos", "ido", "muitas", "vezes", "à", "praia")),
            Sentence(35726, "Останнім часом я багато читаю португальською", listOf("Ultimamente", "eu", "tenho", "lido", "muito", "em", "português")),
            Sentence(99590, "Ви останнім часом добре спите? (множина)", listOf("Ultimamente", "vocês", "têm", "dormido", "bem?")),
            Sentence(29963, "Цього місяця я мало заробляю", listOf("Este", "mês", "eu", "tenho", "ganhado", "pouco")),
            Sentence(65611, "Останнім часом він не дзвонить", listOf("Ultimamente", "ele", "não", "tem", "ligado")),
            Sentence(71609, "Цього тижня ми не дивимося телевізор", listOf("Esta", "semana", "nós", "não", "temos", "visto", "televisão"))
        )
    }
}
