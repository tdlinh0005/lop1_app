package vn.mamoi.app.model

private data class PhonicsSeed(
    val title: String,
    val groups: List<String>,
    val review: Boolean = false,
)

private data class ReadingSeed(
    val title: String,
    val icon: String,
    val keyword: String,
    val distractors: List<String>,
)

private data class ReadingTheme(
    val title: String,
    val seeds: List<ReadingSeed>,
    val actionQuestion: String,
    val correctAction: String,
    val wrongActions: List<String>,
)

private fun answerOptions(
    correctVisual: String,
    correctLabel: String,
    wrong: List<Pair<String, String>>,
    correctIndex: Int,
): List<AnswerOption> {
    require(wrong.size == 2)
    val result = wrong.map { AnswerOption(it.first, it.second, false) }.toMutableList()
    result.add(correctIndex.coerceIn(0, 2), AnswerOption(correctVisual, correctLabel, true))
    return result
}

private fun step(
    id: String,
    subject: SchoolSubject,
    title: String,
    instruction: String,
    visual: String,
    correct: Pair<String, String>,
    wrong: List<Pair<String, String>>,
    explanation: String,
    answerIndex: Int,
    optionKind: OptionKind = OptionKind.Text,
    spokenPrompt: String = instruction,
    isListeningChallenge: Boolean = false,
    stage: LearningStage = LearningStage.Practice,
    presentation: StepPresentation = StepPresentation.Choice,
): LessonStep = LessonStep(
    id = id,
    subject = subject.shortLabel,
    title = title,
    instruction = instruction,
    spokenPrompt = spokenPrompt,
    visual = visual,
    options = answerOptions(correct.first, correct.second, wrong, answerIndex),
    explanation = explanation,
    optionKind = optionKind,
    isListeningChallenge = isListeningChallenge,
    stage = stage,
    presentation = presentation,
)

private val phonicsSeeds = listOf(
    PhonicsSeed("A a", listOf("a")),
    PhonicsSeed("B b, dấu huyền", listOf("b", "dấu huyền")),
    PhonicsSeed("C c, dấu sắc", listOf("c", "dấu sắc")),
    PhonicsSeed("E e, Ê ê", listOf("e", "ê")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("a", "b", "c", "e", "ê"), true),
    PhonicsSeed("O o, dấu hỏi", listOf("o", "dấu hỏi")),
    PhonicsSeed("Ô ô, dấu nặng", listOf("ô", "dấu nặng")),
    PhonicsSeed("D d, Đ đ", listOf("d", "đ")),
    PhonicsSeed("Ơ ơ, dấu ngã", listOf("ơ", "dấu ngã")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("o", "ô", "ơ", "d", "đ"), true),
    PhonicsSeed("I i, K k", listOf("i", "k")),
    PhonicsSeed("H h, L l", listOf("h", "l")),
    PhonicsSeed("U u, Ư ư", listOf("u", "ư")),
    PhonicsSeed("Ch ch, Kh kh", listOf("ch", "kh")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("i", "k", "h", "l", "u", "ư", "ch", "kh"), true),
    PhonicsSeed("M m, N n", listOf("m", "n")),
    PhonicsSeed("G g, Gi gi", listOf("g", "gi")),
    PhonicsSeed("Gh gh, Nh nh", listOf("gh", "nh")),
    PhonicsSeed("Ng ng, Ngh ngh", listOf("ng", "ngh")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("m", "n", "g", "gi", "gh", "nh", "ng", "ngh"), true),
    PhonicsSeed("R r, S s", listOf("r", "s")),
    PhonicsSeed("T t, Tr tr", listOf("t", "tr")),
    PhonicsSeed("Th th, ia", listOf("th", "ia")),
    PhonicsSeed("ua, ưa", listOf("ua", "ưa")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("r", "s", "t", "tr", "th", "ia", "ua", "ưa"), true),
    PhonicsSeed("Ph ph, Qu qu", listOf("ph", "qu")),
    PhonicsSeed("V v, X x", listOf("v", "x")),
    PhonicsSeed("Y y", listOf("y")),
    PhonicsSeed("Luyện tập chính tả", listOf("c/k", "g/gh", "ng/ngh"), true),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("ph", "qu", "v", "x", "y"), true),
    PhonicsSeed("an, ăn, ân", listOf("an", "ăn", "ân")),
    PhonicsSeed("on, ôn, ơn", listOf("on", "ôn", "ơn")),
    PhonicsSeed("en, ên, in, un", listOf("en", "ên", "in", "un")),
    PhonicsSeed("am, ăm, âm", listOf("am", "ăm", "âm")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("an", "ăn", "ân", "on", "ôn", "ơn", "en", "ên", "in", "un", "am", "ăm", "âm"), true),
    PhonicsSeed("om, ôm, ơm", listOf("om", "ôm", "ơm")),
    PhonicsSeed("em, êm, im, um", listOf("em", "êm", "im", "um")),
    PhonicsSeed("ai, ay, ây", listOf("ai", "ay", "ây")),
    PhonicsSeed("oi, ôi, ơi", listOf("oi", "ôi", "ơi")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("om", "ôm", "ơm", "em", "êm", "im", "um", "ai", "ay", "ây", "oi", "ôi", "ơi"), true),
    PhonicsSeed("ui, ưi", listOf("ui", "ưi")),
    PhonicsSeed("ao, eo", listOf("ao", "eo")),
    PhonicsSeed("au, âu, êu", listOf("au", "âu", "êu")),
    PhonicsSeed("iu, ưu", listOf("iu", "ưu")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("ui", "ưi", "ao", "eo", "au", "âu", "êu", "iu", "ưu"), true),
    PhonicsSeed("ac, ăc, âc", listOf("ac", "ăc", "âc")),
    PhonicsSeed("oc, ôc, uc, ưc", listOf("oc", "ôc", "uc", "ưc")),
    PhonicsSeed("at, ăt, ât", listOf("at", "ăt", "ât")),
    PhonicsSeed("ot, ôt, ơt", listOf("ot", "ôt", "ơt")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("ac", "ăc", "âc", "oc", "ôc", "uc", "ưc", "at", "ăt", "ât", "ot", "ôt", "ơt"), true),
    PhonicsSeed("et, êt, it", listOf("et", "êt", "it")),
    PhonicsSeed("ut, ưt", listOf("ut", "ưt")),
    PhonicsSeed("ap, ăp, âp", listOf("ap", "ăp", "âp")),
    PhonicsSeed("op, ôp, ơp", listOf("op", "ôp", "ơp")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("et", "êt", "it", "ut", "ưt", "ap", "ăp", "âp", "op", "ôp", "ơp"), true),
    PhonicsSeed("ep, êp, ip, up", listOf("ep", "êp", "ip", "up")),
    PhonicsSeed("anh, ênh, inh", listOf("anh", "ênh", "inh")),
    PhonicsSeed("ach, êch, ich", listOf("ach", "êch", "ich")),
    PhonicsSeed("ang, ăng, âng", listOf("ang", "ăng", "âng")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("ep", "êp", "ip", "up", "anh", "ênh", "inh", "ach", "êch", "ich", "ang", "ăng", "âng"), true),
    PhonicsSeed("ong, ông, ung, ưng", listOf("ong", "ông", "ung", "ưng")),
    PhonicsSeed("iêc, iên, iêp", listOf("iêc", "iên", "iêp")),
    PhonicsSeed("iêng, iêm, yên", listOf("iêng", "iêm", "yên")),
    PhonicsSeed("iêt, iêu, yêu", listOf("iêt", "iêu", "yêu")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("ong", "ông", "ung", "ưng", "iêc", "iên", "iêp", "iêng", "iêm", "yên", "iêt", "iêu", "yêu"), true),
    PhonicsSeed("uôi, uôm", listOf("uôi", "uôm")),
    PhonicsSeed("uôc, uôt", listOf("uôc", "uôt")),
    PhonicsSeed("uôn, uông", listOf("uôn", "uông")),
    PhonicsSeed("ươi, ươu", listOf("ươi", "ươu")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("uôi", "uôm", "uôc", "uôt", "uôn", "uông", "ươi", "ươu"), true),
    PhonicsSeed("ươc, ươt", listOf("ươc", "ươt")),
    PhonicsSeed("ươm, ươp", listOf("ươm", "ươp")),
    PhonicsSeed("ươn, ương", listOf("ươn", "ương")),
    PhonicsSeed("oa, oe", listOf("oa", "oe")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("ươc", "ươt", "ươm", "ươp", "ươn", "ương", "oa", "oe"), true),
    PhonicsSeed("oan, oăn, oat, oăt", listOf("oan", "oăn", "oat", "oăt")),
    PhonicsSeed("oai, uê, uy", listOf("oai", "uê", "uy")),
    PhonicsSeed("uân, uât", listOf("uân", "uât")),
    PhonicsSeed("uyên, uyêt", listOf("uyên", "uyêt")),
    PhonicsSeed("Ôn tập và kể chuyện", listOf("oan", "oăn", "oat", "oăt", "oai", "uê", "uy", "uân", "uât", "uyên", "uyêt"), true),
    PhonicsSeed("Ôn tập", listOf("ơi", "ao", "ăng"), true),
    PhonicsSeed("Ôn tập", listOf("c/k", "g/gh", "ng/ngh", "anh", "ang"), true),
    PhonicsSeed("Ôn tập", listOf("đọc", "viết", "nói", "nghe"), true),
)

private val allGraphemeDistractors = listOf(
    "a", "b", "c", "d", "đ", "e", "ê", "g", "h", "i", "k", "l", "m", "n", "o", "ô", "ơ", "p", "ph", "qu", "r", "s", "t", "th", "tr", "u", "ư", "v", "x", "y", "an", "on", "em", "ai", "ong", "iên", "uôi", "ương",
)

private val consonantSoundNames = mapOf(
    "b" to "âm bờ",
    "c" to "âm cờ",
    "d" to "âm dờ",
    "đ" to "âm đờ",
    "g" to "âm gờ",
    "gh" to "âm gờ",
    "gi" to "âm giờ",
    "h" to "âm hờ",
    "k" to "âm ca",
    "l" to "âm lờ",
    "m" to "âm mờ",
    "n" to "âm nờ",
    "ng" to "âm ngờ",
    "ngh" to "âm ngờ",
    "nh" to "âm nhờ",
    "p" to "âm pờ",
    "ph" to "âm phờ",
    "qu" to "âm quờ",
    "r" to "âm rờ",
    "s" to "âm sờ",
    "t" to "âm tờ",
    "th" to "âm thờ",
    "tr" to "âm trờ",
    "ch" to "âm chờ",
    "v" to "âm vờ",
    "x" to "âm xờ",
    "y" to "âm i dài",
)

private val vowelGroups = setOf("a", "ă", "â", "e", "ê", "i", "o", "ô", "ơ", "u", "ư")

private fun spokenGrapheme(group: String): String = when {
    group in consonantSoundNames -> consonantSoundNames.getValue(group)
    group in vowelGroups -> "âm $group"
    group.startsWith("dấu ") -> group
    group == "c/k" -> "âm cờ, viết bằng cờ hoặc ca"
    group == "g/gh" -> "âm gờ, viết bằng gờ đơn hoặc gờ kép"
    group == "ng/ngh" -> "âm ngờ, viết bằng ngờ đơn hoặc ngờ kép"
    group in setOf("đọc", "viết", "nói", "nghe") -> group
    else -> "vần $group"
}

private fun spokenGraphemeList(groups: List<String>): String {
    val spoken = groups.take(5).joinToString(", ") { spokenGrapheme(it) }
    return spoken + if (groups.size > 5) ", và các nhóm đã học" else ""
}

private fun phonicsLesson(order: Int, seed: PhonicsSeed): CurriculumLesson {
    val id = "tv1-${order.toString().padStart(3, '0')}"
    val focus = seed.groups.firstOrNull { !it.startsWith("dấu ") } ?: seed.groups.first()
    val outsiders = allGraphemeDistractors.filterNot { it in seed.groups }.let { pool ->
        listOf(pool[order % pool.size], pool[(order * 3 + 5) % pool.size])
    }
    val compactGroups = seed.groups.take(5)
    val display = compactGroups.joinToString("  ·  ") + if (seed.groups.size > 5) "  …" else ""
    val packWrongA = outsiders[0]
    val packWrongB = outsiders[1]
    val thirdStep = if (seed.review || seed.groups.size > 4) {
        step(
            id = "$id-3",
            subject = SchoolSubject.Vietnamese,
            title = "Chữ nào đi lạc?",
            instruction = "Nhóm nào chưa có trong bảng ôn tập?",
            visual = display,
            correct = packWrongA to packWrongA,
            wrong = listOf(focus to focus, seed.groups.first { it != focus } to seed.groups.first { it != focus }),
            explanation = "$packWrongA chưa có trong bảng; các nhóm còn lại đều thuộc bài ôn.",
            answerIndex = (order + 2) % 3,
            spokenPrompt = "Con nghe nhé. Bảng ôn có ${spokenGraphemeList(seed.groups)}. Nhóm nào chưa có trong bảng?",
            stage = LearningStage.Apply,
        )
    } else {
        val count = seed.groups.size
        val wrongCounts = listOf(count + 1, count + 2)
        step(
            id = "$id-3",
            subject = SchoolSubject.Vietnamese,
            title = "Đếm nhóm chữ",
            instruction = "Bài này giới thiệu mấy nhóm âm hoặc vần?",
            visual = display,
            correct = count.toString() to "$count nhóm",
            wrong = wrongCounts.map { it.toString() to "$it nhóm" },
            explanation = "Bài ${seed.title} có $count nhóm cần nhận biết.",
            answerIndex = (order + 2) % 3,
            optionKind = OptionKind.Number,
            spokenPrompt = "Bài hôm nay có ${spokenGraphemeList(seed.groups)}. Con hãy đếm xem có mấy nhóm âm hoặc vần.",
            stage = LearningStage.Apply,
        )
    }
    return CurriculumLesson(
        id = id,
        subject = SchoolSubject.Vietnamese,
        volume = 1,
        bookOrder = order,
        title = seed.title,
        strand = if (seed.review) "Ôn tập · đọc, viết, nói và nghe" else "Âm và vần",
        challenges = listOf(
            step(
                id = "$id-1",
                subject = SchoolSubject.Vietnamese,
                title = "Làm quen ${seed.title}",
                instruction = "Nhìn nhóm chữ thật to và nghe Mầm đọc chậm.",
                visual = display,
                correct = display to "Đúng nhóm bài học",
                wrong = listOf(packWrongA to packWrongA, packWrongB to packWrongB),
                explanation = "Nhóm chữ của bài hôm nay là ${seed.groups.joinToString(", ")}.",
                answerIndex = order % 3,
                spokenPrompt = "Con nhìn và nghe nhé. Bài hôm nay học ${spokenGraphemeList(seed.groups)}. Con nghe lại một lần nữa. ${spokenGraphemeList(seed.groups)}.",
                stage = LearningStage.Explore,
                presentation = StepPresentation.ListenAndLearn,
            ),
            step(
                id = "$id-2",
                subject = SchoolSubject.Vietnamese,
                title = "Nghe âm, chọn chữ",
                instruction = "Nghe Mầm phát âm rồi chọn thẻ chữ đúng.",
                visual = "🔊  ?",
                correct = focus to focus,
                wrong = listOf(packWrongA to packWrongA, packWrongB to packWrongB),
                explanation = "$focus là một nhóm âm hoặc vần của bài ${seed.title}.",
                answerIndex = (order + 1) % 3,
                spokenPrompt = "Con nghe nhé. ${spokenGrapheme(focus)}. Con hãy chọn thẻ ghi ${spokenGrapheme(focus)}.",
                isListeningChallenge = true,
                stage = LearningStage.Practice,
            ),
            thirdStep,
        ),
    )
}

private fun readingSeed(title: String, icon: String, keyword: String, wrongA: String, wrongB: String) =
    ReadingSeed(title, icon, keyword, listOf(wrongA, wrongB))

private val readingThemes = listOf(
    ReadingTheme(
        "Tôi và các bạn",
        listOf(
            readingSeed("Tôi là học sinh lớp 1", "🎒", "học sinh", "đầu bếp", "bác sĩ"),
            readingSeed("Đôi tai xấu xí", "👂", "đôi tai", "đôi mắt", "bàn chân"),
            readingSeed("Bạn của gió", "🍃", "gió", "mưa", "nắng"),
            readingSeed("Giải thưởng tình bạn", "🤝", "tình bạn", "đồ chơi", "bài toán"),
            readingSeed("Sinh nhật của voi con", "🐘", "voi con", "mèo con", "gà con"),
            readingSeed("Ôn tập chủ đề 1", "👫", "bạn bè", "giao thông", "công việc"),
        ),
        "Khi bạn chưa hiểu bài, con nên làm gì?", "Nhẹ nhàng giúp bạn", listOf("Cười chê bạn", "Giấu đồ của bạn"),
    ),
    ReadingTheme(
        "Mái ấm gia đình",
        listOf(
            readingSeed("Nụ hôn trên bàn tay", "🖐️", "bàn tay", "bàn học", "bàn chải"),
            readingSeed("Làm anh", "👦", "người anh", "người lạ", "người máy"),
            readingSeed("Cả nhà đi chơi núi", "⛰️", "ngọn núi", "bãi biển", "sân trường"),
            readingSeed("Quạt cho bà ngủ", "🪭", "quạt", "ô", "mũ"),
            readingSeed("Bữa cơm gia đình", "🍚", "bữa cơm", "giờ ra chơi", "buổi biểu diễn"),
            readingSeed("Ngôi nhà", "🏠", "ngôi nhà", "con đường", "dòng sông"),
            readingSeed("Ôn tập chủ đề 2", "💞", "gia đình", "rừng xanh", "lớp học"),
        ),
        "Việc nào thể hiện yêu thương gia đình?", "Giúp người thân việc vừa sức", listOf("Vứt đồ bừa bãi", "Nói trống không"),
    ),
    ReadingTheme(
        "Mái trường mến yêu",
        listOf(
            readingSeed("Tôi đi học", "🏫", "đi học", "đi chợ", "đi ngủ"),
            readingSeed("Đi học", "🚶", "đường đến lớp", "đường đua", "đường biển"),
            readingSeed("Hoa yêu thương", "🌼", "bông hoa", "chiếc lá", "hòn đá"),
            readingSeed("Cây bàng và lớp học", "🌳", "cây bàng", "cây lúa", "cây dừa"),
            readingSeed("Bác trống trường", "🥁", "trống trường", "đàn ghi-ta", "sáo trúc"),
            readingSeed("Giờ ra chơi", "🛝", "ra chơi", "đi ngủ", "nấu cơm"),
            readingSeed("Ôn tập chủ đề 3", "📚", "mái trường", "bệnh viện", "nhà ga"),
        ),
        "Khi nghe trống vào lớp, con nên làm gì?", "Xếp hàng vào lớp", listOf("Tiếp tục chạy xa", "Ném đồ chơi"),
    ),
    ReadingTheme(
        "Điều em cần biết",
        listOf(
            readingSeed("Rửa tay trước khi ăn", "🧼", "rửa tay", "đá bóng", "gấp chăn"),
            readingSeed("Lời chào", "👋", "lời chào", "tiếng còi", "bài hát"),
            readingSeed("Khi mẹ vắng nhà", "🏡", "ở nhà", "trong rừng", "ngoài biển"),
            readingSeed("Nếu không may bị lạc", "🆘", "bị lạc", "được thưởng", "đi ngủ"),
            readingSeed("Đèn giao thông", "🚦", "đèn giao thông", "đèn bàn", "đèn pin"),
            readingSeed("Ôn tập chủ đề 4", "🛡️", "an toàn", "thi tài", "du lịch"),
        ),
        "Nếu bị lạc, con nên làm gì trước?", "Đứng nơi an toàn và nhờ người tin cậy", listOf("Tự chạy thật xa", "Đi theo người lạ"),
    ),
    ReadingTheme(
        "Bài học từ cuộc sống",
        listOf(
            readingSeed("Kiến và chim bồ câu", "🐜", "kiến", "cá", "thỏ"),
            readingSeed("Câu chuyện của rễ", "🌱", "rễ cây", "cánh hoa", "quả chín"),
            readingSeed("Câu hỏi của sói", "🐺", "chó sói", "chim sẻ", "cá heo"),
            readingSeed("Chú bé chăn cừu", "🐑", "đàn cừu", "đàn cá", "đàn kiến"),
            readingSeed("Tiếng vọng của núi", "📣", "tiếng vọng", "ánh sáng", "mùi hương"),
            readingSeed("Ôn tập chủ đề 5", "💡", "bài học", "đồng hồ", "chiếc cặp"),
        ),
        "Khi mắc lỗi, cách nào tốt nhất?", "Nói thật và sửa lỗi", listOf("Đổ lỗi cho bạn", "Giấu lỗi mãi"),
    ),
    ReadingTheme(
        "Thiên nhiên kì thú",
        listOf(
            readingSeed("Loài chim của biển cả", "🕊️", "chim biển", "cá sông", "mèo nhà"),
            readingSeed("Bảy sắc cầu vồng", "🌈", "cầu vồng", "đám mây", "mặt trăng"),
            readingSeed("Chúa tể rừng xanh", "🐯", "hổ", "gà", "vịt"),
            readingSeed("Cuộc thi tài năng rừng xanh", "🦜", "rừng xanh", "lớp học", "thành phố"),
            readingSeed("Cây liễu dẻo dai", "🌿", "cây liễu", "cây nấm", "cây bút"),
            readingSeed("Ôn tập chủ đề 6", "🌍", "thiên nhiên", "đồ dùng", "phương tiện"),
        ),
        "Con làm gì để bảo vệ thiên nhiên?", "Bỏ rác đúng chỗ", listOf("Bẻ cành cây", "Đuổi bắt chim"),
    ),
    ReadingTheme(
        "Thế giới trong mắt em",
        listOf(
            readingSeed("Tia nắng đi đâu", "☀️", "tia nắng", "hạt mưa", "bông tuyết"),
            readingSeed("Trong giấc mơ buổi sáng", "💭", "giấc mơ", "bữa cơm", "trò chơi"),
            readingSeed("Ngày mới bắt đầu", "🌅", "ngày mới", "đêm khuya", "mùa đông"),
            readingSeed("Hỏi mẹ", "❓", "hỏi mẹ", "gọi bạn", "chào cô"),
            readingSeed("Những cánh cò", "🪽", "cánh cò", "vây cá", "tai thỏ"),
            readingSeed("Buổi trưa hè", "🌞", "trưa hè", "đêm đông", "sáng xuân"),
            readingSeed("Hoa phượng", "🌺", "hoa phượng", "hoa sen", "hoa cúc"),
            readingSeed("Ôn tập chủ đề 7", "👀", "quan sát", "vứt bỏ", "che giấu"),
        ),
        "Muốn hiểu điều mới lạ, con nên làm gì?", "Quan sát và đặt câu hỏi", listOf("Bỏ đi ngay", "Chỉ đoán rồi thôi"),
    ),
    ReadingTheme(
        "Đất nước và con người",
        listOf(
            readingSeed("Cậu bé thông minh", "🧠", "thông minh", "vội vàng", "lười biếng"),
            readingSeed("Lính cứu hỏa", "🚒", "cứu hỏa", "bưu tá", "đầu bếp"),
            readingSeed("Lớn lên bạn làm gì?", "👩‍🚀", "nghề nghiệp", "đồ chơi", "món ăn"),
            readingSeed("Ruộng bậc thang ở Sa Pa", "🏞️", "ruộng bậc thang", "cầu vượt", "sân bóng"),
            readingSeed("Nhớ ơn", "💐", "biết ơn", "giận dỗi", "tranh giành"),
            readingSeed("Du lịch biển Việt Nam", "🏖️", "biển Việt Nam", "sa mạc", "băng tuyết"),
            readingSeed("Ôn tập chủ đề 8", "🇻🇳", "đất nước", "đồ vật", "phép tính"),
        ),
        "Việc nào thể hiện tình yêu quê hương?", "Giữ gìn cảnh đẹp và môi trường", listOf("Vẽ bậy nơi công cộng", "Xả rác trên đường"),
    ),
    ReadingTheme(
        "Ôn tập và đánh giá",
        listOf(
            readingSeed("Ôn tập và đánh giá 1", "📝", "đọc hiểu", "đua xe", "nấu ăn"),
            readingSeed("Ôn tập và đánh giá 2", "✏️", "viết đúng", "chạy nhanh", "nhảy cao"),
            readingSeed("Ôn tập và đánh giá 3", "🎯", "nói và nghe", "đo độ dài", "xem giờ"),
        ),
        "Khi chưa đọc được một từ, con nên làm gì?", "Bình tĩnh đánh vần lại", listOf("Bỏ luôn bài", "Đoán thật nhanh"),
    ),
)

private fun readingLesson(order: Int, theme: ReadingTheme, seed: ReadingSeed): CurriculumLesson {
    val id = "tv2-${order.toString().padStart(3, '0')}"
    val wrongPairs = seed.distractors.map { "•" to it }
    return CurriculumLesson(
        id = id,
        subject = SchoolSubject.Vietnamese,
        volume = 2,
        bookOrder = order,
        title = seed.title,
        strand = theme.title,
        challenges = listOf(
            step(
                "$id-1", SchoolSubject.Vietnamese, "Cùng Mầm đọc từ mới",
                "Nhìn hình và nghe Mầm đọc từ khóa của bài.", seed.icon,
                seed.icon to seed.keyword, wrongPairs,
                "Từ khóa “${seed.keyword}” phù hợp với hình và tên bài.", order % 3, OptionKind.Picture,
                spokenPrompt = "Tên bài là ${seed.title}. Từ khóa là ${seed.keyword}. Con nghe lại nhé. ${seed.keyword}.",
                stage = LearningStage.Explore,
                presentation = StepPresentation.ListenAndLearn,
            ),
            step(
                "$id-2", SchoolSubject.Vietnamese, "Thám tử từ khóa",
                "Cụm từ nào xuất hiện trong tên bài?", seed.title,
                "Aa" to seed.keyword, wrongPairs,
                "Tên bài “${seed.title}” có cụm từ “${seed.keyword}”.", (order + 1) % 3,
                spokenPrompt = "Tên bài là ${seed.title}. Con hãy chọn cụm từ xuất hiện trong tên bài.",
                stage = LearningStage.Practice,
            ),
            step(
                "$id-3", SchoolSubject.Vietnamese, "Mang bài học ra đời",
                theme.actionQuestion, "💭",
                "✓" to theme.correctAction,
                theme.wrongActions.map { "×" to it },
                "${theme.correctAction} là lựa chọn an toàn và tử tế.", (order + 2) % 3,
                stage = LearningStage.Apply,
            ),
        ),
    )
}

private fun q(
    id: String,
    title: String,
    instruction: String,
    visual: String,
    answer: String,
    wrongA: String,
    wrongB: String,
    explanation: String,
    answerIndex: Int,
    kind: OptionKind = OptionKind.Number,
): LessonStep = step(
    id, SchoolSubject.Math, title, instruction, visual,
    answer to answer, listOf(wrongA to wrongA, wrongB to wrongB),
    explanation, answerIndex, kind,
)

private fun countQ(id: String, count: Int, icon: String, answerIndex: Int): LessonStep {
    val wrongA = (count - 1).coerceAtLeast(0)
    val wrongB = count + 1
    return q(
        id, "Đếm thật khéo", "Có bao nhiêu đồ vật?",
        List(count) { icon }.joinToString("  "), count.toString(), wrongA.toString(), wrongB.toString(),
        "Đếm lần lượt được $count đồ vật.", answerIndex,
    )
}

private fun calcQ(id: String, a: Int, sign: String, b: Int, answerIndex: Int): LessonStep {
    val answer = if (sign == "+") a + b else a - b
    return q(
        id, if (sign == "+") "Chiếc hộp cộng" else "Tên lửa trừ",
        "Kết quả của phép tính là bao nhiêu?", "$a  $sign  $b  =  ?",
        answer.toString(), (answer + 1).toString(), (answer - 1).coerceAtLeast(0).toString(),
        "$a $sign $b = $answer.", answerIndex,
    )
}

private fun compareQ(id: String, a: Int, b: Int, answerIndex: Int): LessonStep {
    val answer = when {
        a > b -> ">"
        a < b -> "<"
        else -> "="
    }
    return q(
        id, "Cá sấu chọn số", "Dấu nào đặt giữa hai số?", "$a   ?   $b",
        answer, listOf(">", "<", "=").first { it != answer }, listOf(">", "<", "=").last { it != answer },
        if (answer == "=") "$a bằng $b." else "$a ${if (answer == ">") "lớn hơn" else "bé hơn"} $b.",
        answerIndex, OptionKind.Text,
    )
}

private fun textQ(
    id: String,
    title: String,
    instruction: String,
    visual: String,
    answer: String,
    wrongA: String,
    wrongB: String,
    explanation: String,
    index: Int,
): LessonStep = q(id, title, instruction, visual, answer, wrongA, wrongB, explanation, index, OptionKind.Text)

private fun mathChallenges(order: Int): List<LessonStep> {
    val id = "toan-${order.toString().padStart(3, '0')}"
    fun s(n: Int) = "$id-$n"
    val i = order % 3
    return when (order) {
        1 -> listOf(countQ(s(1), 3, "🍎", i), countQ(s(2), 5, "⭐", i + 1), q(s(3), "Số còn thiếu", "Số nào đứng sau 3?", "1  2  3  ?  5", "4", "2", "5", "Sau 3 là số 4.", i + 2))
        2 -> listOf(countQ(s(1), 7, "●", i), countQ(s(2), 9, "🌼", i + 1), q(s(3), "Về đích số 10", "Số nào đứng ngay trước 10?", "7  8  ?  10", "9", "8", "10", "Ngay trước 10 là số 9.", i + 2))
        3 -> listOf(textQ(s(1), "Nhóm nào đông hơn?", "Chọn nhóm có nhiều chấm hơn.", "● ● ●   |   ● ●", "3 chấm", "2 chấm", "Bằng nhau", "Ba chấm nhiều hơn hai chấm.", i), textQ(s(2), "Nhóm nào ít hơn?", "Chọn nhóm có ít ngôi sao hơn.", "⭐⭐⭐⭐  |  ⭐⭐⭐", "3 sao", "4 sao", "Bằng nhau", "Ba ngôi sao ít hơn bốn ngôi sao.", i + 1), textQ(s(3), "Bằng nhau", "Hai nhóm nào bằng nhau?", "🍓🍓  ?  🍓🍓", "Bằng nhau", "Bên trái nhiều hơn", "Bên phải nhiều hơn", "Mỗi bên đều có hai quả.", i + 2))
        4 -> listOf(compareQ(s(1), 7, 5, i), compareQ(s(2), 3, 6, i + 1), compareQ(s(3), 8, 8, i + 2))
        5 -> listOf(q(s(1), "Mấy và mấy", "3 và mấy tạo thành 5?", "3  +  ?  =  5", "2", "1", "3", "3 và 2 tạo thành 5.", i), q(s(2), "Tách số", "6 gồm 4 và mấy?", "6  =  4  +  ?", "2", "1", "3", "6 gồm 4 và 2.", i + 1), q(s(3), "Ghép đôi", "5 và mấy tạo thành 9?", "5  +  ?  =  9", "4", "3", "5", "5 và 4 tạo thành 9.", i + 2))
        6 -> listOf(countQ(s(1), 8, "🔵", i), compareQ(s(2), 9, 6, i + 1), q(s(3), "Dãy số", "Số nào còn thiếu?", "5  6  ?  8", "7", "6", "9", "Giữa 6 và 8 là 7.", i + 2))
        7 -> listOf(textQ(s(1), "Tìm hình tròn", "Đâu là hình tròn?", "○  □  △", "○", "□", "△", "Hình tròn không có cạnh và góc.", i), textQ(s(2), "Tìm hình vuông", "Đâu là hình vuông?", "▭  □  ○", "□", "▭", "○", "Hình vuông có bốn cạnh bằng nhau.", i + 1), textQ(s(3), "Tìm hình tam giác", "Đâu là hình tam giác?", "△  ○  □", "△", "○", "□", "Hình tam giác có ba cạnh.", i + 2))
        8 -> listOf(textQ(s(1), "Ghép ngôi nhà", "Mái nhà thường ghép bằng hình nào?", "🏠", "Tam giác", "Hình tròn", "Hình vuông", "Mái nhà trong hình giống hình tam giác.", i), textQ(s(2), "Ghép đoàn tàu", "Bánh xe ghép bằng hình nào?", "🚂", "Hình tròn", "Tam giác", "Hình chữ nhật", "Bánh xe có dạng hình tròn.", i + 1), textQ(s(3), "Mảnh ghép", "Hai hình tam giác có thể ghép thành hình nào?", "△ + △", "Hình vuông", "Hình tròn", "Một điểm", "Hai tam giác phù hợp có thể ghép thành hình vuông.", i + 2))
        9 -> listOf(textQ(s(1), "Ôn hình phẳng", "Cửa sổ này gần với hình nào?", "▭", "Hình chữ nhật", "Hình tròn", "Hình tam giác", "Cửa sổ có dạng hình chữ nhật.", i), textQ(s(2), "Đếm hình", "Có mấy hình tam giác?", "△  ○  △  □", "2", "1", "3", "Có hai hình tam giác.", i + 1), textQ(s(3), "Hình không cùng nhóm", "Hình nào không có cạnh?", "□  △  ○", "○", "□", "△", "Hình tròn không có cạnh.", i + 2))
        10 -> listOf(calcQ(s(1), 2, "+", 3, i), calcQ(s(2), 4, "+", 5, i + 1), calcQ(s(3), 6, "+", 3, i + 2))
        11 -> listOf(calcQ(s(1), 5, "-", 2, i), calcQ(s(2), 8, "-", 3, i + 1), calcQ(s(3), 10, "-", 4, i + 2))
        12 -> listOf(calcQ(s(1), 3, "+", 4, i), calcQ(s(2), 9, "-", 5, i + 1), calcQ(s(3), 6, "+", 4, i + 2))
        13 -> listOf(calcQ(s(1), 2, "+", 6, i), calcQ(s(2), 10, "-", 7, i + 1), q(s(3), "Điền số", "Số nào làm phép tính đúng?", "4  +  ?  =  9", "5", "4", "6", "4 + 5 = 9.", i + 2))
        14 -> listOf(textQ(s(1), "Tìm khối lập phương", "Đồ vật nào gần với khối lập phương?", "🎲", "Xúc xắc", "Quả bóng", "Lon nước", "Xúc xắc có dạng khối lập phương.", i), textQ(s(2), "Tìm khối hộp chữ nhật", "Đồ vật nào gần với khối hộp chữ nhật?", "📦", "Hộp giày", "Quả cam", "Nón lá", "Hộp giày có dạng khối hộp chữ nhật.", i + 1), textQ(s(3), "Mặt của khối", "Mặt khối lập phương gần với hình nào?", "🎲", "Hình vuông", "Hình tròn", "Hình tam giác", "Các mặt của khối lập phương là hình vuông.", i + 2))
        15 -> listOf(textQ(s(1), "Trên hay dưới", "Mặt trời ở đâu so với ngôi nhà?", "☀️\n🏠", "Ở trên", "Ở dưới", "Ở trong", "Mặt trời ở phía trên ngôi nhà.", i), textQ(s(2), "Trái hay phải", "Ngôi sao ở bên nào của chấm tròn?", "⭐   ●", "Bên trái", "Bên phải", "Ở giữa", "Ngôi sao nằm bên trái chấm tròn.", i + 1), textQ(s(3), "Trong hay ngoài", "Chấm tròn nằm ở đâu?", "[  ●  ]", "Ở trong", "Ở ngoài", "Ở trên", "Chấm tròn nằm trong khung.", i + 2))
        16 -> listOf(textQ(s(1), "Ôn hình khối", "Quả bóng gần với dạng nào?", "⚽", "Khối cầu", "Khối hộp", "Hình tam giác", "Quả bóng có dạng khối cầu.", i), textQ(s(2), "Ôn vị trí", "Chữ A ở đâu so với chữ B?", "A   B", "Bên trái", "Bên phải", "Bên dưới", "A ở bên trái B.", i + 1), textQ(s(3), "Xếp chồng", "Khối nào đang ở trên?", "🟥\n🟦", "Khối đỏ", "Khối xanh", "Không có khối nào", "Khối đỏ ở trên khối xanh.", i + 2))
        17 -> listOf(countQ(s(1), 10, "•", i), compareQ(s(2), 4, 9, i + 1), q(s(3), "Sắp xếp số", "Số lớn nhất là số nào?", "3  ·  8  ·  6", "8", "6", "3", "8 lớn nhất trong ba số.", i + 2))
        18 -> listOf(calcQ(s(1), 5, "+", 4, i), calcQ(s(2), 8, "-", 6, i + 1), q(s(3), "Tìm số bí mật", "Điền số còn thiếu.", "?  +  3  =  10", "7", "6", "8", "7 + 3 = 10.", i + 2))
        19 -> listOf(textQ(s(1), "Ôn hình học", "Biển báo này gần với hình nào?", "🔺", "Tam giác", "Hình vuông", "Hình tròn", "Biển báo có dạng tam giác.", i), textQ(s(2), "Đếm hình", "Có mấy hình vuông?", "□  ○  □  △  □", "3", "2", "4", "Có ba hình vuông.", i + 1), textQ(s(3), "Khối quen thuộc", "Hộp quà gần với khối nào?", "🎁", "Khối hộp", "Khối cầu", "Hình tròn", "Hộp quà có dạng khối hộp.", i + 2))
        20 -> listOf(calcQ(s(1), 4, "+", 6, i), compareQ(s(2), 7, 9, i + 1), textQ(s(3), "Ôn tập chung", "Hình nào có ba cạnh?", "□  △  ○", "△", "□", "○", "Tam giác có ba cạnh.", i + 2))
        21 -> listOf(q(s(1), "Chục và đơn vị", "Số 34 có mấy chục?", "34", "3", "4", "34", "34 gồm 3 chục và 4 đơn vị.", i), q(s(2), "Ghép số", "5 chục và 2 đơn vị là số nào?", "50  +  2", "52", "25", "502", "5 chục và 2 đơn vị là 52.", i + 1), q(s(3), "Đọc số", "“Bốn mươi bảy” là số nào?", "bốn mươi bảy", "47", "74", "407", "Bốn mươi bảy viết là 47.", i + 2))
        22 -> listOf(compareQ(s(1), 42, 38, i), compareQ(s(2), 56, 65, i + 1), compareQ(s(3), 77, 77, i + 2))
        23 -> listOf(q(s(1), "Số liền sau", "Số nào đứng sau 68?", "67  68  ?", "69", "67", "70", "Sau 68 là 69.", i), q(s(2), "Số liền trước", "Số nào đứng trước 90?", "?  90  91", "89", "88", "91", "Trước 90 là 89.", i + 1), q(s(3), "Đếm chục", "Số tròn chục còn thiếu là gì?", "20  30  ?  50", "40", "35", "60", "Giữa 30 và 50 là 40.", i + 2))
        24 -> listOf(q(s(1), "Ôn số đến 100", "Số 86 có mấy đơn vị?", "86", "6", "8", "86", "86 gồm 8 chục và 6 đơn vị.", i), compareQ(s(2), 29, 31, i + 1), q(s(3), "Xếp thứ tự", "Số lớn nhất là số nào?", "18  ·  81  ·  48", "81", "48", "18", "81 là số lớn nhất.", i + 2))
        25 -> listOf(textQ(s(1), "Dài hơn", "Dải nào dài hơn?", "━━━━   ━━", "Dải bên trái", "Dải bên phải", "Hai dải bằng nhau", "Dải bên trái dài hơn.", i), textQ(s(2), "Ngắn hơn", "Bút nào ngắn hơn?", "✏️✏️✏️   ✏️", "Bút bên phải", "Bút bên trái", "Hai bút bằng nhau", "Hình chiếc bút bên phải ngắn hơn.", i + 1), textQ(s(3), "So sánh", "Hai đoạn bằng nhau gọi là gì?", "━━━   ━━━", "Dài bằng nhau", "Dài hơn", "Ngắn hơn", "Hai đoạn có cùng độ dài.", i + 2))
        26 -> listOf(q(s(1), "Xăng-ti-mét", "Đơn vị nào dùng để đo chiếc bút?", "📏", "cm", "kg", "giờ", "Xăng-ti-mét, viết tắt cm, dùng đo độ dài nhỏ.", i, OptionKind.Text), q(s(2), "Đọc độ dài", "Đọc số đo 8 cm thế nào?", "8 cm", "tám xăng-ti-mét", "tám giờ", "tám ki-lô-gam", "8 cm đọc là tám xăng-ti-mét.", i + 1, OptionKind.Text), q(s(3), "Vạch số", "Từ vạch 0 đến vạch 6 dài bao nhiêu?", "0 ━━━━━ 6", "6 cm", "5 cm", "7 cm", "Độ dài là 6 cm.", i + 2, OptionKind.Text))
        27 -> listOf(q(s(1), "Ước lượng", "Chiếc bút chì thường gần với số đo nào?", "✏️", "15 cm", "1 cm", "90 cm", "Bút chì thường dài khoảng 15 cm.", i, OptionKind.Text), q(s(2), "Đo đúng cách", "Đầu vật cần đặt ở vạch nào của thước?", "📏", "Vạch 0", "Vạch 5", "Bất kì vạch nào", "Đặt một đầu vật trùng vạch 0.", i + 1, OptionKind.Text), q(s(3), "Chọn dụng cụ", "Dùng gì để đo chiều dài quyển vở?", "📒", "Thước thẳng", "Đồng hồ", "Cốc nước", "Thước thẳng dùng để đo độ dài.", i + 2, OptionKind.Text))
        28 -> listOf(q(s(1), "Ôn đo độ dài", "12 cm và 9 cm, số đo nào dài hơn?", "12 cm  ?  9 cm", "12 cm", "9 cm", "Bằng nhau", "12 cm dài hơn 9 cm.", i, OptionKind.Text), q(s(2), "Đoạn còn thiếu", "5 cm thêm 3 cm được bao nhiêu?", "5 cm + 3 cm", "8 cm", "7 cm", "9 cm", "5 cm + 3 cm = 8 cm.", i + 1, OptionKind.Text), q(s(3), "Đọc thước", "Đoạn từ 2 cm đến 7 cm dài bao nhiêu?", "2 ━━━ 7", "5 cm", "7 cm", "9 cm", "7 - 2 = 5 cm.", i + 2, OptionKind.Text))
        29 -> listOf(calcQ(s(1), 23, "+", 4, i), calcQ(s(2), 51, "+", 7, i + 1), calcQ(s(3), 64, "+", 5, i + 2))
        30 -> listOf(calcQ(s(1), 23, "+", 14, i), calcQ(s(2), 41, "+", 26, i + 1), calcQ(s(3), 35, "+", 42, i + 2))
        31 -> listOf(calcQ(s(1), 28, "-", 5, i), calcQ(s(2), 67, "-", 4, i + 1), calcQ(s(3), 95, "-", 3, i + 2))
        32 -> listOf(calcQ(s(1), 48, "-", 25, i), calcQ(s(2), 76, "-", 34, i + 1), calcQ(s(3), 89, "-", 47, i + 2))
        33 -> listOf(calcQ(s(1), 32, "+", 16, i), calcQ(s(2), 75, "-", 23, i + 1), q(s(3), "Bài toán nhỏ", "Lan có 24 nhãn vở, được thêm 5. Lan có tất cả bao nhiêu?", "24 + 5", "29", "19", "30", "24 + 5 = 29 nhãn vở.", i + 2))
        34 -> listOf(q(s(1), "Kim đồng hồ", "Kim phút chỉ số 12, kim giờ chỉ số 7. Mấy giờ?", "🕖", "7 giờ", "12 giờ", "5 giờ", "Đồng hồ chỉ 7 giờ.", i, OptionKind.Text), q(s(2), "Buổi sáng", "Bé thường đến lớp lúc nào?", "🏫", "7 giờ", "12 giờ đêm", "3 giờ sáng", "7 giờ là thời điểm phù hợp để đến lớp.", i + 1, OptionKind.Text), q(s(3), "Xem giờ", "Đồng hồ này chỉ mấy giờ?", "🕘", "9 giờ", "6 giờ", "12 giờ", "Biểu tượng đồng hồ chỉ 9 giờ.", i + 2, OptionKind.Text))
        35 -> listOf(textQ(s(1), "Ngày trong tuần", "Sau thứ Hai là thứ mấy?", "Thứ Hai → ?", "Thứ Ba", "Thứ Tư", "Chủ nhật", "Sau thứ Hai là thứ Ba.", i), textQ(s(2), "Cuối tuần", "Ngày nào đứng sau thứ Bảy?", "Thứ Bảy → ?", "Chủ nhật", "Thứ Sáu", "Thứ Hai", "Sau thứ Bảy là Chủ nhật.", i + 1), q(s(3), "Một tuần", "Một tuần có bao nhiêu ngày?", "📅", "7", "5", "10", "Một tuần có 7 ngày.", i + 2))
        36 -> listOf(textQ(s(1), "Xem lịch", "Nếu hôm nay là thứ Tư, ngày mai là thứ mấy?", "Hôm nay: Thứ Tư", "Thứ Năm", "Thứ Ba", "Thứ Sáu", "Ngày mai của thứ Tư là thứ Năm.", i), q(s(2), "Giờ đúng", "Bé ăn trưa lúc 11 giờ. Chọn giờ đúng.", "🍱", "11 giờ", "1 giờ", "7 giờ", "Giờ ăn trưa trong câu là 11 giờ.", i + 1, OptionKind.Text), textQ(s(3), "Hôm qua", "Nếu hôm nay là thứ Sáu, hôm qua là thứ mấy?", "? → Thứ Sáu", "Thứ Năm", "Thứ Bảy", "Thứ Tư", "Hôm qua của thứ Sáu là thứ Năm.", i + 2))
        37 -> listOf(textQ(s(1), "Ôn thời gian", "Sau thứ Năm là ngày nào?", "Thứ Năm → ?", "Thứ Sáu", "Thứ Tư", "Chủ nhật", "Sau thứ Năm là thứ Sáu.", i), q(s(2), "Đọc giờ", "Đồng hồ chỉ mấy giờ?", "🕒", "3 giờ", "6 giờ", "9 giờ", "Biểu tượng đồng hồ chỉ 3 giờ.", i + 1, OptionKind.Text), textQ(s(3), "Lịch học", "Ngày đi học đầu tuần thường là ngày nào?", "📚", "Thứ Hai", "Thứ Bảy", "Chủ nhật", "Thứ Hai là ngày đầu tuần học.", i + 2))
        38 -> listOf(calcQ(s(1), 6, "+", 3, i), calcQ(s(2), 10, "-", 8, i + 1), compareQ(s(3), 5, 7, i + 2))
        39 -> listOf(calcQ(s(1), 34, "+", 25, i), calcQ(s(2), 87, "-", 45, i + 1), compareQ(s(3), 62, 26, i + 2))
        40 -> listOf(textQ(s(1), "Ôn hình học", "Đâu là hình chữ nhật?", "□  ▭  ○", "▭", "□", "○", "Hình chữ nhật thường có hai cạnh dài và hai cạnh ngắn.", i), q(s(2), "Ôn đo lường", "10 cm thêm 6 cm bằng bao nhiêu?", "10 cm + 6 cm", "16 cm", "14 cm", "17 cm", "10 + 6 = 16 cm.", i + 1, OptionKind.Text), textQ(s(3), "Ôn vị trí", "Ngôi sao ở đâu so với hình tròn?", "●   ⭐", "Bên phải", "Bên trái", "Bên trên", "Ngôi sao ở bên phải hình tròn.", i + 2))
        else -> listOf(calcQ(s(1), 27, "+", 12, i), q(s(2), "Ôn tập chung", "Đồng hồ này chỉ mấy giờ?", "🕕", "6 giờ", "3 giờ", "9 giờ", "Biểu tượng đồng hồ chỉ 6 giờ.", i + 1, OptionKind.Text), textQ(s(3), "Ôn tập chung", "Vật nào gần với khối hộp chữ nhật?", "📦", "Hộp giấy", "Quả bóng", "Chiếc nón", "Hộp giấy có dạng khối hộp chữ nhật.", i + 2))
    }
}

private val mathTitles = listOf(
    "Các số 0, 1, 2, 3, 4, 5",
    "Các số 6, 7, 8, 9, 10",
    "Nhiều hơn, ít hơn, bằng nhau",
    "So sánh số",
    "Mấy và mấy",
    "Luyện tập chung",
    "Hình vuông, hình tròn, hình tam giác, hình chữ nhật",
    "Thực hành lắp ghép, xếp hình",
    "Luyện tập chung",
    "Phép cộng trong phạm vi 10",
    "Phép trừ trong phạm vi 10",
    "Bảng cộng, bảng trừ trong phạm vi 10",
    "Luyện tập chung",
    "Khối lập phương, khối hộp chữ nhật",
    "Vị trí, định hướng trong không gian",
    "Luyện tập chung",
    "Ôn tập các số trong phạm vi 10",
    "Ôn tập phép cộng, phép trừ trong phạm vi 10",
    "Ôn tập hình học",
    "Ôn tập chung",
    "Số có hai chữ số",
    "So sánh số có hai chữ số",
    "Bảng các số từ 1 đến 100",
    "Luyện tập chung",
    "Dài hơn, ngắn hơn",
    "Đơn vị đo độ dài",
    "Thực hành ước lượng và đo độ dài",
    "Luyện tập chung",
    "Phép cộng số có hai chữ số với số có một chữ số",
    "Phép cộng số có hai chữ số với số có hai chữ số",
    "Phép trừ số có hai chữ số cho số có một chữ số",
    "Phép trừ số có hai chữ số cho số có hai chữ số",
    "Luyện tập chung",
    "Xem giờ đúng trên đồng hồ",
    "Các ngày trong tuần",
    "Thực hành xem lịch và giờ",
    "Luyện tập chung",
    "Ôn tập các số và phép tính trong phạm vi 10",
    "Ôn tập các số và phép tính trong phạm vi 100",
    "Ôn tập hình học và đo lường",
    "Ôn tập chung",
)

private fun mathStrand(order: Int): String = when (order) {
    in 1..6 -> "Chủ đề 1 · Các số từ 0 đến 10"
    in 7..9 -> "Chủ đề 2 · Một số hình phẳng"
    in 10..13 -> "Chủ đề 3 · Cộng, trừ trong phạm vi 10"
    in 14..16 -> "Chủ đề 4 · Một số hình khối"
    in 17..20 -> "Chủ đề 5 · Ôn tập học kì I"
    in 21..24 -> "Chủ đề 6 · Các số đến 100"
    in 25..28 -> "Chủ đề 7 · Độ dài và đo độ dài"
    in 29..33 -> "Chủ đề 8 · Cộng, trừ trong phạm vi 100"
    in 34..37 -> "Chủ đề 9 · Thời gian, giờ và lịch"
    else -> "Chủ đề 10 · Ôn tập cuối năm"
}

val vietnameseTextbookLessons: List<CurriculumLesson> = buildList {
    phonicsSeeds.forEachIndexed { index, seed -> add(phonicsLesson(index + 1, seed)) }
    var order = 1
    readingThemes.forEach { theme ->
        theme.seeds.forEach { seed ->
            add(readingLesson(order, theme, seed))
            order += 1
        }
    }
}

val mathTextbookLessons: List<CurriculumLesson> = mathTitles.mapIndexed { index, title ->
    val order = index + 1
    CurriculumLesson(
        id = "toan-${order.toString().padStart(3, '0')}",
        subject = SchoolSubject.Math,
        volume = if (order <= 20) 1 else 2,
        bookOrder = order,
        title = title,
        strand = mathStrand(order),
        challenges = mathChallenges(order).mapIndexed { index, challenge ->
            challenge.copy(
                stage = LearningStage.entries[index],
                presentation = if (index == 0) StepPresentation.ListenAndLearn else StepPresentation.Choice,
                instruction = if (index == 0) "Nhìn ví dụ và nghe Mầm giải thích từng bước." else challenge.instruction,
                spokenPrompt = if (index == 0) {
                    "Con cùng xem ví dụ nhé. ${challenge.instruction} ${challenge.explanation}"
                } else {
                    challenge.spokenPrompt
                },
            )
        },
    )
}

val curriculumLessons: List<CurriculumLesson> =
    vietnameseTextbookLessons + mathTextbookLessons + extendedCurriculumLessons

val totalCurriculumChallenges: Int = curriculumLessons.sumOf { it.challenges.size }
