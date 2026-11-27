package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

object Lesson3 {

    val rules = listOf(
        RuleTable(
            "SER і ESTAR – бути",
            listOf(
                listOf("", "SER", "ESTAR"),
                listOf("eu", "sou", "estou"),
                listOf("tu", "és", "estás"),
                listOf("você, ele, ela", "é", "está"),
                listOf("nós", "somos", "estamos"),
                listOf("vocês, eles, elas", "são", "estão")
            ),
            note = "В українській «бути» в теперішньому часі пропускаємо (Я вчитель), у португальській – ні: Eu sou professor."
        ),
        RuleTable(
            "SER – постійне",
            listOf(
                listOf("Що?", "Приклад"),
                listOf("професія", "Eu sou professor"),
                listOf("походження", "Eu sou da Ucrânia"),
                listOf("характер", "Ele é simpático"),
                listOf("хто це", "Quem és tu?")
            )
        ),
        RuleTable(
            "ESTAR – тимчасове",
            listOf(
                listOf("Що?", "Приклад"),
                listOf("місце", "Eu estou em casa"),
                listOf("стан", "Elas estão cansadas"),
                listOf("самопочуття", "Como estás?")
            )
        ),
        RuleTable(
            "TER – мати, VER – бачити",
            listOf(
                listOf("", "TER", "VER"),
                listOf("eu", "tenho", "vejo"),
                listOf("tu", "tens", "vês"),
                listOf("você, ele, ela", "tem", "vê"),
                listOf("nós", "temos", "vemos"),
                listOf("vocês, eles, elas", "têm", "veem")
            ),
            note = "Вік – через TER: Eu tenho trinta anos (Мені тридцять років). " +
                "Займенник після дієслова через дефіс: vejo-te, vês-me, veem-nos. Після não – перед дієсловом: não te vejo."
        )
    )
    fun getSentences(): List<Sentence> {
        return listOf(
            // SER – бути (постійна характеристика: професія, національність, ім'я)
            Sentence(39963, "Я вчитель математики", listOf("Eu", "sou", "professor", "de", "matemática")),
            Sentence(77157, "Я не лікарка, я медсестра", listOf("Eu", "não", "sou", "médica,", "sou", "enfermeira")),
            Sentence(70374, "Ти студент цього університету?", listOf("Tu", "és", "estudante", "desta", "universidade?")),
            Sentence(89095, "Ви лікар у цій лікарні? (ввічливо)", listOf("Você", "é", "médico", "neste", "hospital?")),
            Sentence(62748, "Він дуже привітний і спокійний", listOf("Ele", "é", "muito", "simpático", "e", "calmo")),
            Sentence(94203, "Вона інженерка, вона з Харкова", listOf("Ela", "é", "engenheira", "e", "é", "de", "Kharkiv")),
            Sentence(80370, "Ми друзі ще зі школи", listOf("Nós", "somos", "amigos", "desde", "a", "escola")),
            Sentence(71471, "Ви вчителі в цій школі? (множина)", listOf("Vocês", "são", "professores", "nesta", "escola?")),
            Sentence(17612, "Вони брати, але не близнюки", listOf("Eles", "são", "irmãos,", "mas", "não", "são", "gémeos")),
            Sentence(60619, "Вони сестри з Одеси", listOf("Elas", "são", "irmãs", "de", "Odessa")),
            Sentence(52285, "Хто ти і звідки ти?", listOf("Quem", "és", "tu", "e", "de", "onde", "és?")),
            Sentence(55557, "Ви з України чи з Польщі? (ввічливо)", listOf("Você", "é", "da", "Ucrânia", "ou", "da", "Polónia?")),

            // ESTAR – бути (тимчасовий стан, місцезнаходження)
            Sentence(75260, "Зараз я вдома з дітьми", listOf("Agora", "eu", "estou", "em", "casa", "com", "os", "filhos")),
            Sentence(19021, "Я не вдома, я на роботі", listOf("Eu", "não", "estou", "em", "casa,", "estou", "no", "trabalho")),
            Sentence(53123, "Ти на роботі чи вже вдома?", listOf("Tu", "estás", "no", "trabalho", "ou", "já", "em", "casa?")),
            Sentence(24002, "Ви в готелі біля пляжу? (ввічливо)", listOf("Você", "está", "no", "hotel", "perto", "da", "praia?")),
            Sentence(58466, "Він у школі до третьої", listOf("Ele", "está", "na", "escola", "até", "às", "três")),
            Sentence(43476, "Вона в офісі на нараді", listOf("Ela", "está", "no", "escritório", "numa", "reunião")),
            Sentence(37413, "Ми в парку з собакою", listOf("Nós", "estamos", "no", "parque", "com", "o", "cão")),
            Sentence(88338, "Ви в ресторані в центрі? (множина)", listOf("Vocês", "estão", "no", "restaurante", "no", "centro?")),
            Sentence(68173, "Вони в машині на парковці (чоловіки)", listOf("Eles", "estão", "no", "carro", "no", "parque", "de", "estacionamento")),
            Sentence(97654, "Вони дуже втомлені сьогодні (жінки)", listOf("Elas", "estão", "muito", "cansadas", "hoje")),
            Sentence(39050, "Як ти сьогодні? Усе добре?", listOf("Como", "estás", "hoje?", "Está", "tudo", "bem?")),
            Sentence(43713, "Як Ви сьогодні? (ввічливо)", listOf("Como", "está", "você", "hoje?")),
            Sentence(96283, "Де він зараз? Ще на вокзалі?", listOf("Onde", "está", "ele", "agora?", "Ainda", "está", "na", "estação?")),

            // TER – мати (володіння, вік)
            Sentence(49155, "Я маю машину, але не маю гаража", listOf("Eu", "tenho", "carro,", "mas", "não", "tenho", "garagem")),
            Sentence(81455, "Я не маю часу сьогодні ввечері", listOf("Eu", "não", "tenho", "tempo", "hoje", "à", "noite")),
            Sentence(71743, "Ти маєш брата чи сестру?", listOf("Tu", "tens", "um", "irmão", "ou", "uma", "irmã?")),
            Sentence(77537, "Ви маєте хвилинку для мене? (ввічливо)", listOf("Você", "tem", "um", "minuto", "para", "mim?")),
            Sentence(14647, "Він має великий будинок біля моря", listOf("Ele", "tem", "uma", "casa", "grande", "perto", "do", "mar")),
            Sentence(96031, "Вона має двох котів і собаку", listOf("Ela", "tem", "dois", "gatos", "e", "um", "cão")),
            Sentence(50817, "Ми маємо багато роботи цього тижня", listOf("Nós", "temos", "muito", "trabalho", "esta", "semana")),
            Sentence(16063, "Ви маєте квитки на концерт? (множина)", listOf("Vocês", "têm", "bilhetes", "para", "o", "concerto?")),
            Sentence(94412, "Вони мають маленький ресторан у Порту (чоловіки)", listOf("Eles", "têm", "um", "pequeno", "restaurante", "no", "Porto")),
            Sentence(65410, "Вони мають урок португальської в понеділок (жінки)", listOf("Elas", "têm", "aula", "de", "português", "na", "segunda-feira")),
            Sentence(80862, "Мені тридцять п'ять років", listOf("Eu", "tenho", "trinta", "e", "cinco", "anos")),
            Sentence(68205, "Скільки грошей ти маєш у гаманці?", listOf("Quanto", "dinheiro", "tens", "na", "carteira?")),

            // VER – бачити
            Sentence(34711, "Я бачу тебе щодня на вокзалі", listOf("Eu", "vejo-te", "todos", "os", "dias", "na", "estação")),
            Sentence(31625, "Я не бачу тебе без окулярів", listOf("Eu", "não", "te", "vejo", "sem", "óculos")),
            Sentence(37081, "Ти бачиш мене? Я біля входу", listOf("Tu", "vês-me?", "Estou", "perto", "da", "entrada")),
            Sentence(71521, "Ви бачите море з вікна? (ввічливо)", listOf("Você", "vê", "o", "mar", "da", "janela?")),
            Sentence(91422, "Він бачить собаку в саду", listOf("Ele", "vê", "o", "cão", "no", "jardim")),
            Sentence(52834, "Вона бачить батьків щонеділі", listOf("Ela", "vê", "os", "pais", "todos", "os", "domingos")),
            Sentence(51999, "Ми бачимо гори з балкона", listOf("Nós", "vemos", "as", "montanhas", "da", "varanda")),
            Sentence(34443, "Ви бачите того птаха на дереві? (множина)", listOf("Vocês", "veem", "aquele", "pássaro", "na", "árvore?")),
            Sentence(90398, "Вони бачать нас щоранку (чоловіки)", listOf("Eles", "veem-nos", "todas", "as", "manhãs")),
            Sentence(54662, "Вони бачать нас з вікна кухні (жінки)", listOf("Elas", "veem-nos", "da", "janela", "da", "cozinha")),
            Sentence(18531, "Що ти бачиш на цій фотографії?", listOf("O", "que", "vês", "nesta", "fotografia?")),
            Sentence(80969, "Чому ти мене не бачиш? Я тут", listOf("Porque", "não", "me", "vês?", "Eu", "estou", "aqui")),

            // ЩЕ SER
            Sentence(88806, "Мій тато водій автобуса", listOf("O", "meu", "pai", "é", "motorista", "de", "autocarro")),
            Sentence(57125, "Моя мама кухарка в ресторані", listOf("A", "minha", "mãe", "é", "cozinheira", "num", "restaurante")),
            Sentence(85811, "Ми з України, з Києва", listOf("Nós", "somos", "da", "Ucrânia,", "de", "Kyiv")),
            Sentence(10037, "Ти португалець чи бразилець?", listOf("Tu", "és", "português", "ou", "brasileiro?")),
            Sentence(60720, "Ця книжка дуже цікава", listOf("Este", "livro", "é", "muito", "interessante")),
            Sentence(10621, "Квартира велика, але дорога", listOf("O", "apartamento", "é", "grande,", "mas", "caro")),
            Sentence(52798, "Лісабон – дуже гарне місто", listOf("Lisboa", "é", "uma", "cidade", "muito", "bonita")),
            Sentence(73904, "Мої сусіди дуже привітні", listOf("Os", "meus", "vizinhos", "são", "muito", "simpáticos")),
            Sentence(21850, "Ви не з Португалії? (ввічливо)", listOf("Você", "não", "é", "de", "Portugal?")),
            Sentence(79252, "Вона висока і світловолоса", listOf("Ela", "é", "alta", "e", "loira")),
            Sentence(79127, "Сьогодні неділя, а завтра робочий день", listOf("Hoje", "é", "domingo", "e", "amanhã", "é", "dia", "de", "trabalho")),
            Sentence(53913, "Це мій чоловік, він лікар", listOf("Este", "é", "o", "meu", "marido,", "ele", "é", "médico")),
            Sentence(72523, "Ми не брати, ми друзі (чоловіки)", listOf("Nós", "não", "somos", "irmãos,", "somos", "amigos")),

            // ЩЕ ESTAR
            Sentence(10077, "Я втомлений після роботи (чоловік)", listOf("Eu", "estou", "cansado", "depois", "do", "trabalho")),
            Sentence(96199, "Ти хворий? Ти дуже блідий", listOf("Tu", "estás", "doente?", "Estás", "muito", "pálido")),
            Sentence(51796, "Кава вже холодна", listOf("O", "café", "já", "está", "frio")),
            Sentence(54620, "Сьогодні дуже жарко", listOf("Hoje", "está", "muito", "calor")),
            Sentence(49020, "Двері відчинені", listOf("A", "porta", "está", "aberta")),
            Sentence(35123, "Магазин зачинений у неділю", listOf("A", "loja", "está", "fechada", "ao", "domingo")),
            Sentence(33852, "Ми зараз у відпустці в Алгарве", listOf("Nós", "estamos", "de", "férias", "no", "Algarve")),
            Sentence(64064, "Вона щаслива, бо має нову роботу", listOf("Ela", "está", "feliz", "porque", "tem", "um", "trabalho", "novo")),
            Sentence(39035, "Діти в школі до п'ятої", listOf("As", "crianças", "estão", "na", "escola", "até", "às", "cinco")),
            Sentence(37206, "Ви готові? Ми вже йдемо (множина)", listOf("Vocês", "estão", "prontos?", "Já", "vamos")),
            Sentence(37297, "Мій телефон розрядився", listOf("O", "meu", "telemóvel", "está", "sem", "bateria")),
            Sentence(19957, "Я не в Лісабоні, я в Порту", listOf("Eu", "não", "estou", "em", "Lisboa,", "estou", "no", "Porto")),
            Sentence(64224, "Як твоя мама? Їй уже краще?", listOf("Como", "está", "a", "tua", "mãe?", "Já", "está", "melhor?")),

            // ЩЕ TER
            Sentence(75613, "Я маю двох братів і одну сестру", listOf("Eu", "tenho", "dois", "irmãos", "e", "uma", "irmã")),
            Sentence(57693, "Ти маєш дітей чи онуків?", listOf("Tu", "tens", "filhos", "ou", "netos?")),
            Sentence(84436, "Він має нову роботу в банку", listOf("Ele", "tem", "um", "trabalho", "novo", "no", "banco")),
            Sentence(14501, "Ми маємо квартиру біля метро", listOf("Nós", "temos", "um", "apartamento", "perto", "do", "metro")),
            Sentence(15709, "Ви вже маєте податковий номер? (ввічливо)", listOf("Você", "já", "tem", "número", "de", "contribuinte?")),
            Sentence(76897, "Моїй мамі шістдесят років", listOf("A", "minha", "mãe", "tem", "sessenta", "anos")),
            Sentence(81612, "Скільки років твоєму синові?", listOf("Quantos", "anos", "tem", "o", "teu", "filho?")),
            Sentence(44046, "Я голодний, а ти?", listOf("Eu", "tenho", "fome,", "e", "tu?")),
            Sentence(15124, "Діти хочуть пити", listOf("As", "crianças", "têm", "sede")),
            Sentence(44207, "Мені холодно, де мій светр?", listOf("Tenho", "frio,", "onde", "está", "a", "minha", "camisola?")),
            Sentence(63694, "Ми не маємо машини в Португалії", listOf("Nós", "não", "temos", "carro", "em", "Portugal")),
            Sentence(79689, "Вона боїться собак", listOf("Ela", "tem", "medo", "de", "cães")),
            Sentence(21156, "Ти маєш рацію, це дуже дорого", listOf("Tu", "tens", "razão,", "isso", "é", "muito", "caro")),

            // ЩЕ VER
            Sentence(37926, "Я бачу море з вікна спальні", listOf("Eu", "vejo", "o", "mar", "da", "janela", "do", "quarto")),
            Sentence(34689, "Ти бачиш автобус? Він уже їде", listOf("Tu", "vês", "o", "autocarro?", "Já", "vem", "aí")),
            Sentence(20817, "Він погано бачить уночі", listOf("Ele", "vê", "mal", "à", "noite")),
            Sentence(18713, "Ми бачимо друзів щосуботи", listOf("Nós", "vemos", "os", "amigos", "todos", "os", "sábados")),
            Sentence(58344, "Ви бачите той човен? (множина)", listOf("Vocês", "veem", "aquele", "barco?")),
            Sentence(93567, "Вони дивляться футбол у кафе (чоловіки)", listOf("Eles", "veem", "o", "futebol", "no", "café")),
            Sentence(49477, "Я не бачу свого телефона", listOf("Eu", "não", "vejo", "o", "meu", "telemóvel")),
            Sentence(40824, "Що ви бачите на картині? (множина)", listOf("O", "que", "vocês", "veem", "no", "quadro?")),
            Sentence(59308, "Ти бачиш мене щодня в офісі", listOf("Tu", "vês-me", "todos", "os", "dias", "no", "escritório")),
            Sentence(51527, "Ми бачимо тебе, ти біля дверей", listOf("Nós", "vemos-te,", "estás", "perto", "da", "porta")),
            Sentence(10370, "Вона бачить нас з балкона", listOf("Ela", "vê-nos", "da", "varanda")),
            Sentence(19443, "Ви бачите ціну на етикетці? (ввічливо)", listOf("Você", "vê", "o", "preço", "na", "etiqueta?"))
        )
    }
}
