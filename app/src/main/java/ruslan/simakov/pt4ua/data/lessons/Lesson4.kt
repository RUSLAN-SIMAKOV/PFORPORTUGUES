package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

object Lesson4 {

    val rules = listOf(
        RuleTable(
            "Питальні слова",
            listOf(
                listOf("Українською", "Português", "Приклад"),
                listOf("Що?", "O que?", "O que fazes?"),
                listOf("Хто?", "Quem?", "Quem é ele?"),
                listOf("Де?", "Onde?", "Onde ele está?"),
                listOf("Коли?", "Quando?", "Quando chegas?"),
                listOf("Скільки?", "Quanto? Quantos?", "Quanto custa?"),
                listOf("Як?", "Como?", "Como eu faço isso?"),
                listOf("Чому?", "Porque?", "Porque eu ajudo?"),
                listOf("Який? Які?", "Qual? Quais?", "Qual é o seu nome?")
            )
        ),
        RuleTable(
            "Як побудувати питання",
            listOf(
                listOf("Тип", "Приклад"),
                listOf("так / ні – та сама фраза з інтонацією", "Tu falas português?"),
                listOf("питальне слово + хто + дієслово", "Onde ele trabalha?"),
                listOf("з QUEM – дієслово перед займенником", "Quem é ele? Quem és tu?")
            ),
            note = "Quantos / quantas – перед іменником: Quantos filhos tens? Qual – один, quais – кілька. " +
                "Відповідь «тому що» – porque, в кінці питання – porquê?"
        ),
        RuleTable(
            "ISSO – це",
            listOf(
                listOf("Українською", "Português"),
                listOf("Що це означає?", "O que significa isso?"),
                listOf("Це корисно?", "Isso é útil?"),
                listOf("Це (тут, поруч)", "Isto")
            )
        )
    )
    fun getSentences(): List<Sentence> {
        return listOf(
            // O QUE – що
            Sentence(93235, "Що я роблю не так?", listOf("O", "que", "eu", "faço", "mal?")),
            Sentence(70130, "Що я не розумію в цьому тексті?", listOf("O", "que", "eu", "não", "percebo", "neste", "texto?")),
            Sentence(62164, "Що ти робиш у вихідні?", listOf("O", "que", "tu", "fazes", "ao", "fim", "de", "semana?")),
            Sentence(17494, "Що Ви робите після роботи? (ввічливо)", listOf("O", "que", "você", "faz", "depois", "do", "trabalho?")),
            Sentence(98353, "Що він робить на кухні?", listOf("O", "que", "ele", "faz", "na", "cozinha?")),
            Sentence(82200, "Що вона читає перед сном?", listOf("O", "que", "ela", "lê", "antes", "de", "dormir?")),
            Sentence(96271, "Що ми їмо сьогодні на вечерю?", listOf("O", "que", "nós", "comemos", "hoje", "ao", "jantar?")),
            Sentence(40490, "Що ви робите в суботу ввечері? (множина)", listOf("O", "que", "vocês", "fazem", "no", "sábado", "à", "noite?")),
            Sentence(18294, "Що вони роблять у саду? (чоловіки)", listOf("O", "que", "eles", "fazem", "no", "jardim?")),
            Sentence(59421, "Що вони купують на ринку? (жінки)", listOf("O", "que", "elas", "compram", "no", "mercado?")),

            // QUEM – хто
            Sentence(21494, "Хто я для тебе?", listOf("Quem", "sou", "eu", "para", "ti?")),
            Sentence(53556, "Хто ти і як тебе звати?", listOf("Quem", "és", "tu", "e", "como", "te", "chamas?")),
            Sentence(99340, "Хто Ви? Ви новий лікар? (ввічливо)", listOf("Quem", "é", "você?", "É", "o", "novo", "médico?")),
            Sentence(18869, "Хто він? Твій брат?", listOf("Quem", "é", "ele?", "É", "o", "teu", "irmão?")),
            Sentence(50549, "Хто вона? Нова вчителька?", listOf("Quem", "é", "ela?", "É", "a", "nova", "professora?")),
            Sentence(70574, "Хто ми в цій історії?", listOf("Quem", "somos", "nós", "nesta", "história?")),
            Sentence(75627, "Хто ви? Ви туристи? (множина)", listOf("Quem", "são", "vocês?", "São", "turistas?")),
            Sentence(73676, "Хто вони? Твої колеги? (чоловіки)", listOf("Quem", "são", "eles?", "São", "os", "teus", "colegas?")),
            Sentence(21279, "Хто вони? Твої подруги? (жінки)", listOf("Quem", "são", "elas?", "São", "as", "tuas", "amigas?")),

            // ONDE – де
            Sentence(12410, "Де я можу купити квиток?", listOf("Onde", "eu", "posso", "comprar", "um", "bilhete?")),
            Sentence(59066, "Де ти зараз? Я на тебе чекаю", listOf("Onde", "tu", "estás", "agora?", "Estou", "à", "tua", "espera")),
            Sentence(64519, "Де Ви живете в Лісабоні? (ввічливо)", listOf("Onde", "você", "mora", "em", "Lisboa?")),
            Sentence(61715, "Де він працює після переїзду?", listOf("Onde", "ele", "trabalha", "depois", "da", "mudança?")),
            Sentence(45462, "Де вона купує свіжий хліб?", listOf("Onde", "ela", "compra", "pão", "fresco?")),
            Sentence(23559, "Де ми зустрічаємося завтра?", listOf("Onde", "nós", "nos", "encontramos", "amanhã?")),
            Sentence(98477, "Де ви паркуєте машину? (множина)", listOf("Onde", "vocês", "estacionam", "o", "carro?")),
            Sentence(72015, "Де вони проводять відпустку? (чоловіки)", listOf("Onde", "eles", "passam", "as", "férias?")),
            Sentence(21136, "Де вони вивчають португальську? (жінки)", listOf("Onde", "elas", "estudam", "português?")),

            // QUANDO – коли
            Sentence(59078, "Коли я починаю нову роботу?", listOf("Quando", "eu", "começo", "o", "novo", "trabalho?")),
            Sentence(67537, "Коли ти приходиш додому з роботи?", listOf("Quando", "tu", "chegas", "a", "casa", "do", "trabalho?")),
            Sentence(29504, "Коли Ви відкриваєте магазин? (ввічливо)", listOf("Quando", "você", "abre", "a", "loja?")),
            Sentence(49579, "Коли він приїжджає з Порту?", listOf("Quando", "ele", "chega", "do", "Porto?")),
            Sentence(61747, "Коли вона закінчує роботу?", listOf("Quando", "ela", "acaba", "o", "trabalho?")),
            Sentence(85910, "Коли ми йдемо на пляж?", listOf("Quando", "nós", "vamos", "à", "praia?")),
            Sentence(25485, "Коли ви повертаєтеся з відпустки? (множина)", listOf("Quando", "vocês", "voltam", "das", "férias?")),
            Sentence(38970, "Коли вони приходять на вечерю? (чоловіки)", listOf("Quando", "eles", "chegam", "para", "o", "jantar?")),
            Sentence(49494, "Коли вони мають вихідний? (жінки)", listOf("Quando", "elas", "têm", "folga?")),

            // QUANTO – скільки
            Sentence(71775, "Скільки я винен за каву?", listOf("Quanto", "eu", "devo", "pelo", "café?")),
            Sentence(52549, "Скільки ти платиш за квартиру?", listOf("Quanto", "tu", "pagas", "pelo", "apartamento?")),
            Sentence(88906, "Скільки Ви хочете за машину? (ввічливо)", listOf("Quanto", "você", "quer", "pelo", "carro?")),
            Sentence(11718, "Скільки він заробляє на місяць?", listOf("Quanto", "ele", "ganha", "por", "mês?")),
            Sentence(76326, "Скільки коштує квиток на автобус?", listOf("Quanto", "custa", "o", "bilhete", "de", "autocarro?")),
            Sentence(31213, "Скільки часу ми маємо до потяга?", listOf("Quanto", "tempo", "nós", "temos", "até", "ao", "comboio?")),
            Sentence(28912, "Скільки ви витрачаєте на їжу? (множина)", listOf("Quanto", "vocês", "gastam", "em", "comida?")),
            Sentence(74303, "Скільки вони платять за світло? (чоловіки)", listOf("Quanto", "eles", "pagam", "pela", "luz?")),
            Sentence(80602, "Скільки в них дітей? (жінки)", listOf("Quantos", "filhos", "elas", "têm?")),

            // COMO – як
            Sentence(25185, "Як мені дістатися до вокзалу?", listOf("Como", "eu", "chego", "à", "estação?")),
            Sentence(72013, "Як ти робиш цей торт?", listOf("Como", "tu", "fazes", "este", "bolo?")),
            Sentence(61466, "Як Ви їздите на роботу щодня? (ввічливо)", listOf("Como", "você", "vai", "para", "o", "trabalho", "todos", "os", "dias?")),
            Sentence(35547, "Як він це робить так швидко?", listOf("Como", "ele", "faz", "isso", "tão", "depressa?")),
            Sentence(23585, "Як ми пишемо це слово?", listOf("Como", "nós", "escrevemos", "esta", "palavra?")),
            Sentence(62269, "Як вони вивчають мову так добре? (чоловіки)", listOf("Como", "eles", "aprendem", "a", "língua", "tão", "bem?")),

            // PORQUE – чому
            Sentence(71574, "Чому я маю чекати так довго?", listOf("Porque", "eu", "tenho", "de", "esperar", "tanto", "tempo?")),
            Sentence(45647, "Чому ти не відповідаєш на мої повідомлення?", listOf("Porque", "tu", "não", "respondes", "às", "minhas", "mensagens?")),
            Sentence(25490, "Чому Ви вивчаєте португальську мову? (ввічливо)", listOf("Porque", "você", "estuda", "a", "língua", "portuguesa?")),
            Sentence(73175, "Чому він не працює сьогодні?", listOf("Porque", "ele", "não", "trabalha", "hoje?")),
            Sentence(38209, "Чому ми не їдемо автобусом?", listOf("Porque", "nós", "não", "vamos", "de", "autocarro?")),
            Sentence(11742, "Чому вони живуть так далеко? (чоловіки)", listOf("Porque", "eles", "moram", "tão", "longe?")),

            // QUAL – який / яка
            Sentence(13835, "Як Вас звати? (ввічливо)", listOf("Qual", "é", "o", "seu", "nome?")),
            Sentence(34316, "Який твій номер телефону?", listOf("Qual", "é", "o", "teu", "número", "de", "telefone?")),
            Sentence(99709, "Яка Ваша національність? (ввічливо)", listOf("Qual", "é", "a", "sua", "nacionalidade?")),
            Sentence(31435, "Яку з книжок ти обираєш?", listOf("Qual", "dos", "livros", "tu", "escolhes?")),
            Sentence(90080, "Яку із суконь вона обирає?", listOf("Qual", "dos", "vestidos", "ela", "escolhe?")),
            Sentence(93722, "Який із цих двох будинків ми обираємо?", listOf("Qual", "destas", "duas", "casas", "nós", "escolhemos?")),
            Sentence(15771, "Яка твоя улюблена страва?", listOf("Qual", "é", "o", "teu", "prato", "preferido?")),
            Sentence(67134, "Які з квитків вони обирають? (чоловіки)", listOf("Quais", "dos", "bilhetes", "eles", "escolhem?")),

            // ISSO – це
            Sentence(10245, "Що це означає португальською?", listOf("O", "que", "significa", "isso", "em", "português?")),
            Sentence(77288, "Це корисно для роботи?", listOf("Isso", "é", "útil", "para", "o", "trabalho?")),
            Sentence(31042, "Це дуже важливо для мене", listOf("Isso", "é", "muito", "importante", "para", "mim")),
            Sentence(95521, "Хто тобі це дав?", listOf("Quem", "te", "deu", "isso?")),

            // ЩЕ ПИТАННЯ
            Sentence(33742, "Що ти хочеш на вечерю?", listOf("O", "que", "tu", "queres", "para", "o", "jantar?")),
            Sentence(35291, "Що Ви шукаєте? (ввічливо)", listOf("O", "que", "você", "procura?")),
            Sentence(38290, "Що вони вивчають в університеті? (чоловіки)", listOf("O", "que", "eles", "estudam", "na", "universidade?")),
            Sentence(82548, "Що це за шум?", listOf("Que", "barulho", "é", "este?")),
            Sentence(26647, "Хто живе в цій квартирі?", listOf("Quem", "mora", "neste", "apartamento?")),
            Sentence(37876, "Хто готує вечерю сьогодні?", listOf("Quem", "faz", "o", "jantar", "hoje?")),
            Sentence(42588, "З ким ти живеш?", listOf("Com", "quem", "tu", "moras?")),
            Sentence(23804, "Де найближчий банкомат?", listOf("Onde", "fica", "o", "multibanco", "mais", "próximo?")),
            Sentence(70769, "Куди ти йдеш?", listOf("Para", "onde", "tu", "vais?")),
            Sentence(34805, "Звідки Ви? (ввічливо)", listOf("De", "onde", "é", "você?")),
            Sentence(78589, "Де ви купуєте рибу? (множина)", listOf("Onde", "vocês", "compram", "peixe?")),
            Sentence(29689, "Коли починається урок?", listOf("Quando", "começa", "a", "aula?")),
            Sentence(57702, "Коли ти їдеш в Україну?", listOf("Quando", "tu", "vais", "à", "Ucrânia?")),
            Sentence(13955, "Коли відкривається аптека?", listOf("Quando", "abre", "a", "farmácia?")),
            Sentence(72895, "Коли в тебе день народження?", listOf("Quando", "é", "o", "teu", "aniversário?")),
            Sentence(92552, "Скільки коштують ці яблука?", listOf("Quanto", "custam", "estas", "maçãs?")),
            Sentence(41285, "Скільки в тебе братів?", listOf("Quantos", "irmãos", "tu", "tens?")),
            Sentence(85610, "Скільки годин ти працюєш?", listOf("Quantas", "horas", "tu", "trabalhas?")),
            Sentence(88899, "Скільки людей живе в Лісабоні?", listOf("Quantas", "pessoas", "moram", "em", "Lisboa?")),
            Sentence(11362, "Як ти почуваєшся сьогодні?", listOf("Como", "tu", "te", "sentes", "hoje?")),
            Sentence(12273, "Як звати твою вчительку?", listOf("Como", "se", "chama", "a", "tua", "professora?")),
            Sentence(43989, "Як це сказати португальською?", listOf("Como", "se", "diz", "isto", "em", "português?")),
            Sentence(56744, "Як вона добирається на роботу?", listOf("Como", "ela", "chega", "ao", "trabalho?")),
            Sentence(83153, "Чому ти вчиш португальську?", listOf("Porque", "tu", "estudas", "português?")),
            Sentence(67333, "Чому дитина плаче?", listOf("Porque", "a", "criança", "chora?")),
            Sentence(27412, "Чому магазин зачинений?", listOf("Porque", "a", "loja", "está", "fechada?")),
            Sentence(89770, "Чому ви не їсте м'ясо? (множина)", listOf("Porque", "vocês", "não", "comem", "carne?")),
            Sentence(41769, "Яка твоя адреса?", listOf("Qual", "é", "a", "tua", "morada?")),
            Sentence(73340, "Який автобус їде до центру?", listOf("Qual", "é", "o", "autocarro", "que", "vai", "para", "o", "centro?")),
            Sentence(15601, "Які твої улюблені фрукти?", listOf("Quais", "são", "as", "tuas", "frutas", "preferidas?"))
        )
    }
}
