package vn.mamoi.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import vn.mamoi.app.model.SchoolSubject
import vn.mamoi.app.model.LearningStage
import vn.mamoi.app.model.StepPresentation
import vn.mamoi.app.model.completedChallengeCount
import vn.mamoi.app.model.curriculumLessons
import vn.mamoi.app.model.isLessonComplete
import vn.mamoi.app.model.markChallengeCompleted
import vn.mamoi.app.model.totalCurriculumChallenges
import vn.mamoi.app.model.vietnameseDateLabel
import java.time.LocalDate

class LearningContentTest {
    @Test
    fun curriculumCoversAllEightGradeOneSubjects() {
        assertEquals(297, curriculumLessons.size)
        assertEquals(891, totalCurriculumChallenges)
        assertEquals(SchoolSubject.entries.toSet(), curriculumLessons.map { it.subject }.toSet())

        val counts = curriculumLessons.groupingBy { it.subject }.eachCount()
        assertEquals(139, counts[SchoolSubject.Vietnamese])
        assertEquals(41, counts[SchoolSubject.Math])
        assertEquals(28, counts[SchoolSubject.NatureAndSociety])
        assertEquals(30, counts[SchoolSubject.Ethics])
        assertEquals(21, counts[SchoolSubject.ExperientialActivities])
        assertEquals(8, counts[SchoolSubject.Music])
        assertEquals(9, counts[SchoolSubject.Art])
        assertEquals(21, counts[SchoolSubject.PhysicalEducation])
    }

    @Test
    fun everyLessonHasThreeValidOriginalChallenges() {
        val lessonIds = curriculumLessons.map { it.id }
        assertEquals(lessonIds.size, lessonIds.distinct().size)
        curriculumLessons.forEach { lesson ->
            assertEquals(3, lesson.challenges.size)
            assertEquals(LearningStage.entries, lesson.challenges.map { it.stage })
            assertEquals(StepPresentation.ListenAndLearn, lesson.challenges.first().presentation)
            assertTrue(lesson.challenges.drop(1).all { it.presentation == StepPresentation.Choice })
            lesson.challenges.forEach { challenge ->
                assertEquals(3, challenge.options.size)
                assertEquals(1, challenge.options.count { it.isCorrect })
                assertEquals(
                    "Duplicate answer labels in ${challenge.id}",
                    3,
                    challenge.options.map { it.label }.distinct().size,
                )
                assertTrue(challenge.spokenPrompt.isNotBlank())
                assertTrue(challenge.explanation.isNotBlank())
            }
        }
    }

    @Test
    fun textbookOrderHasExpectedBoundaryLessons() {
        val vietnamese = curriculumLessons.filter { it.subject == SchoolSubject.Vietnamese }
        val math = curriculumLessons.filter { it.subject == SchoolSubject.Math }
        val ethics = curriculumLessons.filter { it.subject == SchoolSubject.Ethics }

        assertEquals("A a", vietnamese.first().title)
        assertEquals("Ôn tập và đánh giá 3", vietnamese.last().title)
        assertEquals("Các số 0, 1, 2, 3, 4, 5", math.first().title)
        assertEquals("Ôn tập chung", math.last().title)
        assertEquals("Em giữ sạch đôi tay", ethics.first().title)
        assertEquals("Phòng, tránh xâm hại", ethics.last().title)
    }

    @Test
    fun progressCompletesAfterAllThreeDistinctChallenges() {
        var mask = 0
        mask = markChallengeCompleted(mask, 2, 3)
        assertEquals(1, completedChallengeCount(mask, 3))
        assertFalse(isLessonComplete(mask, 3))

        mask = markChallengeCompleted(mask, 0, 3)
        mask = markChallengeCompleted(mask, 1, 3)
        assertEquals(3, completedChallengeCount(mask, 3))
        assertTrue(isLessonComplete(mask, 3))
    }

    @Test
    fun phonicsLessonsSpeakTheTargetSoundInsteadOfOnlyTheInstruction() {
        val phonicsLessons = curriculumLessons.filter {
            it.subject == SchoolSubject.Vietnamese && it.volume == 1
        }
        val letterA = phonicsLessons.first { it.bookOrder == 1 }
        val letterB = phonicsLessons.first { it.bookOrder == 2 }

        assertTrue(letterA.challenges.first().spokenPrompt.contains("âm a"))
        assertTrue(letterB.challenges.first().spokenPrompt.contains("âm bờ"))
        assertTrue(letterB.challenges[1].spokenPrompt.contains("âm bờ"))
        assertEquals("🔊  ?", letterB.challenges[1].visual)
        assertTrue(letterB.challenges[1].isListeningChallenge)
        assertEquals(StepPresentation.ListenAndLearn, letterB.challenges.first().presentation)
        assertEquals(StepPresentation.Choice, letterB.challenges[1].presentation)
    }

    @Test
    fun dateLabelUsesVietnameseWeekday() {
        assertEquals("THỨ TƯ, 26 THÁNG 8", vietnameseDateLabel(LocalDate.of(2026, 8, 26)))
    }
}
