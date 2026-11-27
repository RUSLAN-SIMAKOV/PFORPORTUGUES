package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Кафе, ресторан і магазин
object Lesson19 {

    val rules = listOf(
        RuleTable(
            "Кафе і ресторан",
            listOf(
                listOf("Português", "Українською"),
                listOf("uma bica", "маленька чорна кава (еспресо)"),
                listOf("um galão", "кава з молоком у склянці"),
                listOf("uma meia de leite", "кава з молоком у чашці"),
                listOf("uma tosta mista", "гарячий бутерброд з шинкою і сиром"),
                listOf("um pastel de nata", "тістечко із заварним кремом"),
                listOf("a esplanada", "тераса"),
                listOf("a ementa", "меню"),
                listOf("o prato do dia", "страва дня"),
                listOf("a conta", "рахунок"),
                listOf("a gorjeta", "чайові")
            ),
            note = "Ввічливе замовлення: Queria… / Vou querer… / Pode trazer…?"
        ),
        RuleTable(
            "Магазин",
            listOf(
                listOf("Português", "Українською"),
                listOf("a padaria", "пекарня"),
                listOf("o talho", "м'ясна крамниця"),
                listOf("a peixaria", "рибна крамниця"),
                listOf("o tamanho", "розмір"),
                listOf("o provador", "примірочна"),
                listOf("os saldos", "розпродаж"),
                listOf("o talão", "чек"),
                listOf("fatura com contribuinte", "чек з податковим номером (NIF)")
            )
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // КАФЕ
            Sentence(64472, "Одне еспресо й одне тістечко паштел де ната, будь ласка", listOf("Uma", "bica", "e", "um", "pastel", "de", "nata,", "por", "favor")),
            Sentence(81591, "Я хотів би каву з молоком у склянці, будь ласка", listOf("Queria", "um", "galão,", "por", "favor")),
            Sentence(98385, "Гарячий бутерброд з шинкою і сиром, будь ласка", listOf("Uma", "tosta", "mista,", "por", "favor")),
            Sentence(90498, "Скільки з мене за все разом?", listOf("Quanto", "é", "tudo", "junto?")),
            Sentence(94355, "Можна заплатити карткою?", listOf("Posso", "pagar", "com", "cartão?")),
            Sentence(89860, "Вам чек з податковим номером? (ввічливо)", listOf("Quer", "fatura", "com", "contribuinte?")),
            Sentence(99735, "Так, ось мій податковий номер", listOf("Sim,", "aqui", "está", "o", "meu", "número", "de", "contribuinte")),
            Sentence(40401, "У Вас є вільний столик на терасі? (ввічливо)", listOf("Tem", "uma", "mesa", "livre", "na", "esplanada?")),

            // РЕСТОРАН
            Sentence(99923, "Я забронював столик на ім'я Петренко", listOf("Reservei", "uma", "mesa", "em", "nome", "de", "Petrenko")),
            Sentence(77154, "Можна меню, будь ласка?", listOf("Pode", "trazer", "a", "ementa,", "por", "favor?")),
            Sentence(58213, "Яка сьогодні страва дня?", listOf("Qual", "é", "o", "prato", "do", "dia?")),
            Sentence(73502, "Що Ви мені порадите? (ввічливо)", listOf("O", "que", "me", "aconselha?")),
            Sentence(43177, "Я візьму тріску з картоплею", listOf("Vou", "querer", "bacalhau", "com", "batatas")),
            Sentence(98954, "Мені смажені сардини", listOf("Para", "mim,", "sardinhas", "assadas")),
            Sentence(85192, "Без цибулі, будь ласка, у мене алергія (жінка)", listOf("Sem", "cebola,", "por", "favor,", "sou", "alérgica")),
            Sentence(77790, "У Вас є вегетаріанська страва? (ввічливо)", listOf("Tem", "algum", "prato", "vegetariano?")),
            Sentence(82938, "Пляшку води без газу, будь ласка", listOf("Uma", "garrafa", "de", "água", "sem", "gás,", "por", "favor")),
            Sentence(73816, "Келих червоного вина для мене", listOf("Um", "copo", "de", "vinho", "tinto", "para", "mim")),
            Sentence(10426, "Можна ще хліба?", listOf("Pode", "trazer", "mais", "pão?")),
            Sentence(85060, "Було дуже смачно, дякую (чоловік)", listOf("Estava", "muito", "bom,", "obrigado")),
            Sentence(97458, "Рахунок, будь ласка", listOf("A", "conta,", "por", "favor")),
            Sentence(42612, "У рахунку помилка", listOf("Há", "um", "erro", "na", "conta")),
            Sentence(25121, "Чайові включені?", listOf("A", "gorjeta", "está", "incluída?")),
            Sentence(82501, "Можна забрати решту з собою?", listOf("Posso", "levar", "o", "resto", "para", "casa?")),

            // МАГАЗИН І РИНОК
            Sentence(75780, "Де можна купити свіжу рибу?", listOf("Onde", "posso", "comprar", "peixe", "fresco?")),
            Sentence(37928, "Пів кіло фаршу, будь ласка", listOf("Meio", "quilo", "de", "carne", "picada,", "por", "favor")),
            Sentence(91148, "Я хотів би десяток яєць", listOf("Queria", "uma", "dúzia", "de", "ovos")),
            Sentence(70700, "Цей хліб свіжий?", listOf("Este", "pão", "é", "fresco?")),
            Sentence(92752, "Де молочні продукти?", listOf("Onde", "ficam", "os", "lacticínios?")),
            Sentence(64296, "Мені потрібен пакет", listOf("Preciso", "de", "um", "saco")),
            Sentence(39483, "Можна приміряти цю сорочку?", listOf("Posso", "experimentar", "esta", "camisa?")),
            Sentence(55135, "Де примірочна?", listOf("Onde", "é", "o", "provador?")),
            Sentence(37351, "У Вас є це в розмірі M? (ввічливо)", listOf("Tem", "isto", "no", "tamanho", "M?")),
            Sentence(34743, "Це завелике, мені потрібен менший розмір", listOf("É", "grande", "demais,", "preciso", "de", "um", "tamanho", "mais", "pequeno")),
            Sentence(93779, "Ці черевики дуже зручні", listOf("Estes", "sapatos", "são", "muito", "confortáveis")),
            Sentence(41637, "Скільки коштують ці джинси?", listOf("Quanto", "custam", "estas", "calças", "de", "ganga?")),
            Sentence(90485, "Ці речі зі знижкою?", listOf("Estas", "peças", "estão", "em", "saldo?")),
            Sentence(38614, "Я просто дивлюся, дякую (чоловік)", listOf("Estou", "só", "a", "ver,", "obrigado")),
            Sentence(70448, "Можна обміняти, якщо не підійде?", listOf("Posso", "trocar", "se", "não", "servir?")),
            Sentence(74731, "Мені потрібен чек для обміну", listOf("Preciso", "do", "talão", "para", "a", "troca")),
            Sentence(52955, "Можете запакувати як подарунок? (ввічливо)", listOf("Pode", "embrulhar", "para", "presente,", "por", "favor?")),
            Sentence(30413, "О котрій зачиняється супермаркет?", listOf("A", "que", "horas", "fecha", "o", "supermercado?")),
            Sentence(45486, "Я шукаю аптеку або супермаркет поблизу", listOf("Procuro", "uma", "farmácia", "ou", "um", "supermercado", "aqui", "perto")),
            Sentence(27546, "Тут приймають тільки готівку?", listOf("Aqui", "só", "aceitam", "dinheiro?")),
            Sentence(42371, "Дякую, до побачення, гарного дня (чоловік)", listOf("Obrigado,", "adeus,", "bom", "dia")),

            // ЩЕ КАФЕ
            Sentence(90937, "Дві кави з молоком і два тости", listOf("Dois", "galões", "e", "duas", "torradas")),
            Sentence(77069, "Один чай з лимоном, будь ласка", listOf("Um", "chá", "de", "limão,", "por", "favor")),
            Sentence(60183, "Ще одну воду, будь ласка", listOf("Mais", "uma", "água,", "por", "favor")),
            Sentence(84111, "У Вас є безлактозне молоко? (ввічливо)", listOf("Tem", "leite", "sem", "lactose?")),
            Sentence(73695, "Це з собою, не тут", listOf("É", "para", "levar,", "não", "é", "para", "aqui")),
            Sentence(83953, "Який пароль від вайфаю?", listOf("Qual", "é", "a", "palavra-passe", "do", "wi-fi?")),
            Sentence(17817, "Свіжий апельсиновий сік, будь ласка", listOf("Um", "sumo", "de", "laranja", "natural,", "por", "favor")),
            Sentence(59646, "Що у Вас є на сніданок? (ввічливо)", listOf("O", "que", "tem", "para", "o", "pequeno-almoço?")),
            Sentence(82081, "Без цукру, будь ласка", listOf("Sem", "açúcar,", "por", "favor")),
            Sentence(56332, "Цей столик вільний?", listOf("Esta", "mesa", "está", "livre?")),
            Sentence(83865, "Можна тут зарядити телефон?", listOf("Posso", "carregar", "o", "telemóvel", "aqui?")),
            Sentence(13139, "Скільки коштує паштел де ната?", listOf("Quanto", "custa", "um", "pastel", "de", "nata?")),

            // ЩЕ РЕСТОРАН
            Sentence(16889, "Столик на чотирьох, будь ласка", listOf("Uma", "mesa", "para", "quatro,", "por", "favor")),
            Sentence(34621, "Можна нам сісти на терасі?", listOf("Podemos", "sentar-nos", "na", "esplanada?")),
            Sentence(25529, "Що це за страва?", listOf("Que", "prato", "é", "este?")),
            Sentence(11846, "Ця страва дуже гостра?", listOf("Este", "prato", "é", "muito", "picante?")),
            Sentence(17613, "Я візьму суп дня і салат", listOf("Vou", "querer", "a", "sopa", "do", "dia", "e", "uma", "salada")),
            Sentence(93719, "У Вас є дитяче меню? (ввічливо)", listOf("Tem", "menu", "para", "crianças?")),
            Sentence(99302, "Стейк добре просмажений, будь ласка", listOf("O", "bife", "bem", "passado,", "por", "favor")),
            Sentence(65454, "Можна без солі?", listOf("Pode", "ser", "sem", "sal?")),
            Sentence(54844, "Це не те, що я замовляв", listOf("Isto", "não", "é", "o", "que", "eu", "pedi")),
            Sentence(96042, "Суп холодний", listOf("A", "sopa", "está", "fria")),
            Sentence(53481, "Можна ще серветок?", listOf("Pode", "trazer", "mais", "guardanapos?")),
            Sentence(13043, "Що у Вас на десерт? (ввічливо)", listOf("O", "que", "tem", "de", "sobremesa?")),
            Sentence(13671, "Дві кави наприкінці, будь ласка", listOf("Dois", "cafés", "no", "fim,", "por", "favor")),
            Sentence(72006, "Можна розділити рахунок?", listOf("Podemos", "dividir", "a", "conta?")),
            Sentence(72708, "Сьогодні я плачу за всіх", listOf("Hoje", "eu", "pago", "para", "todos")),
            Sentence(77449, "Усе було чудово, дякую (чоловік)", listOf("Estava", "tudo", "ótimo,", "obrigado")),
            Sentence(62531, "Можна забронювати столик на суботу?", listOf("Posso", "reservar", "uma", "mesa", "para", "sábado?")),
            Sentence(16802, "Ви приймаєте картку чи тільки готівку? (ввічливо)", listOf("Aceita", "cartão", "ou", "só", "dinheiro?")),

            // ЩЕ МАГАЗИН І РИНОК
            Sentence(59430, "Де можна купити українські продукти?", listOf("Onde", "posso", "comprar", "produtos", "ucranianos?")),
            Sentence(48428, "Кілограм помідорів, будь ласка", listOf("Um", "quilo", "de", "tomates,", "por", "favor")),
            Sentence(37924, "Це свіже чи заморожене?", listOf("Isto", "é", "fresco", "ou", "congelado?")),
            Sentence(29857, "Можна скуштувати цей сир?", listOf("Posso", "provar", "este", "queijo?")),
            Sentence(13078, "Можете нарізати скибочками? (ввічливо)", listOf("Pode", "cortar", "às", "fatias,", "por", "favor?")),
            Sentence(18800, "Двісті грамів шинки", listOf("Duzentos", "gramas", "de", "fiambre")),
            Sentence(45573, "Де хліб без глютену?", listOf("Onde", "está", "o", "pão", "sem", "glúten?")),
            Sentence(89073, "Ця акція діє до неділі?", listOf("Esta", "promoção", "é", "válida", "até", "domingo?")),
            Sentence(36758, "Друга одиниця за пів ціни", listOf("A", "segunda", "unidade", "é", "a", "metade", "do", "preço")),
            Sentence(40792, "У Вас є картка клієнта? (ввічливо)", listOf("Tem", "cartão", "de", "cliente?")),
            Sentence(77487, "Каса самообслуговування не працює", listOf("A", "caixa", "automática", "não", "funciona")),
            Sentence(68444, "Мені потрібен більший пакет", listOf("Preciso", "de", "um", "saco", "maior")),
            Sentence(10577, "Скільки коштує цей светр?", listOf("Quanto", "custa", "esta", "camisola?")),
            Sentence(82672, "Є такий самий, але синій?", listOf("Tem", "igual,", "mas", "em", "azul?")),
            Sentence(85773, "Ці штани замалі", listOf("Estas", "calças", "são", "pequenas", "demais")),
            Sentence(10313, "Можна приміряти на розмір більше?", listOf("Posso", "experimentar", "um", "tamanho", "acima?")),
            Sentence(74694, "Я хотів би повернути цю річ", listOf("Queria", "devolver", "esta", "peça")),
            Sentence(35680, "Ось чек", listOf("Aqui", "está", "o", "talão")),
            Sentence(63987, "Можна обміняти на інший колір?", listOf("Posso", "trocar", "por", "outra", "cor?")),
            Sentence(58595, "Коли починається розпродаж?", listOf("Quando", "começam", "os", "saldos?")),
            Sentence(32345, "Я шукаю подарунок для дружини", listOf("Procuro", "um", "presente", "para", "a", "minha", "mulher")),
            Sentence(46441, "Це задорого для мене", listOf("Isso", "é", "caro", "demais", "para", "mim")),
            Sentence(35293, "Ви доставляєте додому? (множина)", listOf("Fazem", "entregas", "ao", "domicílio?")),
            Sentence(60363, "Де найближчий ринок?", listOf("Onde", "fica", "o", "mercado", "mais", "próximo?")),
            Sentence(41699, "Ринок працює тільки зранку", listOf("O", "mercado", "só", "abre", "de", "manhã"))
        )
    }
}
