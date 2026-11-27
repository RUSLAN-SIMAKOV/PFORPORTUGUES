package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Транспорт і місто
object Lesson20 {

    val rules = listOf(
        RuleTable(
            "Транспорт",
            listOf(
                listOf("Українською", "Português"),
                listOf("зупинка", "a paragem"),
                listOf("автобус", "o autocarro"),
                listOf("трамвай", "o elétrico"),
                listOf("потяг", "o comboio"),
                listOf("платформа", "a linha"),
                listOf("квиток", "o bilhete"),
                listOf("проїзний", "o passe"),
                listOf("поповнити картку", "carregar o cartão"),
                listOf("платна дорога", "a portagem"),
                listOf("заправка", "a bomba de gasolina"),
                listOf("водійські права", "a carta de condução")
            )
        ),
        RuleTable(
            "Як пройти?",
            listOf(
                listOf("Українською", "Português"),
                listOf("ліворуч / праворуч", "à esquerda / à direita"),
                listOf("прямо", "em frente"),
                listOf("навпроти", "em frente a"),
                listOf("поруч із", "ao lado de"),
                listOf("за", "atrás de"),
                listOf("кільце", "a rotunda"),
                listOf("перехрестя", "o cruzamento"),
                listOf("світлофор", "o semáforo")
            ),
            note = "Como chego a…? – Як дістатися до…? Onde fica…? – Де знаходиться…? Fica a 5 minutos a pé – це 5 хвилин пішки."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // ГРОМАДСЬКИЙ ТРАНСПОРТ
            Sentence(48923, "Вибачте, як дістатися до станції метро?", listOf("Desculpe,", "como", "chego", "à", "estação", "de", "metro?")),
            Sentence(29061, "Де найближча автобусна зупинка?", listOf("Onde", "fica", "a", "paragem", "de", "autocarro", "mais", "próxima?")),
            Sentence(78209, "Цей автобус їде до центру?", listOf("Este", "autocarro", "vai", "para", "o", "centro?")),
            Sentence(62238, "Скільки зупинок до вокзалу?", listOf("Quantas", "paragens", "faltam", "até", "à", "estação?")),
            Sentence(44855, "Скажіть мені, будь ласка, коли виходити (ввічливо)", listOf("Pode", "avisar-me", "quando", "tiver", "de", "sair?")),
            Sentence(26206, "Мені треба виходити на наступній", listOf("Tenho", "de", "sair", "na", "próxima")),
            Sentence(22699, "Один квиток до Порту, будь ласка", listOf("Um", "bilhete", "para", "o", "Porto,", "por", "favor")),
            Sentence(58041, "Квиток туди й назад, будь ласка", listOf("Um", "bilhete", "de", "ida", "e", "volta,", "por", "favor")),
            Sentence(29078, "З якої платформи відправляється потяг?", listOf("De", "que", "linha", "parte", "o", "comboio?")),
            Sentence(57197, "Потяг запізнюється на двадцять хвилин", listOf("O", "comboio", "está", "atrasado", "vinte", "minutos")),
            Sentence(42337, "Де можна купити проїзний на місяць?", listOf("Onde", "posso", "comprar", "o", "passe", "mensal?")),
            Sentence(41037, "Треба валідувати квиток перед поїздкою", listOf("É", "preciso", "validar", "o", "bilhete", "antes", "da", "viagem")),
            Sentence(28771, "Я хотів би поповнити транспортну картку", listOf("Queria", "carregar", "o", "cartão", "de", "transportes")),
            Sentence(70205, "Метро працює до першої ночі", listOf("O", "metro", "funciona", "até", "à", "uma", "da", "manhã")),
            Sentence(58914, "У трамваї двадцять вісім завжди багато туристів", listOf("No", "elétrico", "vinte", "e", "oito", "há", "sempre", "muitos", "turistas")),
            Sentence(68998, "Ми попливемо на поромі на інший берег річки", listOf("Vamos", "de", "barco", "para", "o", "outro", "lado", "do", "rio")),

            // ЯК ПРОЙТИ
            Sentence(33018, "Ідіть прямо, а потім поверніть ліворуч (ввічливо)", listOf("Siga", "em", "frente", "e", "depois", "vire", "à", "esquerda")),
            Sentence(21661, "Аптека праворуч, поруч із банком", listOf("A", "farmácia", "fica", "à", "direita,", "ao", "lado", "do", "banco")),
            Sentence(53317, "Музей навпроти парку", listOf("O", "museu", "fica", "em", "frente", "ao", "parque")),
            Sentence(99176, "Пошта за церквою", listOf("Os", "correios", "ficam", "atrás", "da", "igreja")),
            Sentence(73703, "На кільці з'їжджайте на другому виїзді (ввічливо)", listOf("Na", "rotunda,", "saia", "na", "segunda", "saída")),
            Sentence(90127, "Це далеко? Можна дійти пішки?", listOf("É", "longe?", "Posso", "ir", "a", "pé?")),
            Sentence(58320, "Це п'ять хвилин пішки звідси", listOf("Fica", "a", "cinco", "minutos", "a", "pé", "daqui")),
            Sentence(13957, "Я заблукав, можете мені допомогти? (ввічливо)", listOf("Estou", "perdido,", "pode", "ajudar-me?")),
            Sentence(68938, "Можете показати на мапі? (ввічливо)", listOf("Pode", "mostrar-me", "no", "mapa?")),
            Sentence(60617, "Перейдіть вулицю на світлофорі (ввічливо)", listOf("Atravesse", "a", "rua", "no", "semáforo")),
            Sentence(30502, "На перехресті поверніть праворуч (ввічливо)", listOf("No", "cruzamento,", "vire", "à", "direita")),

            // ТАКСІ ТА МАШИНА
            Sentence(74596, "Можете викликати таксі? (ввічливо)", listOf("Pode", "chamar", "um", "táxi?")),
            Sentence(30214, "До аеропорту, будь ласка", listOf("Para", "o", "aeroporto,", "por", "favor")),
            Sentence(55697, "Скільки коштує поїздка до центру?", listOf("Quanto", "custa", "a", "viagem", "até", "ao", "centro?")),
            Sentence(54109, "Зупиніть тут, будь ласка (ввічливо)", listOf("Pare", "aqui,", "por", "favor")),
            Sentence(12978, "Я хотів би орендувати машину на тиждень", listOf("Queria", "alugar", "um", "carro", "por", "uma", "semana")),
            Sentence(42430, "Де тут можна припаркуватися?", listOf("Onde", "posso", "estacionar", "aqui?")),
            Sentence(16934, "Паркування платне з дев'ятої до сьомої", listOf("O", "estacionamento", "é", "pago", "das", "nove", "às", "sete")),
            Sentence(68653, "На цій дорозі є платні ділянки", listOf("Esta", "estrada", "tem", "portagens")),
            Sentence(73582, "Де найближча заправка?", listOf("Onde", "fica", "a", "bomba", "de", "gasolina", "mais", "próxima?")),
            Sentence(40931, "Повний бак дизелю, будь ласка (ввічливо)", listOf("Encha", "o", "depósito", "de", "gasóleo,", "por", "favor")),
            Sentence(80905, "Мені треба обміняти українські права на португальські", listOf("Preciso", "de", "trocar", "a", "carta", "de", "condução", "ucraniana", "pela", "portuguesa")),
            Sentence(88797, "Тут зранку великі затори", listOf("Aqui", "há", "muito", "trânsito", "de", "manhã")),

            // МІСТО
            Sentence(52231, "Тут поблизу є пошта?", listOf("Há", "correios", "aqui", "perto?")),
            Sentence(27428, "Біля мого дому є великий парк", listOf("Perto", "da", "minha", "casa", "há", "um", "grande", "parque")),
            Sentence(77049, "Пляж за двадцять хвилин потягом від Лісабона", listOf("A", "praia", "fica", "a", "vinte", "minutos", "de", "comboio", "de", "Lisboa")),
            Sentence(62495, "Старе місто дуже гарне, але там багато підйомів", listOf("A", "zona", "antiga", "é", "muito", "bonita,", "mas", "tem", "muitas", "subidas")),
            Sentence(49739, "Я їжджу на роботу на велосипеді", listOf("Vou", "para", "o", "trabalho", "de", "bicicleta")),
            Sentence(33493, "Ми запізнилися на останній потяг", listOf("Perdemos", "o", "último", "comboio")),

            // ЩЕ ГРОМАДСЬКИЙ ТРАНСПОРТ
            Sentence(12719, "Як часто ходить цей автобус?", listOf("De", "quanto", "em", "quanto", "tempo", "passa", "este", "autocarro?")),
            Sentence(84887, "Останній автобус о пів на першу ночі", listOf("O", "último", "autocarro", "é", "à", "meia-noite", "e", "meia")),
            Sentence(31559, "Цей потяг зупиняється в Сінтрі?", listOf("Este", "comboio", "para", "em", "Sintra?")),
            Sentence(63884, "Мені треба робити пересадку?", listOf("Tenho", "de", "mudar", "de", "comboio?")),
            Sentence(54089, "Де пересадка на синю лінію?", listOf("Onde", "se", "muda", "para", "a", "linha", "azul?")),
            Sentence(71238, "Скільки коштує студентський проїзний?", listOf("Quanto", "custa", "o", "passe", "de", "estudante?")),
            Sentence(11954, "Діти до чотирьох років їздять безкоштовно", listOf("As", "crianças", "até", "aos", "quatro", "anos", "não", "pagam")),
            Sentence(27889, "Я загубив транспортну картку", listOf("Perdi", "o", "cartão", "de", "transportes")),
            Sentence(12797, "Потяг скасували через страйк", listOf("O", "comboio", "foi", "cancelado", "por", "causa", "da", "greve")),
            Sentence(46736, "Сьогодні в метро страйк", listOf("Hoje", "há", "greve", "no", "metro")),
            Sentence(40194, "Цей автобус їде до аеропорту?", listOf("Este", "autocarro", "vai", "para", "o", "aeroporto?")),
            Sentence(91741, "Де купити квиток на автобус до Фару?", listOf("Onde", "compro", "o", "bilhete", "de", "autocarro", "para", "Faro?")),
            Sentence(45284, "Це місце вільне?", listOf("Este", "lugar", "está", "livre?")),
            Sentence(94108, "Перепрошую, це моє місце", listOf("Desculpe,", "este", "lugar", "é", "meu")),
            Sentence(69148, "Наступна зупинка – Росіу", listOf("A", "próxima", "paragem", "é", "o", "Rossio")),
            Sentence(91079, "Потяг прибуває на третю платформу", listOf("O", "comboio", "chega", "à", "linha", "três")),
            Sentence(97018, "Я їжджу на роботу на метро", listOf("Vou", "para", "o", "trabalho", "de", "metro")),
            Sentence(56247, "Скільки їхати до центру?", listOf("Quanto", "tempo", "demora", "até", "ao", "centro?")),

            // ЩЕ ЯК ПРОЙТИ
            Sentence(16069, "Як дійти до площі Комерсіу?", listOf("Como", "chego", "à", "Praça", "do", "Comércio?")),
            Sentence(15873, "Ідіть цією вулицею до кінця (ввічливо)", listOf("Siga", "por", "esta", "rua", "até", "ao", "fim")),
            Sentence(80228, "Це друга вулиця праворуч", listOf("É", "a", "segunda", "rua", "à", "direita")),
            Sentence(97679, "Це на розі, поруч із кафе", listOf("Fica", "na", "esquina,", "ao", "lado", "do", "café")),
            Sentence(12570, "Перейдіть міст і поверніть ліворуч (ввічливо)", listOf("Atravesse", "a", "ponte", "e", "vire", "à", "esquerda")),
            Sentence(55028, "Спустіться до річки (ввічливо)", listOf("Desça", "até", "ao", "rio")),
            Sentence(28352, "Підніміться сходами до замку (ввічливо)", listOf("Suba", "as", "escadas", "até", "ao", "castelo")),
            Sentence(29416, "Банк між аптекою і пекарнею", listOf("O", "banco", "fica", "entre", "a", "farmácia", "e", "a", "padaria")),
            Sentence(39722, "Вокзал біля метро", listOf("A", "estação", "fica", "ao", "pé", "do", "metro")),
            Sentence(43048, "Скільки кілометрів до Коїмбри?", listOf("Quantos", "quilómetros", "são", "até", "Coimbra?")),
            Sentence(99228, "Я шукаю цю адресу, можете допомогти? (ввічливо)", listOf("Procuro", "esta", "morada,", "pode", "ajudar-me?")),
            Sentence(96233, "Ви йдете не в той бік (ввічливо)", listOf("Está", "a", "ir", "no", "sentido", "errado")),
            Sentence(79195, "Поверніться назад і йдіть прямо (ввічливо)", listOf("Volte", "para", "trás", "e", "siga", "em", "frente")),
            Sentence(21945, "Вхід з іншого боку будинку", listOf("A", "entrada", "é", "do", "outro", "lado", "do", "prédio")),

            // ЩЕ ТАКСІ ТА МАШИНА
            Sentence(85925, "Скільки коштує таксі до вокзалу?", listOf("Quanto", "custa", "um", "táxi", "até", "à", "estação?")),
            Sentence(14725, "У таксі можна заплатити карткою?", listOf("Posso", "pagar", "com", "cartão", "no", "táxi?")),
            Sentence(63599, "Відкрийте багажник, будь ласка (ввічливо)", listOf("Pode", "abrir", "a", "mala,", "por", "favor?")),
            Sentence(59008, "Я поспішаю, можна швидше? (ввічливо)", listOf("Estou", "com", "pressa,", "pode", "ir", "mais", "depressa?")),
            Sentence(91687, "Мені потрібна машина з автоматичною коробкою", listOf("Preciso", "de", "um", "carro", "automático")),
            Sentence(64054, "Страховка включена?", listOf("O", "seguro", "está", "incluído?")),
            Sentence(17288, "Де повернути машину?", listOf("Onde", "devolvo", "o", "carro?")),
            Sentence(67654, "У мене пробите колесо", listOf("Tenho", "um", "pneu", "furado")),
            Sentence(35127, "Машина не заводиться", listOf("O", "carro", "não", "pega")),
            Sentence(30693, "Я отримав штраф за паркування", listOf("Levei", "uma", "multa", "de", "estacionamento")),
            Sentence(69926, "Тут обмеження швидкості – п'ятдесят", listOf("Aqui", "o", "limite", "de", "velocidade", "é", "cinquenta")),
            Sentence(14540, "Як платити за платні дороги?", listOf("Como", "se", "pagam", "as", "portagens?")),
            Sentence(69561, "Я складатиму на права в Португалії", listOf("Vou", "tirar", "a", "carta", "em", "Portugal")),

            // ЩЕ МІСТО
            Sentence(61797, "Де найближча трамвайна зупинка?", listOf("Onde", "fica", "a", "paragem", "do", "elétrico", "mais", "próxima?")),
            Sentence(96520, "О котрій відкривається музей?", listOf("A", "que", "horas", "abre", "o", "museu?")),
            Sentence(31639, "У неділю вхід до музею безкоштовний", listOf("A", "entrada", "no", "museu", "é", "gratuita", "ao", "domingo")),
            Sentence(42176, "Де туристичний офіс?", listOf("Onde", "é", "o", "posto", "de", "turismo?")),
            Sentence(46410, "Можна взяти мапу міста?", listOf("Posso", "levar", "um", "mapa", "da", "cidade?")),
            Sentence(80864, "Ця вулиця дуже крута", listOf("Esta", "rua", "é", "muito", "íngreme")),
            Sentence(14990, "Набережна гарна надвечір", listOf("A", "marginal", "é", "bonita", "ao", "fim", "da", "tarde")),
            Sentence(28217, "Біля мого дому відкрили новий супермаркет", listOf("Abriram", "um", "supermercado", "novo", "perto", "da", "minha", "casa")),
            Sentence(51860, "У центрі важко знайти паркування", listOf("No", "centro", "é", "difícil", "encontrar", "estacionamento")),
            Sentence(58763, "Я люблю гуляти старим містом", listOf("Gosto", "de", "passear", "pela", "zona", "antiga"))
        )
    }
}
