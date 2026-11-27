package ruslan.simakov.pt4ua.data.lessons

import ruslan.simakov.pt4ua.data.RuleTable
import ruslan.simakov.pt4ua.data.Sentence

// Документи, банк і робота в Португалії
object Lesson18 {

    val rules = listOf(
        RuleTable(
            "Документи",
            listOf(
                listOf("Українською", "Português"),
                listOf("податковий номер", "o NIF (número de contribuinte)"),
                listOf("номер соцстраху", "o NISS (Segurança Social)"),
                listOf("міграційна служба", "a AIMA"),
                listOf("податкова", "as Finanças"),
                listOf("центр адмінпослуг", "a Loja do Cidadão"),
                listOf("посвідка на проживання", "a autorização de residência"),
                listOf("тимчасовий захист", "a proteção temporária"),
                listOf("довідка про проживання", "o atestado de residência"),
                listOf("запис на прийом", "a marcação"),
                listOf("талончик у черзі", "a senha")
            )
        ),
        RuleTable(
            "Банк і робота",
            listOf(
                listOf("Українською", "Português"),
                listOf("банківський рахунок", "a conta bancária"),
                listOf("банкомат", "o multibanco"),
                listOf("переказ", "a transferência"),
                listOf("трудовий договір", "o contrato de trabalho"),
                listOf("зарплата", "o salário"),
                listOf("розрахунковий лист", "o recibo de vencimento"),
                listOf("повний / неповний день", "a tempo inteiro / a tempo parcial"),
                listOf("вихідний", "a folga"),
                listOf("відпустка", "as férias")
            ),
            note = "Ввічливо в установі: Queria… (Я хотів би…), Pode…? (Чи можете Ви…?)"
        )
    )

    fun getSentences(): List<Sentence> {
        return listOf(
            // ДОКУМЕНТИ
            Sentence(11157, "Мені потрібно отримати NIF", listOf("Preciso", "de", "tirar", "o", "NIF")),
            Sentence(81824, "Де можна отримати податковий номер?", listOf("Onde", "posso", "pedir", "o", "número", "de", "contribuinte?")),
            Sentence(77165, "У мене тимчасовий захист у Португалії", listOf("Eu", "tenho", "proteção", "temporária", "em", "Portugal")),
            Sentence(68249, "Я хотів би записатися на прийом в AIMA", listOf("Queria", "fazer", "uma", "marcação", "na", "AIMA")),
            Sentence(69182, "Які документи мені треба принести?", listOf("Que", "documentos", "tenho", "de", "trazer?")),
            Sentence(26083, "Ось мій паспорт і договір оренди", listOf("Aqui", "está", "o", "meu", "passaporte", "e", "o", "contrato", "de", "arrendamento")),
            Sentence(36398, "Мені потрібна довідка про місце проживання", listOf("Preciso", "de", "um", "atestado", "de", "residência")),
            Sentence(16023, "Довідку видають у місцевій раді (Junta de Freguesia)", listOf("O", "atestado", "é", "passado", "na", "Junta", "de", "Freguesia")),
            Sentence(25741, "Моя посвідка на проживання закінчується в травні", listOf("A", "minha", "autorização", "de", "residência", "termina", "em", "maio")),
            Sentence(86368, "Я хочу продовжити посвідку на проживання", listOf("Quero", "renovar", "a", "autorização", "de", "residência")),
            Sentence(58885, "Де найближчий центр адміністративних послуг?", listOf("Onde", "fica", "a", "Loja", "do", "Cidadão", "mais", "próxima?")),
            Sentence(49592, "Мені треба взяти талончик?", listOf("Tenho", "de", "tirar", "senha?")),
            Sentence(83117, "Який номер зараз обслуговують?", listOf("Que", "número", "está", "a", "ser", "atendido?")),
            Sentence(99543, "Де мені треба підписати?", listOf("Onde", "tenho", "de", "assinar?")),
            Sentence(62767, "Можете перевірити мої документи? (ввічливо)", listOf("Pode", "verificar", "os", "meus", "documentos?")),
            Sentence(20855, "Я не розумію цього листа з податкової", listOf("Não", "percebo", "esta", "carta", "das", "Finanças")),
            Sentence(19553, "Мені потрібен номер соціального страхування", listOf("Preciso", "do", "número", "da", "Segurança", "Social")),

            // БАНК
            Sentence(85501, "Я хотів би відкрити рахунок у банку", listOf("Queria", "abrir", "uma", "conta", "no", "banco")),
            Sentence(76333, "Яка комісія за обслуговування рахунку?", listOf("Qual", "é", "a", "comissão", "de", "manutenção", "da", "conta?")),
            Sentence(64712, "Мені потрібна дебетова картка", listOf("Preciso", "de", "um", "cartão", "de", "débito")),
            Sentence(22060, "Ось мій IBAN для зарплати", listOf("Aqui", "está", "o", "meu", "IBAN", "para", "o", "salário")),
            Sentence(57692, "Банкомат не повернув мою картку", listOf("O", "multibanco", "ficou", "com", "o", "meu", "cartão")),
            Sentence(44882, "Я хочу переказати гроші в Україну", listOf("Quero", "transferir", "dinheiro", "para", "a", "Ucrânia")),
            Sentence(36051, "Можна заплатити через MB WAY?", listOf("Posso", "pagar", "por", "MB", "WAY?")),
            Sentence(21909, "Я забув PIN-код картки", listOf("Esqueci-me", "do", "código", "do", "cartão")),

            // РОБОТА
            Sentence(49139, "Я шукаю роботу в Лісабоні", listOf("Estou", "à", "procura", "de", "trabalho", "em", "Lisboa")),
            Sentence(43223, "Я працюю на кухні в ресторані", listOf("Trabalho", "na", "cozinha", "de", "um", "restaurante")),
            Sentence(35036, "У мене є досвід роботи на складі", listOf("Tenho", "experiência", "de", "trabalho", "num", "armazém")),
            Sentence(99903, "Я надіслав резюме вчора", listOf("Enviei", "o", "currículo", "ontem")),
            Sentence(54327, "Коли я можу прийти на співбесіду?", listOf("Quando", "posso", "vir", "à", "entrevista?")),
            Sentence(62189, "Який графік роботи?", listOf("Qual", "é", "o", "horário", "de", "trabalho?")),
            Sentence(89057, "Скільки я заробляватиму на місяць?", listOf("Quanto", "vou", "ganhar", "por", "mês?")),
            Sentence(15112, "Чи буде в мене трудовий договір?", listOf("Vou", "ter", "contrato", "de", "trabalho?")),
            Sentence(94703, "Договір на один рік, з випробувальним терміном", listOf("O", "contrato", "é", "de", "um", "ano,", "com", "período", "experimental")),
            Sentence(93990, "Зарплату виплачують наприкінці місяця", listOf("O", "salário", "é", "pago", "no", "fim", "do", "mês")),
            Sentence(35763, "Я працюю повний робочий день", listOf("Trabalho", "a", "tempo", "inteiro")),
            Sentence(19261, "Моя дружина працює неповний день", listOf("A", "minha", "mulher", "trabalha", "a", "tempo", "parcial")),
            Sentence(28268, "Мені потрібен вихідний у п'ятницю", listOf("Preciso", "de", "folga", "na", "sexta-feira")),
            Sentence(63478, "Мій начальник дуже вимогливий, але справедливий", listOf("O", "meu", "chefe", "é", "muito", "exigente,", "mas", "justo")),
            Sentence(64641, "Я починаю працювати наступного понеділка", listOf("Começo", "a", "trabalhar", "na", "próxima", "segunda-feira")),
            Sentence(63135, "Мені потрібна довідка про доходи", listOf("Preciso", "de", "uma", "declaração", "de", "rendimentos")),
            Sentence(22666, "Я хочу вивчити португальську, щоб знайти кращу роботу", listOf("Quero", "aprender", "português", "para", "encontrar", "um", "trabalho", "melhor")),
            Sentence(84874, "У серпні я у відпустці", listOf("Em", "agosto", "estou", "de", "férias")),
            Sentence(60401, "Я отримую розрахунковий лист щомісяця", listOf("Recebo", "o", "recibo", "de", "vencimento", "todos", "os", "meses")),
            Sentence(58048, "Дякую за допомогу, гарного дня (чоловік)", listOf("Obrigado", "pela", "ajuda,", "tenha", "um", "bom", "dia")),

            // ЩЕ ДОКУМЕНТИ
            Sentence(11763, "Я хочу подати заяву на посвідку на проживання", listOf("Quero", "pedir", "autorização", "de", "residência")),
            Sentence(80413, "Скільки часу триває розгляд?", listOf("Quanto", "tempo", "demora", "o", "processo?")),
            Sentence(46872, "Мою заяву ще розглядають", listOf("O", "meu", "pedido", "ainda", "está", "em", "análise")),
            Sentence(61908, "Мені потрібно змінити адресу", listOf("Preciso", "de", "atualizar", "a", "morada")),
            Sentence(74992, "Я загубив паспорт, що мені робити?", listOf("Perdi", "o", "passaporte,", "o", "que", "devo", "fazer?")),
            Sentence(43879, "Де можна зробити копії документів?", listOf("Onde", "posso", "tirar", "fotocópias", "dos", "documentos?")),
            Sentence(17664, "Треба перекласти свідоцтво про народження", listOf("É", "preciso", "traduzir", "a", "certidão", "de", "nascimento")),
            Sentence(65182, "Документ має бути завірений у нотаріуса", listOf("O", "documento", "tem", "de", "ser", "reconhecido", "no", "notário")),
            Sentence(34932, "Я хочу зареєструватися в соціальному страхуванні", listOf("Quero", "inscrever-me", "na", "Segurança", "Social")),
            Sentence(36491, "Як отримати номер пацієнта?", listOf("Como", "posso", "obter", "o", "número", "de", "utente?")),
            Sentence(59420, "Мені потрібна довідка про несудимість", listOf("Preciso", "do", "registo", "criminal")),
            Sentence(15419, "Мій запис скасували", listOf("A", "minha", "marcação", "foi", "cancelada")),
            Sentence(45410, "Де можна сплатити збір?", listOf("Onde", "posso", "pagar", "a", "taxa?")),
            Sentence(51593, "Я вже надіслав усі документи електронною поштою", listOf("Já", "enviei", "todos", "os", "documentos", "por", "e-mail")),
            Sentence(52411, "Мені потрібне підтвердження запису", listOf("Preciso", "do", "comprovativo", "da", "marcação")),
            Sentence(50441, "Податкову декларацію подають у квітні", listOf("A", "declaração", "de", "IRS", "entrega-se", "em", "abril")),
            Sentence(51080, "Мені потрібна допомога із заповненням форми", listOf("Preciso", "de", "ajuda", "para", "preencher", "o", "formulário")),
            Sentence(65031, "Мої діти мають право ходити до школи", listOf("Os", "meus", "filhos", "têm", "direito", "a", "ir", "à", "escola")),
            Sentence(87785, "Я хочу записати сина до школи", listOf("Quero", "inscrever", "o", "meu", "filho", "na", "escola")),
            Sentence(88117, "Де можна попросити соціальну допомогу?", listOf("Onde", "posso", "pedir", "apoio", "social?")),

            // ЩЕ БАНК
            Sentence(30016, "Яка процентна ставка?", listOf("Qual", "é", "a", "taxa", "de", "juro?")),
            Sentence(44178, "Я хочу взяти кредит на машину", listOf("Quero", "pedir", "um", "crédito", "para", "o", "carro")),
            Sentence(41896, "Мені потрібна виписка з рахунку", listOf("Preciso", "de", "um", "extrato", "da", "conta")),
            Sentence(18186, "Моя картка заблокована", listOf("O", "meu", "cartão", "está", "bloqueado")),
            Sentence(26599, "Скільки коштує переказ за кордон?", listOf("Quanto", "custa", "uma", "transferência", "para", "o", "estrangeiro?")),
            Sentence(45858, "Я хочу зняти двісті євро", listOf("Quero", "levantar", "duzentos", "euros")),
            Sentence(38858, "Банкомат не працює", listOf("O", "multibanco", "não", "funciona")),
            Sentence(46807, "Мені потрібен доступ до онлайн-банкінгу", listOf("Preciso", "de", "acesso", "ao", "homebanking")),
            Sentence(71976, "Гроші ще не надійшли на рахунок", listOf("O", "dinheiro", "ainda", "não", "chegou", "à", "conta")),
            Sentence(57555, "Я хочу закрити рахунок", listOf("Quero", "fechar", "a", "conta")),
            Sentence(76387, "Можна відкрити рахунок без NIF?", listOf("Posso", "abrir", "conta", "sem", "NIF?")),
            Sentence(60579, "Які документи потрібні, щоб відкрити рахунок?", listOf("Que", "documentos", "são", "precisos", "para", "abrir", "conta?")),

            // ЩЕ РОБОТА
            Sentence(98612, "Я шукаю роботу офіціантом", listOf("Procuro", "trabalho", "como", "empregado", "de", "mesa")),
            Sentence(70980, "Ви наймаєте працівників? (множина)", listOf("Vocês", "estão", "a", "contratar?")),
            Sentence(45546, "Я маю досвід роботи доглядальницею", listOf("Tenho", "experiência", "como", "cuidadora")),
            Sentence(97865, "Я можу почати з понеділка", listOf("Posso", "começar", "na", "segunda-feira")),
            Sentence(13243, "Я працюю на будівництві", listOf("Trabalho", "na", "construção", "civil")),
            Sentence(31678, "Моя дружина працює прибиральницею", listOf("A", "minha", "mulher", "trabalha", "nas", "limpezas")),
            Sentence(74756, "Скільки годин на тиждень?", listOf("Quantas", "horas", "por", "semana?")),
            Sentence(73867, "Понаднормові оплачуються?", listOf("As", "horas", "extra", "são", "pagas?")),
            Sentence(98887, "Коли я отримаю першу зарплату?", listOf("Quando", "recebo", "o", "primeiro", "salário?")),
            Sentence(88789, "Мені не заплатили за минулий місяць", listOf("Não", "me", "pagaram", "o", "mês", "passado")),
            Sentence(40049, "Я хочу звільнитися з наступного місяця", listOf("Quero", "despedir-me", "a", "partir", "do", "próximo", "mês")),
            Sentence(33517, "Мене звільнили минулого тижня", listOf("Fui", "despedido", "na", "semana", "passada")),
            Sentence(58918, "У мене нічна зміна", listOf("Estou", "no", "turno", "da", "noite")),
            Sentence(45877, "Я працюю позмінно в лікарні", listOf("Trabalho", "por", "turnos", "no", "hospital")),
            Sentence(54600, "Мені потрібна довідка з роботи", listOf("Preciso", "de", "uma", "declaração", "da", "empresa")),
            Sentence(11436, "Я хочу пройти курс португальської", listOf("Quero", "fazer", "um", "curso", "de", "português")),
            Sentence(74124, "Мій український диплом визнають?", listOf("O", "meu", "diploma", "ucraniano", "é", "reconhecido?")),
            Sentence(83847, "Мені треба нострифікувати диплом", listOf("Preciso", "de", "pedir", "a", "equivalência", "do", "diploma")),
            Sentence(23107, "У нас робоча нарада о десятій", listOf("Temos", "uma", "reunião", "de", "trabalho", "às", "dez")),
            Sentence(95220, "Можна взяти відпустку в серпні?", listOf("Posso", "tirar", "férias", "em", "agosto?")),
            Sentence(90959, "Цього тижня я на лікарняному", listOf("Estou", "de", "baixa", "esta", "semana")),
            Sentence(63499, "Скільки днів відпустки в мене на рік?", listOf("Quantos", "dias", "de", "férias", "tenho", "por", "ano?")),
            Sentence(32000, "Я працюю на себе", listOf("Trabalho", "por", "conta", "própria"))
        )
    }
}
