package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Зворотні дієслова (-ся) у базовій схемі
object Lesson11 {

    val rules = listOf(
        RuleTable(
            "LEVANTAR-SE – вставати",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("eu", "levantei-me", "levanto-me", "vou levantar-me"),
                listOf("tu", "levantaste-te", "levantas-te", "vais levantar-te"),
                listOf("você, ele, ela", "levantou-se", "levanta-se", "vai levantar-se"),
                listOf("nós", "levantamo-nos", "levantamo-nos", "vamos levantar-nos"),
                listOf("vocês, eles, elas", "levantaram-se", "levantam-se", "vão levantar-se")
            ),
            note = "Займенники: me, te, se, nos, se. Перед -nos дієслово втрачає -s: levantamos + nos = levantamo-nos."
        ),
        RuleTable(
            "Заперечення та питання",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("?", "Levantaste-te?", "Levantas-te?", "Vais levantar-te?"),
                listOf("–", "Não me levantei", "Não me levanto", "Não me vou levantar")
            ),
            note = "Після não, já, ainda não займенник стає перед дієсловом."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // LEVANTAR-SE – вставати
            Sentence(72324, "Я встаю о сьомій щодня", listOf("Eu", "levanto-me", "às", "sete", "todos", "os", "dias")),
            Sentence(95255, "Ти встаєш рано у вихідні?", listOf("Tu", "levantas-te", "cedo", "ao", "fim", "de", "semana?")),
            Sentence(55881, "Він не встає до обіду", listOf("Ele", "não", "se", "levanta", "antes", "do", "almoço")),
            Sentence(52859, "Сьогодні я встав о шостій", listOf("Hoje", "eu", "levantei-me", "às", "seis")),
            Sentence(66485, "Ви вже встали? (множина)", listOf("Vocês", "já", "se", "levantaram?")),
            Sentence(52237, "Діти ще не встали", listOf("As", "crianças", "ainda", "não", "se", "levantaram")),
            Sentence(84685, "Завтра ми встанемо дуже рано", listOf("Amanhã", "nós", "vamos", "levantar-nos", "muito", "cedo")),
            Sentence(75611, "Ти встанеш завтра раніше?", listOf("Tu", "vais", "levantar-te", "mais", "cedo", "amanhã?")),
            Sentence(87071, "У неділю я не встану рано", listOf("No", "domingo", "eu", "não", "me", "vou", "levantar", "cedo")),

            // DEITAR-SE – лягати
            Sentence(60280, "Вона лягає спати об одинадцятій вечора", listOf("Ela", "deita-se", "às", "onze", "da", "noite")),
            Sentence(22200, "Ти лягаєш пізно, коли працюєш?", listOf("Tu", "deitas-te", "tarde", "quando", "trabalhas?")),
            Sentence(19516, "Діти не лягають без казки", listOf("As", "crianças", "não", "se", "deitam", "sem", "uma", "história")),
            Sentence(13678, "Учора я ліг опівночі", listOf("Ontem", "eu", "deitei-me", "à", "meia-noite")),
            Sentence(75666, "Ви пізно лягли вчора? (ввічливо)", listOf("Você", "deitou-se", "tarde", "ontem?")),
            Sentence(87733, "Ми не лягали спати всю ніч", listOf("Nós", "não", "nos", "deitamos", "toda", "a", "noite")),
            Sentence(50815, "Сьогодні я ляжу раніше", listOf("Hoje", "eu", "vou", "deitar-me", "mais", "cedo")),
            Sentence(70846, "Ви ляжете відпочити після обіду? (множина)", listOf("Vocês", "vão", "deitar-se", "depois", "do", "almoço?")),
            Sentence(90242, "Вони не ляжуть рано сьогодні (чоловіки)", listOf("Eles", "não", "se", "vão", "deitar", "cedo", "hoje")),

            // LEMBRAR-SE DE – пам'ятати, згадувати
            Sentence(17188, "Я дуже добре пам'ятаю той день", listOf("Eu", "lembro-me", "muito", "bem", "desse", "dia")),
            Sentence(42408, "Ти пам'ятаєш мого брата?", listOf("Tu", "lembras-te", "do", "meu", "irmão?")),
            Sentence(19214, "Вона не пам'ятає мого імені", listOf("Ela", "não", "se", "lembra", "do", "meu", "nome")),
            Sentence(36556, "Нарешті я згадав його адресу", listOf("Finalmente", "eu", "lembrei-me", "da", "morada", "dele")),
            Sentence(99172, "Ти не забув купити хліба?", listOf("Tu", "lembraste-te", "de", "comprar", "pão?")),
            Sentence(66041, "Вони не згадали про мій день народження (чоловіки)", listOf("Eles", "não", "se", "lembraram", "do", "meu", "aniversário")),
            Sentence(50178, "Ти запам'ятаєш це на все життя", listOf("Tu", "vais", "lembrar-te", "disso", "toda", "a", "vida")),
            Sentence(70848, "Ви запам'ятаєте дорогу? (множина)", listOf("Vocês", "vão", "lembrar-se", "do", "caminho?")),
            Sentence(67725, "Завтра він про це не згадає", listOf("Amanhã", "ele", "não", "se", "vai", "lembrar", "disso")),

            // SENTIR-SE – почуватися
            Sentence(70192, "Я почуваюся добре в Португалії", listOf("Eu", "sinto-me", "bem", "em", "Portugal")),
            Sentence(27295, "Ти почуваєшся краще сьогодні?", listOf("Tu", "sentes-te", "melhor", "hoje?")),
            Sentence(22028, "Вона не почувається вдома в цьому місті", listOf("Ela", "não", "se", "sente", "em", "casa", "nesta", "cidade")),
            Sentence(39564, "Учора я почувався дуже втомленим", listOf("Ontem", "eu", "senti-me", "muito", "cansado")),
            Sentence(63703, "Ви почувалися добре після операції? (ввічливо)", listOf("Você", "sentiu-se", "bem", "depois", "da", "operação?")),
            Sentence(62809, "Ми не почувалися самотніми", listOf("Nós", "não", "nos", "sentimos", "sozinhos")),
            Sentence(74031, "Після відпустки ти почуватимешся краще", listOf("Depois", "das", "férias", "tu", "vais", "sentir-te", "melhor")),
            Sentence(92394, "Діти почуватимуться добре в новій школі?", listOf("As", "crianças", "vão", "sentir-se", "bem", "na", "nova", "escola?")),
            Sentence(91036, "Я не почуватимуся там комфортно", listOf("Eu", "não", "me", "vou", "sentir", "à", "vontade", "lá")),

            // CHAMAR-SE, SENTAR-SE, PREOCUPAR-SE, CASAR-SE
            Sentence(20758, "Привіт, як тебе звати?", listOf("Olá,", "como", "te", "chamas?")),
            Sentence(99498, "Мене звати Олена, а тебе?", listOf("Eu", "chamo-me", "Olena,", "e", "tu?")),
            Sentence(61004, "Як звати твою сестру?", listOf("Como", "se", "chama", "a", "tua", "irmã?")),
            Sentence(15317, "Мого сина звати Андрій", listOf("O", "meu", "filho", "chama-se", "Andrii")),
            Sentence(76298, "Сідайте, будь ласка, лікар зараз прийде (ввічливо)", listOf("Sente-se,", "por", "favor,", "o", "médico", "já", "vem")),
            Sentence(93349, "Ми сідаємо біля вікна", listOf("Nós", "sentamo-nos", "perto", "da", "janela")),
            Sentence(76611, "Не хвилюйся, все буде добре", listOf("Não", "te", "preocupes,", "vai", "correr", "tudo", "bem")),
            Sentence(99749, "Я хвилююся за маму", listOf("Eu", "preocupo-me", "com", "a", "minha", "mãe")),
            Sentence(57179, "Мій брат одружується в червні", listOf("O", "meu", "irmão", "casa-se", "em", "junho")),

            // LAVAR-SE – вмиватися, митися
            Sentence(19639, "Я вмиваюся холодною водою", listOf("Eu", "lavo-me", "com", "água", "fria")),
            Sentence(42342, "Ти вмиваєшся перед сном?", listOf("Tu", "lavas-te", "antes", "de", "dormir?")),
            Sentence(40494, "Діти не хочуть митися", listOf("As", "crianças", "não", "se", "querem", "lavar")),
            Sentence(76735, "Він швидко помився й пішов", listOf("Ele", "lavou-se", "depressa", "e", "saiu")),
            Sentence(77420, "Ти вже помився?", listOf("Tu", "já", "te", "lavaste?")),
            Sentence(49321, "Ми не вмивалися зранку, не було води", listOf("Nós", "não", "nos", "lavamos", "de", "manhã,", "não", "havia", "água")),
            Sentence(78257, "Я помиюся після роботи", listOf("Eu", "vou", "lavar-me", "depois", "do", "trabalho")),
            Sentence(22015, "Ти помиєшся перед вечерею?", listOf("Tu", "vais", "lavar-te", "antes", "do", "jantar?")),
            Sentence(13523, "Він не митиметься холодною водою", listOf("Ele", "não", "se", "vai", "lavar", "com", "água", "fria")),

            // VESTIR-SE – одягатися
            Sentence(14924, "Я одягаюся за п'ять хвилин", listOf("Eu", "visto-me", "em", "cinco", "minutos")),
            Sentence(89161, "Ти тепло одягаєшся взимку?", listOf("Tu", "vestes-te", "com", "roupa", "quente", "no", "inverno?")),
            Sentence(75951, "Він ще не одягається сам, він малий", listOf("Ele", "não", "se", "veste", "sozinho,", "ainda", "é", "pequeno")),
            Sentence(52610, "Вона дуже гарно вбралася на весілля", listOf("Ela", "vestiu-se", "muito", "bem", "para", "o", "casamento")),
            Sentence(21744, "Діти вже одяглися?", listOf("As", "crianças", "já", "se", "vestiram?")),
            Sentence(62973, "Я не вдягнувся тепло і змерз",listOf("Eu", "não", "me", "vesti", "bem", "e", "tive", "frio")),
            Sentence(51199, "Ми одягнемося й вийдемо", listOf("Nós", "vamos", "vestir-nos", "e", "sair")),
            Sentence(92524, "Що ти вдягнеш на вечірку?", listOf("O", "que", "vais", "vestir", "para", "a", "festa?")),
            Sentence(15976, "Я не вдягатиму цю сукню (жінка)", listOf("Eu", "não", "vou", "vestir", "este", "vestido")),

            // ESQUECER-SE DE – забувати
            Sentence(32481, "Я завжди забуваю парасольку", listOf("Eu", "esqueço-me", "sempre", "do", "guarda-chuva")),
            Sentence(52234, "Ти не забуваєш про ліки?", listOf("Tu", "não", "te", "esqueces", "dos", "medicamentos?")),
            Sentence(60808, "Вона ніколи не забуває про дні народження", listOf("Ela", "nunca", "se", "esquece", "dos", "aniversários")),
            Sentence(30082, "Я забув ключі в машині", listOf("Eu", "esqueci-me", "das", "chaves", "no", "carro")),
            Sentence(17411, "Ти забув мій номер?", listOf("Tu", "esqueceste-te", "do", "meu", "número?")),
            Sentence(16097, "Ми не забули про тебе", listOf("Nós", "não", "nos", "esquecemos", "de", "ti")),
            Sentence(16914, "Через тиждень ти про це забудеш", listOf("Tu", "vais", "esquecer-te", "disso", "daqui", "a", "uma", "semana")),
            Sentence(22706, "Ви не забудете купити хліба? (множина)", listOf("Vocês", "não", "se", "vão", "esquecer", "de", "comprar", "pão?")),
            Sentence(20102, "Я не забуду про твій день народження", listOf("Eu", "não", "me", "vou", "esquecer", "do", "teu", "aniversário")),

            // SENTAR-SE – сідати
            Sentence(94280, "В автобусі я завжди сідаю біля вікна", listOf("Eu", "sento-me", "sempre", "à", "janela", "no", "autocarro")),
            Sentence(82792, "Ти сідаєш спереду чи ззаду?", listOf("Tu", "sentas-te", "à", "frente", "ou", "atrás?")),
            Sentence(30632, "Він ніколи не сідає за стіл без мене", listOf("Ele", "nunca", "se", "senta", "à", "mesa", "sem", "mim")),
            Sentence(75349, "Ми сіли в перший ряд", listOf("Nós", "sentamo-nos", "na", "primeira", "fila")),
            Sentence(45702, "Де ви сіли в кінотеатрі? (множина)", listOf("Onde", "vocês", "se", "sentaram", "no", "cinema?")),
            Sentence(26270, "Вона не сіла, бо поспішала", listOf("Ela", "não", "se", "sentou", "porque", "estava", "com", "pressa")),
            Sentence(95584, "Я сяду тут, якщо можна", listOf("Eu", "vou", "sentar-me", "aqui,", "se", "puder")),
            Sentence(48890, "Ти сядеш поруч зі мною?", listOf("Tu", "vais", "sentar-te", "ao", "meu", "lado?")),
            Sentence(84188, "Діти не сидітимуть спокійно", listOf("As", "crianças", "não", "se", "vão", "sentar", "quietas")),

            // PREOCUPAR-SE – хвилюватися
            Sentence(53978, "Мама завжди хвилюється за мене", listOf("A", "mãe", "preocupa-se", "sempre", "comigo")),
            Sentence(99574, "Ти хвилюєшся перед іспитом?", listOf("Tu", "preocupas-te", "antes", "do", "exame?")),
            Sentence(75079, "Він ні про що не хвилюється", listOf("Ele", "não", "se", "preocupa", "com", "nada")),
            Sentence(58241, "Ми дуже хвилювалися, коли ти не подзвонив", listOf("Nós", "preocupamo-nos", "muito", "quando", "não", "ligaste")),
            Sentence(40495, "Ви хвилювалися через документи? (ввічливо)", listOf("Você", "preocupou-se", "com", "os", "documentos?")),
            Sentence(74181, "Вона не хвилювалася, бо все знала", listOf("Ela", "não", "se", "preocupou", "porque", "sabia", "tudo")),
            Sentence(85219, "Батьки хвилюватимуться, якщо ми запізнимося", listOf("Os", "pais", "vão", "preocupar-se", "se", "chegarmos", "tarde")),
            Sentence(68373, "Ти хвилюватимешся, якщо я поїду?", listOf("Tu", "vais", "preocupar-te", "se", "eu", "partir?")),
            Sentence(86526, "Я не хвилюватимусь через дрібниці", listOf("Eu", "não", "me", "vou", "preocupar", "com", "coisas", "pequenas")),

            // ЩЕ ЗВОРОТНІ ДІЄСЛОВА
            Sentence(93319, "Ми переїжджаємо до Порту в липні", listOf("Nós", "mudamo-nos", "para", "o", "Porto", "em", "julho")),
            Sentence(80767, "Вони одружилися минулого року", listOf("Eles", "casaram-se", "no", "ano", "passado")),
            Sentence(74672, "Ми дуже весело провели час на вечірці", listOf("Nós", "divertimo-nos", "muito", "na", "festa")),
            Sentence(68639, "Він розсердився на мене через дрібницю", listOf("Ele", "zangou-se", "comigo", "por", "causa", "de", "uma", "coisa", "pequena")),
            Sentence(92065, "Я запізнився на роботу", listOf("Eu", "atrasei-me", "para", "o", "trabalho")),
            Sentence(20645, "Де ми зустрінемося після роботи?", listOf("Onde", "nos", "encontramos", "depois", "do", "trabalho?")),
            Sentence(18383, "Вона попрощалася з усіма й пішла", listOf("Ela", "despediu-se", "de", "todos", "e", "saiu")),
            Sentence(99474, "Я погано почуваюся, піду додому", listOf("Não", "me", "sinto", "bem,", "vou", "para", "casa")),
            Sentence(61177, "Ти пам'ятаєш, де ми познайомилися?", listOf("Lembras-te", "de", "onde", "nos", "conhecemos?")),
            Sentence(36236, "Діти, вмивайтеся й лягайте спати", listOf("Meninos,", "lavem-se", "e", "vão", "deitar-se"))
        )
    }
}
