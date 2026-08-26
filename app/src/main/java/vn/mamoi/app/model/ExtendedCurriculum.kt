package vn.mamoi.app.model

private data class ActivitySeed(
    val title: String,
    val strand: String,
    val icon: String,
    val action: String,
    val sequenceLabel: String? = null,
)

private fun activityOptions(
    correct: Pair<String, String>,
    wrong: List<Pair<String, String>>,
    correctIndex: Int,
): List<AnswerOption> {
    val options = wrong.map { AnswerOption(it.first, it.second, false) }.toMutableList()
    options.add(correctIndex.coerceIn(0, 2), AnswerOption(correct.first, correct.second, true))
    return options
}

private fun activityStep(
    id: String,
    subject: SchoolSubject,
    title: String,
    instruction: String,
    visual: String,
    correct: Pair<String, String>,
    wrong: List<Pair<String, String>>,
    explanation: String,
    index: Int,
    kind: OptionKind = OptionKind.Text,
    spokenPrompt: String = instruction,
    stage: LearningStage = LearningStage.Practice,
    presentation: StepPresentation = StepPresentation.Choice,
) = LessonStep(
    id = id,
    subject = subject.shortLabel,
    title = title,
    instruction = instruction,
    spokenPrompt = spokenPrompt,
    visual = visual,
    options = activityOptions(correct, wrong, index % 3),
    explanation = explanation,
    optionKind = kind,
    stage = stage,
    presentation = presentation,
)

private fun subjectIconDistractors(subject: SchoolSubject): List<String> = when (subject) {
    SchoolSubject.NatureAndSociety -> listOf("🎵", "🏀")
    SchoolSubject.Ethics -> listOf("🔢", "🎨")
    SchoolSubject.ExperientialActivities -> listOf("➕", "🎼")
    SchoolSubject.Music -> listOf("📏", "🌱")
    SchoolSubject.Art -> listOf("🎵", "🏃")
    SchoolSubject.PhysicalEducation -> listOf("📖", "🎨")
    else -> listOf("❓", "✦")
}

private fun unsafeChoices(subject: SchoolSubject): List<String> = when (subject) {
    SchoolSubject.Music -> listOf("Mở âm thanh quá lớn", "La hét sát tai bạn")
    SchoolSubject.Art -> listOf("Vứt đồ dùng bừa bãi", "Dùng kéo mà không xin phép")
    SchoolSubject.PhysicalEducation -> listOf("Tập ở nơi trơn trượt", "Bỏ qua khởi động")
    else -> listOf("Bỏ mặc, không quan tâm", "Chọn cách thiếu an toàn")
}

private fun activityLesson(
    subject: SchoolSubject,
    prefix: String,
    order: Int,
    seed: ActivitySeed,
): CurriculumLesson {
    val id = "$prefix-${order.toString().padStart(3, '0')}"
    val iconDistractors = subjectIconDistractors(subject)
    val wrongActions = unsafeChoices(subject)
    return CurriculumLesson(
        id = id,
        subject = subject,
        volume = 1,
        bookOrder = order,
        title = seed.title,
        strand = seed.strand,
        sequenceLabel = seed.sequenceLabel ?: "Bài $order",
        challenges = listOf(
            activityStep(
                "$id-1", subject, "Khám phá bài hôm nay", "Nhìn hình và nghe Mầm giới thiệu hoạt động.", seed.icon,
                seed.icon to seed.title,
                iconDistractors.map { it to "$it · Chủ đề khác" },
                "Biểu tượng ${seed.icon} gợi đúng nội dung “${seed.title}”.", order,
                OptionKind.Picture,
                spokenPrompt = "Hôm nay mình học bài ${seed.title}. Hoạt động của con là: ${seed.action}.",
                stage = LearningStage.Explore,
                presentation = StepPresentation.ListenAndLearn,
            ),
            activityStep(
                "$id-2", subject, "Chọn việc nên làm", "Lựa chọn nào phù hợp và an toàn?", "💭",
                "✓" to seed.action,
                wrongActions.map { "×" to it },
                "${seed.action} là cách làm phù hợp với bài học.", order + 1,
                spokenPrompt = "Con hãy chọn việc phù hợp và an toàn trong bài ${seed.title}.",
                stage = LearningStage.Practice,
            ),
            activityStep(
                "$id-3", subject, "Thử thách ngoài màn hình",
                "Con hãy ${seed.action.lowercase()} trong một phút, rồi chọn thẻ hoàn thành.", "🚀",
                "★" to "Con đã làm xong",
                listOf("…" to "Con chưa thực hiện", "↷" to "Con bỏ qua luôn"),
                "Tuyệt lắm! Học bằng hành động giúp con nhớ lâu hơn.", order + 2,
                spokenPrompt = "Bây giờ con rời mắt khỏi màn hình và ${seed.action.lowercase()} trong một phút. Làm xong con hãy chạm vào thẻ Con đã làm xong.",
                stage = LearningStage.Apply,
            ),
        ),
    )
}

private val ethicsSeeds = listOf(
    ActivitySeed("Em giữ sạch đôi tay", "Chủ đề 1 · Chăm sóc bản thân", "🧼", "Rửa tay đúng các bước"),
    ActivitySeed("Em giữ sạch răng miệng", "Chủ đề 1 · Chăm sóc bản thân", "🪥", "Chải răng nhẹ nhàng, đúng cách"),
    ActivitySeed("Em tắm, gội sạch sẽ", "Chủ đề 1 · Chăm sóc bản thân", "🚿", "Chuẩn bị khăn và quần áo sạch"),
    ActivitySeed("Em giữ trang phục gọn gàng, sạch sẽ", "Chủ đề 1 · Chăm sóc bản thân", "👕", "Gấp một chiếc áo gọn gàng"),
    ActivitySeed("Gia đình của em", "Chủ đề 2 · Yêu thương gia đình", "👨‍👩‍👧", "Nói một lời yêu thương với người thân"),
    ActivitySeed("Lễ phép, vâng lời ông bà, cha mẹ, anh chị", "Chủ đề 3 · Quan tâm người thân", "🙏", "Chào hỏi người thân lễ phép"),
    ActivitySeed("Quan tâm, chăm sóc ông bà", "Chủ đề 3 · Quan tâm người thân", "👵", "Hỏi thăm sức khỏe ông bà"),
    ActivitySeed("Quan tâm, chăm sóc cha mẹ", "Chủ đề 3 · Quan tâm người thân", "💞", "Giúp cha mẹ một việc vừa sức"),
    ActivitySeed("Chăm sóc, giúp đỡ em nhỏ", "Chủ đề 3 · Quan tâm người thân", "🧸", "Nhường em nhỏ một món đồ chơi"),
    ActivitySeed("Đi học đúng giờ", "Chủ đề 4 · Nội quy trường, lớp", "⏰", "Chuẩn bị cặp sách từ tối hôm trước"),
    ActivitySeed("Học bài và làm bài đầy đủ", "Chủ đề 4 · Nội quy trường, lớp", "📚", "Hoàn thành một nhiệm vụ học tập"),
    ActivitySeed("Giữ trật tự trong trường, lớp", "Chủ đề 4 · Nội quy trường, lớp", "🤫", "Ngồi ngay ngắn và lắng nghe"),
    ActivitySeed("Giữ gìn tài sản của trường, lớp", "Chủ đề 4 · Nội quy trường, lớp", "🏫", "Sắp xếp bàn ghế nhẹ nhàng"),
    ActivitySeed("Giữ vệ sinh trường, lớp", "Chủ đề 4 · Nội quy trường, lớp", "🗑️", "Bỏ một mẩu rác đúng chỗ"),
    ActivitySeed("Gọn gàng, ngăn nắp", "Chủ đề 5 · Sinh hoạt nền nếp", "🧺", "Cất ba món đồ về đúng chỗ"),
    ActivitySeed("Học tập, sinh hoạt đúng giờ", "Chủ đề 5 · Sinh hoạt nền nếp", "🗓️", "Xem lại lịch sinh hoạt hôm nay"),
    ActivitySeed("Tự giác học tập", "Chủ đề 6 · Tự giác làm việc của mình", "✏️", "Tự bắt đầu một việc học nhỏ"),
    ActivitySeed("Tự giác tham gia các hoạt động ở trường", "Chủ đề 6 · Tự giác làm việc của mình", "🙋", "Chủ động giơ tay tham gia"),
    ActivitySeed("Tự giác làm việc nhà", "Chủ đề 6 · Tự giác làm việc của mình", "🧹", "Làm một việc nhà vừa sức"),
    ActivitySeed("Không nói dối", "Chủ đề 7 · Thật thà", "💬", "Kể lại một việc bằng lời chân thật"),
    ActivitySeed("Không tự ý lấy và sử dụng đồ của người khác", "Chủ đề 7 · Thật thà", "✋", "Xin phép trước khi mượn đồ"),
    ActivitySeed("Nhặt được của rơi trả lại người đánh mất", "Chủ đề 7 · Thật thà", "👛", "Đưa đồ nhặt được cho người lớn tin cậy"),
    ActivitySeed("Biết nhận lỗi", "Chủ đề 7 · Thật thà", "🤝", "Nói lời xin lỗi chân thành"),
    ActivitySeed("Phòng, tránh tai nạn giao thông", "Chủ đề 8 · Phòng tránh tai nạn", "🚦", "Nhắc lại quy tắc dừng khi đèn đỏ"),
    ActivitySeed("Phòng, tránh đuối nước", "Chủ đề 8 · Phòng tránh tai nạn", "🛟", "Nhắc lại quy tắc chỉ xuống nước cùng người lớn"),
    ActivitySeed("Phòng, tránh bỏng", "Chủ đề 8 · Phòng tránh tai nạn", "🔥", "Chỉ ra một vật nóng cần tránh xa"),
    ActivitySeed("Phòng, tránh thương tích do ngã", "Chủ đề 8 · Phòng tránh tai nạn", "🪜", "Chọn lối đi khô ráo, an toàn"),
    ActivitySeed("Phòng, tránh điện giật", "Chủ đề 8 · Phòng tránh tai nạn", "⚡", "Nhắc lại quy tắc không chạm ổ điện"),
    ActivitySeed("Phòng, tránh ngộ độc thực phẩm", "Chủ đề 8 · Phòng tránh tai nạn", "🥗", "Kiểm tra thức ăn cùng người lớn trước khi ăn"),
    ActivitySeed("Phòng, tránh xâm hại", "Chủ đề 8 · Phòng tránh tai nạn", "🛡️", "Tập nói không, rời đi và kể với người tin cậy"),
)

private val natureSeeds = listOf(
    ActivitySeed("Kể về gia đình", "Chủ đề 1 · Gia đình", "👨‍👩‍👧", "Kể tên những người trong gia đình"),
    ActivitySeed("Ngôi nhà của em", "Chủ đề 1 · Gia đình", "🏠", "Chỉ ra hai khu vực trong nhà"),
    ActivitySeed("Đồ dùng trong nhà", "Chủ đề 1 · Gia đình", "🪑", "Kể tên ba đồ dùng quen thuộc"),
    ActivitySeed("An toàn khi sử dụng đồ dùng trong nhà", "Chủ đề 1 · Gia đình", "⚠️", "Chỉ ra một đồ dùng cần người lớn hỗ trợ"),
    ActivitySeed("Ôn tập chủ đề Gia đình", "Chủ đề 1 · Gia đình", "💞", "Kể một việc cả nhà cùng làm"),
    ActivitySeed("Lớp học của em", "Chủ đề 2 · Trường học", "🧑‍🏫", "Quan sát và kể ba đồ vật trong lớp"),
    ActivitySeed("Cùng khám phá trường học", "Chủ đề 2 · Trường học", "🏫", "Kể tên hai nơi trong trường"),
    ActivitySeed("Cùng vui ở trường", "Chủ đề 2 · Trường học", "🛝", "Chọn một trò chơi an toàn cùng bạn"),
    ActivitySeed("Ôn tập chủ đề Trường học", "Chủ đề 2 · Trường học", "📚", "Kể một nội quy của trường"),
    ActivitySeed("Cùng khám phá quang cảnh xung quanh", "Chủ đề 3 · Cộng đồng địa phương", "🏘️", "Quan sát một cảnh vật gần nhà"),
    ActivitySeed("Con người nơi em sống", "Chủ đề 3 · Cộng đồng địa phương", "👥", "Kể một công việc có ích trong cộng đồng"),
    ActivitySeed("Vui đón Tết", "Chủ đề 3 · Cộng đồng địa phương", "🧧", "Kể một hoạt động ngày Tết"),
    ActivitySeed("An toàn trên đường", "Chủ đề 3 · Cộng đồng địa phương", "🚸", "Quan sát hai phía trước khi qua đường cùng người lớn"),
    ActivitySeed("Ôn tập chủ đề Cộng đồng địa phương", "Chủ đề 3 · Cộng đồng địa phương", "🗺️", "Kể một địa điểm công cộng gần nhà"),
    ActivitySeed("Cây xung quanh em", "Chủ đề 4 · Thực vật và động vật", "🌳", "Quan sát thân và lá của một cây"),
    ActivitySeed("Chăm sóc và bảo vệ cây trồng", "Chủ đề 4 · Thực vật và động vật", "🪴", "Tưới một lượng nước vừa đủ cho cây"),
    ActivitySeed("Con vật quanh em", "Chủ đề 4 · Thực vật và động vật", "🐾", "Kể tên hai con vật quanh em"),
    ActivitySeed("Chăm sóc và bảo vệ vật nuôi", "Chủ đề 4 · Thực vật và động vật", "🐶", "Chuẩn bị nước sạch cho vật nuôi cùng người lớn"),
    ActivitySeed("Ôn tập chủ đề Thực vật và động vật", "Chủ đề 4 · Thực vật và động vật", "🌿", "Nêu một điểm khác nhau giữa cây và con vật"),
    ActivitySeed("Cơ thể em", "Chủ đề 5 · Con người và sức khỏe", "🧍", "Chỉ và gọi tên ba bộ phận cơ thể"),
    ActivitySeed("Các giác quan của cơ thể", "Chủ đề 5 · Con người và sức khỏe", "👀", "Kể tên năm giác quan"),
    ActivitySeed("Ăn, uống hằng ngày", "Chủ đề 5 · Con người và sức khỏe", "🥗", "Chọn một món ăn lành mạnh"),
    ActivitySeed("Vận động và nghỉ ngơi", "Chủ đề 5 · Con người và sức khỏe", "😴", "Vươn vai rồi nghỉ mắt khỏi màn hình"),
    ActivitySeed("Tự bảo vệ mình", "Chủ đề 5 · Con người và sức khỏe", "🛡️", "Kể tên một người lớn con tin cậy"),
    ActivitySeed("Ôn tập chủ đề Con người và sức khỏe", "Chủ đề 5 · Con người và sức khỏe", "❤️", "Nói một thói quen tốt cho sức khỏe"),
    ActivitySeed("Cùng khám phá bầu trời", "Chủ đề 6 · Trái Đất và bầu trời", "🌤️", "Quan sát bầu trời từ nơi an toàn"),
    ActivitySeed("Thời tiết luôn thay đổi", "Chủ đề 6 · Trái Đất và bầu trời", "🌦️", "Chọn trang phục hợp thời tiết hôm nay"),
    ActivitySeed("Ôn tập chủ đề Trái Đất và bầu trời", "Chủ đề 6 · Trái Đất và bầu trời", "🌍", "Kể một dấu hiệu của thời tiết"),
)

private val experientialSeeds = listOf(
    ActivitySeed("Làm quen với bạn mới", "Chủ đề 1 · Chào năm học mới", "👋", "Tự giới thiệu tên mình bằng một câu"),
    ActivitySeed("Những việc nên làm trong giờ học, giờ chơi", "Chủ đề 1 · Chào năm học mới", "🏫", "Nêu một việc nên làm trong giờ học"),
    ActivitySeed("Cảm xúc của em", "Chủ đề 2 · Em biết yêu thương", "😊", "Gọi tên cảm xúc của con lúc này"),
    ActivitySeed("Yêu thương con người", "Chủ đề 2 · Em biết yêu thương", "💗", "Làm một việc tử tế nhỏ"),
    ActivitySeed("Thân thiện với bạn bè", "Chủ đề 3 · Truyền thống trường em", "🤝", "Mời một bạn cùng tham gia hoạt động"),
    ActivitySeed("Thực hiện năm điều Bác Hồ dạy", "Chủ đề 3 · Truyền thống trường em", "⭐", "Nói một điều tốt con sẽ thực hiện"),
    ActivitySeed("Kính yêu thầy cô", "Chủ đề 3 · Truyền thống trường em", "💐", "Nói lời cảm ơn thầy cô"),
    ActivitySeed("An toàn khi vui chơi", "Chủ đề 4 · An toàn cho em", "🛝", "Kiểm tra chỗ chơi trước khi bắt đầu"),
    ActivitySeed("Phòng tránh bị bắt nạt", "Chủ đề 4 · An toàn cho em", "🛡️", "Tập nói dừng lại và báo người lớn tin cậy"),
    ActivitySeed("Sử dụng an toàn đồ dùng trong gia đình", "Chủ đề 4 · An toàn cho em", "⚠️", "Chỉ ra một đồ dùng không được tự ý sử dụng"),
    ActivitySeed("Chân dung của em", "Chủ đề 5 · Em quý trọng bản thân", "🪞", "Nói một điểm con yêu quý ở bản thân"),
    ActivitySeed("Giữ vệ sinh cá nhân", "Chủ đề 5 · Em quý trọng bản thân", "🧼", "Rửa tay hoặc chải tóc gọn gàng"),
    ActivitySeed("Ăn uống hợp lí", "Chủ đề 5 · Em quý trọng bản thân", "🍎", "Chọn một món tốt cho sức khỏe"),
    ActivitySeed("Sử dụng trang phục hằng ngày", "Chủ đề 5 · Em quý trọng bản thân", "👕", "Chọn trang phục hợp thời tiết"),
    ActivitySeed("Sắp xếp nhà cửa gọn gàng để đón Tết", "Chủ đề 6 · Vui đón mùa xuân", "🧹", "Cất gọn ba món đồ cùng gia đình"),
    ActivitySeed("Ứng xử khi được nhận quà ngày Tết", "Chủ đề 6 · Vui đón mùa xuân", "🎁", "Tập nói lời cảm ơn khi nhận quà"),
    ActivitySeed("Hàng xóm nhà em", "Chủ đề 7 · Hoạt động cộng đồng", "🏘️", "Chào hỏi một người hàng xóm quen biết"),
    ActivitySeed("Em tham gia các hoạt động xã hội", "Chủ đề 7 · Hoạt động cộng đồng", "🙋", "Kể một hoạt động cộng đồng phù hợp với trẻ"),
    ActivitySeed("Thiên nhiên tươi đẹp quê em", "Chủ đề 8 · Quê hương tươi đẹp", "🏞️", "Quan sát một vẻ đẹp thiên nhiên quanh em"),
    ActivitySeed("Em bảo vệ cảnh quan thiên nhiên", "Chủ đề 8 · Quê hương tươi đẹp", "🌿", "Nhặt một mẩu rác bằng dụng cụ an toàn"),
    ActivitySeed("Giữ gìn môi trường sạch, đẹp", "Chủ đề 9 · Em bảo vệ môi trường", "♻️", "Phân loại một món rác cùng người lớn"),
)

private val artSeeds = listOf(
    ActivitySeed("Mĩ thuật trong nhà trường", "Sáng tạo và cảm thụ mĩ thuật", "🎨", "Tìm ba đồ dùng mĩ thuật", "Chủ đề 1"),
    ActivitySeed("Sáng tạo từ những chấm màu", "Sáng tạo và cảm thụ mĩ thuật", "🔴", "Chấm màu tạo một bông hoa", "Chủ đề 2"),
    ActivitySeed("Nét vẽ của em", "Sáng tạo và cảm thụ mĩ thuật", "➰", "Vẽ ba loại nét khác nhau", "Chủ đề 3"),
    ActivitySeed("Sáng tạo từ những hình cơ bản", "Sáng tạo và cảm thụ mĩ thuật", "🔺", "Ghép các hình thành một con vật", "Chủ đề 4"),
    ActivitySeed("Màu cơ bản trong mĩ thuật", "Sáng tạo và cảm thụ mĩ thuật", "🎨", "Chỉ ra màu đỏ, vàng và xanh lam", "Chủ đề 5"),
    ActivitySeed("Sáng tạo từ những khối cơ bản", "Sáng tạo và cảm thụ mĩ thuật", "🧊", "Xếp hộp giấy thành một mô hình", "Chủ đề 6"),
    ActivitySeed("Hoa, quả", "Sáng tạo và cảm thụ mĩ thuật", "🍎", "Vẽ một loại hoa hoặc quả", "Chủ đề 7"),
    ActivitySeed("Người thân của em", "Sáng tạo và cảm thụ mĩ thuật", "💌", "Trang trí tấm thiếp tặng người thân", "Chủ đề 8"),
    ActivitySeed("Em là học sinh lớp 1", "Sáng tạo và cảm thụ mĩ thuật", "🎒", "Vẽ một hoạt động con thích ở lớp", "Chủ đề 9"),
)

private val musicSeeds = listOf(
    ActivitySeed("Âm thanh kì diệu", "Hát · nghe nhạc · đọc nhạc", "🎵", "Nhắm mắt và nhận biết hai âm thanh quanh em", "Chủ đề 1"),
    ActivitySeed("Việt Nam yêu thương", "Hát · nhạc cụ · nghe nhạc", "🇻🇳", "Vỗ tay đều theo nhịp bốn tiếng", "Chủ đề 2"),
    ActivitySeed("Mái trường thân yêu", "Hát · đọc nhạc · nghe nhạc", "🏫", "Hát một câu về trường với âm lượng vừa phải", "Chủ đề 3"),
    ActivitySeed("Vòng tay bè bạn", "Hát · nhạc cụ · nghe nhạc", "🤝", "Gõ nhịp và mời một người cùng làm", "Chủ đề 4"),
    ActivitySeed("Nhịp điệu mùa xuân", "Hát · đọc nhạc · nghe nhạc", "🌸", "Vỗ một âm dài rồi ba âm ngắn", "Chủ đề 5"),
    ActivitySeed("Về miền dân ca", "Hát · nhạc cụ · nghe nhạc", "🥁", "Gõ phách đều bằng hai que an toàn", "Chủ đề 6"),
    ActivitySeed("Gia đình", "Hát · đọc nhạc · nghe nhạc", "👨‍👩‍👧", "Hát tặng gia đình một câu ngắn", "Chủ đề 7"),
    ActivitySeed("Vui đón hè", "Hát · nhạc cụ · vận động", "🌞", "Gõ nhịp và vận động nhẹ theo ý thích", "Chủ đề 8"),
)

private val physicalEducationSeeds = listOf(
    ActivitySeed("Các tư thế đứng nghiêm, đứng nghỉ", "Vận động cơ bản · Đội hình đội ngũ", "🧍", "Tập đứng nghiêm rồi đứng nghỉ ở nơi thoáng", "Vận động cơ bản · Bài 1"),
    ActivitySeed("Tập hợp đội hình hàng dọc, dóng hàng, điểm số", "Vận động cơ bản · Đội hình đội ngũ", "🚶", "Tập đứng nối hàng với đồ vật làm mốc", "Vận động cơ bản · Bài 2"),
    ActivitySeed("Tập hợp đội hình hàng ngang, dóng hàng, điểm số, dàn hàng, dồn hàng", "Vận động cơ bản · Đội hình đội ngũ", "↔️", "Tập bước sang ngang trong khoảng trống an toàn", "Vận động cơ bản · Bài 3"),
    ActivitySeed("Động tác quay các hướng", "Vận động cơ bản · Đội hình đội ngũ", "🔄", "Tập quay trái và quay phải chậm rãi", "Vận động cơ bản · Bài 4"),
    ActivitySeed("Động tác vươn thở, động tác tay", "Vận động cơ bản · Bài tập thể dục", "🙆", "Vươn thở và đưa tay đúng nhịp", "Bài tập thể dục · Bài 1"),
    ActivitySeed("Động tác chân, động tác vặn mình, động tác bụng", "Vận động cơ bản · Bài tập thể dục", "🤸", "Tập động tác chân nhẹ nhàng", "Bài tập thể dục · Bài 2"),
    ActivitySeed("Động tác phối hợp, động tác điều hòa", "Vận động cơ bản · Bài tập thể dục", "🧘", "Tập thở và điều hòa chậm rãi", "Bài tập thể dục · Bài 3"),
    ActivitySeed("Vận động của đầu, cổ", "Vận động cơ bản · Tư thế và kĩ năng", "🙂", "Nghiêng đầu nhẹ sang hai bên, không xoay mạnh", "Tư thế và kĩ năng · Bài 1"),
    ActivitySeed("Vận động của tay", "Vận động cơ bản · Tư thế và kĩ năng", "💪", "Co duỗi tay nhẹ nhàng trong khoảng trống", "Tư thế và kĩ năng · Bài 2"),
    ActivitySeed("Vận động của chân", "Vận động cơ bản · Tư thế và kĩ năng", "🦵", "Co duỗi chân nhẹ nhàng khi có điểm tựa", "Tư thế và kĩ năng · Bài 3"),
    ActivitySeed("Vận động phối hợp của cơ thể", "Vận động cơ bản · Tư thế và kĩ năng", "🤸", "Phối hợp tay chân chậm theo nhịp", "Tư thế và kĩ năng · Bài 4"),
    ActivitySeed("Vận động phối hợp của cơ thể (tiếp theo)", "Vận động cơ bản · Tư thế và kĩ năng", "🏃", "Đi theo đường thẳng ở nơi không có vật cản", "Tư thế và kĩ năng · Bài 5"),
    ActivitySeed("Làm quen với bóng", "Thể thao tự chọn · Bóng rổ", "🏀", "Lăn bóng bằng hai tay cùng người lớn", "Bóng rổ · Bài 1"),
    ActivitySeed("Động tác di chuyển không bóng", "Thể thao tự chọn · Bóng rổ", "👟", "Bước tiến lùi chậm ở sân phẳng", "Bóng rổ · Bài 2"),
    ActivitySeed("Động tác dẫn bóng", "Thể thao tự chọn · Bóng rổ", "⛹️", "Mô phỏng dẫn bóng ở nơi rộng và an toàn", "Bóng rổ · Bài 3"),
    ActivitySeed("Động tác ném rổ hai tay trước ngực", "Thể thao tự chọn · Bóng rổ", "🏀", "Ném bóng mềm vào rổ thấp cùng người lớn", "Bóng rổ · Bài 4"),
    ActivitySeed("Đi trong nước", "Thể thao tự chọn · Bơi", "🏊", "Mô phỏng động tác trên cạn cùng người lớn", "Bơi · Bài 1"),
    ActivitySeed("Chạy, nhảy trong nước", "Thể thao tự chọn · Bơi", "💦", "Chỉ tập dưới nước khi có giáo viên hoặc người lớn giám sát", "Bơi · Bài 2"),
    ActivitySeed("Lặn, nhịn thở trong nước", "Thể thao tự chọn · Bơi", "🫧", "Tập thở trên cạn và không tự nhịn thở lâu", "Bơi · Bài 3"),
    ActivitySeed("Tập thở có điểm tì", "Thể thao tự chọn · Bơi", "🛟", "Mô phỏng tì tay và thở trên cạn cùng người lớn", "Bơi · Bài 4"),
    ActivitySeed("Tập thở không có điểm tì", "Thể thao tự chọn · Bơi", "🌊", "Chỉ thực hành tại bể bơi có giáo viên hướng dẫn", "Bơi · Bài 5"),
)

val ethicsLessons = ethicsSeeds.mapIndexed { index, seed -> activityLesson(SchoolSubject.Ethics, "dd", index + 1, seed) }
val natureAndSocietyLessons = natureSeeds.mapIndexed { index, seed -> activityLesson(SchoolSubject.NatureAndSociety, "tnxh", index + 1, seed) }
val experientialLessons = experientialSeeds.mapIndexed { index, seed -> activityLesson(SchoolSubject.ExperientialActivities, "hdtn", index + 1, seed) }
val artLessons = artSeeds.mapIndexed { index, seed -> activityLesson(SchoolSubject.Art, "mt", index + 1, seed) }
val musicLessons = musicSeeds.mapIndexed { index, seed -> activityLesson(SchoolSubject.Music, "an", index + 1, seed) }
val physicalEducationLessons = physicalEducationSeeds.mapIndexed { index, seed -> activityLesson(SchoolSubject.PhysicalEducation, "gdtc", index + 1, seed) }

val extendedCurriculumLessons =
    natureAndSocietyLessons + ethicsLessons + experientialLessons + musicLessons + artLessons + physicalEducationLessons
