package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Базова схема для дієслів на -ER та -IR
object Lesson7 {

    val rules = listOf(
        RuleTable(
            "COMER (-ER) – їсти",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("eu", "comi", "como", "comerei"),
                listOf("tu", "comeste", "comes", "comerás"),
                listOf("você, ele, ela", "comeu", "come", "comerá"),
                listOf("nós", "comemos", "comemos", "comeremos"),
                listOf("vocês, eles, elas", "comeram", "comem", "comerão")
            )
        ),
        RuleTable(
            "ABRIR (-IR) – відкривати",
            listOf(
                listOf("", "Минулий", "Теперішній", "Майбутній"),
                listOf("eu", "abri", "abro", "abrirei"),
                listOf("tu", "abriste", "abres", "abrirás"),
                listOf("você, ele, ela", "abriu", "abre", "abrirá"),
                listOf("nós", "abrimos", "abrimos", "abriremos"),
                listOf("vocês, eles, elas", "abriram", "abrem", "abrirão")
            ),
            note = "Майбутній час для всіх дієслів: інфінітив + -ei, -ás, -á, -emos, -ão. " +
                "CONHECER: eu conheço (ç перед -o). ASSISTIR A + артикль: assisto ao jogo, à aula."
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // COMER – їсти
            Sentence(41876, "Я їм рибу двічі на тиждень", listOf("Eu", "como", "peixe", "duas", "vezes", "por", "semana")),
            Sentence(31378, "Ти їси м'ясо на вечерю?", listOf("Tu", "comes", "carne", "ao", "jantar?")),
            Sentence(27991, "Вона не їсть солодкого після шостої", listOf("Ela", "não", "come", "doces", "depois", "das", "seis")),
            Sentence(18820, "Учора ми їли в новому ресторані", listOf("Ontem", "nós", "comemos", "num", "restaurante", "novo")),
            Sentence(28591, "Ви вже щось з'їли? (ввічливо)", listOf("Você", "já", "comeu", "alguma", "coisa?")),
            Sentence(58949, "Діти нічого не їли зранку", listOf("As", "crianças", "não", "comeram", "nada", "de", "manhã")),
            Sentence(51416, "Сьогодні ввечері ми їстимемо піцу", listOf("Hoje", "à", "noite", "nós", "comeremos", "pizza")),
            Sentence(80679, "Ти їстимеш з нами в неділю?", listOf("Tu", "comerás", "connosco", "no", "domingo?")),
            Sentence(20859, "Я не їстиму після восьмої вечора", listOf("Eu", "não", "comerei", "depois", "das", "oito", "da", "noite")),

            // BEBER – пити
            Sentence(56945, "Він п'є каву без цукру", listOf("Ele", "bebe", "café", "sem", "açúcar")),
            Sentence(66110, "Ви п'єте червоне вино за вечерею? (множина)", listOf("Vocês", "bebem", "vinho", "tinto", "ao", "jantar?")),
            Sentence(22495, "Я не п'ю алкоголь, коли за кермом", listOf("Eu", "não", "bebo", "álcool", "quando", "conduzo")),
            Sentence(86988, "Учора ввечері вони випили пляшку вина (чоловіки)", listOf("Ontem", "à", "noite", "eles", "beberam", "uma", "garrafa", "de", "vinho")),
            Sentence(61165, "Ти випив усю воду?", listOf("Tu", "bebeste", "a", "água", "toda?")),
            Sentence(76712, "Ми не пили кави сьогодні вранці", listOf("Nós", "não", "bebemos", "café", "esta", "manhã")),
            Sentence(88457, "На святі ми питимемо шампанське", listOf("Na", "festa", "nós", "beberemos", "champanhe")),
            Sentence(54731, "Ви питимете чай чи каву? (ввічливо)", listOf("Você", "beberá", "chá", "ou", "café?")),
            Sentence(92912, "Вона не питиме холодної води, бо хворіє", listOf("Ela", "não", "beberá", "água", "fria", "porque", "está", "doente")),

            // VIVER – жити
            Sentence(90225, "Ми живемо в Португалії вже три роки", listOf("Nós", "vivemos", "em", "Portugal", "há", "três", "anos")),
            Sentence(95714, "Ти живеш тут сам?", listOf("Tu", "vives", "aqui", "sozinho?")),
            Sentence(16220, "Вони більше не живуть разом (чоловіки)", listOf("Eles", "já", "não", "vivem", "juntos")),
            Sentence(85404, "Моя бабуся прожила все життя в Києві", listOf("A", "minha", "avó", "viveu", "toda", "a", "vida", "em", "Kyiv")),
            Sentence(66506, "Ви довго жили в Бразилії? (ввічливо)", listOf("Você", "viveu", "muito", "tempo", "no", "Brasil?")),
            Sentence(61523, "Я не жив у гуртожитку", listOf("Eu", "não", "vivi", "na", "residência", "de", "estudantes")),
            Sentence(54044, "Колись ми житимемо біля моря", listOf("Um", "dia", "nós", "viveremos", "perto", "do", "mar")),
            Sentence(91642, "Ви житимете в цій квартирі? (множина)", listOf("Vocês", "viverão", "neste", "apartamento?")),
            Sentence(60703, "Вона не житиме з батьками", listOf("Ela", "não", "viverá", "com", "os", "pais")),

            // ESCREVER – писати
            Sentence(22909, "Я пишу листи бабусі щомісяця", listOf("Eu", "escrevo", "cartas", "à", "avó", "todos", "os", "meses")),
            Sentence(72916, "Ти пишеш українською чи португальською?", listOf("Tu", "escreves", "em", "ucraniano", "ou", "em", "português?")),
            Sentence(81355, "Він не пише повідомлень, коли за кермом", listOf("Ele", "não", "escreve", "mensagens", "quando", "conduz")),
            Sentence(72317, "Учора вона написала довгого листа", listOf("Ontem", "ela", "escreveu", "uma", "carta", "longa")),
            Sentence(62419, "Ви написали звіт? (множина)", listOf("Vocês", "escreveram", "o", "relatório?")),
            Sentence(31773, "Ми не написали домашнє завдання", listOf("Nós", "não", "escrevemos", "os", "trabalhos", "de", "casa")),
            Sentence(57134, "Я напишу листа директору завтра", listOf("Eu", "escreverei", "uma", "carta", "ao", "diretor", "amanhã")),
            Sentence(71842, "Ти напишеш свою адресу тут?", listOf("Tu", "escreverás", "a", "tua", "morada", "aqui?")),
            Sentence(95626, "Вони не писатимуть книжку разом (жінки)", listOf("Elas", "não", "escreverão", "o", "livro", "juntas")),

            // ABRIR – відкривати
            Sentence(30139, "Вони відкривають кафе о сьомій ранку (чоловіки)", listOf("Eles", "abrem", "o", "café", "às", "sete", "da", "manhã")),
            Sentence(88953, "Ти відчиняєш вікно вночі?", listOf("Tu", "abres", "a", "janela", "à", "noite?")),
            Sentence(66565, "Аптека не працює в неділю", listOf("A", "farmácia", "não", "abre", "ao", "domingo")),
            Sentence(85747, "Ми відкрили рахунок у банку вчора", listOf("Nós", "abrimos", "uma", "conta", "no", "banco", "ontem")),
            Sentence(12704, "Ви відкрили лист з податкової? (ввічливо)", listOf("Você", "abriu", "a", "carta", "das", "Finanças?")),
            Sentence(30520, "Я не відчинив двері незнайомцю", listOf("Eu", "não", "abri", "a", "porta", "ao", "desconhecido")),
            Sentence(38277, "Наступного місяця вона відкриє свій магазин", listOf("No", "próximo", "mês", "ela", "abrirá", "a", "sua", "loja")),
            Sentence(25890, "Магазин відкриється завтра?", listOf("A", "loja", "abrirá", "amanhã?")),
            Sentence(29081, "Вони не відкриватимуть подарунки до Різдва (жінки)", listOf("Elas", "não", "abrirão", "os", "presentes", "antes", "do", "Natal")),

            // DECIDIR – вирішувати
            Sentence(34801, "У нашій родині ми вирішуємо все разом", listOf("Na", "nossa", "família", "nós", "decidimos", "tudo", "juntos")),
            Sentence(63677, "Ти сам вирішуєш, куди їхати?", listOf("Tu", "decides", "sozinho", "para", "onde", "ir?")),
            Sentence(44196, "Вона не вирішує за мене", listOf("Ela", "não", "decide", "por", "mim")),
            Sentence(85493, "Минулого року я вирішив вивчати португальську", listOf("No", "ano", "passado", "eu", "decidi", "estudar", "português")),
            Sentence(63300, "Ви вже вирішили, що замовити? (множина)", listOf("Vocês", "já", "decidiram", "o", "que", "pedir?")),
            Sentence(75520, "Вони ще не вирішили, де жити (чоловіки)", listOf("Eles", "ainda", "não", "decidiram", "onde", "morar")),
            Sentence(19068, "Лікар вирішить це завтра вранці", listOf("O", "médico", "decidirá", "isso", "amanhã", "de", "manhã")),
            Sentence(87326, "Ти вирішиш до п'ятниці?", listOf("Tu", "decidirás", "até", "sexta-feira?")),
            Sentence(99626, "Ми нічого не вирішуватимемо без тебе", listOf("Nós", "não", "decidiremos", "nada", "sem", "ti")),

            // CONHECER – знати (когось), знайомитися
            Sentence(43767, "Я знаю цього лікаря", listOf("Eu", "conheço", "este", "médico")),
            Sentence(91131, "Ти знаєш мою сестру?", listOf("Tu", "conheces", "a", "minha", "irmã?")),
            Sentence(95188, "Ми не знаємо нікого в цьому місті", listOf("Nós", "não", "conhecemos", "ninguém", "nesta", "cidade")),
            Sentence(32526, "Я познайомився з дружиною в Києві", listOf("Eu", "conheci", "a", "minha", "mulher", "em", "Kyiv")),
            Sentence(26546, "Ви познайомилися з новим учителем? (множина)", listOf("Vocês", "conheceram", "o", "novo", "professor?")),
            Sentence(48344, "Вона ще не бувала в Порту", listOf("Ela", "ainda", "não", "conheceu", "o", "Porto")),
            Sentence(99868, "Завтра ти познайомишся з моїми батьками", listOf("Amanhã", "tu", "conhecerás", "os", "meus", "pais")),
            Sentence(65345, "Ви побуваєте в Алгарве цього літа? (ввічливо)", listOf("Você", "conhecerá", "o", "Algarve", "este", "verão?")),
            Sentence(14959, "Діти не знатимуть нікого в новій школі", listOf("As", "crianças", "não", "conhecerão", "ninguém", "na", "nova", "escola")),

            // RECEBER – отримувати
            Sentence(84324, "Я отримую зарплату наприкінці місяця", listOf("Eu", "recebo", "o", "salário", "no", "fim", "do", "mês")),
            Sentence(60195, "Ти отримуєш мої повідомлення?", listOf("Tu", "recebes", "as", "minhas", "mensagens?")),
            Sentence(58923, "Вона не отримує листів поштою", listOf("Ela", "não", "recebe", "cartas", "pelo", "correio")),
            Sentence(91113, "Учора ми отримали посилку з України", listOf("Ontem", "nós", "recebemos", "uma", "encomenda", "da", "Ucrânia")),
            Sentence(34687, "Ви отримали мого листа? (ввічливо)", listOf("Você", "recebeu", "a", "minha", "carta?")),
            Sentence(59693, "Вони ще не отримали документів (жінки)", listOf("Elas", "ainda", "não", "receberam", "os", "documentos")),
            Sentence(22704, "Ти отримаєш відповідь через тиждень", listOf("Tu", "receberás", "a", "resposta", "daqui", "a", "uma", "semana")),
            Sentence(54187, "Ми отримаємо знижку для дітей?", listOf("Nós", "receberemos", "desconto", "para", "as", "crianças?")),
            Sentence(70107, "Я не прийматиму гостей цього тижня", listOf("Eu", "não", "receberei", "visitas", "esta", "semana")),

            // CORRER – бігати
            Sentence(98421, "Я бігаю в парку щоранку", listOf("Eu", "corro", "no", "parque", "todas", "as", "manhãs")),
            Sentence(92070, "Ти бігаєш по суботах?", listOf("Tu", "corres", "aos", "sábados?")),
            Sentence(73173, "Він не бігає, бо в нього болить нога", listOf("Ele", "não", "corre", "porque", "lhe", "dói", "a", "perna")),
            Sentence(99227, "Учора ми пробігли п'ять кілометрів", listOf("Ontem", "nós", "corremos", "cinco", "quilómetros")),
            Sentence(84389, "Ви бігли, щоб встигнути на потяг? (множина)", listOf("Vocês", "correram", "para", "apanhar", "o", "comboio?")),
            Sentence(29096, "Вона не бігала цього тижня", listOf("Ela", "não", "correu", "esta", "semana")),
            Sentence(51133, "Наступного року я пробіжу марафон", listOf("No", "próximo", "ano", "eu", "correrei", "a", "maratona")),
            Sentence(35116, "Ти бігатимеш з нами завтра?", listOf("Tu", "correrás", "connosco", "amanhã?")),
            Sentence(31957, "Вони не бігатимуть під дощем (чоловіки)", listOf("Eles", "não", "correrão", "à", "chuva")),

            // ASSISTIR A – дивитися (матч, концерт), бути присутнім
            Sentence(57544, "Я дивлюся футбол по суботах", listOf("Eu", "assisto", "ao", "futebol", "aos", "sábados")),
            Sentence(36063, "Ти відвідуєш уроки португальської?", listOf("Tu", "assistes", "às", "aulas", "de", "português?")),
            Sentence(30916, "Вона не дивиться телевізор", listOf("Ela", "não", "assiste", "à", "televisão")),
            Sentence(59256, "Ми дивилися концерт на площі", listOf("Nós", "assistimos", "ao", "concerto", "na", "praça")),
            Sentence(66250, "Ви були на зборах учора? (ввічливо)", listOf("Você", "assistiu", "à", "reunião", "ontem?")),
            Sentence(76153, "Вони не дивилися фінал (чоловіки)", listOf("Eles", "não", "assistiram", "à", "final")),
            Sentence(74999, "Я буду на весіллі сестри", listOf("Eu", "assistirei", "ao", "casamento", "da", "minha", "irmã")),
            Sentence(37786, "Ви будете на уроці завтра? (множина)", listOf("Vocês", "assistirão", "à", "aula", "amanhã?")),
            Sentence(96580, "Ми не дивитимемося цей фільм", listOf("Nós", "não", "assistiremos", "a", "este", "filme")),

            // PARTIR – від'їжджати
            Sentence(97903, "Потяг до Порту відправляється о восьмій", listOf("O", "comboio", "para", "o", "Porto", "parte", "às", "oito")),
            Sentence(14917, "Ти їдеш завтра рано?", listOf("Tu", "partes", "amanhã", "cedo?")),
            Sentence(24655, "Ми не їдемо цього тижня", listOf("Nós", "não", "partimos", "esta", "semana")),
            Sentence(37439, "Вони поїхали вчора ввечері (чоловіки)", listOf("Eles", "partiram", "ontem", "à", "noite")),
            Sentence(35674, "Автобус уже поїхав?", listOf("O", "autocarro", "já", "partiu?")),
            Sentence(67792, "Я не поїхав, бо захворів", listOf("Eu", "não", "parti", "porque", "fiquei", "doente")),
            Sentence(40410, "Ми вирушимо о шостій ранку", listOf("Nós", "partiremos", "às", "seis", "da", "manhã")),
            Sentence(10137, "Ви поїдете до суботи? (ввічливо)", listOf("Você", "partirá", "antes", "de", "sábado?")),
            Sentence(12441, "Літак не вилетить через туман", listOf("O", "avião", "não", "partirá", "por", "causa", "do", "nevoeiro")),

            // ТРИ ЧАСИ В ОДНОМУ РЕЧЕННІ
            Sentence(16958, "Учора я їв рибу, сьогодні їм м'ясо, а завтра їстиму суп", listOf("Ontem", "comi", "peixe,", "hoje", "como", "carne", "e", "amanhã", "comerei", "sopa"))
        )
    }
}
