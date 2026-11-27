package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Базова схема: 3 часи (минулий, теперішній, майбутній) × 3 форми (питання, ствердження, заперечення)
object Lesson6 {

    val rules = listOf(
        RuleTable(
            "Базова схема (FALAR)",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("?", "Eu falei?", "Eu falo?", "Eu falarei?"),
                listOf("+", "Eu falei", "Eu falo", "Eu falarei"),
                listOf("–", "Eu não falei", "Eu não falo", "Eu não falarei")
            ),
            note = "Питання – те саме речення з питальною інтонацією. Заперечення – não перед дієсловом."
        ),
        RuleTable(
            "Дієслова на -AR",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("eu", "falei", "falo", "falarei"),
                listOf("tu", "falaste", "falas", "falarás"),
                listOf("você, ele, ela", "falou", "fala", "falará"),
                listOf("nós", "falamos", "falamos", "falaremos"),
                listOf("vocês, eles, elas", "falaram", "falam", "falarão")
            ),
            note = "Майбутній час = інфінітив + -ei, -ás, -á, -emos, -ão. " +
                "Увага, форма eu в минулому: pagar → paguei, chegar → cheguei, ligar → liguei."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // FALAR – говорити
            Sentence(69653, "Я говорю з мамою щонеділі", listOf("Eu", "falo", "com", "a", "minha", "mãe", "todos", "os", "domingos")),
            Sentence(62456, "Ти говориш португальською на роботі?", listOf("Tu", "falas", "português", "no", "trabalho?")),
            Sentence(94888, "Він зовсім не говорить англійською", listOf("Ele", "não", "fala", "nada", "de", "inglês")),
            Sentence(41753, "Учора ми говорили з лікарем", listOf("Ontem", "nós", "falamos", "com", "o", "médico")),
            Sentence(63667, "Ви говорили з директором? (множина)", listOf("Vocês", "falaram", "com", "o", "diretor?")),
            Sentence(79012, "Вони ні з ким не говорили на вечірці (жінки)", listOf("Elas", "não", "falaram", "com", "ninguém", "na", "festa")),
            Sentence(77776, "Завтра я поговорю з начальником", listOf("Amanhã", "eu", "falarei", "com", "o", "chefe")),
            Sentence(82875, "Ви говоритимете на зборах завтра? (ввічливо)", listOf("Você", "falará", "na", "reunião", "amanhã?")),
            Sentence(79928, "Вони не говоритимуть про це (чоловіки)", listOf("Eles", "não", "falarão", "sobre", "isso")),

            // TRABALHAR – працювати
            Sentence(28184, "Ми працюємо в лікарні вночі", listOf("Nós", "trabalhamos", "no", "hospital", "à", "noite")),
            Sentence(30818, "Ви працюєте тут по суботах? (ввічливо)", listOf("Você", "trabalha", "aqui", "aos", "sábados?")),
            Sentence(15628, "Вона не працює по понеділках", listOf("Ela", "não", "trabalha", "à", "segunda-feira")),
            Sentence(36036, "Минулого року я працював у Порту", listOf("No", "ano", "passado", "eu", "trabalhei", "no", "Porto")),
            Sentence(29602, "Ти працював учора допізна?", listOf("Tu", "trabalhaste", "ontem", "até", "tarde?")),
            Sentence(27973, "Вони не працювали минулого тижня (чоловіки)", listOf("Eles", "não", "trabalharam", "na", "semana", "passada")),
            Sentence(95242, "Наступного тижня вона працюватиме вдома", listOf("Na", "próxima", "semana", "ela", "trabalhará", "em", "casa")),
            Sentence(59131, "Ви працюватимете разом у серпні? (множина)", listOf("Vocês", "trabalharão", "juntos", "em", "agosto?")),
            Sentence(40279, "Я не працюватиму в неділю", listOf("Eu", "não", "trabalharei", "no", "domingo")),

            // MORAR – жити
            Sentence(87041, "Мої батьки живуть у селі", listOf("Os", "meus", "pais", "moram", "na", "aldeia")),
            Sentence(47214, "Ти живеш сам чи з друзями?", listOf("Tu", "moras", "sozinho", "ou", "com", "amigos?")),
            Sentence(51311, "Ми не живемо в центрі", listOf("Nós", "não", "moramos", "no", "centro")),
            Sentence(94532, "Вона жила в Лондоні три роки", listOf("Ela", "morou", "em", "Londres", "durante", "três", "anos")),
            Sentence(54725, "Ви жили в Україні до війни? (ввічливо)", listOf("Você", "morou", "na", "Ucrânia", "antes", "da", "guerra?")),
            Sentence(53535, "Я не жив у великому місті", listOf("Eu", "não", "morei", "numa", "cidade", "grande")),
            Sentence(97497, "Наступного року ми житимемо в Лісабоні", listOf("No", "próximo", "ano", "nós", "moraremos", "em", "Lisboa")),
            Sentence(65838, "Ти житимеш у гуртожитку?", listOf("Tu", "morarás", "na", "residência", "de", "estudantes?")),
            Sentence(90257, "Вони не житимуть з нами в цьому будинку (жінки)", listOf("Elas", "não", "morarão", "connosco", "nesta", "casa")),

            // COMPRAR – купувати
            Sentence(58493, "Він купує свіжий хліб щоранку", listOf("Ele", "compra", "pão", "fresco", "todas", "as", "manhãs")),
            Sentence(39832, "Ви купуєте квитки онлайн? (множина)", listOf("Vocês", "compram", "os", "bilhetes", "online?")),
            Sentence(40802, "Я не купую м'ясо в супермаркеті", listOf("Eu", "não", "compro", "carne", "no", "supermercado")),
            Sentence(50274, "Учора ми купили новий холодильник", listOf("Ontem", "nós", "compramos", "um", "frigorífico", "novo")),
            Sentence(99214, "Ти купив подарунок для мами?", listOf("Tu", "compraste", "um", "presente", "para", "a", "mãe?")),
            Sentence(94215, "Вони нічого не купили на ринку (чоловіки)", listOf("Eles", "não", "compraram", "nada", "no", "mercado")),
            Sentence(86195, "Я куплю квитки на концерт завтра", listOf("Eu", "comprarei", "os", "bilhetes", "para", "o", "concerto", "amanhã")),
            Sentence(53726, "Вона купить машину цього року?", listOf("Ela", "comprará", "um", "carro", "este", "ano?")),
            Sentence(94676, "Ми не купимо дорогий телефон", listOf("Nós", "não", "compraremos", "um", "telemóvel", "caro")),

            // ESTUDAR – вчитися, вивчати
            Sentence(21902, "Я вивчаю португальську щовечора", listOf("Eu", "estudo", "português", "todas", "as", "noites")),
            Sentence(55169, "Твій брат вчиться в університеті?", listOf("O", "teu", "irmão", "estuda", "na", "universidade?")),
            Sentence(26436, "Ви не вчитеся у вихідні (множина)", listOf("Vocês", "não", "estudam", "ao", "fim", "de", "semana")),
            Sentence(42097, "Вона вчилася в університеті в Коїмбрі", listOf("Ela", "estudou", "na", "universidade", "de", "Coimbra")),
            Sentence(76018, "Ви вчили граматику вчора? (ввічливо)", listOf("Você", "estudou", "a", "gramática", "ontem?")),
            Sentence(15071, "Ми не вчилися до тесту", listOf("Nós", "não", "estudamos", "para", "o", "teste")),
            Sentence(45909, "Наступного року вони вчитимуться в Португалії (чоловіки)", listOf("No", "próximo", "ano", "eles", "estudarão", "em", "Portugal")),
            Sentence(36008, "Ти будеш вчитися сьогодні ввечері?", listOf("Tu", "estudarás", "hoje", "à", "noite?")),
            Sentence(23993, "Я не буду вчитися завтра, бо це свято", listOf("Eu", "não", "estudarei", "amanhã", "porque", "é", "feriado")),

            // VIAJAR – подорожувати
            Sentence(19785, "Ми часто подорожуємо потягом", listOf("Nós", "viajamos", "muitas", "vezes", "de", "comboio")),
            Sentence(33922, "Ви подорожуєте з дітьми? (ввічливо)", listOf("Você", "viaja", "com", "os", "filhos?")),
            Sentence(92158, "Вона не подорожує літаком", listOf("Ela", "não", "viaja", "de", "avião")),
            Sentence(44259, "Минулого літа вони подорожували Італією (жінки)", listOf("No", "verão", "passado", "elas", "viajaram", "pela", "Itália")),
            Sentence(47080, "Ти подорожував сам до Іспанії?", listOf("Tu", "viajaste", "sozinho", "para", "Espanha?")),
            Sentence(59527, "Я не подорожував цього року", listOf("Eu", "não", "viajei", "este", "ano")),
            Sentence(79594, "У серпні ми поїдемо до Алгарве", listOf("Em", "agosto", "nós", "viajaremos", "para", "o", "Algarve")),
            Sentence(57251, "Ви поїдете в Україну влітку? (множина)", listOf("Vocês", "viajarão", "para", "a", "Ucrânia", "no", "verão?")),
            Sentence(42085, "Він не подорожуватиме без свого собаки", listOf("Ele", "não", "viajará", "sem", "o", "seu", "cão")),

            // ESPERAR – чекати
            Sentence(36434, "Я чекаю на тебе біля входу", listOf("Eu", "espero", "por", "ti", "à", "entrada")),
            Sentence(14136, "Ти чекаєш на автобус?", listOf("Tu", "esperas", "pelo", "autocarro?")),
            Sentence(25690, "Вона не чекає на нас", listOf("Ela", "não", "espera", "por", "nós")),
            Sentence(94706, "Ми чекали дві години в лікаря", listOf("Nós", "esperamos", "duas", "horas", "no", "médico")),
            Sentence(79246, "Ви довго чекали? (ввічливо)", listOf("Você", "esperou", "muito", "tempo?")),
            Sentence(55395, "Вони не чекали на мене (чоловіки)", listOf("Eles", "não", "esperaram", "por", "mim")),
            Sentence(41618, "Я чекатиму на тебе вдома", listOf("Eu", "esperarei", "por", "ti", "em", "casa")),
            Sentence(94409, "Ви почекаєте п'ять хвилин? (множина)", listOf("Vocês", "esperarão", "cinco", "minutos?")),
            Sentence(49668, "Він не чекатиме так довго", listOf("Ele", "não", "esperará", "tanto", "tempo")),

            // PAGAR – платити
            Sentence(98675, "Я плачу за квартиру першого числа", listOf("Eu", "pago", "a", "renda", "no", "dia", "um")),
            Sentence(63082, "Ти платиш карткою чи готівкою?", listOf("Tu", "pagas", "com", "cartão", "ou", "em", "dinheiro?")),
            Sentence(76699, "Діти не платять за вхід", listOf("As", "crianças", "não", "pagam", "a", "entrada")),
            Sentence(51237, "Учора я заплатив за світло", listOf("Ontem", "eu", "paguei", "a", "luz")),
            Sentence(42370, "Ви вже заплатили за квитки? (множина)", listOf("Vocês", "já", "pagaram", "os", "bilhetes?")),
            Sentence(59483, "Він не заплатив за каву", listOf("Ele", "não", "pagou", "o", "café")),
            Sentence(35770, "Ми заплатимо наступного тижня", listOf("Nós", "pagaremos", "na", "próxima", "semana")),
            Sentence(14372, "Компанія заплатить за курси?", listOf("A", "empresa", "pagará", "os", "cursos?")),
            Sentence(54354, "Я не платитиму так багато", listOf("Eu", "não", "pagarei", "tanto")),

            // CHEGAR – приходити, приїжджати
            Sentence(97468, "Я приходжу додому о сьомій", listOf("Eu", "chego", "a", "casa", "às", "sete")),
            Sentence(20780, "Потяг прибуває вчасно?", listOf("O", "comboio", "chega", "a", "horas?")),
            Sentence(79825, "Він ніколи не приходить вчасно", listOf("Ele", "nunca", "chega", "a", "horas")),
            Sentence(19115, "Ми приїхали до Лісабона в березні", listOf("Nós", "chegamos", "a", "Lisboa", "em", "março")),
            Sentence(83813, "Ти вже приїхав до аеропорту?", listOf("Tu", "já", "chegaste", "ao", "aeroporto?")),
            Sentence(61120, "Лист ще не прийшов", listOf("A", "carta", "ainda", "não", "chegou")),
            Sentence(54597, "Мої батьки приїдуть у серпні", listOf("Os", "meus", "pais", "chegarão", "em", "agosto")),
            Sentence(31528, "Ви приїдете до вечора? (ввічливо)", listOf("Você", "chegará", "antes", "da", "noite?")),
            Sentence(81276, "Вони не приїдуть на Різдво (жінки)", listOf("Elas", "não", "chegarão", "no", "Natal")),

            // JANTAR – вечеряти
            Sentence(45835, "Ми вечеряємо разом щовечора", listOf("Nós", "jantamos", "juntos", "todas", "as", "noites")),
            Sentence(82899, "Ви вечеряєте вдома? (ввічливо)", listOf("Você", "janta", "em", "casa?")),
            Sentence(97868, "Я не вечеряю після десятої", listOf("Eu", "não", "janto", "depois", "das", "dez")),
            Sentence(62638, "Учора вони вечеряли в ресторані (чоловіки)", listOf("Ontem", "eles", "jantaram", "num", "restaurante")),
            Sentence(40171, "Ти вже вечеряв сьогодні?", listOf("Tu", "já", "jantaste", "hoje?")),
            Sentence(42374, "Вона не вечеряла з нами", listOf("Ela", "não", "jantou", "connosco")),
            Sentence(95999, "У суботу ми вечерятимемо в друзів", listOf("No", "sábado", "nós", "jantaremos", "em", "casa", "de", "amigos")),
            Sentence(34234, "Ви вечерятимете з нами в неділю? (множина)", listOf("Vocês", "jantarão", "connosco", "no", "domingo?")),
            Sentence(89827, "Я не вечерятиму сьогодні", listOf("Eu", "não", "jantarei", "hoje")),

            // LIGAR – дзвонити
            Sentence(49249, "Я дзвоню мамі щонеділі", listOf("Eu", "ligo", "à", "minha", "mãe", "todos", "os", "domingos")),
            Sentence(64148, "Ти дзвониш у банк?", listOf("Tu", "ligas", "para", "o", "banco?")),
            Sentence(49365, "Він ніколи не дзвонить першим", listOf("Ele", "nunca", "liga", "primeiro")),
            Sentence(36045, "Учора лікар подзвонив мені", listOf("Ontem", "o", "médico", "ligou-me")),
            Sentence(96068, "Ви дзвонили в AIMA? (множина)", listOf("Vocês", "ligaram", "para", "a", "AIMA?")),
            Sentence(14727, "Я не подзвонив тобі, бо працював", listOf("Eu", "não", "te", "liguei", "porque", "estava", "a", "trabalhar")),
            Sentence(87774, "Я подзвоню завтра вранці", listOf("Eu", "ligarei", "amanhã", "de", "manhã")),
            Sentence(47947, "Ти подзвониш бабусі ввечері?", listOf("Tu", "ligarás", "à", "avó", "à", "noite?")),
            Sentence(61870, "Вони не дзвонитимуть так пізно (чоловіки)", listOf("Eles", "não", "ligarão", "tão", "tarde")),

            // ТРИ ЧАСИ В ОДНОМУ РЕЧЕННІ
            Sentence(40089, "Минулого року я подорожував, цього року працюю, а наступного вчитимусь", listOf("No", "ano", "passado", "viajei,", "este", "ano", "trabalho", "e", "no", "próximo", "estudarei"))
        )
    }
}
