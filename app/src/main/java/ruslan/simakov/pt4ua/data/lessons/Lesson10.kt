package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Займенники: хто? кого? кому? з ким? чий?
object Lesson10 {

    val rules = listOf(
        RuleTable(
            "Хто? Кого? Кому? З ким?",
            listOf(
                listOf("Хто?", "Кого?", "Кому?", "З ким / для кого?"),
                listOf("eu", "me", "me", "comigo, para mim"),
                listOf("tu", "te", "te", "contigo, para ti"),
                listOf("você", "o / a", "lhe", "consigo, com você"),
                listOf("ele", "o", "lhe", "com ele"),
                listOf("ela", "a", "lhe", "com ela"),
                listOf("nós", "nos", "nos", "connosco"),
                listOf("vocês", "vos", "vos", "convosco"),
                listOf("eles", "os", "lhes", "com eles"),
                listOf("elas", "as", "lhes", "com elas")
            ),
            note = "Ствердження – займенник після дієслова через дефіс: vejo-te, conheço-o. " +
                "Після não, já, nunca і питальних слів – перед дієсловом: não te vejo, quem te disse?"
        ),
        RuleTable(
            "Чий?",
            listOf(
                listOf("Чий?", "чол. рід", "жін. рід"),
                listOf("мій", "o meu", "a minha"),
                listOf("твій", "o teu", "a tua"),
                listOf("Ваш (ввічливо)", "o seu", "a sua"),
                listOf("наш", "o nosso", "a nossa"),
                listOf("ваш (множина)", "o vosso", "a vossa")
            ),
            note = "Його, її, їхній – після іменника: o carro dele, a casa dela, os filhos deles."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // КОГО? – me, te, o, a, nos, vos, os, as
            Sentence(25007, "Я бачу тебе щоранку на зупинці", listOf("Eu", "vejo-te", "todas", "as", "manhãs", "na", "paragem")),
            Sentence(69059, "Ти добре мене чуєш по телефону?", listOf("Tu", "ouves-me", "bem", "ao", "telefone?")),
            Sentence(69452, "Я не розумію тебе, коли ти говориш швидко", listOf("Eu", "não", "te", "percebo", "quando", "falas", "depressa")),
            Sentence(28126, "Я знаю його вже десять років", listOf("Eu", "conheço-o", "há", "dez", "anos")),
            Sentence(88914, "Ми її не знаємо, вона тут нова", listOf("Nós", "não", "a", "conhecemos,", "ela", "é", "nova", "aqui")),
            Sentence(97140, "Учитель запросив нас на обід", listOf("O", "professor", "convidou-nos", "para", "almoçar")),
            Sentence(20772, "Хто вас чекає біля входу? (множина)", listOf("Quem", "vos", "espera", "à", "entrada?")),
            Sentence(93560, "Де квитки? Я їх не бачу", listOf("Onde", "estão", "os", "bilhetes?", "Eu", "não", "os", "vejo")),
            Sentence(64440, "Вона любить його понад усе", listOf("Ela", "ama-o", "acima", "de", "tudo")),
            Sentence(76976, "Я зустріла її вчора в магазині", listOf("Eu", "encontrei-a", "ontem", "na", "loja")),
            Sentence(23382, "Подруги приїхали? Ти зустрів їх на вокзалі?", listOf("As", "amigas", "chegaram?", "Tu", "encontraste-as", "na", "estação?")),
            Sentence(91439, "Я подзвоню тобі ввечері", listOf("Eu", "vou", "ligar-te", "à", "noite")),

            // КОМУ? – me, te, lhe, nos, vos, lhes
            Sentence(79878, "Я даю тобі мій номер телефону", listOf("Eu", "dou-te", "o", "meu", "número", "de", "telefone")),
            Sentence(51369, "Ми пишемо йому щотижня", listOf("Nós", "escrevemos-lhe", "todas", "as", "semanas")),
            Sentence(88047, "Вона не відповіла мені на повідомлення", listOf("Ela", "não", "me", "respondeu", "à", "mensagem")),
            Sentence(78702, "Офіціант приніс нам меню", listOf("O", "empregado", "trouxe-nos", "o", "menu")),
            Sentence(13745, "Ви можете сказати мені, котра година? (ввічливо)", listOf("Você", "pode", "dizer-me", "que", "horas", "são?")),
            Sentence(15797, "Я показав їм місто в суботу", listOf("Eu", "mostrei-lhes", "a", "cidade", "no", "sábado")),
            Sentence(28626, "Що ти подаруєш їй на день народження?", listOf("O", "que", "lhe", "vais", "oferecer", "no", "aniversário?")),
            Sentence(45853, "Батьки не дають йому грошей", listOf("Os", "pais", "não", "lhe", "dão", "dinheiro")),

            // ЧИЙ? – meu, teu, seu, nosso, vosso, dele, dela
            Sentence(92446, "Це мій брат, а це моя сестра", listOf("Este", "é", "o", "meu", "irmão", "e", "esta", "é", "a", "minha", "irmã")),
            Sentence(10318, "Де твої ключі?", listOf("Onde", "estão", "as", "tuas", "chaves?")),
            Sentence(56366, "Їхній будинок дуже великий", listOf("A", "casa", "deles", "é", "muito", "grande")),
            Sentence(87693, "Її чоловік працює в банку", listOf("O", "marido", "dela", "trabalha", "num", "banco")),
            Sentence(55834, "Наш учитель з Порту", listOf("O", "nosso", "professor", "é", "do", "Porto")),
            Sentence(48450, "Ваша квартира близько від метро? (множина)", listOf("O", "vosso", "apartamento", "fica", "perto", "do", "metro?")),
            Sentence(15966, "Ваше замовлення готове (ввічливо)", listOf("O", "seu", "pedido", "está", "pronto")),
            Sentence(48794, "Його діти вчаться в нашій школі", listOf("Os", "filhos", "dele", "estudam", "na", "nossa", "escola")),

            // З КИМ? ДЛЯ КОГО? – comigo, contigo, para mim, para ti...
            Sentence(63653, "Ти підеш зі мною до лікаря?", listOf("Tu", "vais", "comigo", "ao", "médico?")),
            Sentence(60023, "Я не можу жити без тебе", listOf("Eu", "não", "posso", "viver", "sem", "ti")),
            Sentence(19469, "Цей подарунок для тебе", listOf("Este", "presente", "é", "para", "ti")),
            Sentence(13564, "Ми говорили про неї вчора ввечері", listOf("Nós", "falamos", "dela", "ontem", "à", "noite")),
            Sentence(67997, "Вони живуть поруч із нами (чоловіки)", listOf("Eles", "moram", "perto", "de", "nós")),
            Sentence(16148, "Можна мені піти з вами в кіно? (множина)", listOf("Posso", "ir", "convosco", "ao", "cinema?")),
            Sentence(43911, "Я думаю про тебе весь час", listOf("Eu", "penso", "em", "ti", "o", "tempo", "todo")),
            Sentence(29622, "Для мене це дуже важливо", listOf("Para", "mim", "isso", "é", "muito", "importante")),

            // ЗАЙМЕННИКИ В БАЗОВІЙ СХЕМІ
            Sentence(34748, "Ти бачив мене вчора в парку?", listOf("Tu", "viste-me", "ontem", "no", "parque?")),
            Sentence(56751, "Я не бачив його цілий тиждень", listOf("Eu", "não", "o", "vi", "a", "semana", "toda")),
            Sentence(12335, "Ми провідаємо вас наступного місяця (множина)", listOf("Nós", "vamos", "visitar-vos", "no", "próximo", "mês")),
            Sentence(71124, "Я ніколи тебе не забуду", listOf("Eu", "nunca", "te", "esquecerei")),
            Sentence(84616, "Вона не скаже тобі правди", listOf("Ela", "não", "te", "dirá", "a", "verdade")),
            Sentence(23315, "Хто тобі це сказав?", listOf("Quem", "te", "disse", "isso?")),
            Sentence(66119, "Чому ти мені не подзвонив?", listOf("Porque", "não", "me", "ligaste?")),
            Sentence(11541, "Ви допоможете нам з перекладом? (ввічливо)", listOf("Você", "vai", "ajudar-nos", "com", "a", "tradução?")),
            Sentence(50359, "Я вже все йому розповів", listOf("Eu", "já", "lhe", "contei", "tudo")),

            // ЩЕ КОГО?
            Sentence(49821, "Я кохаю тебе більше за все", listOf("Eu", "amo-te", "mais", "do", "que", "tudo")),
            Sentence(98434, "Ти мене знаєш? Я твій новий сусід", listOf("Tu", "conheces-me?", "Sou", "o", "teu", "novo", "vizinho")),
            Sentence(31265, "Я чекаю тебе біля школи", listOf("Eu", "espero-te", "à", "porta", "da", "escola")),
            Sentence(31041, "Мама кличе вас вечеряти (множина)", listOf("A", "mãe", "chama-vos", "para", "jantar")),
            Sentence(56022, "Ми запрошуємо тебе на день народження", listOf("Nós", "convidamos-te", "para", "o", "aniversário")),
            Sentence(23632, "Я не знаю його особисто", listOf("Eu", "não", "o", "conheço", "pessoalmente")),
            Sentence(91432, "Діти її обожнюють, вона дуже добра", listOf("As", "crianças", "adoram-na,", "ela", "é", "muito", "querida")),
            Sentence(32512, "Я купив хліб і з'їв його", listOf("Eu", "comprei", "o", "pão", "e", "comi-o")),
            Sentence(83377, "Де мої окуляри? Ти їх бачила?", listOf("Onde", "estão", "os", "meus", "óculos?", "Tu", "viste-os?")),
            Sentence(78878, "Вони вітають нас щоранку (чоловіки)", listOf("Eles", "cumprimentam-nos", "todas", "as", "manhãs")),
            Sentence(89124, "Ніхто нас не бачив у парку", listOf("Ninguém", "nos", "viu", "no", "parque")),
            Sentence(33995, "Я відвезу тебе додому", listOf("Eu", "levo-te", "a", "casa")),

            // ЩЕ КОМУ?
            Sentence(66708, "Я пишу тобі з Лісабона", listOf("Eu", "escrevo-te", "de", "Lisboa")),
            Sentence(19896, "Можеш позичити мені ручку?", listOf("Podes", "emprestar-me", "uma", "caneta?")),
            Sentence(39135, "Він приносить їй квіти щоп'ятниці", listOf("Ele", "traz-lhe", "flores", "todas", "as", "sextas-feiras")),
            Sentence(29361, "Скажи йому, що я запізнюся", listOf("Diz-lhe", "que", "vou", "chegar", "atrasado")),
            Sentence(81154, "Офіціант дав нам рахунок", listOf("O", "empregado", "deu-nos", "a", "conta")),
            Sentence(75222, "Учителька пояснює їм граматику", listOf("A", "professora", "explica-lhes", "a", "gramática")),
            Sentence(14650, "Що тобі подарували на Різдво?", listOf("O", "que", "te", "deram", "no", "Natal?")),
            Sentence(97202, "Я не скажу тобі секрету", listOf("Eu", "não", "te", "digo", "o", "segredo")),
            Sentence(20751, "Покажіть мені, будь ласка, де вихід (ввічливо)", listOf("Mostre-me,", "por", "favor,", "onde", "é", "a", "saída")),
            Sentence(13302, "Хто вам допомагає з дітьми? (множина)", listOf("Quem", "vos", "ajuda", "com", "as", "crianças?")),
            Sentence(34317, "Я передзвоню Вам завтра вранці (ввічливо)", listOf("Eu", "ligo-lhe", "amanhã", "de", "manhã")),
            Sentence(93068, "Він ніколи не каже мені правди", listOf("Ele", "nunca", "me", "diz", "a", "verdade")),

            // ЩЕ ЧИЙ?
            Sentence(91436, "Це твоя куртка чи моя?", listOf("Este", "casaco", "é", "teu", "ou", "meu?")),
            Sentence(72604, "Мої батьки живуть в Україні", listOf("Os", "meus", "pais", "vivem", "na", "Ucrânia")),
            Sentence(15044, "Наша квартира на другому поверсі", listOf("O", "nosso", "apartamento", "é", "no", "primeiro", "andar")),
            Sentence(38767, "Твої діти дуже виховані", listOf("Os", "teus", "filhos", "são", "muito", "educados")),
            Sentence(49274, "Де ваша машина? (множина)", listOf("Onde", "está", "o", "vosso", "carro?")),
            Sentence(77392, "Її сестра живе в Порту", listOf("A", "irmã", "dela", "mora", "no", "Porto")),
            Sentence(65572, "Їхній син вчиться в університеті", listOf("O", "filho", "deles", "estuda", "na", "universidade")),
            Sentence(85213, "Його телефон не працює", listOf("O", "telemóvel", "dele", "não", "funciona")),
            Sentence(24995, "Це Ваш паспорт? (ввічливо)", listOf("Este", "é", "o", "seu", "passaporte?")),
            Sentence(16667, "Моя робота дуже цікава", listOf("O", "meu", "trabalho", "é", "muito", "interessante")),
            Sentence(30973, "Наші друзі приїжджають у суботу", listOf("Os", "nossos", "amigos", "chegam", "no", "sábado")),
            Sentence(45320, "Ця сумка не моя, а її", listOf("Esta", "mala", "não", "é", "minha,", "é", "dela")),

            // ЩЕ З КИМ? ДЛЯ КОГО?
            Sentence(38477, "Хочеш піти зі мною в кіно?", listOf("Queres", "ir", "comigo", "ao", "cinema?")),
            Sentence(43823, "Я поговорю з тобою пізніше", listOf("Eu", "falo", "contigo", "mais", "tarde")),
            Sentence(41924, "Вона живе з нами вже рік", listOf("Ela", "mora", "connosco", "há", "um", "ano")),
            Sentence(46010, "Цей лист для Вас (ввічливо)", listOf("Esta", "carta", "é", "para", "si")),
            Sentence(99344, "Ми думаємо про вас (множина)", listOf("Nós", "pensamos", "em", "vocês")),
            Sentence(85209, "Я купив квіти для неї", listOf("Eu", "comprei", "flores", "para", "ela")),
            Sentence(42514, "Без тебе тут сумно", listOf("Sem", "ti", "isto", "é", "triste")),
            Sentence(85476, "Він працює з ними десять років", listOf("Ele", "trabalha", "com", "eles", "há", "dez", "anos")),
            Sentence(68402, "Можна з Вами поговорити хвилинку? (ввічливо)", listOf("Posso", "falar", "consigo", "um", "minuto?")),

            // ЩЕ ЗАЙМЕННИКИ В БАЗОВІЙ СХЕМІ
            Sentence(53768, "Я бачу тебе, а ти бачиш мене", listOf("Eu", "vejo-te", "e", "tu", "vês-me")),
            Sentence(85969, "Учора я бачив тебе в метро", listOf("Ontem", "eu", "vi-te", "no", "metro")),
            Sentence(82269, "Завтра я тобі допоможу", listOf("Amanhã", "eu", "vou", "ajudar-te")),
            Sentence(86323, "Ти мені не віриш?", listOf("Tu", "não", "acreditas", "em", "mim?")),
            Sentence(84295, "Я ніколи тобі не брешу", listOf("Eu", "nunca", "te", "minto")),
            Sentence(61019, "Вони не бачили нас учора (чоловіки)", listOf("Eles", "não", "nos", "viram", "ontem")),
            Sentence(68385, "Ти подзвониш мені завтра?", listOf("Tu", "vais", "ligar-me", "amanhã?")),
            Sentence(51169, "Ми вже її запросили", listOf("Nós", "já", "a", "convidamos")),
            Sentence(53689, "Хто вас запросив на вечірку? (множина)", listOf("Quem", "vos", "convidou", "para", "a", "festa?")),
            Sentence(59121, "Я не дам тобі мою машину", listOf("Eu", "não", "te", "dou", "o", "meu", "carro"))
        )
    }
}
