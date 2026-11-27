package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// У лікаря та в аптеці
object Lesson17 {

    val rules = listOf(
        RuleTable(
            "Що болить?",
            listOf(
                listOf("Українською", "Português"),
                listOf("У мене болить голова", "Dói-me a cabeça"),
                listOf("У мене болить горло", "Dói-me a garganta"),
                listOf("У мене болять ноги", "Doem-me as pernas"),
                listOf("У мене температура", "Tenho febre"),
                listOf("У мене кашель", "Tenho tosse"),
                listOf("У мене грип", "Estou com gripe")
            ),
            note = "Dói-me + однина, doem-me + множина. Тіло: a cabeça, a garganta, a barriga, " +
                "as costas, o dente, o braço, a perna, o pé."
        ),
        RuleTable(
            "Де і що",
            listOf(
                listOf("Українською", "Português"),
                listOf("поліклініка", "o centro de saúde"),
                listOf("сімейний лікар", "o médico de família"),
                listOf("невідкладна допомога", "as urgências"),
                listOf("прийом у лікаря", "a consulta"),
                listOf("рецепт", "a receita"),
                listOf("таблетка", "o comprimido"),
                listOf("лікарняний", "a baixa"),
                listOf("чергова аптека", "a farmácia de serviço")
            ),
            note = "Екстрений номер – 112. Медична лінія SNS 24 – 808 24 24 24."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // ЗАПИС І СИМПТОМИ
            Sentence(11883, "Доброго дня, я хотів би записатися до лікаря", listOf("Bom", "dia,", "queria", "marcar", "uma", "consulta")),
            Sentence(31517, "У мене болить голова з учорашнього дня", listOf("Dói-me", "a", "cabeça", "desde", "ontem")),
            Sentence(81196, "У мене болить горло і температура", listOf("Dói-me", "a", "garganta", "e", "tenho", "febre")),
            Sentence(71664, "У мене дуже болить спина", listOf("Doem-me", "muito", "as", "costas")),
            Sentence(61588, "У дитини болить живіт", listOf("A", "criança", "tem", "dores", "de", "barriga")),
            Sentence(66802, "У мене кашель уже тиждень", listOf("Tenho", "tosse", "há", "uma", "semana")),
            Sentence(71126, "Я думаю, що в мене грип", listOf("Acho", "que", "estou", "com", "gripe")),
            Sentence(63559, "У мене алергія на пеніцилін (чоловік)", listOf("Sou", "alérgico", "à", "penicilina")),
            Sentence(23941, "Я вагітна, мені можна ці ліки?", listOf("Estou", "grávida,", "posso", "tomar", "este", "medicamento?")),
            Sentence(64996, "Де найближча поліклініка?", listOf("Onde", "fica", "o", "centro", "de", "saúde", "mais", "próximo?")),
            Sentence(21598, "Я хочу зареєструватися в поліклініці", listOf("Quero", "inscrever-me", "no", "centro", "de", "saúde")),
            Sentence(96309, "У мене ще немає сімейного лікаря", listOf("Ainda", "não", "tenho", "médico", "de", "família")),
            Sentence(87235, "Ось мій номер пацієнта", listOf("Aqui", "está", "o", "meu", "número", "de", "utente")),
            Sentence(93318, "О котрій годині мій прийом?", listOf("A", "que", "horas", "é", "a", "minha", "consulta?")),
            Sentence(91468, "Я хотів би перенести прийом на п'ятницю", listOf("Queria", "mudar", "a", "consulta", "para", "sexta-feira")),
            Sentence(35313, "Мені треба в лікарню, це терміново", listOf("Preciso", "de", "ir", "às", "urgências,", "é", "urgente")),
            Sentence(19857, "Викличте швидку, будь ласка (ввічливо)", listOf("Chame", "uma", "ambulância,", "por", "favor")),
            Sentence(90641, "У разі небезпеки дзвоніть на 112 (ввічливо)", listOf("Em", "caso", "de", "emergência,", "ligue", "para", "o", "112")),
            Sentence(19073, "Можна зателефонувати на SNS 24, перш ніж іти до лікаря (ввічливо)", listOf("Pode", "ligar", "para", "o", "SNS", "24", "antes", "de", "ir", "ao", "médico")),

            // ЛІКАР ГОВОРИТЬ
            Sentence(45227, "Що у Вас болить? (ввічливо)", listOf("O", "que", "lhe", "dói?")),
            Sentence(79164, "Відколи у Вас ці симптоми? (ввічливо)", listOf("Desde", "quando", "tem", "estes", "sintomas?")),
            Sentence(52352, "Ви приймаєте якісь ліки? (ввічливо)", listOf("Está", "a", "tomar", "algum", "medicamento?")),
            Sentence(38498, "Глибоко вдихніть, будь ласка (ввічливо)", listOf("Respire", "fundo,", "por", "favor")),
            Sentence(68593, "Відкрийте рот, будь ласка (ввічливо)", listOf("Abra", "a", "boca,", "por", "favor")),
            Sentence(34782, "Я виміряю Вам тиск (ввічливо)", listOf("Vou", "medir-lhe", "a", "tensão")),
            Sentence(73880, "Вам треба здати аналіз крові (ввічливо)", listOf("Tem", "de", "fazer", "análises", "ao", "sangue")),
            Sentence(20526, "Я випишу Вам рецепт (ввічливо)", listOf("Vou", "passar-lhe", "uma", "receita")),
            Sentence(42354, "Приймайте одну таблетку тричі на день (ввічливо)", listOf("Tome", "um", "comprimido", "três", "vezes", "por", "dia")),
            Sentence(45339, "Пийте багато води й відпочивайте (ввічливо)", listOf("Beba", "muita", "água", "e", "descanse")),
            Sentence(95051, "Вам потрібна довідка для роботи? (ввічливо)", listOf("Precisa", "de", "um", "atestado", "para", "o", "trabalho?")),
            Sentence(71648, "Мені потрібен лікарняний на три дні", listOf("Preciso", "de", "baixa", "por", "três", "dias")),
            Sentence(37428, "Через тиждень мені стало краще", listOf("Uma", "semana", "depois", "senti-me", "melhor")),

            // В АПТЕЦІ
            Sentence(76254, "У Вас є щось від головного болю? (ввічливо)", listOf("Tem", "alguma", "coisa", "para", "as", "dores", "de", "cabeça?")),
            Sentence(49828, "Мені потрібен сироп від кашлю", listOf("Preciso", "de", "um", "xarope", "para", "a", "tosse")),
            Sentence(44070, "Ці ліки продаються без рецепта?", listOf("Este", "medicamento", "vende-se", "sem", "receita?")),
            Sentence(60668, "Скільки разів на день їх приймати?", listOf("Quantas", "vezes", "por", "dia", "devo", "tomar?")),
            Sentence(77609, "Приймати до чи після їжі?", listOf("Tomo", "antes", "ou", "depois", "das", "refeições?")),
            Sentence(78395, "Яка аптека сьогодні чергова?", listOf("Qual", "é", "a", "farmácia", "de", "serviço", "hoje?")),
            Sentence(59364, "У Вас є пластир і бинт? (ввічливо)", listOf("Tem", "pensos", "rápidos", "e", "ligaduras?")),
            Sentence(75056, "Мені потрібен термометр для малюка", listOf("Preciso", "de", "um", "termómetro", "para", "o", "bebé")),

            // ІНШЕ
            Sentence(30420, "У мене болить зуб, можна сьогодні до стоматолога?", listOf("Dói-me", "um", "dente,", "posso", "ir", "hoje", "ao", "dentista?")),
            Sentence(66363, "Я загубив окуляри, мені потрібен окуліст", listOf("Perdi", "os", "óculos,", "preciso", "de", "um", "oftalmologista")),
            Sentence(87655, "Моєму синові потрібні щеплення", listOf("O", "meu", "filho", "precisa", "de", "vacinas")),
            Sentence(24258, "Я погано сплю й почуваюся втомленим", listOf("Durmo", "mal", "e", "sinto-me", "cansado")),
            Sentence(74769, "Дякую, лікарю, тепер мені набагато краще (чоловік)", listOf("Obrigado,", "doutor,", "agora", "estou", "muito", "melhor")),

            // ЩЕ СИМПТОМИ
            Sentence(74022, "У мене болить вухо з учорашнього вечора", listOf("Dói-me", "o", "ouvido", "desde", "ontem", "à", "noite")),
            Sentence(15774, "У мене болять ноги після роботи", listOf("Doem-me", "as", "pernas", "depois", "do", "trabalho")),
            Sentence(13301, "Зранку в мене паморочиться голова", listOf("De", "manhã", "tenho", "tonturas")),
            Sentence(17655, "Мене нудить після їжі", listOf("Tenho", "náuseas", "depois", "de", "comer")),
            Sentence(23185, "У мене висока температура, тридцять дев'ять", listOf("Tenho", "febre", "alta,", "trinta", "e", "nove", "graus")),
            Sentence(81225, "У мене закладений ніс і болить горло", listOf("Tenho", "o", "nariz", "entupido", "e", "dói-me", "a", "garganta")),
            Sentence(11331, "Я порізав палець ножем", listOf("Cortei", "o", "dedo", "com", "uma", "faca")),
            Sentence(38797, "Я впав, і в мене болить коліно", listOf("Caí", "e", "dói-me", "o", "joelho")),
            Sentence(93001, "У дитини висип на шкірі", listOf("A", "criança", "tem", "manchas", "na", "pele")),
            Sentence(30095, "Я погано почуваюся вже три дні", listOf("Sinto-me", "mal", "há", "três", "dias")),
            Sentence(47045, "У мене високий тиск", listOf("Tenho", "a", "tensão", "alta")),
            Sentence(22119, "Я діабетик, мені потрібен інсулін (чоловік)", listOf("Sou", "diabético,", "preciso", "de", "insulina")),

            // У РЕЄСТРАТУРІ
            Sentence(38077, "У мене запис на десяту", listOf("Tenho", "consulta", "marcada", "para", "as", "dez")),
            Sentence(16279, "Скільки чекати на прийом?", listOf("Quanto", "tempo", "tenho", "de", "esperar", "pela", "consulta?")),
            Sentence(73737, "У лікаря є сьогодні вільне місце?", listOf("O", "médico", "tem", "vaga", "hoje?")),
            Sentence(44334, "Мені потрібен перекладач", listOf("Preciso", "de", "um", "tradutor")),
            Sentence(96423, "Я погано говорю португальською, говоріть повільно, будь ласка (ввічливо)", listOf("Não", "falo", "bem", "português,", "fale", "devagar,", "por", "favor")),
            Sentence(58170, "Скільки коштує консультація?", listOf("Quanto", "custa", "a", "consulta?")),
            Sentence(51717, "У мене є медична страховка", listOf("Tenho", "seguro", "de", "saúde")),
            Sentence(94008, "Мені потрібна довідка для школи", listOf("Preciso", "de", "um", "atestado", "para", "a", "escola")),
            Sentence(91877, "Можна записатися онлайн?", listOf("Posso", "marcar", "a", "consulta", "online?")),
            Sentence(77540, "Де кабінет номер п'ять?", listOf("Onde", "é", "o", "gabinete", "número", "cinco?")),

            // ЩЕ ЛІКАР ГОВОРИТЬ
            Sentence(89327, "Ляжте сюди, будь ласка (ввічливо)", listOf("Deite-se", "aqui,", "por", "favor")),
            Sentence(79846, "Де саме болить? (ввічливо)", listOf("Onde", "é", "que", "lhe", "dói", "exatamente?")),
            Sentence(29914, "У Вас є на щось алергія? (ввічливо)", listOf("Tem", "alergia", "a", "alguma", "coisa?")),
            Sentence(68779, "Ви палите чи вживаєте алкоголь? (ввічливо)", listOf("Fuma", "ou", "bebe", "álcool?")),
            Sentence(48687, "Нічого серйозного, це вірус", listOf("Não", "é", "nada", "grave,", "é", "um", "vírus")),
            Sentence(86331, "Вам треба зробити рентген (ввічливо)", listOf("Precisa", "de", "fazer", "um", "raio-X")),
            Sentence(38517, "Результати будуть готові через тиждень", listOf("Os", "resultados", "ficam", "prontos", "daqui", "a", "uma", "semana")),
            Sentence(12440, "Приходьте через десять днів (ввічливо)", listOf("Volte", "daqui", "a", "dez", "dias")),
            Sentence(42299, "Нічого не їжте перед аналізом (ввічливо)", listOf("Não", "coma", "nada", "antes", "da", "análise")),
            Sentence(39734, "Вам треба відпочивати три дні (ввічливо)", listOf("Tem", "de", "descansar", "três", "dias")),
            Sentence(60832, "Це антибіотик, приймайте сім днів (ввічливо)", listOf("É", "um", "antibiótico,", "tome", "durante", "sete", "dias")),
            Sentence(21916, "Вас направлять до кардіолога (ввічливо)", listOf("Vai", "ser", "encaminhado", "para", "um", "cardiologista")),
            Sentence(73443, "Бажаю Вам швидко одужати, до побачення (ввічливо)", listOf("Desejo-lhe", "as", "melhoras,", "adeus")),

            // ЩЕ В АПТЕЦІ
            Sentence(95798, "У Вас є щось від болю в горлі? (ввічливо)", listOf("Tem", "alguma", "coisa", "para", "a", "dor", "de", "garganta?")),
            Sentence(90131, "Мені потрібен сонцезахисний крем", listOf("Preciso", "de", "um", "protetor", "solar")),
            Sentence(35090, "Це для дитини трьох років", listOf("É", "para", "uma", "criança", "de", "três", "anos")),
            Sentence(14750, "Скільки таблеток в упаковці?", listOf("Quantos", "comprimidos", "tem", "a", "caixa?")),
            Sentence(27443, "Чи є дешевший аналог?", listOf("Há", "um", "genérico", "mais", "barato?")),
            Sentence(94689, "Мені потрібні краплі для очей", listOf("Preciso", "de", "gotas", "para", "os", "olhos")),
            Sentence(78635, "Від цих ліків хочеться спати?", listOf("Este", "medicamento", "dá", "sono?")),
            Sentence(18542, "Я хотіла б тест на вагітність", listOf("Queria", "um", "teste", "de", "gravidez")),
            Sentence(64306, "Мені потрібні маски й антисептик", listOf("Preciso", "de", "máscaras", "e", "de", "álcool", "gel")),
            Sentence(77824, "Аптека працює цілодобово?", listOf("A", "farmácia", "está", "aberta", "vinte", "e", "quatro", "horas?")),
            Sentence(32846, "Де найближча чергова аптека?", listOf("Onde", "fica", "a", "farmácia", "de", "serviço", "mais", "próxima?")),
            Sentence(57094, "Мені треба поновити рецепт", listOf("Preciso", "de", "renovar", "a", "receita")),

            // ЩЕ СТОМАТОЛОГ ТА ІНШЕ
            Sentence(56230, "Мені треба запломбувати зуб", listOf("Preciso", "de", "chumbar", "um", "dente")),
            Sentence(98549, "У мене кровоточать ясна, коли я чищу зуби", listOf("As", "gengivas", "sangram", "quando", "lavo", "os", "dentes")),
            Sentence(40201, "Мені треба перевірити зір", listOf("Preciso", "de", "fazer", "um", "exame", "à", "vista")),
            Sentence(89726, "Мій син погано спить і плаче", listOf("O", "meu", "filho", "dorme", "mal", "e", "chora")),
            Sentence(46007, "Я на п'ятому місяці вагітності", listOf("Estou", "grávida", "de", "cinco", "meses")),
            Sentence(66371, "Мені треба поговорити з психологом", listOf("Preciso", "de", "falar", "com", "um", "psicólogo")),
            Sentence(82328, "Швидка вже їде", listOf("A", "ambulância", "já", "vem", "a", "caminho")),
            Sentence(39356, "Тримайтеся, допомога вже поруч (ввічливо)", listOf("Aguente,", "a", "ajuda", "está", "a", "chegar"))
        )
    }
}
