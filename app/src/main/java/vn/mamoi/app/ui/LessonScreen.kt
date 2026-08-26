package vn.mamoi.app.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import vn.mamoi.app.R
import vn.mamoi.app.model.AnswerOption
import vn.mamoi.app.model.CurriculumLesson
import vn.mamoi.app.model.LearningStage
import vn.mamoi.app.model.LessonStep
import vn.mamoi.app.model.OptionKind
import vn.mamoi.app.model.SchoolSubject
import vn.mamoi.app.model.StepPresentation
import vn.mamoi.app.model.completedChallengeCount
import vn.mamoi.app.model.isLessonComplete
import vn.mamoi.app.ui.theme.Coral
import vn.mamoi.app.ui.theme.CoralSoft
import vn.mamoi.app.ui.theme.Ink
import vn.mamoi.app.ui.theme.Line
import vn.mamoi.app.ui.theme.Mint
import vn.mamoi.app.ui.theme.MintSoft
import vn.mamoi.app.ui.theme.Muted
import vn.mamoi.app.ui.theme.OutlineStrong
import vn.mamoi.app.ui.theme.Paper
import vn.mamoi.app.ui.theme.Sun
import vn.mamoi.app.ui.theme.SunDark
import vn.mamoi.app.ui.theme.SunSoft
import vn.mamoi.app.ui.theme.Violet
import vn.mamoi.app.ui.theme.VioletSoft

@Composable
fun LessonScreen(
    lesson: CurriculumLesson,
    startStep: Int,
    progressMask: Int,
    canSpeak: Boolean,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit,
    onStepCompleted: (Int) -> Unit,
    onFinished: () -> Unit,
) {
    var lessonStarted by rememberSaveable(lesson.id, startStep) { mutableStateOf(startStep > 0) }
    var currentStep by rememberSaveable(lesson.id, startStep) {
        mutableIntStateOf(startStep.coerceIn(lesson.challenges.indices))
    }
    var selectedOption by rememberSaveable(lesson.id, currentStep) { mutableIntStateOf(-1) }
    var wrongOption by rememberSaveable(lesson.id, currentStep) { mutableIntStateOf(-1) }
    var finished by rememberSaveable(lesson.id) { mutableStateOf(false) }
    val challenge = lesson.challenges[currentStep]
    val correct = selectedOption >= 0 && challenge.options[selectedOption].isCorrect
    val completedCount = completedChallengeCount(progressMask, lesson.challenges.size)
    val completedAll = isLessonComplete(progressMask, lesson.challenges.size)
    val accent = lessonAccent(lesson.subject)
    val softAccent = lessonSoftAccent(lesson.subject)

    LaunchedEffect(lesson.id, lessonStarted, currentStep, canSpeak, finished) {
        if (!canSpeak || finished) return@LaunchedEffect
        if (lessonStarted) {
            onSpeak(challenge.spokenPrompt)
        } else {
            onSpeak(
                "Chào con. Hôm nay mình học bài ${lesson.title}. " +
                    "Mình sẽ cùng khám phá, luyện tập rồi vận dụng nhé. " +
                    lesson.challenges.first().spokenPrompt,
            )
        }
    }

    fun finishOrAdvance() {
        if (currentStep < lesson.challenges.lastIndex) {
            currentStep += 1
        } else {
            finished = true
            if (canSpeak) onSpeak("Tuyệt quá. Con đã hoàn thành bài ${lesson.title}!")
        }
    }

    Column(
        Modifier.fillMaxSize().background(Paper).statusBarsPadding().navigationBarsPadding().imePadding(),
    ) {
        LessonTopBar(
            currentStep = currentStep,
            stepCount = lesson.challenges.size,
            accent = accent,
            canSpeak = canSpeak,
            showProgress = lessonStarted && !finished,
            onBack = onBack,
            onSpeak = {
                if (canSpeak) {
                    onSpeak(
                        if (lessonStarted) challenge.spokenPrompt
                        else "Hôm nay mình học bài ${lesson.title}. ${lesson.challenges.first().spokenPrompt}",
                    )
                }
            },
        )

        when {
            finished -> CompletionContent(
                lesson = lesson,
                completedCount = completedCount,
                completedAll = completedAll,
                onFinished = onFinished,
            )

            !lessonStarted -> LessonWelcome(
                lesson = lesson,
                accent = accent,
                softAccent = softAccent,
                canSpeak = canSpeak,
                onPreview = {
                    if (canSpeak) {
                        onSpeak("Hôm nay mình học bài ${lesson.title}. ${lesson.challenges.first().spokenPrompt}")
                    }
                },
                onStart = { lessonStarted = true },
            )

            challenge.presentation == StepPresentation.ListenAndLearn -> GuidedDiscoveryContent(
                challenge = challenge,
                accent = accent,
                softAccent = softAccent,
                canSpeak = canSpeak,
                onSpeak = { if (canSpeak) onSpeak(challenge.spokenPrompt) },
                onContinue = {
                    onStepCompleted(currentStep)
                    finishOrAdvance()
                },
            )

            else -> ChoiceChallengeContent(
                challenge = challenge,
                accent = accent,
                softAccent = softAccent,
                canSpeak = canSpeak,
                selectedOption = selectedOption,
                wrongOption = wrongOption,
                onSpeak = { if (canSpeak) onSpeak(challenge.spokenPrompt) },
                onSelect = { index ->
                    if (!correct) {
                        val option = challenge.options[index]
                        if (option.isCorrect) {
                            selectedOption = index
                            wrongOption = -1
                            onStepCompleted(currentStep)
                            if (canSpeak) onSpeak("Đúng rồi! ${challenge.explanation}")
                        } else {
                            wrongOption = index
                            if (canSpeak) {
                                onSpeak("Chưa đúng. Con nghe lại rồi thử một thẻ khác nhé.")
                            }
                        }
                    }
                },
                onContinue = ::finishOrAdvance,
            )
        }
    }
}

@Composable
private fun LessonWelcome(
    lesson: CurriculumLesson,
    accent: Color,
    softAccent: Color,
    canSpeak: Boolean,
    onPreview: () -> Unit,
    onStart: () -> Unit,
) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(start = 18.dp, end = 18.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
                .shadow(12.dp, RoundedCornerShape(30.dp), spotColor = Color(0x20342D64)),
            shape = RoundedCornerShape(30.dp),
            color = Color.White,
        ) {
            Column(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    "BÀI HỌC 8–12 PHÚT",
                    Modifier.clip(CircleShape).background(softAccent)
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    color = accent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.8.sp,
                )
                Spacer(Modifier.height(10.dp))
                Image(
                    painter = painterResource(R.drawable.mam_mascot),
                    contentDescription = "Mầm chào bé vào bài học",
                    modifier = Modifier.size(180.dp),
                    contentScale = ContentScale.Fit,
                )
                Text(
                    "Hôm nay mình học",
                    color = Muted,
                    style = MaterialTheme.typography.bodyMedium,
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    lesson.title,
                    Modifier.semantics { heading() },
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "${lesson.subject.label} · ${lesson.bookLabel}",
                    color = accent,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(18.dp))
                LearningPathStrip(currentStage = null, accent = accent)
                Spacer(Modifier.height(18.dp))
                if (canSpeak) {
                    Surface(
                        onClick = onPreview,
                        modifier = Modifier.heightIn(min = 48.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = softAccent,
                    ) {
                        Row(
                            Modifier.padding(horizontal = 16.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            MamIcon(MamIconType.Sound, accent, Modifier.size(21.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Nghe nội dung bài", color = accent, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }
                Button(
                    onClick = onStart,
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(19.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                ) {
                    MamIcon(MamIconType.Play, Color.White, Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Text("Bắt đầu cùng Mầm", fontSize = 17.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
private fun GuidedDiscoveryContent(
    challenge: LessonStep,
    accent: Color,
    softAccent: Color,
    canSpeak: Boolean,
    onSpeak: () -> Unit,
    onContinue: () -> Unit,
) {
    LessonBody {
        StageHeading(challenge, accent, softAccent)
        Spacer(Modifier.height(16.dp))
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(softAccent)
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painterResource(R.drawable.mam_mascot),
                contentDescription = null,
                modifier = Modifier.size(76.dp).clearAndSetSemantics { },
                contentScale = ContentScale.Fit,
            )
            Spacer(Modifier.width(10.dp))
            Text(
                "Con nhìn thật kỹ rồi chạm loa để nghe lại nhé!",
                Modifier.weight(1f),
                color = Ink,
                fontSize = 16.sp,
                lineHeight = 23.sp,
                fontWeight = FontWeight.ExtraBold,
            )
        }
        Spacer(Modifier.height(14.dp))
        LearningFocusCard(challenge = challenge, accent = accent, softAccent = softAccent)
        Spacer(Modifier.height(14.dp))
        SpeakButton(
            label = if (canSpeak) "Nghe Mầm đọc chậm" else "Thiết bị chưa có giọng Việt",
            accent = accent,
            softAccent = softAccent,
            enabled = canSpeak,
            onClick = onSpeak,
        )
        Spacer(Modifier.height(18.dp))
        Button(
            onClick = onContinue,
            modifier = Modifier.fillMaxWidth().height(58.dp),
            shape = RoundedCornerShape(19.dp),
            colors = ButtonDefaults.buttonColors(containerColor = accent),
        ) {
            Text("Con đã nghe và quan sát", fontSize = 16.sp, fontWeight = FontWeight.Black)
            Spacer(Modifier.width(9.dp))
            MamIcon(MamIconType.ArrowRight, Color.White, Modifier.size(20.dp))
        }
    }
}

@Composable
private fun ChoiceChallengeContent(
    challenge: LessonStep,
    accent: Color,
    softAccent: Color,
    canSpeak: Boolean,
    selectedOption: Int,
    wrongOption: Int,
    onSpeak: () -> Unit,
    onSelect: (Int) -> Unit,
    onContinue: () -> Unit,
) {
    val correct = selectedOption >= 0 && challenge.options[selectedOption].isCorrect
    LessonBody {
        StageHeading(challenge, accent, softAccent)
        Spacer(Modifier.height(14.dp))
        if (challenge.isListeningChallenge) {
            ListeningFocusCard(accent = accent, softAccent = softAccent, canSpeak = canSpeak, onSpeak = onSpeak)
        } else {
            LearningFocusCard(challenge = challenge, accent = accent, softAccent = softAccent)
            Spacer(Modifier.height(10.dp))
            SpeakButton(
                label = if (canSpeak) "Nghe Mầm đọc câu hỏi" else "Thiết bị chưa có giọng Việt",
                accent = accent,
                softAccent = softAccent,
                enabled = canSpeak,
                onClick = onSpeak,
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            "Con chọn một thẻ",
            Modifier.fillMaxWidth(),
            color = Muted,
            fontSize = 13.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 0.5.sp,
        )
        Spacer(Modifier.height(8.dp))
        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            challenge.options.forEachIndexed { index, option ->
                AnswerCard(
                    option = option,
                    optionKind = challenge.optionKind,
                    isSelectedCorrect = correct && index == selectedOption,
                    isSelectedWrong = wrongOption == index,
                    enabled = !correct,
                    onClick = { onSelect(index) },
                )
            }
        }
        if (correct || wrongOption >= 0) {
            Spacer(Modifier.height(14.dp))
            FeedbackPanel(correct = correct, explanation = challenge.explanation)
        }
        if (correct) {
            Spacer(Modifier.height(14.dp))
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(58.dp),
                shape = RoundedCornerShape(19.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accent),
            ) {
                Text(
                    if (challenge.stage == LearningStage.Apply) "Nhận hạt nắng" else "Đi tiếp",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                )
                Spacer(Modifier.width(9.dp))
                MamIcon(
                    if (challenge.stage == LearningStage.Apply) MamIconType.Sun else MamIconType.ArrowRight,
                    Color.White,
                    Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun LessonBody(content: @Composable ColumnScope.() -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier.fillMaxHeight().widthIn(max = 720.dp).fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, bottom = 24.dp),
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth()
                    .shadow(10.dp, RoundedCornerShape(28.dp), spotColor = Color(0x1F342D64)),
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 17.dp, vertical = 20.dp),
                    content = content,
                )
            }
        }
    }
}

@Composable
private fun StageHeading(challenge: LessonStep, accent: Color, softAccent: Color) {
    LearningPathStrip(currentStage = challenge.stage, accent = accent)
    Spacer(Modifier.height(16.dp))
    Text(
        challenge.stage.guidance.uppercase(),
        Modifier.clip(CircleShape).background(softAccent).padding(horizontal = 11.dp, vertical = 6.dp),
        color = accent,
        fontSize = 11.sp,
        fontWeight = FontWeight.Black,
        letterSpacing = 0.7.sp,
    )
    Spacer(Modifier.height(9.dp))
    Text(
        challenge.title,
        Modifier.fillMaxWidth().semantics { heading() },
        style = MaterialTheme.typography.headlineMedium,
        textAlign = TextAlign.Center,
    )
    Spacer(Modifier.height(5.dp))
    Text(
        challenge.instruction,
        Modifier.fillMaxWidth(),
        color = Muted,
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
    )
}

@Composable
private fun LearningPathStrip(currentStage: LearningStage?, accent: Color) {
    Row(
        Modifier.fillMaxWidth().clearAndSetSemantics {
            contentDescription = currentStage?.let { "Đang ở chặng ${it.label}" }
                ?: "Bài học gồm ba chặng: Khám phá, Luyện tập, Vận dụng"
        },
        horizontalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        LearningStage.entries.forEach { stage ->
            val active = currentStage == stage
            val passed = currentStage != null && stage.ordinal < currentStage.ordinal
            val container = when {
                active -> accent
                passed -> Mint
                else -> Color(0xFFF2F0F5)
            }
            val content = if (active || passed) Color.White else Muted
            Column(
                Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).background(container)
                    .padding(horizontal = 5.dp, vertical = 9.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                MamIcon(stageIcon(stage), content, Modifier.size(20.dp))
                Spacer(Modifier.height(4.dp))
                Text(stage.label, color = content, fontSize = 11.sp, fontWeight = FontWeight.Black)
            }
        }
    }
}

@Composable
private fun LearningFocusCard(
    challenge: LessonStep,
    accent: Color,
    softAccent: Color,
) {
    Box(
        Modifier.fillMaxWidth().heightIn(min = 132.dp).clip(RoundedCornerShape(24.dp))
            .background(softAccent.copy(alpha = 0.74f)).padding(17.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            challenge.visual,
            color = if (challenge.optionKind == OptionKind.Text) accent else Ink,
            fontSize = visualFontSize(challenge.optionKind),
            lineHeight = 48.sp,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun ListeningFocusCard(
    accent: Color,
    softAccent: Color,
    canSpeak: Boolean,
    onSpeak: () -> Unit,
) {
    Surface(
        onClick = onSpeak,
        enabled = canSpeak,
        modifier = Modifier.fillMaxWidth().heightIn(min = 150.dp),
        shape = RoundedCornerShape(25.dp),
        color = softAccent,
    ) {
        Column(
            Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                Modifier.size(76.dp).clip(CircleShape).background(accent),
                contentAlignment = Alignment.Center,
            ) {
                MamIcon(MamIconType.Sound, Color.White, Modifier.size(38.dp))
            }
            Spacer(Modifier.height(10.dp))
            Text(
                if (canSpeak) "Chạm để nghe âm cần tìm" else "Thiết bị chưa có giọng Việt",
                color = if (canSpeak) accent else Muted,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun SpeakButton(
    label: String,
    accent: Color,
    softAccent: Color,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).alpha(if (enabled) 1f else 0.55f),
        shape = RoundedCornerShape(16.dp),
        color = softAccent,
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            MamIcon(MamIconType.Sound, if (enabled) accent else Muted, Modifier.size(22.dp))
            Spacer(Modifier.width(8.dp))
            Text(label, color = if (enabled) accent else Muted, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun LessonTopBar(
    currentStep: Int,
    stepCount: Int,
    accent: Color,
    canSpeak: Boolean,
    showProgress: Boolean,
    onBack: () -> Unit,
    onSpeak: () -> Unit,
) {
    Row(
        Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(Color.White),
        ) {
            MamIcon(MamIconType.Back, accent, Modifier.size(24.dp), "Thoát bài học")
        }
        Spacer(Modifier.width(12.dp))
        if (showProgress) {
            Row(
                Modifier.weight(1f).semantics {
                    contentDescription = "Chặng ${currentStep + 1} trên $stepCount"
                },
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                repeat(stepCount) { index ->
                    Box(
                        Modifier.weight(1f).height(9.dp).clip(CircleShape).background(
                            when {
                                index < currentStep -> Mint
                                index == currentStep -> accent
                                else -> Line
                            },
                        ),
                    )
                }
            }
        } else {
            Text(
                "Mầm Ơi!",
                Modifier.weight(1f),
                color = Ink,
                fontSize = 19.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center,
            )
        }
        Spacer(Modifier.width(12.dp))
        IconButton(
            onClick = onSpeak,
            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(Color.White)
                .alpha(if (canSpeak) 1f else 0.42f),
            enabled = canSpeak,
        ) {
            MamIcon(MamIconType.Sound, accent, Modifier.size(24.dp), "Nghe Mầm đọc lại")
        }
    }
}

@Composable
private fun AnswerCard(
    option: AnswerOption,
    optionKind: OptionKind,
    isSelectedCorrect: Boolean,
    isSelectedWrong: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val targetBackground = when {
        isSelectedCorrect -> MintSoft
        isSelectedWrong -> CoralSoft
        else -> Color.White
    }
    val targetBorder = when {
        isSelectedCorrect -> Mint
        isSelectedWrong -> Coral
        else -> OutlineStrong
    }
    val background by animateColorAsState(targetBackground, label = "answer-background")
    val border by animateColorAsState(targetBorder, label = "answer-border")
    val scale by animateFloatAsState(if (isSelectedCorrect) 1.01f else 1f, label = "answer-scale")
    Box(
        Modifier.fillMaxWidth().heightIn(min = 76.dp).graphicsLayer {
            scaleX = scale
            scaleY = scale
        }.clip(RoundedCornerShape(20.dp)).background(border).padding(2.dp)
            .clip(RoundedCornerShape(18.dp)).background(background)
            .selectable(
                selected = isSelectedCorrect || isSelectedWrong,
                enabled = enabled,
                role = Role.RadioButton,
                onClick = onClick,
            )
            .semantics(mergeDescendants = true) {
                stateDescription = when {
                    isSelectedCorrect -> "Đáp án đúng"
                    isSelectedWrong -> "Chưa đúng, hãy thử lại"
                    else -> "Chưa chọn"
                }
            }.alpha(if (enabled || isSelectedCorrect) 1f else 0.58f),
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 13.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                Modifier.size(50.dp).clip(RoundedCornerShape(16.dp)).background(SunSoft),
                contentAlignment = Alignment.Center,
            ) {
                OptionVisual(option.visual, optionKind)
            }
            Spacer(Modifier.width(12.dp))
            Text(
                option.label,
                Modifier.weight(1f),
                fontSize = 16.sp,
                lineHeight = 22.sp,
                fontWeight = FontWeight.ExtraBold,
            )
            if (isSelectedCorrect || isSelectedWrong) {
                Spacer(Modifier.width(8.dp))
                Box(
                    Modifier.size(28.dp).clip(CircleShape)
                        .background(if (isSelectedCorrect) Mint else Coral),
                    contentAlignment = Alignment.Center,
                ) {
                    if (isSelectedCorrect) {
                        MamIcon(MamIconType.Check, Color.White, Modifier.size(15.dp))
                    } else {
                        Text("×", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}

@Composable
private fun OptionVisual(visual: String, kind: OptionKind) {
    when (visual) {
        "✓" -> MamIcon(MamIconType.Check, Mint, Modifier.size(26.dp))
        "★" -> MamIcon(MamIconType.Sun, SunDark, Modifier.size(28.dp))
        else -> Text(
            visual,
            Modifier.clearAndSetSemantics { },
            fontSize = optionFontSize(kind),
            fontWeight = FontWeight.Black,
            color = Ink,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun FeedbackPanel(correct: Boolean, explanation: String) {
    val background = if (correct) MintSoft else CoralSoft
    val tint = if (correct) Mint else Coral
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(background).padding(13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier.size(42.dp).clip(CircleShape).background(tint),
            contentAlignment = Alignment.Center,
        ) {
            if (correct) MamIcon(MamIconType.Check, Color.White, Modifier.size(22.dp))
            else MamIcon(MamIconType.Replay, Color.White, Modifier.size(22.dp))
        }
        Spacer(Modifier.width(11.dp))
        Column(Modifier.weight(1f)) {
            Text(
                if (correct) "Chính xác!" else "Mình thử lại nhé",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                if (correct) explanation else "Chạm loa, nghe lại và chọn một thẻ khác.",
                color = Muted,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            )
        }
    }
}

@Composable
private fun CompletionContent(
    lesson: CurriculumLesson,
    completedCount: Int,
    completedAll: Boolean,
    onFinished: () -> Unit,
) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            color = SunSoft,
        ) {
            Column(
                Modifier.fillMaxWidth().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    repeat(lesson.challenges.size) { index ->
                        Box(
                            Modifier.size(46.dp).clip(RoundedCornerShape(15.dp))
                                .background(if (index < completedCount) Sun else Color.White),
                            contentAlignment = Alignment.Center,
                        ) {
                            MamIcon(
                                MamIconType.Sun,
                                if (index < completedCount) SunDark else Line,
                                Modifier.size(25.dp),
                            )
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Image(
                    painterResource(R.drawable.mam_mascot),
                    contentDescription = "Mầm chúc mừng bé",
                    modifier = Modifier.height(205.dp),
                    contentScale = ContentScale.Fit,
                )
                Text(
                    if (completedAll) "BÀI HỌC ĐÃ NỞ HOA" else "HOÀN THÀNH CHẶNG HỌC",
                    color = SunDark,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                )
            }
        }
        Spacer(Modifier.height(17.dp))
        Text(
            "Tuyệt quá, Bông!",
            Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            if (completedAll) "Con đã học xong “${lesson.title}” và nhận một bông hoa mới."
            else "Con đã hoàn thành $completedCount trên ${lesson.challenges.size} chặng.",
            color = Muted,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onFinished,
            modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth().height(58.dp),
            shape = RoundedCornerShape(19.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Violet),
            contentPadding = PaddingValues(horizontal = 20.dp),
        ) {
            Text("Về trang Hôm nay", fontSize = 16.sp, fontWeight = FontWeight.Black)
            Spacer(Modifier.width(9.dp))
            MamIcon(MamIconType.ArrowRight, Color.White, Modifier.size(20.dp))
        }
        Spacer(Modifier.height(22.dp))
    }
}

private fun stageIcon(stage: LearningStage): MamIconType = when (stage) {
    LearningStage.Explore -> MamIconType.Book
    LearningStage.Practice -> MamIconType.Sound
    LearningStage.Apply -> MamIconType.Sun
}

private fun visualFontSize(kind: OptionKind) = when (kind) {
    OptionKind.Picture -> 50.sp
    OptionKind.Number -> 38.sp
    OptionKind.Text -> 34.sp
}

private fun optionFontSize(kind: OptionKind) = when (kind) {
    OptionKind.Picture -> 29.sp
    OptionKind.Number -> 24.sp
    OptionKind.Text -> 20.sp
}

private fun lessonAccent(subject: SchoolSubject): Color = when (subject) {
    SchoolSubject.Vietnamese -> Violet
    SchoolSubject.Math -> Coral
    else -> Mint
}

private fun lessonSoftAccent(subject: SchoolSubject): Color = when (subject) {
    SchoolSubject.Vietnamese -> VioletSoft
    SchoolSubject.Math -> CoralSoft
    else -> MintSoft
}
