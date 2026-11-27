package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Модальні дієслова + інфінітив у базовій схемі
object Lesson9 {

    val rules = listOf(
        RuleTable(
            "Модальні дієслова (форма eu)",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("могти\nPODER", "pude", "posso", "poderei"),
                listOf("хотіти\nQUERER", "quis", "quero", "vou querer"),
                listOf("знати, вміти\nSABER", "soube", "sei", "saberei"),
                listOf("потребувати\nPRECISAR DE", "precisei de", "preciso de", "precisarei de"),
                listOf("мусити\nTER DE", "tive de", "tenho de", "terei de")
            ),
            note = "Після модального дієслова – інфінітив: posso ajudar, quero comer, tenho de ir. " +
                "Soube (минулий від SABER) означає «дізнався»."
        ),
        RuleTable(
            "PODER і QUERER – теперішній час",
            listOf(
                listOf("", "PODER", "QUERER"),
                listOf("eu", "posso", "quero"),
                listOf("tu", "podes", "queres"),
                listOf("você, ele, ela", "pode", "quer"),
                listOf("nós", "podemos", "queremos"),
                listOf("vocês, eles, elas", "podem", "querem")
            ),
            note = "У кафе кажуть: «Eu vou querer um café» – «Я візьму каву»."
        ),
        RuleTable(
            "Ще корисні дієслова + інфінітив",
            listOf(
                listOf("Дієслово", "Значення", "Приклад"),
                listOf("DEVER", "повинен; мабуть", "Deves descansar. Deve ser caro."),
                listOf("CONSEGUIR", "змогти, вдатися", "Não consigo dormir."),
                listOf("COSTUMAR", "зазвичай, мати звичку", "Costumo beber café."),
                listOf("ACABAR DE", "щойно", "Acabei de chegar."),
                listOf("DEIXAR", "дозволяти; залишати", "Deixa-me pensar."),
                listOf("DEIXAR DE", "перестати", "Deixei de fumar.")
            ),
            note = "Можна / не можна (загалом): pode-se, não se pode – Aqui não se pode estacionar."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // PODER – могти
            Sentence(58033, "Я можу допомогти тобі завтра", listOf("Eu", "posso", "ajudar-te", "amanhã")),
            Sentence(49661, "Ви можете говорити повільніше? (ввічливо)", listOf("Você", "pode", "falar", "mais", "devagar?")),
            Sentence(37626, "Він не може прийти сьогодні", listOf("Ele", "não", "pode", "vir", "hoje")),
            Sentence(13016, "Нарешті я зміг відпочити", listOf("Finalmente", "eu", "pude", "descansar")),
            Sentence(90764, "Ти зміг поговорити з лікарем?", listOf("Tu", "pudeste", "falar", "com", "o", "médico?")),
            Sentence(37723, "Вони не змогли прийти на вечірку (жінки)", listOf("Elas", "não", "puderam", "vir", "à", "festa")),
            Sentence(15893, "Завтра ти зможеш відпочити", listOf("Amanhã", "tu", "poderás", "descansar")),
            Sentence(68636, "Ви зможете прийти о дев'ятій? (множина)", listOf("Vocês", "poderão", "vir", "às", "nove?")),
            Sentence(69921, "Я не зможу працювати в суботу", listOf("Eu", "não", "poderei", "trabalhar", "no", "sábado")),

            // QUERER – хотіти
            Sentence(20488, "Я хочу каву з молоком, будь ласка", listOf("Eu", "quero", "um", "café", "com", "leite,", "por", "favor")),
            Sentence(55625, "Ти хочеш піти з нами на пляж?", listOf("Tu", "queres", "ir", "connosco", "à", "praia?")),
            Sentence(40865, "Діти не хочуть спати", listOf("As", "crianças", "não", "querem", "dormir")),
            Sentence(28066, "Ми захотіли залишитися ще на тиждень", listOf("Nós", "quisemos", "ficar", "mais", "uma", "semana")),
            Sentence(94160, "Ви захотіли подивитися квартиру? (ввічливо)", listOf("Você", "quis", "ver", "o", "apartamento?")),
            Sentence(55583, "Вона не захотіла їсти суп", listOf("Ela", "não", "quis", "comer", "a", "sopa")),
            Sentence(54029, "Я візьму рибу, будь ласка", listOf("Eu", "vou", "querer", "o", "peixe,", "por", "favor")),
            Sentence(95676, "Ви будете десерт? (множина)", listOf("Vocês", "vão", "querer", "sobremesa?")),
            Sentence(95735, "Він не захоче чекати так довго", listOf("Ele", "não", "vai", "querer", "esperar", "tanto", "tempo")),

            // SABER – знати, вміти
            Sentence(31969, "Я знаю, де живе вчитель", listOf("Eu", "sei", "onde", "mora", "o", "professor")),
            Sentence(77464, "Ти вмієш плавати в морі?", listOf("Tu", "sabes", "nadar", "no", "mar?")),
            Sentence(44111, "Вона не знає мого номера", listOf("Ela", "não", "sabe", "o", "meu", "número")),
            Sentence(54353, "Учора ми дізналися новину", listOf("Ontem", "nós", "soubemos", "a", "notícia")),
            Sentence(88082, "Ти дізнався результати іспиту?", listOf("Tu", "soubeste", "os", "resultados", "do", "exame?")),
            Sentence(40744, "Вони так і не дізналися правди (чоловіки)", listOf("Eles", "não", "souberam", "a", "verdade")),
            Sentence(87482, "Завтра ми дізнаємося результати", listOf("Amanhã", "nós", "saberemos", "os", "resultados")),
            Sentence(38869, "Ти знатимеш відповідь до п'ятниці?", listOf("Tu", "saberás", "a", "resposta", "até", "sexta-feira?")),
            Sentence(66107, "Батьки не знатимуть про це", listOf("Os", "pais", "não", "saberão", "disso")),

            // PRECISAR DE – потребувати
            Sentence(55018, "Мені потрібна твоя допомога", listOf("Eu", "preciso", "da", "tua", "ajuda")),
            Sentence(63045, "Вам потрібен пакет? (ввічливо)", listOf("Você", "precisa", "de", "saco?")),
            Sentence(83977, "Нам не потрібна машина в Лісабоні", listOf("Nós", "não", "precisamos", "de", "carro", "em", "Lisboa")),
            Sentence(39727, "Учора мені був потрібен лікар", listOf("Ontem", "eu", "precisei", "de", "um", "médico")),
            Sentence(23023, "Тобі були потрібні гроші?", listOf("Tu", "precisaste", "de", "dinheiro?")),
            Sentence(49159, "Їм не потрібна була допомога (чоловіки)", listOf("Eles", "não", "precisaram", "de", "ajuda")),
            Sentence(40935, "Завтра тобі знадобиться парасолька", listOf("Amanhã", "tu", "precisarás", "de", "um", "guarda-chuva")),
            Sentence(23541, "Вам знадобиться перекладач? (множина)", listOf("Vocês", "precisarão", "de", "um", "tradutor?")),
            Sentence(23910, "Мені не знадобиться твоя допомога", listOf("Eu", "não", "precisarei", "da", "tua", "ajuda")),

            // TER DE – мусити
            Sentence(29890, "Я мушу йти на роботу о сьомій", listOf("Eu", "tenho", "de", "ir", "para", "o", "trabalho", "às", "sete")),
            Sentence(85934, "Ти мусиш працювати сьогодні?", listOf("Tu", "tens", "de", "trabalhar", "hoje?")),
            Sentence(21881, "Вам не треба платити за дітей (множина)", listOf("Vocês", "não", "têm", "de", "pagar", "pelas", "crianças")),
            Sentence(32552, "Учора ми мусили чекати дві години", listOf("Ontem", "nós", "tivemos", "de", "esperar", "duas", "horas")),
            Sentence(80394, "Вам довелося показати паспорт? (ввічливо)", listOf("Você", "teve", "de", "mostrar", "o", "passaporte?")),
            Sentence(98688, "Їй не довелося платити за квиток", listOf("Ela", "não", "teve", "de", "pagar", "o", "bilhete")),
            Sentence(54601, "Завтра я муситиму прокинутися рано", listOf("Amanhã", "eu", "terei", "de", "acordar", "cedo")),
            Sentence(86551, "Нам доведеться змінити плани?", listOf("Nós", "teremos", "de", "mudar", "os", "planos?")),
            Sentence(54463, "Вони не муситимуть працювати в суботу (жінки)", listOf("Elas", "não", "terão", "de", "trabalhar", "no", "sábado")),

            // DEVER – повинен; мабуть
            Sentence(83863, "Ти повинен більше відпочивати", listOf("Tu", "deves", "descansar", "mais")),
            Sentence(47220, "Я повинен заплатити зараз чи пізніше?", listOf("Eu", "devo", "pagar", "agora", "ou", "mais", "tarde?")),
            Sentence(44645, "Ви не повинні тут палити (множина)", listOf("Vocês", "não", "devem", "fumar", "aqui")),
            Sentence(90933, "Діти повинні спати вісім годин", listOf("As", "crianças", "devem", "dormir", "oito", "horas")),
            Sentence(18814, "Ми повинні допомагати сусідам", listOf("Nós", "devemos", "ajudar", "os", "vizinhos")),
            Sentence(72444, "Вона, мабуть, удома", listOf("Ela", "deve", "estar", "em", "casa")),
            Sentence(42683, "Це, мабуть, дорого", listOf("Isso", "deve", "ser", "caro")),
            Sentence(75641, "Вам не варто через це хвилюватися (ввічливо)", listOf("Não", "deve", "preocupar-se", "com", "isso")),
            Sentence(33898, "Скільки я Вам винен за ремонт? (ввічливо)", listOf("Quanto", "lhe", "devo", "pela", "reparação?")),

            // CONSEGUIR – змогти, вдатися
            Sentence(50374, "Я не можу відчинити двері", listOf("Eu", "não", "consigo", "abrir", "a", "porta")),
            Sentence(99113, "Ти можеш це прочитати?", listOf("Tu", "consegues", "ler", "isto?")),
            Sentence(51433, "Вона вже може говорити португальською", listOf("Ela", "já", "consegue", "falar", "português")),
            Sentence(47962, "Нарешті ми знайшли квартиру", listOf("Finalmente", "conseguimos", "encontrar", "um", "apartamento")),
            Sentence(85142, "Тобі вдалося купити квитки?", listOf("Tu", "conseguiste", "comprar", "os", "bilhetes?")),
            Sentence(93278, "Вони не змогли знайти паркування (чоловіки)", listOf("Eles", "não", "conseguiram", "encontrar", "estacionamento")),
            Sentence(52969, "Я не можу заснути вночі", listOf("Eu", "não", "consigo", "dormir", "à", "noite")),
            Sentence(23202, "Ти зможеш прийти о восьмій?", listOf("Tu", "vais", "conseguir", "vir", "às", "oito?")),
            Sentence(16568, "Ми не встигнемо на потяг", listOf("Nós", "não", "vamos", "conseguir", "apanhar", "o", "comboio")),

            // COSTUMAR – зазвичай, мати звичку
            Sentence(86747, "Я зазвичай п'ю каву о десятій", listOf("Eu", "costumo", "beber", "café", "às", "dez")),
            Sentence(21100, "Ти зазвичай обідаєш удома?", listOf("Tu", "costumas", "almoçar", "em", "casa?")),
            Sentence(97467, "Він зазвичай не працює в неділю", listOf("Ele", "não", "costuma", "trabalhar", "ao", "domingo")),
            Sentence(13903, "Ми зазвичай гуляємо після вечері", listOf("Nós", "costumamos", "passear", "depois", "do", "jantar")),
            Sentence(24515, "Ви зазвичай їздите на роботу автобусом? (множина)", listOf("Vocês", "costumam", "ir", "para", "o", "trabalho", "de", "autocarro?")),
            Sentence(96864, "Вони зазвичай вечеряють пізно (жінки)", listOf("Elas", "costumam", "jantar", "tarde")),
            Sentence(92011, "У Португалії зазвичай вечеряють о восьмій", listOf("Em", "Portugal", "costuma-se", "jantar", "às", "oito")),
            Sentence(72710, "Раніше я зазвичай вставав рано", listOf("Antes", "eu", "costumava", "levantar-me", "cedo")),
            Sentence(29916, "Я зазвичай не дивлюся телевізор", listOf("Eu", "não", "costumo", "ver", "televisão")),

            // ACABAR DE – щойно
            Sentence(73722, "Я щойно прийшов додому", listOf("Eu", "acabei", "de", "chegar", "a", "casa")),
            Sentence(21088, "Ти щойно поїв?", listOf("Tu", "acabaste", "de", "comer?")),
            Sentence(36699, "Вона щойно вийшла", listOf("Ela", "acabou", "de", "sair")),
            Sentence(58499, "Ми щойно отримали новину", listOf("Nós", "acabamos", "de", "receber", "a", "notícia")),
            Sentence(67868, "Потяг щойно поїхав", listOf("O", "comboio", "acabou", "de", "partir")),
            Sentence(75818, "Вони щойно переїхали (чоловіки)", listOf("Eles", "acabaram", "de", "mudar", "de", "casa")),
            Sentence(88001, "Я щойно прокинувся, подзвоню пізніше", listOf("Acabei", "de", "acordar,", "ligo", "mais", "tarde")),
            Sentence(60458, "Ви щойно приїхали з України? (ввічливо)", listOf("Você", "acabou", "de", "chegar", "da", "Ucrânia?")),
            Sentence(27910, "Лікар щойно подзвонив", listOf("O", "médico", "acabou", "de", "ligar")),

            // DEIXAR – дозволяти, залишати
            Sentence(27842, "Батьки не дозволяють мені виходити вночі", listOf("Os", "pais", "não", "me", "deixam", "sair", "à", "noite")),
            Sentence(23119, "Дай мені хвилинку подумати", listOf("Deixa-me", "pensar", "um", "minuto")),
            Sentence(85270, "Я залишив ключі вдома", listOf("Eu", "deixei", "as", "chaves", "em", "casa")),
            Sentence(87961, "Залиште повідомлення, будь ласка (ввічливо)", listOf("Deixe", "uma", "mensagem,", "por", "favor")),
            Sentence(60391, "Вона дозволяє дітям гратися на вулиці", listOf("Ela", "deixa", "as", "crianças", "brincar", "na", "rua")),
            Sentence(33039, "Ти можеш залишити машину тут", listOf("Podes", "deixar", "o", "carro", "aqui")),
            Sentence(21184, "Ми кинули палити", listOf("Nós", "deixamos", "de", "fumar")),
            Sentence(10572, "Він перестав пити каву", listOf("Ele", "deixou", "de", "beber", "café")),
            Sentence(93211, "Не залишай мене самого!", listOf("Não", "me", "deixes", "sozinho!")),

            // У ЖИТТІ
            Sentence(25098, "Тут можна фотографувати?", listOf("Pode-se", "tirar", "fotografias", "aqui?")),
            Sentence(93325, "Тут не можна паркуватися", listOf("Aqui", "não", "se", "pode", "estacionar")),
            Sentence(86687, "Мені треба йти, вже пізно", listOf("Tenho", "de", "ir,", "já", "é", "tarde")),
            Sentence(96191, "Хочеш кави чи чаю?", listOf("Queres", "café", "ou", "chá?")),
            Sentence(47908, "Я не знаю, що робити", listOf("Eu", "não", "sei", "o", "que", "fazer")),
            Sentence(76967, "Ви вмієте водити вантажівку? (ввічливо)", listOf("Você", "sabe", "conduzir", "um", "camião?")),
            Sentence(46826, "Мені не потрібна допомога, дякую (жінка)", listOf("Não", "preciso", "de", "ajuda,", "obrigada")),
            Sentence(46912, "Ми хотіли б поговорити з директором", listOf("Nós", "queríamos", "falar", "com", "o", "diretor")),
            Sentence(98068, "Можете дати мені склянку води? (ввічливо)", listOf("Pode", "dar-me", "um", "copo", "de", "água?")),
            Sentence(63516, "Ти обов'язково маєш скуштувати паштел де ната", listOf("Tu", "tens", "de", "provar", "o", "pastel", "de", "nata"))
        )
    }
}
