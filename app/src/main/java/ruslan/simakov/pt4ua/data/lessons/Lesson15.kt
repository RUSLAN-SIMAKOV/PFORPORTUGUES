package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Наказовий спосіб (fala! fale! não fales!) і теперішній конжунтив (espero que fales)
object Lesson15 {

    val rules = listOf(
        RuleTable(
            "Наказовий спосіб",
            listOf(
                listOf("", "-AR (falar)", "-ER (comer)", "-IR (abrir)"),
                listOf("tu", "fala!", "come!", "abre!"),
                listOf("você", "fale!", "coma!", "abra!"),
                listOf("vocês", "falem!", "comam!", "abram!"),
                listOf("não + tu", "não fales!", "não comas!", "não abras!")
            ),
            note = "Для você, vocês і заперечення беремо форму eu і міняємо голосну: " +
                "falo → fale, como → coma, faço → faça, digo → diga, venho → venha."
        ),
        RuleTable(
            "Неправильні",
            listOf(
                listOf("", "tu", "você", "não + tu"),
                listOf("fazer", "faz!", "faça!", "não faças!"),
                listOf("dizer", "diz!", "diga!", "não digas!"),
                listOf("vir", "vem!", "venha!", "não venhas!"),
                listOf("ir", "vai!", "vá!", "não vás!"),
                listOf("pôr", "põe!", "ponha!", "não ponhas!"),
                listOf("ter", "tem!", "tenha!", "não tenhas!"),
                listOf("ser", "sê!", "seja!", "não sejas!")
            ),
            note = "Займенник: Diz-me! Ajuda-me! Diga-me! Але: Não me digas!"
        ),
        RuleTable(
            "Конжунтив: espero que…, quero que…",
            listOf(
                listOf("", "falar", "comer", "ter"),
                listOf("eu", "fale", "coma", "tenha"),
                listOf("tu", "fales", "comas", "tenhas"),
                listOf("você, ele, ela", "fale", "coma", "tenha"),
                listOf("nós", "falemos", "comamos", "tenhamos"),
                listOf("vocês, eles, elas", "falem", "comam", "tenham")
            ),
            note = "Після espero que, quero que, é preciso que, é importante que, para que, talvez. " +
                "Неправильні: ser – seja, estar – esteja, ir – vá, saber – saiba, dar – dê."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // НАКАЗОВИЙ СПОСІБ – tu
            Sentence(21924, "Говори повільніше, будь ласка", listOf("Fala", "mais", "devagar,", "por", "favor")),
            Sentence(52751, "Відчини вікно, тут жарко", listOf("Abre", "a", "janela,", "está", "calor")),
            Sentence(57671, "Їж суп, поки гарячий", listOf("Come", "a", "sopa", "enquanto", "está", "quente")),
            Sentence(90770, "Скажи мені правду, будь ласка", listOf("Diz-me", "a", "verdade,", "por", "favor")),
            Sentence(55229, "Іди сюди, я хочу тобі щось показати", listOf("Vem", "cá,", "quero", "mostrar-te", "uma", "coisa")),
            Sentence(98498, "Зроби домашнє завдання до вечері", listOf("Faz", "os", "trabalhos", "de", "casa", "antes", "do", "jantar")),
            Sentence(68375, "Поклади ключі на стіл", listOf("Põe", "as", "chaves", "em", "cima", "da", "mesa")),
            Sentence(13897, "Допоможи мені з валізою", listOf("Ajuda-me", "com", "a", "mala")),
            Sentence(49247, "Подзвони мамі сьогодні ввечері", listOf("Liga", "à", "mãe", "hoje", "à", "noite")),

            // НАКАЗОВИЙ СПОСІБ – você (ввічливо)
            Sentence(89578, "Заходьте й сідайте, будь ласка (ввічливо)", listOf("Entre", "e", "sente-se,", "por", "favor")),
            Sentence(83696, "Зачекайте хвилинку, будь ласка (ввічливо)", listOf("Espere", "um", "momento,", "por", "favor")),
            Sentence(52016, "Скажіть, будь ласка, де вокзал? (ввічливо)", listOf("Diga-me,", "por", "favor,", "onde", "fica", "a", "estação?")),
            Sentence(58043, "Заповніть цю форму і підпишіть тут (ввічливо)", listOf("Preencha", "este", "formulário", "e", "assine", "aqui")),
            Sentence(99909, "Поверніть праворуч на другому світлофорі (ввічливо)", listOf("Vire", "à", "direita", "no", "segundo", "semáforo")),
            Sentence(11067, "Покажіть мені паспорт, будь ласка (ввічливо)", listOf("Mostre-me", "o", "passaporte,", "por", "favor")),
            Sentence(77895, "Приходьте завтра о десятій ранку (ввічливо)", listOf("Venha", "amanhã", "às", "dez", "da", "manhã")),
            Sentence(87369, "Говоріть голосніше, будь ласка (ввічливо)", listOf("Fale", "mais", "alto,", "por", "favor")),
            Sentence(66732, "Будьте обережні на дорозі (ввічливо)", listOf("Tenha", "cuidado", "na", "estrada")),

            // НАКАЗОВИЙ СПОСІБ – vocês
            Sentence(31485, "Діти, мийте руки перед їжею", listOf("Meninos,", "lavem", "as", "mãos", "antes", "de", "comer")),
            Sentence(90827, "Заходьте, будь ласка, двері відчинені (множина)", listOf("Entrem,", "por", "favor,", "a", "porta", "está", "aberta")),
            Sentence(51272, "Слухайте уважно, це важливо (множина)", listOf("Ouçam", "com", "atenção,", "isto", "é", "importante")),
            Sentence(67166, "Відкрийте книжки на сторінці десять (множина)", listOf("Abram", "os", "livros", "na", "página", "dez")),
            Sentence(85152, "Приходьте до нас у суботу (множина)", listOf("Venham", "a", "nossa", "casa", "no", "sábado")),
            Sentence(96841, "Зробіть фото біля моря (множина)", listOf("Tirem", "uma", "fotografia", "junto", "ao", "mar")),

            // ЗАБОРОНА – não + конжунтив
            Sentence(28455, "Не хвилюйся, усе добре", listOf("Não", "te", "preocupes,", "está", "tudo", "bem")),
            Sentence(49726, "Не їж так швидко", listOf("Não", "comas", "tão", "depressa")),
            Sentence(18991, "Не говори так голосно, дитина спить", listOf("Não", "fales", "tão", "alto,", "o", "bebé", "está", "a", "dormir")),
            Sentence(39124, "Не забудь ключі", listOf("Não", "te", "esqueças", "das", "chaves")),
            Sentence(56516, "Не кажи нікому", listOf("Não", "digas", "a", "ninguém")),
            Sentence(39984, "Не відчиняй двері незнайомцям", listOf("Não", "abras", "a", "porta", "a", "desconhecidos")),
            Sentence(23738, "Не паліть тут, будь ласка (ввічливо)", listOf("Não", "fume", "aqui,", "por", "favor")),
            Sentence(12222, "Не чекайте мене на вечерю (множина)", listOf("Não", "esperem", "por", "mim", "para", "jantar")),
            Sentence(60392, "Не роби цього, це небезпечно", listOf("Não", "faças", "isso,", "é", "perigoso")),

            // КОНЖУНТИВ – espero que, quero que, é preciso que, talvez
            Sentence(54626, "Сподіваюся, що тобі скоро покращає", listOf("Espero", "que", "melhores", "depressa")),
            Sentence(39572, "Сподіваюся, у вас буде гарна відпустка (множина)", listOf("Espero", "que", "tenham", "umas", "boas", "férias")),
            Sentence(23205, "Я хочу, щоб ти прийшов на мій день народження", listOf("Quero", "que", "venhas", "ao", "meu", "aniversário")),
            Sentence(13654, "Мама хоче, щоб ми їли більше фруктів", listOf("A", "mãe", "quer", "que", "nós", "comamos", "mais", "fruta")),
            Sentence(90511, "Треба, щоб ти підписав цей документ", listOf("É", "preciso", "que", "assines", "este", "documento")),
            Sentence(93838, "Важливо, щоб діти спали вісім годин", listOf("É", "importante", "que", "as", "crianças", "durmam", "oito", "horas")),
            Sentence(82721, "Можливо, завтра в Лісабоні піде дощ", listOf("Talvez", "chova", "amanhã", "em", "Lisboa")),
            Sentence(71449, "Можливо, він не знає адреси", listOf("Talvez", "ele", "não", "saiba", "a", "morada")),
            Sentence(64302, "Я не думаю, що це правда", listOf("Não", "acho", "que", "seja", "verdade")),
            Sentence(45620, "Говори повільно, щоб я тебе зрозумів", listOf("Fala", "devagar", "para", "que", "eu", "te", "perceba")),
            Sentence(33688, "Учитель хоче, щоб ми писали щодня", listOf("O", "professor", "quer", "que", "escrevamos", "todos", "os", "dias")),
            Sentence(16518, "Сподіваюся, що все буде добре", listOf("Espero", "que", "corra", "tudo", "bem")),

            // ЩЕ НАКАЗОВИЙ – tu
            Sentence(24239, "Відпочинь трохи, ти втомився", listOf("Descansa", "um", "pouco,", "estás", "cansado")),
            Sentence(96409, "Зачини двері, будь ласка", listOf("Fecha", "a", "porta,", "por", "favor")),
            Sentence(24963, "Купи хліба дорогою додому", listOf("Compra", "pão", "no", "caminho", "para", "casa")),
            Sentence(15590, "Подивися, яке гарне небо!", listOf("Olha", "que", "céu", "tão", "bonito!")),
            Sentence(81033, "Слухай мене уважно, це важливо", listOf("Ouve-me", "com", "atenção,", "é", "importante")),
            Sentence(83783, "Почекай мене тут", listOf("Espera", "por", "mim", "aqui")),
            Sentence(50683, "Візьми парасольку, йде дощ", listOf("Leva", "o", "guarda-chuva,", "está", "a", "chover")),
            Sentence(67857, "Напиши мені, коли приїдеш", listOf("Manda-me", "uma", "mensagem", "quando", "chegares")),
            Sentence(43190, "Будь обережний на дорозі", listOf("Tem", "cuidado", "na", "estrada")),
            Sentence(96322, "Іди спати, вже пізно", listOf("Vai", "dormir,", "já", "é", "tarde")),

            // ЩЕ НАКАЗОВИЙ – você (ввічливо)
            Sentence(32944, "Наберіть номер ще раз (ввічливо)", listOf("Marque", "o", "número", "outra", "vez")),
            Sentence(88751, "Проходьте, будь ласка, лікар Вас чекає (ввічливо)", listOf("Entre,", "por", "favor,", "o", "médico", "está", "à", "sua", "espera")),
            Sentence(32090, "Підпишіть тут і тут (ввічливо)", listOf("Assine", "aqui", "e", "aqui")),
            Sentence(34262, "Візьміть талончик і зачекайте (ввічливо)", listOf("Tire", "uma", "senha", "e", "aguarde")),
            Sentence(73303, "Поверніть ліворуч після банку (ввічливо)", listOf("Vire", "à", "esquerda", "depois", "do", "banco")),
            Sentence(29864, "Покладіть сумку сюди, будь ласка (ввічливо)", listOf("Ponha", "a", "mala", "aqui,", "por", "favor")),
            Sentence(59925, "Скажіть, будь ласка, скільки це коштує (ввічливо)", listOf("Diga-me,", "por", "favor,", "quanto", "custa", "isto")),
            Sentence(18195, "Приймайте ліки після їжі (ввічливо)", listOf("Tome", "o", "medicamento", "depois", "das", "refeições")),
            Sentence(33020, "Принесіть рахунок, будь ласка (ввічливо)", listOf("Traga", "a", "conta,", "por", "favor")),
            Sentence(36812, "Будьте ласкаві, говоріть повільніше (ввічливо)", listOf("Faça", "o", "favor", "de", "falar", "mais", "devagar")),

            // ЩЕ НАКАЗОВИЙ – vocês
            Sentence(49614, "Діти, сідайте за стіл", listOf("Meninos,", "sentem-se", "à", "mesa")),
            Sentence(14889, "Напишіть тут свої імена (множина)", listOf("Escrevam", "os", "vossos", "nomes", "aqui")),
            Sentence(43311, "Чекайте мене біля входу (множина)", listOf("Esperem", "por", "mim", "à", "entrada")),
            Sentence(46134, "Говоріть тихіше, будь ласка (множина)", listOf("Falem", "mais", "baixo,", "por", "favor")),
            Sentence(51172, "Їжте, поки гаряче (множина)", listOf("Comam", "enquanto", "está", "quente")),
            Sentence(98156, "Подзвоніть нам, коли приїдете до Лісабона (множина)", listOf("Liguem-nos", "quando", "chegarem", "a", "Lisboa")),
            Sentence(52117, "Повторюйте за мною всі разом (множина)", listOf("Repitam", "comigo,", "todos", "juntos")),
            Sentence(41022, "Візьміть документи з собою (множина)", listOf("Levem", "os", "documentos", "convosco")),

            // ЩЕ ЗАБОРОНА
            Sentence(45477, "Не запізнюйся завтра", listOf("Não", "chegues", "atrasado", "amanhã")),
            Sentence(15186, "Не купуй цього, це дорого", listOf("Não", "compres", "isso,", "é", "caro")),
            Sentence(36235, "Не дзвони мені після десятої", listOf("Não", "me", "ligues", "depois", "das", "dez")),
            Sentence(64086, "Не плач, усе буде добре", listOf("Não", "chores,", "vai", "correr", "tudo", "bem")),
            Sentence(97804, "Не йди без мене", listOf("Não", "vás", "sem", "mim")),
            Sentence(49884, "Не пий холодної води", listOf("Não", "bebas", "água", "fria")),
            Sentence(38606, "Не забудьте паспорт (ввічливо)", listOf("Não", "se", "esqueça", "do", "passaporte")),
            Sentence(10882, "Не торкайтеся, будь ласка (множина)", listOf("Não", "toquem,", "por", "favor")),
            Sentence(14278, "Не відчиняйте вікон в автобусі (множина)", listOf("Não", "abram", "as", "janelas", "no", "autocarro")),
            Sentence(61185, "Не шуми, сусіди сплять", listOf("Não", "faças", "barulho,", "os", "vizinhos", "estão", "a", "dormir")),
            Sentence(80045, "Не кажи так, це неправда", listOf("Não", "digas", "isso,", "não", "é", "verdade")),
            Sentence(95803, "Не чекай мене, я працюю допізна", listOf("Não", "esperes", "por", "mim,", "trabalho", "até", "tarde")),

            // ЩЕ КОНЖУНТИВ
            Sentence(64164, "Сподіваюся, тобі сподобається подарунок", listOf("Espero", "que", "gostes", "do", "presente")),
            Sentence(49399, "Я хочу, щоб ви були щасливі (множина)", listOf("Quero", "que", "vocês", "sejam", "felizes")),
            Sentence(97988, "Треба, щоб ти прийшов о дев'ятій", listOf("É", "preciso", "que", "venhas", "às", "nove")),
            Sentence(35413, "Мама хоче, щоб я вивчав медицину", listOf("A", "mãe", "quer", "que", "eu", "estude", "medicina")),
            Sentence(51474, "Можливо, я поїду в Україну влітку", listOf("Talvez", "eu", "vá", "à", "Ucrânia", "no", "verão")),
            Sentence(38171, "Можливо, вони вже знають (чоловіки)", listOf("Talvez", "eles", "já", "saibam")),
            Sentence(76754, "Важливо, щоб ти пив багато води", listOf("É", "importante", "que", "bebas", "muita", "água")),
            Sentence(66139, "Я сумніваюся, що він прийде", listOf("Duvido", "que", "ele", "venha")),
            Sentence(69133, "Сподіваюся, що завтра буде сонце", listOf("Espero", "que", "amanhã", "esteja", "sol")),
            Sentence(71694, "Учитель хоче, щоб ми говорили тільки португальською", listOf("O", "professor", "quer", "que", "falemos", "só", "português")),
            Sentence(84447, "Мені шкода, що ти хворієш", listOf("Tenho", "pena", "que", "estejas", "doente")),
            Sentence(98875, "Пиши повільніше, щоб я міг прочитати", listOf("Escreve", "mais", "devagar", "para", "que", "eu", "consiga", "ler")),
            Sentence(43087, "Я радий, що ви тут (множина)", listOf("Fico", "contente", "que", "vocês", "estejam", "aqui")),
            Sentence(59475, "Можливо, у неї немає часу", listOf("Talvez", "ela", "não", "tenha", "tempo")),
            Sentence(12961, "Я хочу, щоб ти мені подзвонив", listOf("Quero", "que", "me", "ligues"))
        )
    }
}
