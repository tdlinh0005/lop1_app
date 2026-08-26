package vn.mamoi.app.ui

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import vn.mamoi.app.model.AppScreen
import vn.mamoi.app.model.curriculumLessons
import vn.mamoi.app.model.isLessonComplete
import vn.mamoi.app.model.markChallengeCompleted
import vn.mamoi.app.ui.theme.Ink
import vn.mamoi.app.ui.theme.Mint
import vn.mamoi.app.ui.theme.Muted
import vn.mamoi.app.ui.theme.Paper
import vn.mamoi.app.ui.theme.Violet
import vn.mamoi.app.ui.theme.VioletSoft
import java.util.Locale

private const val ProgressPreferences = "mam_oi_progress"
private const val SelectedLessonKey = "selected_textbook_lesson"
private const val CompletedLessonsKey = "completed_textbook_lessons"

@Composable
fun MamOiApp() {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences(ProgressPreferences, Context.MODE_PRIVATE)
    }
    var screenName by rememberSaveable { mutableStateOf(AppScreen.Home.name) }
    var lessonReturnScreenName by rememberSaveable { mutableStateOf(AppScreen.Home.name) }
    var lessonStartStep by rememberSaveable { mutableIntStateOf(0) }
    var selectedLessonId by rememberSaveable {
        mutableStateOf(
            preferences.getString(SelectedLessonKey, curriculumLessons.first().id)
                ?.takeIf { saved -> curriculumLessons.any { it.id == saved } }
                ?: curriculumLessons.first().id,
        )
    }
    var completedLessonIds by remember {
        mutableStateOf(preferences.getStringSet(CompletedLessonsKey, emptySet()).orEmpty().toSet())
    }
    val selectedLesson = curriculumLessons.first { it.id == selectedLessonId }
    val progressKey = "lesson_progress_$selectedLessonId"
    var lessonProgressMask by rememberSaveable(selectedLessonId) {
        mutableIntStateOf(preferences.getInt(progressKey, 0))
    }
    var textToSpeech: TextToSpeech? by remember { mutableStateOf(null) }
    var ttsReady by remember { mutableStateOf(false) }
    val screen = AppScreen.valueOf(screenName)

    DisposableEffect(context) {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val languageStatus = engine?.setLanguage(Locale("vi", "VN"))
                engine?.setSpeechRate(0.82f)
                engine?.setPitch(1.02f)
                ttsReady = languageStatus != TextToSpeech.LANG_MISSING_DATA &&
                    languageStatus != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
        textToSpeech = engine
        onDispose {
            engine?.stop()
            engine?.shutdown()
        }
    }

    fun navigate(target: AppScreen) {
        screenName = target.name
    }

    fun startLesson(step: Int, returnTo: AppScreen = AppScreen.Home) {
        lessonStartStep = step
        lessonReturnScreenName = returnTo.name
        navigate(AppScreen.Lesson)
    }

    fun selectAndStartLesson(lessonId: String) {
        selectedLessonId = lessonId
        preferences.edit().putString(SelectedLessonKey, lessonId).apply()
        startLesson(step = 0, returnTo = AppScreen.Journey)
    }

    fun completeChallenge(stepIndex: Int) {
        val updatedMask = markChallengeCompleted(
            mask = lessonProgressMask,
            stepIndex = stepIndex,
            stepCount = selectedLesson.challenges.size,
        )
        lessonProgressMask = updatedMask
        preferences.edit().putInt(progressKey, updatedMask).apply()
        if (isLessonComplete(updatedMask, selectedLesson.challenges.size)) {
            val updatedLessons = completedLessonIds + selectedLesson.id
            completedLessonIds = updatedLessons
            preferences.edit().putStringSet(CompletedLessonsKey, updatedLessons).apply()
        }
    }

    if (screen == AppScreen.Lesson) {
        BackHandler { navigate(AppScreen.valueOf(lessonReturnScreenName)) }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Paper,
        topBar = {
            if (screen != AppScreen.Lesson) {
                MamOiTopBar(onParentClick = { navigate(AppScreen.Parent) })
            }
        },
        bottomBar = {
            if (screen != AppScreen.Lesson) {
                MamOiBottomBar(selected = screen, onSelect = ::navigate)
            }
        },
    ) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding)) {
            when (screen) {
                AppScreen.Home -> HomeScreen(
                    lesson = selectedLesson,
                    progressMask = lessonProgressMask,
                    completedLessonTotal = completedLessonIds.size,
                    onStartChallenge = { startLesson(it, AppScreen.Home) },
                    onNavigate = ::navigate,
                )

                AppScreen.Journey -> JourneyScreen(
                    lessons = curriculumLessons,
                    selectedLessonId = selectedLessonId,
                    completedLessonIds = completedLessonIds,
                    onSelectLesson = ::selectAndStartLesson,
                )

                AppScreen.Garden -> GardenScreen(
                    completedLessonTotal = completedLessonIds.size,
                    totalLessonCount = curriculumLessons.size,
                    lesson = selectedLesson,
                    progressMask = lessonProgressMask,
                )

                AppScreen.Parent -> ParentScreen(
                    completedLessonTotal = completedLessonIds.size,
                    totalLessonCount = curriculumLessons.size,
                    lesson = selectedLesson,
                    progressMask = lessonProgressMask,
                )

                AppScreen.Lesson -> LessonScreen(
                    lesson = selectedLesson,
                    startStep = lessonStartStep,
                    progressMask = lessonProgressMask,
                    canSpeak = ttsReady,
                    onSpeak = { text ->
                        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "mam-oi-prompt")
                    },
                    onBack = { navigate(AppScreen.valueOf(lessonReturnScreenName)) },
                    onStepCompleted = ::completeChallenge,
                    onFinished = { navigate(AppScreen.Home) },
                )
            }
        }
    }
}

@Composable
private fun MamOiTopBar(onParentClick: () -> Unit) {
    Surface(color = Paper.copy(alpha = 0.97f)) {
        Row(
            modifier = Modifier.statusBarsPadding().fillMaxWidth().height(66.dp).padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BrandSeed()
                Spacer(Modifier.size(10.dp))
                Text("Mầm Ơi!", color = Ink, fontSize = 21.sp, fontWeight = FontWeight.Black, letterSpacing = (-0.7).sp)
            }
            IconButton(
                onClick = onParentClick,
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(VioletSoft)
                    .semantics { contentDescription = "Mở góc dành cho ba mẹ" },
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    MamIcon(MamIconType.Parent, Violet, Modifier.size(24.dp))
                    Box(Modifier.align(Alignment.TopEnd).size(10.dp).clip(CircleShape).background(Mint))
                }
            }
        }
    }
}

@Composable
private fun BrandSeed() {
    Box(Modifier.size(34.dp).clearAndSetSemantics { }, contentAlignment = Alignment.Center) {
        Box(
            Modifier.align(Alignment.TopStart).padding(start = 3.dp).size(width = 17.dp, height = 10.dp)
                .clip(RoundedCornerShape(topStart = 12.dp, bottomEnd = 12.dp)).background(Color(0xFF8ED157)),
        )
        Box(
            Modifier.align(Alignment.TopEnd).padding(end = 2.dp).size(width = 17.dp, height = 10.dp)
                .clip(RoundedCornerShape(topEnd = 12.dp, bottomStart = 12.dp)).background(Color(0xFF8ED157)),
        )
        Box(Modifier.align(Alignment.BottomCenter).size(29.dp).clip(CircleShape).background(Mint), contentAlignment = Alignment.Center) {
            Text("••", color = Color.White, fontSize = 11.sp, letterSpacing = 4.sp)
        }
    }
}

@Composable
private fun MamOiBottomBar(selected: AppScreen, onSelect: (AppScreen) -> Unit) {
    NavigationBar(modifier = Modifier.navigationBarsPadding(), containerColor = Color.White, tonalElevation = 4.dp) {
        listOf(AppScreen.Home, AppScreen.Journey, AppScreen.Garden, AppScreen.Parent).forEach { item ->
            NavigationBarItem(
                selected = selected == item,
                onClick = { onSelect(item) },
                icon = { MamIcon(item.navigationIcon(), if (selected == item) Violet else Muted, Modifier.size(24.dp)) },
                label = { Text(item.label) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Violet,
                    selectedTextColor = Violet,
                    indicatorColor = VioletSoft,
                    unselectedIconColor = Muted,
                    unselectedTextColor = Muted,
                ),
            )
        }
    }
}

private fun AppScreen.navigationIcon(): MamIconType = when (this) {
    AppScreen.Home -> MamIconType.Home
    AppScreen.Journey -> MamIconType.Journey
    AppScreen.Garden -> MamIconType.Garden
    AppScreen.Parent -> MamIconType.Parent
    AppScreen.Lesson -> MamIconType.Play
}
