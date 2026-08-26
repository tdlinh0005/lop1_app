package vn.mamoi.app.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import vn.mamoi.app.model.curriculumLessons
import vn.mamoi.app.ui.theme.MamOiTheme

@Preview(
    name = "Trang chủ - điện thoại nhỏ",
    widthDp = 360,
    heightDp = 800,
    showBackground = true,
)
@Composable
private fun HomePhonePreview() {
    MamOiTheme {
        HomeScreen(
            lesson = curriculumLessons.first(),
            progressMask = 0,
            completedLessonTotal = 0,
            onStartChallenge = {},
            onNavigate = {},
        )
    }
}

@Preview(
    name = "Trang chủ - chữ lớn",
    widthDp = 360,
    heightDp = 800,
    fontScale = 1.3f,
    showBackground = true,
)
@Composable
private fun HomeLargeTextPreview() {
    MamOiTheme {
        HomeScreen(
            lesson = curriculumLessons.first(),
            progressMask = 0b011,
            completedLessonTotal = 4,
            onStartChallenge = {},
            onNavigate = {},
        )
    }
}

@Preview(
    name = "Hành trình - tablet",
    widthDp = 800,
    heightDp = 1100,
    showBackground = true,
)
@Composable
private fun JourneyTabletPreview() {
    MamOiTheme {
        JourneyScreen(
            lessons = curriculumLessons,
            selectedLessonId = curriculumLessons.first().id,
            completedLessonIds = setOf(curriculumLessons.first().id),
            onSelectLesson = {},
        )
    }
}

@Preview(
    name = "Bài học - landscape",
    widthDp = 720,
    heightDp = 480,
    showBackground = true,
)
@Composable
private fun LessonLandscapePreview() {
    MamOiTheme {
        LessonScreen(
            lesson = curriculumLessons.first(),
            startStep = 0,
            progressMask = 0,
            canSpeak = false,
            onSpeak = {},
            onBack = {},
            onStepCompleted = {},
            onFinished = {},
        )
    }
}

@Preview(
    name = "Bài nghe chọn - điện thoại nhỏ",
    widthDp = 360,
    heightDp = 800,
    fontScale = 1.3f,
    showBackground = true,
)
@Composable
private fun LessonPracticePhonePreview() {
    MamOiTheme {
        LessonScreen(
            lesson = curriculumLessons.first(),
            startStep = 1,
            progressMask = 0b001,
            canSpeak = false,
            onSpeak = {},
            onBack = {},
            onStepCompleted = {},
            onFinished = {},
        )
    }
}
