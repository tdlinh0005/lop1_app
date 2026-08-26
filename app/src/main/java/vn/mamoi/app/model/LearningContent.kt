package vn.mamoi.app.model

import java.time.DayOfWeek
import java.time.LocalDate

enum class AppScreen(val label: String) {
    Home("Hôm nay"),
    Journey("Thư viện"),
    Garden("Khu vườn"),
    Parent("Ba mẹ"),
    Lesson("Bài học"),
}

enum class SchoolSubject(val label: String, val shortLabel: String) {
    Vietnamese("Tiếng Việt", "TIẾNG VIỆT"),
    Math("Toán", "TOÁN HỌC"),
    NatureAndSociety("Tự nhiên & Xã hội", "TỰ NHIÊN & XÃ HỘI"),
    Ethics("Đạo đức", "ĐẠO ĐỨC"),
    ExperientialActivities("Hoạt động trải nghiệm", "TRẢI NGHIỆM"),
    Music("Âm nhạc", "ÂM NHẠC"),
    Art("Mĩ thuật", "MĨ THUẬT"),
    PhysicalEducation("Giáo dục thể chất", "THỂ CHẤT"),
}

enum class OptionKind {
    Picture,
    Text,
    Number,
}

enum class LearningStage(val label: String, val guidance: String) {
    Explore("Khám phá", "Nghe và quan sát"),
    Practice("Luyện tập", "Tự mình chọn đáp án"),
    Apply("Vận dụng", "Dùng điều vừa học"),
}

enum class StepPresentation {
    ListenAndLearn,
    Choice,
}

data class AnswerOption(
    val visual: String,
    val label: String,
    val isCorrect: Boolean,
)

data class LessonStep(
    val id: String,
    val subject: String,
    val title: String,
    val instruction: String,
    val spokenPrompt: String,
    val visual: String,
    val options: List<AnswerOption>,
    val explanation: String,
    val optionKind: OptionKind = OptionKind.Text,
    val isListeningChallenge: Boolean = false,
    val stage: LearningStage = LearningStage.Practice,
    val presentation: StepPresentation = StepPresentation.Choice,
)

data class CurriculumLesson(
    val id: String,
    val subject: SchoolSubject,
    val volume: Int,
    val bookOrder: Int,
    val title: String,
    val strand: String,
    val challenges: List<LessonStep>,
    val sequenceLabel: String? = null,
) {
    val bookLabel: String
        get() = sequenceLabel ?: "Tập $volume · Bài $bookOrder"
}

fun completionMask(stepCount: Int): Int {
    require(stepCount in 1..30) { "Invalid step count: $stepCount" }
    return (1 shl stepCount) - 1
}

fun markChallengeCompleted(mask: Int, stepIndex: Int, stepCount: Int): Int {
    require(stepIndex in 0 until stepCount) { "Invalid lesson step: $stepIndex" }
    return mask or (1 shl stepIndex)
}

fun isChallengeCompleted(mask: Int, stepIndex: Int, stepCount: Int): Boolean =
    stepIndex in 0 until stepCount && mask and (1 shl stepIndex) != 0

fun completedChallengeCount(mask: Int, stepCount: Int): Int =
    (0 until stepCount).count { isChallengeCompleted(mask, it, stepCount) }

fun isLessonComplete(mask: Int, stepCount: Int): Boolean =
    mask and completionMask(stepCount) == completionMask(stepCount)

fun vietnameseDateLabel(date: LocalDate): String {
    val dayName = when (date.dayOfWeek) {
        DayOfWeek.MONDAY -> "THỨ HAI"
        DayOfWeek.TUESDAY -> "THỨ BA"
        DayOfWeek.WEDNESDAY -> "THỨ TƯ"
        DayOfWeek.THURSDAY -> "THỨ NĂM"
        DayOfWeek.FRIDAY -> "THỨ SÁU"
        DayOfWeek.SATURDAY -> "THỨ BẢY"
        DayOfWeek.SUNDAY -> "CHỦ NHẬT"
    }
    return "$dayName, ${date.dayOfMonth} THÁNG ${date.monthValue}"
}
