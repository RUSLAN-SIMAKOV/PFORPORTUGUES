package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Житло та побут: оренда, комунальні послуги, ремонт, сусіди
object Lesson21 {

    val rules = listOf(
        RuleTable(
            "Оренда",
            listOf(
                listOf("Українською", "Português"),
                listOf("орендодавець", "o senhorio"),
                listOf("орендар", "o inquilino"),
                listOf("орендна плата", "a renda"),
                listOf("застава", "a caução"),
                listOf("поручитель", "o fiador"),
                listOf("договір оренди", "o contrato de arrendamento"),
                listOf("мебльований", "mobilado"),
                listOf("студія / 1 спальня / 2 спальні", "T0 / T1 / T2")
            ),
            note = "Поверхи рахують інакше: наш перший поверх – o rés-do-chão, другий – o primeiro andar, третій – o segundo andar."
        ),
        RuleTable(
            "Побут",
            listOf(
                listOf("Українською", "Português"),
                listOf("рахунки за світло, воду, газ", "as contas da luz, da água, do gás"),
                listOf("лічильник", "o contador"),
                listOf("поломка", "a avaria"),
                listOf("сантехнік / електрик", "o canalizador / o eletricista"),
                listOf("пральна машина", "a máquina de lavar"),
                listOf("кран", "a torneira"),
                listOf("пліснява", "o bolor"),
                listOf("обігрівач", "o aquecedor"),
                listOf("утримання будинку", "o condomínio"),
                listOf("сміття", "o lixo")
            )
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // ПОШУК І ОРЕНДА
            Sentence(10064, "Я шукаю квартиру з однією спальнею в Лісабоні", listOf("Procuro", "um", "T1", "em", "Lisboa")),
            Sentence(45458, "Скільки коштує оренда на місяць?", listOf("Quanto", "é", "a", "renda", "por", "mês?")),
            Sentence(32272, "Квартира мебльована?", listOf("O", "apartamento", "é", "mobilado?")),
            Sentence(12403, "Комунальні послуги включені в оренду?", listOf("As", "despesas", "estão", "incluídas", "na", "renda?")),
            Sentence(27140, "Треба заплатити заставу за два місяці", listOf("É", "preciso", "pagar", "dois", "meses", "de", "caução")),
            Sentence(30694, "Мені потрібен поручитель, щоб орендувати?", listOf("Preciso", "de", "fiador", "para", "arrendar?")),
            Sentence(85714, "Коли можна подивитися квартиру?", listOf("Quando", "posso", "ver", "o", "apartamento?")),
            Sentence(98426, "Скільки спалень у квартирі?", listOf("Quantos", "quartos", "tem", "o", "apartamento?")),
            Sentence(64364, "Є ліфт і місце в гаражі?", listOf("Tem", "elevador", "e", "lugar", "de", "garagem?")),
            Sentence(50205, "У квартирі багато світла і є балкон", listOf("O", "apartamento", "tem", "muita", "luz", "e", "varanda")),
            Sentence(73959, "Я підпишу договір оренди на рік", listOf("Vou", "assinar", "um", "contrato", "de", "arrendamento", "por", "um", "ano")),
            Sentence(82873, "Орендодавець живе на першому поверсі", listOf("O", "senhorio", "mora", "no", "rés-do-chão")),
            Sentence(14814, "Ми живемо на третьому поверсі без ліфта", listOf("Nós", "moramos", "no", "segundo", "andar", "sem", "elevador")),

            // РАХУНКИ
            Sentence(30101, "Мені треба оплатити рахунки за світло і воду", listOf("Tenho", "de", "pagar", "as", "contas", "da", "luz", "e", "da", "água")),
            Sentence(57903, "Рахунок за газ цього місяця дуже великий", listOf("A", "conta", "do", "gás", "este", "mês", "está", "muito", "alta")),
            Sentence(55035, "Я хотів би підключити інтернет удома", listOf("Queria", "instalar", "internet", "em", "casa")),
            Sentence(76805, "Як передати показники лічильника?", listOf("Como", "envio", "a", "leitura", "do", "contador?")),
            Sentence(49705, "Світло вимкнули в усьому будинку", listOf("Falhou", "a", "luz", "no", "prédio", "todo")),
            Sentence(35282, "Уже два дні немає гарячої води", listOf("Não", "há", "água", "quente", "há", "dois", "dias")),

            // ПОЛОМКИ І РЕМОНТ
            Sentence(13661, "Пральна машина не працює", listOf("A", "máquina", "de", "lavar", "não", "funciona")),
            Sentence(57193, "На кухні капає кран", listOf("A", "torneira", "da", "cozinha", "está", "a", "pingar")),
            Sentence(65363, "Унітаз засмітився", listOf("A", "sanita", "está", "entupida")),
            Sentence(75960, "Мені терміново потрібен сантехнік", listOf("Preciso", "de", "um", "canalizador", "com", "urgência")),
            Sentence(78259, "Можете прислати електрика? (ввічливо)", listOf("Pode", "mandar", "um", "eletricista?")),
            Sentence(26543, "Коли прийде майстер?", listOf("Quando", "vem", "o", "técnico?")),
            Sentence(13275, "Хто платить за ремонт: я чи орендодавець?", listOf("Quem", "paga", "a", "reparação,", "eu", "ou", "o", "senhorio?")),
            Sentence(40274, "У ванній з'явилася пліснява", listOf("Há", "bolor", "na", "casa", "de", "banho")),
            Sentence(14186, "Узимку в квартирі дуже холодно", listOf("No", "inverno", "o", "apartamento", "é", "muito", "frio")),
            Sentence(78711, "Мені потрібен обігрівач для спальні", listOf("Preciso", "de", "um", "aquecedor", "para", "o", "quarto")),
            Sentence(22300, "Вікна погано зачиняються", listOf("As", "janelas", "não", "fecham", "bem")),

            // СУСІДИ ТА БУДИНОК
            Sentence(22882, "Сусіди зверху дуже шумлять уночі", listOf("Os", "vizinhos", "de", "cima", "fazem", "muito", "barulho", "à", "noite")),
            Sentence(87805, "Куди викидати сміття на переробку?", listOf("Onde", "ponho", "o", "lixo", "para", "reciclar?")),
            Sentence(79322, "Скло – у зелений контейнер", listOf("O", "vidro", "vai", "para", "o", "contentor", "verde")),
            Sentence(69769, "Сміття виносять після восьмої вечора", listOf("O", "lixo", "deita-se", "fora", "depois", "das", "oito", "da", "noite")),
            Sentence(85032, "Скільки ми платимо за утримання будинку?", listOf("Quanto", "pagamos", "de", "condomínio?")),
            Sentence(34058, "Збори мешканців у четвер о сьомій", listOf("A", "reunião", "de", "condomínio", "é", "na", "quinta-feira", "às", "sete")),
            Sentence(55137, "Чи можна тримати в квартирі собаку?", listOf("Posso", "ter", "um", "cão", "no", "apartamento?")),

            // ДОМАШНІ СПРАВИ
            Sentence(35428, "Я прибираю квартиру щосуботи", listOf("Eu", "limpo", "a", "casa", "todos", "os", "sábados")),
            Sentence(44088, "Ти можеш винести сміття?", listOf("Podes", "deitar", "o", "lixo", "fora?")),
            Sentence(73375, "Я перу одяг увечері, коли світло дешевше", listOf("Lavo", "a", "roupa", "à", "noite,", "quando", "a", "luz", "é", "mais", "barata")),
            Sentence(68181, "Треба купити нову лампочку", listOf("É", "preciso", "comprar", "uma", "lâmpada", "nova")),
            Sentence(85069, "Ми переїжджаємо в нову квартиру в березні", listOf("Vamos", "mudar", "de", "casa", "em", "março")),
            Sentence(63073, "Я хочу розірвати договір оренди", listOf("Quero", "rescindir", "o", "contrato", "de", "arrendamento")),
            Sentence(17586, "Орендодавець має повернути заставу", listOf("O", "senhorio", "tem", "de", "devolver", "a", "caução")),
            Sentence(62743, "Нарешті ми почуваємося тут як удома", listOf("Finalmente", "sentimo-nos", "em", "casa", "aqui")),

            // ЩЕ ОРЕНДА
            Sentence(99457, "Я шукаю кімнату в оренду", listOf("Procuro", "um", "quarto", "para", "arrendar")),
            Sentence(73353, "Скільки коштує кімната?", listOf("Quanto", "custa", "o", "quarto?")),
            Sentence(41785, "Квартира близько до метро?", listOf("O", "apartamento", "fica", "perto", "do", "metro?")),
            Sentence(17504, "Там є пральна машина?", listOf("Tem", "máquina", "de", "lavar?")),
            Sentence(98457, "Чи можна тут жити з дітьми?", listOf("Posso", "viver", "aqui", "com", "crianças?")),
            Sentence(40894, "Можна з домашніми тваринами?", listOf("Aceitam", "animais", "de", "estimação?")),
            Sentence(24772, "На скільки часу договір?", listOf("O", "contrato", "é", "por", "quanto", "tempo?")),
            Sentence(35625, "Чи можна зареєструвати тут адресу?", listOf("Posso", "registar", "a", "morada", "aqui?")),
            Sentence(53860, "Ви даєте квитанції за оренду? (ввічливо)", listOf("Passa", "recibos", "de", "renda?")),
            Sentence(39114, "Оренду платять до восьмого числа", listOf("A", "renda", "paga-se", "até", "ao", "dia", "oito")),
            Sentence(11728, "У квартирі є опалення?", listOf("O", "apartamento", "tem", "aquecimento?")),
            Sentence(99866, "Скільки приблизно коштують рахунки на місяць?", listOf("Quanto", "são", "as", "despesas", "por", "mês,", "mais", "ou", "menos?")),
            Sentence(82327, "Квартиру нещодавно відремонтували", listOf("O", "apartamento", "foi", "renovado", "recentemente")),
            Sentence(25923, "Хто живе в сусідніх квартирах?", listOf("Quem", "mora", "nos", "apartamentos", "ao", "lado?")),
            Sentence(50331, "Мені подобається ця квартира, я її беру", listOf("Gosto", "deste", "apartamento,", "fico", "com", "ele")),

            // ЩЕ РАХУНКИ
            Sentence(36389, "Як змінити постачальника електроенергії?", listOf("Como", "mudo", "de", "fornecedor", "de", "eletricidade?")),
            Sentence(81485, "Рахунок за воду приходить раз на два місяці", listOf("A", "conta", "da", "água", "chega", "de", "dois", "em", "dois", "meses")),
            Sentence(55800, "Я хотів би укласти договір на газ", listOf("Queria", "fazer", "contrato", "do", "gás")),
            Sentence(31747, "Інтернет дуже повільний", listOf("A", "internet", "está", "muito", "lenta")),
            Sentence(39610, "Роутер не працює", listOf("O", "router", "não", "funciona")),
            Sentence(24684, "Коли прийде технік з інтернету?", listOf("Quando", "vem", "o", "técnico", "da", "internet?")),
            Sentence(24425, "Мені треба оплатити рахунок у банкоматі", listOf("Tenho", "de", "pagar", "a", "conta", "no", "multibanco")),
            Sentence(12182, "Узимку ми витрачаємо забагато електрики", listOf("Gastamos", "eletricidade", "demais", "no", "inverno")),
            Sentence(90530, "Вимикай світло, коли виходиш", listOf("Apaga", "a", "luz", "quando", "sais")),
            Sentence(36027, "Я забув заплатити за газ", listOf("Esqueci-me", "de", "pagar", "o", "gás")),
            Sentence(83068, "Лічильник на сходах", listOf("O", "contador", "está", "nas", "escadas")),
            Sentence(90492, "На кухні немає світла", listOf("Não", "há", "luz", "na", "cozinha")),

            // ЩЕ ПОЛОМКИ І РЕМОНТ
            Sentence(23994, "Протікає дах", listOf("O", "telhado", "tem", "infiltrações")),
            Sentence(83705, "На стелі пляма від води", listOf("Há", "uma", "mancha", "de", "água", "no", "teto")),
            Sentence(43329, "Холодильник не охолоджує", listOf("O", "frigorífico", "não", "arrefece")),
            Sentence(46873, "Духовка не вмикається", listOf("O", "forno", "não", "liga")),
            Sentence(11989, "Двері не замикаються на ключ", listOf("A", "porta", "não", "fecha", "à", "chave")),
            Sentence(56003, "Я загубив ключі від квартири", listOf("Perdi", "as", "chaves", "de", "casa")),
            Sentence(38173, "Мені потрібен слюсар", listOf("Preciso", "de", "um", "serralheiro")),
            Sentence(81882, "Злив у душі засмічений", listOf("O", "ralo", "do", "duche", "está", "entupido")),
            Sentence(86652, "У квартирі таргани", listOf("Há", "baratas", "no", "apartamento")),
            Sentence(70196, "Можете полагодити це до п'ятниці? (ввічливо)", listOf("Pode", "arranjar", "isto", "até", "sexta-feira?")),
            Sentence(85454, "Скільки коштуватиме ремонт?", listOf("Quanto", "vai", "custar", "a", "reparação?")),
            Sentence(90333, "Я сам пофарбую стіни", listOf("Eu", "próprio", "pinto", "as", "paredes")),
            Sentence(67389, "Треба поміняти замок", listOf("É", "preciso", "mudar", "a", "fechadura")),
            Sentence(59127, "Вікно розбите", listOf("A", "janela", "está", "partida")),

            // ЩЕ СУСІДИ ТА ПОБУТ
            Sentence(72564, "Ми нові сусіди з третього поверху", listOf("Somos", "os", "novos", "vizinhos", "do", "segundo", "andar")),
            Sentence(22359, "Будь ласка, не шуміть після десятої (множина)", listOf("Por", "favor,", "não", "façam", "barulho", "depois", "das", "dez")),
            Sentence(39495, "Ліфт не працює вже тиждень", listOf("O", "elevador", "está", "avariado", "há", "uma", "semana")),
            Sentence(74808, "Хто прибирає сходи?", listOf("Quem", "limpa", "as", "escadas?")),
            Sentence(33809, "Можна залишити велосипед біля входу в будинок?", listOf("Posso", "deixar", "a", "bicicleta", "à", "entrada", "do", "prédio?")),
            Sentence(97765, "Пластик – у жовтий контейнер", listOf("O", "plástico", "vai", "para", "o", "contentor", "amarelo")),
            Sentence(90205, "Папір – у синій контейнер", listOf("O", "papel", "vai", "para", "o", "contentor", "azul")),
            Sentence(82559, "Великі речі вивозять у визначений день", listOf("Os", "monos", "são", "recolhidos", "num", "dia", "marcado")),
            Sentence(75099, "Я перу одяг щодня", listOf("Lavo", "roupa", "todos", "os", "dias")),
            Sentence(30202, "Де можна розвісити білизну?", listOf("Onde", "posso", "estender", "a", "roupa?")),
            Sentence(30745, "Я прасую сорочки в неділю", listOf("Passo", "as", "camisas", "a", "ferro", "ao", "domingo")),
            Sentence(79648, "Треба помити посуд", listOf("É", "preciso", "lavar", "a", "loiça")),
            Sentence(74726, "Ми купили нові меблі для вітальні", listOf("Nós", "compramos", "móveis", "novos", "para", "a", "sala")),
            Sentence(80067, "Вітаю з новосіллям!", listOf("Parabéns", "pela", "casa", "nova!"))
        )
    }
}
