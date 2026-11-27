package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

object Lesson2 {

    val rules = listOf(
        RuleTable(
            "Минулий час: дієслова на -AR",
            listOf(
                listOf("", "Закінчення", "AMAR", "TRABALHAR"),
                listOf("eu", "-ei", "amei", "trabalhei"),
                listOf("tu", "-aste", "amaste", "trabalhaste"),
                listOf("você, ele, ela", "-ou", "amou", "trabalhou"),
                listOf("nós", "-amos", "amamos", "trabalhamos"),
                listOf("vocês, eles, elas", "-aram", "amaram", "trabalharam")
            ),
            note = "Форма nós однакова в теперішньому й минулому часі: trabalhamos. " +
                "Що це минуле, підказують слова ontem, no ano passado."
        ),
        RuleTable(
            "Заперечення",
            listOf(
                listOf("+", "–"),
                listOf("Eu trabalhei ontem", "Eu não trabalhei ontem"),
                listOf("Ela comprou pão", "Ela não comprou pão"),
                listOf("Tu ajudaste-me", "Tu não me ajudaste")
            ),
            note = "Não стоїть перед дієсловом. Займенник (me, te, nos) після não переходить перед дієслово."
        ),
        RuleTable(
            "Особливості написання (форма eu)",
            listOf(
                listOf("Закінчення", "Приклад"),
                listOf("-car → -quei", "explicar → expliquei"),
                listOf("-gar → -guei", "pagar → paguei"),
                listOf("-çar → -cei", "começar → comecei")
            )
        ),
        RuleTable(
            "Коли?",
            listOf(
                listOf("Українською", "Português"),
                listOf("учора", "ontem"),
                listOf("учора ввечері", "ontem à noite"),
                listOf("сьогодні вранці", "esta manhã"),
                listOf("минулої суботи", "no sábado passado"),
                listOf("минулого тижня", "na semana passada"),
                listOf("минулого місяця", "no mês passado"),
                listOf("минулого року", "no ano passado"),
                listOf("два дні тому", "há dois dias")
            )
        )
    )
    fun getSentences(): List<Sentence> {
        // 10 verbs × 5 pairs (statement + negation); the persons rotate so each one appears 5–6 times
        return listOf(
            // AMAR – любити
            Sentence(24613, "Я любила цю квартиру всі ці роки", listOf("Eu", "amei", "este", "apartamento", "durante", "todos", "estes", "anos")),
            Sentence(68570, "Я не любила того хлопця", listOf("Eu", "não", "amei", "aquele", "rapaz")),
            Sentence(76080, "Ви любили свою роботу в Україні? (ввічливо)", listOf("Você", "amou", "o", "seu", "trabalho", "na", "Ucrânia?")),
            Sentence(47201, "Ви не любили це місто? (ввічливо)", listOf("Você", "não", "amou", "esta", "cidade?")),
            Sentence(70814, "Вона любила свого чоловіка до кінця життя", listOf("Ela", "amou", "o", "marido", "até", "ao", "fim", "da", "vida")),
            Sentence(43277, "Вона не любила свого першого чоловіка", listOf("Ela", "não", "amou", "o", "primeiro", "marido")),
            Sentence(35488, "Вони любили свою країну все життя (чоловіки)", listOf("Eles", "amaram", "o", "seu", "país", "toda", "a", "vida")),
            Sentence(66630, "Вони не любили ту роботу на фабриці (чоловіки)", listOf("Eles", "não", "amaram", "aquele", "trabalho", "na", "fábrica")),
            Sentence(62440, "Вони любили своїх дітей понад усе (жінки)", listOf("Elas", "amaram", "os", "filhos", "acima", "de", "tudo")),
            Sentence(18345, "Вони не любили життя у великому місті (жінки)", listOf("Elas", "não", "amaram", "a", "vida", "na", "cidade", "grande")),

            // AJUDAR – допомагати
            Sentence(14262, "Учора я допомагав мамі на кухні", listOf("Ontem", "eu", "ajudei", "a", "minha", "mãe", "na", "cozinha")),
            Sentence(20347, "Я не допоміг братові з домашнім завданням", listOf("Eu", "não", "ajudei", "o", "meu", "irmão", "com", "os", "trabalhos", "de", "casa")),
            Sentence(92281, "Ти допоміг другові з переїздом", listOf("Tu", "ajudaste", "o", "teu", "amigo", "com", "a", "mudança")),
            Sentence(40657, "Ти не допоміг мені вчора", listOf("Tu", "não", "me", "ajudaste", "ontem")),
            Sentence(95732, "У суботу він допоміг сусідам", listOf("No", "sábado", "ele", "ajudou", "os", "vizinhos")),
            Sentence(96920, "Він не допоміг батькові в саду", listOf("Ele", "não", "ajudou", "o", "pai", "no", "jardim")),
            Sentence(50894, "Ми допомогли туристам на вокзалі", listOf("Nós", "ajudamos", "os", "turistas", "na", "estação")),
            Sentence(11241, "Ми не допомогли їм із багажем", listOf("Nós", "não", "os", "ajudamos", "com", "a", "bagagem")),
            Sentence(81328, "Ви допомогли бабусі вчора ввечері (множина)", listOf("Vocês", "ajudaram", "a", "avó", "ontem", "à", "noite")),
            Sentence(38805, "Ви не допомогли вчителю після уроку (множина)", listOf("Vocês", "não", "ajudaram", "o", "professor", "depois", "da", "aula")),

            // VISITAR – відвідувати
            Sentence(99126, "Минулого літа я відвідав бабусю в Україні", listOf("No", "verão", "passado", "eu", "visitei", "a", "avó", "na", "Ucrânia")),
            Sentence(91376, "Я не відвідав музей у Лісабоні", listOf("Eu", "não", "visitei", "o", "museu", "em", "Lisboa")),
            Sentence(82991, "Ви відвідали замок у Сінтрі? (ввічливо)", listOf("Você", "visitou", "o", "castelo", "em", "Sintra?")),
            Sentence(59935, "Ви не відвідали нашу виставку (ввічливо)", listOf("Você", "não", "visitou", "a", "nossa", "exposição")),
            Sentence(51168, "Вона відвідала багато країн Європи", listOf("Ela", "visitou", "muitos", "países", "da", "Europa")),
            Sentence(17314, "Вона не відвідала подругу в неділю", listOf("Ela", "não", "visitou", "a", "amiga", "no", "domingo")),
            Sentence(51448, "Вони відвідали ринок у суботу вранці (чоловіки)", listOf("Eles", "visitaram", "o", "mercado", "no", "sábado", "de", "manhã")),
            Sentence(32822, "Вони не відвідали родичів цього року (чоловіки)", listOf("Eles", "não", "visitaram", "os", "familiares", "este", "ano")),
            Sentence(40485, "Вони відвідали Алгарве в серпні (жінки)", listOf("Elas", "visitaram", "o", "Algarve", "em", "agosto")),
            Sentence(91127, "Вони не відвідали жодного музею (жінки)", listOf("Elas", "não", "visitaram", "nenhum", "museu")),

            // TRABALHAR – працювати
            Sentence(75352, "Ти працював у ресторані минулого літа", listOf("Tu", "trabalhaste", "num", "restaurante", "no", "verão", "passado")),
            Sentence(77468, "Ти не працював учора ввечері?", listOf("Tu", "não", "trabalhaste", "ontem", "à", "noite?")),
            Sentence(99229, "Ви працювали вчителем в Україні? (ввічливо)", listOf("Você", "trabalhou", "como", "professor", "na", "Ucrânia?")),
            Sentence(14976, "Ви не працювали цього тижня (ввічливо)", listOf("Você", "não", "trabalhou", "esta", "semana")),
            Sentence(95689, "Він працював на фабриці десять років", listOf("Ele", "trabalhou", "numa", "fábrica", "durante", "dez", "anos")),
            Sentence(72493, "Він не працював у понеділок", listOf("Ele", "não", "trabalhou", "na", "segunda-feira")),
            Sentence(58225, "Ми працювали разом у тій компанії", listOf("Nós", "trabalhamos", "juntos", "naquela", "empresa")),
            Sentence(54673, "Ми не працювали на Різдво", listOf("Nós", "não", "trabalhamos", "no", "Natal")),
            Sentence(75009, "Ви працювали допізна вчора? (множина)", listOf("Vocês", "trabalharam", "até", "tarde", "ontem?")),
            Sentence(85537, "Ви не працювали в суботу (множина)", listOf("Vocês", "não", "trabalharam", "no", "sábado")),

            // COMPRAR – купувати
            Sentence(26999, "Я купив новий телефон учора", listOf("Eu", "comprei", "um", "telemóvel", "novo", "ontem")),
            Sentence(63370, "Я не купив хліба сьогодні вранці", listOf("Eu", "não", "comprei", "pão", "esta", "manhã")),
            Sentence(48805, "Ти купив квитки на потяг?", listOf("Tu", "compraste", "os", "bilhetes", "para", "o", "comboio?")),
            Sentence(33083, "Ти не купив молока в магазині", listOf("Tu", "não", "compraste", "leite", "na", "loja")),
            Sentence(18912, "Вона купила квіти для мами", listOf("Ela", "comprou", "flores", "para", "a", "mãe")),
            Sentence(56379, "Вона не купила ту дорогу сумку", listOf("Ela", "não", "comprou", "aquela", "mala", "cara")),
            Sentence(15918, "Вони купили велосипеди для дітей (чоловіки)", listOf("Eles", "compraram", "bicicletas", "para", "os", "filhos")),
            Sentence(39388, "Вони не купили газету сьогодні (чоловіки)", listOf("Eles", "não", "compraram", "o", "jornal", "hoje")),
            Sentence(54902, "Вони купили новий диван для вітальні (жінки)", listOf("Elas", "compraram", "um", "sofá", "novo", "para", "a", "sala")),
            Sentence(49462, "Вони нічого не купили на розпродажі (жінки)", listOf("Elas", "não", "compraram", "nada", "nos", "saldos")),

            // PERGUNTAR – питати
            Sentence(17205, "Ви запитали лікаря про ліки? (ввічливо)", listOf("Você", "perguntou", "ao", "médico", "sobre", "os", "medicamentos?")),
            Sentence(45087, "Ви не запитали його номер телефону (ввічливо)", listOf("Você", "não", "perguntou", "o", "número", "de", "telefone", "dele")),
            Sentence(90284, "Він запитав, котра година", listOf("Ele", "perguntou", "que", "horas", "eram")),
            Sentence(14292, "Він не питав мене про роботу", listOf("Ele", "não", "me", "perguntou", "sobre", "o", "trabalho")),
            Sentence(42932, "Вона запитала, де зупинка автобуса", listOf("Ela", "perguntou", "onde", "fica", "a", "paragem", "do", "autocarro")),
            Sentence(66490, "Вона нічого не запитала на співбесіді", listOf("Ela", "não", "perguntou", "nada", "na", "entrevista")),
            Sentence(65987, "Ми запитали офіціанта про меню", listOf("Nós", "perguntamos", "ao", "empregado", "sobre", "o", "menu")),
            Sentence(14100, "Ми не запитали, скільки коштує квиток", listOf("Nós", "não", "perguntamos", "quanto", "custa", "o", "bilhete")),
            Sentence(72098, "Ви запитали дорогу в поліцейського? (множина)", listOf("Vocês", "perguntaram", "o", "caminho", "ao", "polícia?")),
            Sentence(90612, "Ви не запитали про розклад потягів (множина)", listOf("Vocês", "não", "perguntaram", "pelo", "horário", "dos", "comboios")),

            // EXPLICAR – пояснювати
            Sentence(88195, "Я пояснив правило ще раз", listOf("Eu", "expliquei", "a", "regra", "outra", "vez")),
            Sentence(54190, "Я не пояснив проблему начальнику", listOf("Eu", "não", "expliquei", "o", "problema", "ao", "chefe")),
            Sentence(33012, "Ти пояснив дорогу туристам?", listOf("Tu", "explicaste", "o", "caminho", "aos", "turistas?")),
            Sentence(34308, "Ти не пояснив мені, що сталося", listOf("Tu", "não", "me", "explicaste", "o", "que", "aconteceu")),
            Sentence(91231, "Він пояснив урок дуже добре", listOf("Ele", "explicou", "a", "lição", "muito", "bem")),
            Sentence(72056, "Він не пояснив нам нове завдання", listOf("Ele", "não", "nos", "explicou", "a", "nova", "tarefa")),
            Sentence(25638, "Вони пояснили мені, як працює кавоварка (чоловіки)", listOf("Eles", "explicaram-me", "como", "funciona", "a", "máquina", "de", "café")),
            Sentence(54391, "Вони не пояснили свого рішення (чоловіки)", listOf("Eles", "não", "explicaram", "a", "sua", "decisão")),
            Sentence(75344, "Вони пояснили маршрут на карті (жінки)", listOf("Elas", "explicaram", "o", "percurso", "no", "mapa")),
            Sentence(81501, "Вони не пояснили нам ціни (жінки)", listOf("Elas", "não", "nos", "explicaram", "os", "preços")),

            // VIAJAR – подорожувати
            Sentence(96602, "Ви подорожували літаком з Варшави? (ввічливо)", listOf("Você", "viajou", "de", "avião", "desde", "Varsóvia?")),
            Sentence(25014, "Ви не подорожували з родиною (ввічливо)", listOf("Você", "não", "viajou", "com", "a", "família")),
            Sentence(95665, "Вона подорожувала автобусом до Мадрида", listOf("Ela", "viajou", "de", "autocarro", "para", "Madrid")),
            Sentence(16650, "Вона не подорожувала цього року", listOf("Ela", "não", "viajou", "este", "ano")),
            Sentence(75741, "Ми подорожували разом минулого місяця", listOf("Nós", "viajamos", "juntos", "no", "mês", "passado")),
            Sentence(45416, "Ми не подорожували під час пандемії", listOf("Nós", "não", "viajamos", "durante", "a", "pandemia")),
            Sentence(33979, "Ви подорожували машиною до Франції (множина)", listOf("Vocês", "viajaram", "de", "carro", "para", "França")),
            Sentence(40500, "Ви не подорожували взимку (множина)", listOf("Vocês", "não", "viajaram", "no", "inverno")),
            Sentence(49120, "Вони подорожували всю ніч (чоловіки)", listOf("Eles", "viajaram", "toda", "a", "noite")),
            Sentence(42745, "Вони не подорожували без дітей (чоловіки)", listOf("Eles", "não", "viajaram", "sem", "os", "filhos")),

            // ENSINAR – навчати
            Sentence(52309, "Я викладав математику в школі п'ять років", listOf("Eu", "ensinei", "matemática", "na", "escola", "durante", "cinco", "anos")),
            Sentence(78042, "Я не навчив сина плавати", listOf("Eu", "não", "ensinei", "o", "meu", "filho", "a", "nadar")),
            Sentence(37939, "Ти навчив брата грати в шахи", listOf("Tu", "ensinaste", "o", "teu", "irmão", "a", "jogar", "xadrez")),
            Sentence(99695, "Ти не навчив мене цього слова", listOf("Tu", "não", "me", "ensinaste", "esta", "palavra")),
            Sentence(65808, "Він навчив мене їздити на велосипеді", listOf("Ele", "ensinou-me", "a", "andar", "de", "bicicleta")),
            Sentence(62021, "Він нічого нового не навчив учнів", listOf("Ele", "não", "ensinou", "nada", "de", "novo", "aos", "alunos")),
            Sentence(21066, "Ми навчили наших дітей говорити португальською", listOf("Nós", "ensinamos", "os", "nossos", "filhos", "a", "falar", "português")),
            Sentence(68507, "Ми не викладали в цій школі минулого року", listOf("Nós", "não", "ensinamos", "nesta", "escola", "no", "ano", "passado")),
            Sentence(38940, "Вони навчили дітей нової пісні (жінки)", listOf("Elas", "ensinaram", "uma", "canção", "nova", "às", "crianças")),
            Sentence(25580, "Вони не викладали в неділю (жінки)", listOf("Elas", "não", "ensinaram", "no", "domingo")),

            // ESTUDAR – вчитися
            Sentence(14759, "Ви вивчали медицину в Лісабоні? (ввічливо)", listOf("Você", "estudou", "medicina", "em", "Lisboa?")),
            Sentence(77858, "Ви не вчилися цього тижня (ввічливо)", listOf("Você", "não", "estudou", "esta", "semana")),
            Sentence(17865, "Вона вчилася в бібліотеці до вечора", listOf("Ela", "estudou", "na", "biblioteca", "até", "à", "noite")),
            Sentence(86895, "Вона не вчилася в суботу", listOf("Ela", "não", "estudou", "no", "sábado")),
            Sentence(41241, "Ви вчилися онлайн під час карантину? (множина)", listOf("Vocês", "estudaram", "online", "durante", "a", "quarentena?")),
            Sentence(13656, "Ви не вчилися до контрольної (множина)", listOf("Vocês", "não", "estudaram", "para", "o", "teste")),
            Sentence(65757, "Вони вчилися за кордоном два роки (чоловіки)", listOf("Eles", "estudaram", "no", "estrangeiro", "durante", "dois", "anos")),
            Sentence(58926, "Вони не вчилися в тій школі (чоловіки)", listOf("Eles", "não", "estudaram", "naquela", "escola")),
            Sentence(20981, "Вони вчили граматику з учителем (жінки)", listOf("Elas", "estudaram", "gramática", "com", "o", "professor")),
            Sentence(40349, "Вони не вчилися вчора через свято (жінки)", listOf("Elas", "não", "estudaram", "ontem", "por", "causa", "do", "feriado"))
        )
    }
}
