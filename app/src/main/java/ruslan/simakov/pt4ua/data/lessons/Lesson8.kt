package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Найчастіші неправильні дієслова в базовій схемі + розмовне майбутнє IR + інфінітив
object Lesson8 {

    private val header = listOf("", "Минулий", "Теперішній", "Майбутній")

    val rules = listOf(
        RuleTable(
            "SER – бути (постійне)",
            listOf(
                header,
                listOf("eu", "fui", "sou", "serei"),
                listOf("tu", "foste", "és", "serás"),
                listOf("você, ele, ela", "foi", "é", "será"),
                listOf("nós", "fomos", "somos", "seremos"),
                listOf("vocês, eles, elas", "foram", "são", "serão")
            )
        ),
        RuleTable(
            "ESTAR – бути (тимчасове, місце)",
            listOf(
                header,
                listOf("eu", "estive", "estou", "estarei"),
                listOf("tu", "estiveste", "estás", "estarás"),
                listOf("você, ele, ela", "esteve", "está", "estará"),
                listOf("nós", "estivemos", "estamos", "estaremos"),
                listOf("vocês, eles, elas", "estiveram", "estão", "estarão")
            )
        ),
        RuleTable(
            "TER – мати",
            listOf(
                header,
                listOf("eu", "tive", "tenho", "terei"),
                listOf("tu", "tiveste", "tens", "terás"),
                listOf("você, ele, ela", "teve", "tem", "terá"),
                listOf("nós", "tivemos", "temos", "teremos"),
                listOf("vocês, eles, elas", "tiveram", "têm", "terão")
            )
        ),
        RuleTable(
            "IR – іти, їхати",
            listOf(
                header,
                listOf("eu", "fui", "vou", "irei"),
                listOf("tu", "foste", "vais", "irás"),
                listOf("você, ele, ela", "foi", "vai", "irá"),
                listOf("nós", "fomos", "vamos", "iremos"),
                listOf("vocês, eles, elas", "foram", "vão", "irão")
            ),
            note = "Минулий час SER і IR однаковий: fui, foste, foi, fomos, foram."
        ),
        RuleTable(
            "FAZER – робити",
            listOf(
                header,
                listOf("eu", "fiz", "faço", "farei"),
                listOf("tu", "fizeste", "fazes", "farás"),
                listOf("você, ele, ela", "fez", "faz", "fará"),
                listOf("nós", "fizemos", "fazemos", "faremos"),
                listOf("vocês, eles, elas", "fizeram", "fazem", "farão")
            )
        ),
        RuleTable(
            "Розмовне майбутнє: IR + інфінітив",
            listOf(
                listOf("", "Приклад"),
                listOf("?", "Tu vais trabalhar?"),
                listOf("+", "Eu vou trabalhar"),
                listOf("–", "Eu não vou trabalhar")
            ),
            note = "«Я збираюся працювати» = Eu vou trabalhar. У розмові ця форма звучить частіше, ніж trabalharei."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // SER – бути
            Sentence(48140, "Моя дружина медсестра", listOf("A", "minha", "mulher", "é", "enfermeira")),
            Sentence(11548, "Ти з Києва чи зі Львова?", listOf("Tu", "és", "de", "Kyiv", "ou", "de", "Lviv?")),
            Sentence(77466, "Це не моя сумка", listOf("Esta", "não", "é", "a", "minha", "mala")),
            Sentence(74096, "Він був учителем двадцять років", listOf("Ele", "foi", "professor", "durante", "vinte", "anos")),
            Sentence(88760, "Подорож була цікавою?", listOf("A", "viagem", "foi", "interessante?")),
            Sentence(45705, "Іспит не був складним", listOf("O", "exame", "não", "foi", "difícil")),
            Sentence(75111, "Я буду лікарем, як мій батько", listOf("Eu", "serei", "médico", "como", "o", "meu", "pai")),
            Sentence(65169, "Зустріч буде в понеділок?", listOf("A", "reunião", "será", "na", "segunda-feira?")),
            Sentence(11124, "Нова робота не буде легкою", listOf("O", "novo", "trabalho", "não", "será", "fácil")),

            // ESTAR – бути (тимчасово, місце)
            Sentence(85606, "Ми зараз у кафе біля вокзалу", listOf("Nós", "estamos", "agora", "num", "café", "perto", "da", "estação")),
            Sentence(78517, "Ти втомлений після роботи?", listOf("Tu", "estás", "cansado", "depois", "do", "trabalho?")),
            Sentence(32266, "Мами немає вдома, вона на роботі", listOf("A", "mãe", "não", "está", "em", "casa,", "está", "no", "trabalho")),
            Sentence(44599, "Учора я був у лікаря", listOf("Ontem", "eu", "estive", "no", "médico")),
            Sentence(63642, "Ви були в Порту минулого тижня? (множина)", listOf("Vocês", "estiveram", "no", "Porto", "na", "semana", "passada?")),
            Sentence(20589, "Вони не були на зборах (жінки)", listOf("Elas", "não", "estiveram", "na", "reunião")),
            Sentence(69457, "Завтра я буду в офісі цілий день", listOf("Amanhã", "eu", "estarei", "no", "escritório", "o", "dia", "todo")),
            Sentence(49712, "Ви будете вдома ввечері? (ввічливо)", listOf("Você", "estará", "em", "casa", "à", "noite?")),
            Sentence(81137, "Він не буде на вечірці", listOf("Ele", "não", "estará", "na", "festa")),

            // TER – мати
            Sentence(11293, "У мене двоє дітей і собака", listOf("Eu", "tenho", "dois", "filhos", "e", "um", "cão")),
            Sentence(22424, "У тебе є хвилинка?", listOf("Tu", "tens", "um", "minuto?")),
            Sentence(45326, "У нас немає часу на це", listOf("Nós", "não", "temos", "tempo", "para", "isso")),
            Sentence(55111, "Учора в мене був важкий день", listOf("Ontem", "eu", "tive", "um", "dia", "difícil")),
            Sentence(52793, "У Вас були проблеми з документами? (ввічливо)", listOf("Você", "teve", "problemas", "com", "os", "documentos?")),
            Sentence(22675, "Вони не мали часу пообідати (чоловіки)", listOf("Eles", "não", "tiveram", "tempo", "para", "almoçar")),
            Sentence(89768, "Наступного тижня в нас буде відпустка", listOf("Na", "próxima", "semana", "nós", "teremos", "férias")),
            Sentence(33322, "У тебе буде час у суботу?", listOf("Tu", "terás", "tempo", "no", "sábado?")),
            Sentence(90650, "Завтра в неї не буде уроків", listOf("Amanhã", "ela", "não", "terá", "aulas")),

            // IR – іти, їхати
            Sentence(65329, "Я їжджу на роботу автобусом", listOf("Eu", "vou", "para", "o", "trabalho", "de", "autocarro")),
            Sentence(68057, "Ти йдеш з нами в кіно?", listOf("Tu", "vais", "connosco", "ao", "cinema?")),
            Sentence(34908, "Діти не ходять до школи в суботу", listOf("As", "crianças", "não", "vão", "à", "escola", "ao", "sábado")),
            Sentence(73845, "Минулого літа ми їздили до Іспанії", listOf("No", "verão", "passado", "nós", "fomos", "a", "Espanha")),
            Sentence(27438, "Ви ходили до лікаря? (ввічливо)", listOf("Você", "foi", "ao", "médico?")),
            Sentence(75061, "Вони не пішли на вечірку (чоловіки)", listOf("Eles", "não", "foram", "à", "festa")),
            Sentence(24598, "Завтра я піду в банк", listOf("Amanhã", "eu", "irei", "ao", "banco")),
            Sentence(68955, "Ви поїдете в Україну на Різдво? (множина)", listOf("Vocês", "irão", "à", "Ucrânia", "no", "Natal?")),
            Sentence(13921, "Вона не піде на роботу в понеділок", listOf("Ela", "não", "irá", "ao", "trabalho", "na", "segunda-feira")),

            // FAZER – робити
            Sentence(59865, "Я роблю домашнє завдання ввечері", listOf("Eu", "faço", "os", "trabalhos", "de", "casa", "à", "noite")),
            Sentence(70505, "Ти робиш зарядку щоранку?", listOf("Tu", "fazes", "ginástica", "todas", "as", "manhãs?")),
            Sentence(68738, "Він не готує вечерю", listOf("Ele", "não", "faz", "o", "jantar")),
            Sentence(16655, "Учора ми спекли торт для бабусі", listOf("Ontem", "nós", "fizemos", "um", "bolo", "para", "a", "avó")),
            Sentence(15684, "Ви написали тест? (множина)", listOf("Vocês", "fizeram", "o", "teste?")),
            Sentence(11550, "Я нічого не робив у вихідні", listOf("Eu", "não", "fiz", "nada", "no", "fim", "de", "semana")),
            Sentence(22459, "Завтра вона зробить усе вчасно", listOf("Amanhã", "ela", "fará", "tudo", "a", "tempo")),
            Sentence(69696, "Ти зробиш це для мене?", listOf("Tu", "farás", "isso", "por", "mim?")),
            Sentence(46990, "Ми не робитимемо вечірку цього року", listOf("Nós", "não", "faremos", "uma", "festa", "este", "ano")),

            // IR + інфінітив – розмовне майбутнє
            Sentence(16268, "Я збираюся купити нову машину", listOf("Eu", "vou", "comprar", "um", "carro", "novo")),
            Sentence(44513, "Ти збираєшся вчити португальську цього року?", listOf("Tu", "vais", "estudar", "português", "este", "ano?")),
            Sentence(62540, "Він не збирається працювати у вихідні", listOf("Ele", "não", "vai", "trabalhar", "ao", "fim", "de", "semana")),
            Sentence(54063, "Ми збираємося відпочивати в Алгарве в липні", listOf("Nós", "vamos", "descansar", "no", "Algarve", "em", "julho")),
            Sentence(51195, "Ви збираєтеся вечеряти вдома? (множина)", listOf("Vocês", "vão", "jantar", "em", "casa?")),
            Sentence(11837, "Вони не збираються переїжджати (чоловіки)", listOf("Eles", "não", "vão", "mudar", "de", "casa")),
            Sentence(56035, "Вона збирається відкрити своє кафе", listOf("Ela", "vai", "abrir", "o", "seu", "próprio", "café")),
            Sentence(41773, "Ви збираєтеся замовити рибу? (ввічливо)", listOf("Você", "vai", "pedir", "peixe?")),
            Sentence(42185, "Я не збираюся чекати так довго", listOf("Eu", "não", "vou", "esperar", "tanto", "tempo")),
            Sentence(41246, "Сьогодні ввечері ми збираємося дивитися фільм", listOf("Hoje", "à", "noite", "nós", "vamos", "ver", "um", "filme")),

            // ЩЕ SER
            Sentence(37837, "Ми українці, ми з Одеси", listOf("Nós", "somos", "ucranianos,", "somos", "de", "Odessa")),
            Sentence(19875, "Це твій новий телефон?", listOf("Este", "é", "o", "teu", "telemóvel", "novo?")),
            Sentence(44656, "Я не з Лісабона, я з Порту", listOf("Eu", "não", "sou", "de", "Lisboa,", "sou", "do", "Porto")),
            Sentence(24994, "Учора був дуже гарний день", listOf("Ontem", "foi", "um", "dia", "muito", "bonito")),
            Sentence(76844, "Концерт був хороший?", listOf("O", "concerto", "foi", "bom?")),
            Sentence(16134, "Це була не моя ідея", listOf("Não", "foi", "ideia", "minha")),
            Sentence(14835, "Наступного понеділка буде свято", listOf("Na", "próxima", "segunda-feira", "será", "feriado")),
            Sentence(51635, "Вечірка буде в тебе вдома?", listOf("A", "festa", "será", "em", "tua", "casa?")),
            Sentence(59059, "Подорож не буде дорогою", listOf("A", "viagem", "não", "será", "cara")),

            // ЩЕ ESTAR
            Sentence(80727, "Ключі на столі в кухні", listOf("As", "chaves", "estão", "em", "cima", "da", "mesa", "da", "cozinha")),
            Sentence(32479, "Ви сьогодні вдома? (ввічливо)", listOf("Você", "está", "em", "casa", "hoje?")),
            Sentence(82409, "Я не втомлена, я щойно прокинулася (жінка)", listOf("Eu", "não", "estou", "cansada,", "acabei", "de", "acordar")),
            Sentence(38265, "Минулого тижня ми були в Мадриді", listOf("Na", "semana", "passada", "nós", "estivemos", "em", "Madrid")),
            Sentence(22807, "Ти був удома вчора ввечері?", listOf("Tu", "estiveste", "em", "casa", "ontem", "à", "noite?")),
            Sentence(79887, "Він не був на роботі в понеділок", listOf("Ele", "não", "esteve", "no", "trabalho", "na", "segunda-feira")),
            Sentence(90816, "Я буду в Україні в серпні", listOf("Eu", "estarei", "na", "Ucrânia", "em", "agosto")),
            Sentence(93441, "Магазин буде відчинений у неділю?", listOf("A", "loja", "estará", "aberta", "no", "domingo?")),
            Sentence(41693, "Ми не будемо вдома в суботу", listOf("Nós", "não", "estaremos", "em", "casa", "no", "sábado")),

            // ЩЕ TER
            Sentence(81724, "Вона має гарний голос", listOf("Ela", "tem", "uma", "voz", "bonita")),
            Sentence(72236, "У Вас є вільні кімнати на вихідні? (ввічливо)", listOf("Tem", "quartos", "livres", "para", "o", "fim", "de", "semana?")),
            Sentence(44148, "У них немає дітей (чоловіки)", listOf("Eles", "não", "têm", "filhos")),
            Sentence(68555, "У нас була чудова відпустка", listOf("Nós", "tivemos", "umas", "férias", "ótimas")),
            Sentence(14906, "У тебе були проблеми на кордоні?", listOf("Tu", "tiveste", "problemas", "na", "fronteira?")),
            Sentence(60606, "Я не мав часу поснідати", listOf("Eu", "não", "tive", "tempo", "para", "tomar", "o", "pequeno-almoço")),
            Sentence(80620, "Завтра в тебе буде новий учитель", listOf("Amanhã", "tu", "terás", "um", "professor", "novo")),
            Sentence(52423, "У нас буде достатньо часу?", listOf("Nós", "teremos", "tempo", "suficiente?")),
            Sentence(44610, "У серпні в них не буде уроків (жінки)", listOf("Elas", "não", "terão", "aulas", "em", "agosto")),

            // ЩЕ IR
            Sentence(37306, "Ми ходимо до церкви щонеділі", listOf("Nós", "vamos", "à", "igreja", "todos", "os", "domingos")),
            Sentence(71256, "Ви їдете до Порту потягом? (множина)", listOf("Vocês", "vão", "para", "o", "Porto", "de", "comboio?")),
            Sentence(20061, "Я сьогодні не йду на роботу", listOf("Eu", "não", "vou", "ao", "trabalho", "hoje")),
            Sentence(22649, "Учора я ходив до банку", listOf("Ontem", "eu", "fui", "ao", "banco")),
            Sentence(47767, "Ти їздив до Фатіми?", listOf("Tu", "foste", "a", "Fátima?")),
            Sentence(78061, "Вона не ходила до школи, бо хворіла", listOf("Ela", "não", "foi", "à", "escola", "porque", "estava", "doente")),
            Sentence(76112, "Наступного року ми поїдемо до Бразилії", listOf("No", "próximo", "ano", "nós", "iremos", "ao", "Brasil")),
            Sentence(16597, "Ти підеш на концерт у суботу?", listOf("Tu", "irás", "ao", "concerto", "no", "sábado?")),
            Sentence(97548, "Вони не підуть на пляж через дощ (чоловіки)", listOf("Eles", "não", "irão", "à", "praia", "por", "causa", "da", "chuva")),

            // ЩЕ FAZER
            Sentence(87969, "Ми робимо покупки по суботах", listOf("Nós", "fazemos", "compras", "ao", "sábado")),
            Sentence(69458, "Ви робите знижку студентам? (ввічливо)", listOf("Você", "faz", "desconto", "aos", "estudantes?")),
            Sentence(30514, "Він не робить домашніх завдань", listOf("Ele", "não", "faz", "os", "trabalhos", "de", "casa")),
            Sentence(39621, "Я зробив усе, що міг", listOf("Eu", "fiz", "tudo", "o", "que", "pude")),
            Sentence(21414, "Що ви робили у вихідні? (множина)", listOf("O", "que", "vocês", "fizeram", "no", "fim", "de", "semana?")),
            Sentence(99533, "Вони не робили ремонту (жінки)", listOf("Elas", "não", "fizeram", "obras")),
            Sentence(35438, "Завтра я приготую сніданок для всіх", listOf("Amanhã", "eu", "farei", "o", "pequeno-almoço", "para", "todos")),
            Sentence(84578, "Ти зробиш це до понеділка?", listOf("Tu", "farás", "isso", "até", "segunda-feira?")),
            Sentence(99202, "Ми не робитимемо ремонт цього року", listOf("Nós", "não", "faremos", "obras", "este", "ano"))
        )
    }
}
