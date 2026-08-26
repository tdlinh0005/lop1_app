package vn.mamoi.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import vn.mamoi.app.R
import vn.mamoi.app.model.AppScreen
import vn.mamoi.app.model.CurriculumLesson
import vn.mamoi.app.model.LearningStage
import vn.mamoi.app.model.SchoolSubject
import vn.mamoi.app.model.completedChallengeCount
import vn.mamoi.app.model.isChallengeCompleted
import vn.mamoi.app.model.isLessonComplete
import vn.mamoi.app.model.totalCurriculumChallenges
import vn.mamoi.app.model.vietnameseDateLabel
import vn.mamoi.app.ui.theme.Coral
import vn.mamoi.app.ui.theme.CoralSoft
import vn.mamoi.app.ui.theme.Ink
import vn.mamoi.app.ui.theme.Line
import vn.mamoi.app.ui.theme.Mint
import vn.mamoi.app.ui.theme.MintSoft
import vn.mamoi.app.ui.theme.Muted
import vn.mamoi.app.ui.theme.Sky
import vn.mamoi.app.ui.theme.Sun
import vn.mamoi.app.ui.theme.SunDark
import vn.mamoi.app.ui.theme.SunSoft
import vn.mamoi.app.ui.theme.Violet
import vn.mamoi.app.ui.theme.VioletSoft
import java.time.LocalDate

@Composable
fun HomeScreen(
    lesson: CurriculumLesson,
    progressMask: Int,
    completedLessonTotal: Int,
    onStartChallenge: (Int) -> Unit,
    onNavigate: (AppScreen) -> Unit,
) {
    val completedCount = completedChallengeCount(progressMask, lesson.challenges.size)
    val lessonComplete = isLessonComplete(progressMask, lesson.challenges.size)
    CenteredLazyColumn(
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            PageHeading(
                eyebrow = vietnameseDateLabel(LocalDate.now()),
                title = if (lessonComplete) "Bông giỏi quá!" else "Bài học hôm nay đã sẵn sàng",
                subtitle = "Mỗi ngày một bài ngắn · nghe, chạm và thực hành cùng Mầm",
            )
        }
        item {
            CurrentLessonHero(
                lesson = lesson,
                completedCount = completedCount,
                completedLessonTotal = completedLessonTotal,
                onStart = {
                    val next = lesson.challenges.indices.firstOrNull {
                        !isChallengeCompleted(progressMask, it, lesson.challenges.size)
                    } ?: 0
                    onStartChallenge(next)
                },
            )
        }
        item {
            SectionHeading(
                label = "LỘ TRÌNH HÔM NAY",
                title = "Ba chặng học thật ngắn",
                action = "Đổi bài",
                onAction = { onNavigate(AppScreen.Journey) },
            )
        }
        items(lesson.challenges, key = { it.id }) { challenge ->
            val index = lesson.challenges.indexOf(challenge)
            ChallengePreviewCard(
                number = index + 1,
                stage = challenge.stage,
                title = challenge.title,
                description = challenge.instruction,
                done = isChallengeCompleted(progressMask, index, lesson.challenges.size),
                accent = subjectAccent(lesson.subject),
                softAccent = subjectSoftAccent(lesson.subject),
                onClick = { onStartChallenge(index) },
            )
        }
        item {
            LessonProgressCard(lesson = lesson, progressMask = progressMask)
        }
        item {
            GardenTeaser(completedLessonTotal, onClick = { onNavigate(AppScreen.Garden) })
        }
    }
}

@Composable
private fun CurrentLessonHero(
    lesson: CurriculumLesson,
    completedCount: Int,
    completedLessonTotal: Int,
    onStart: () -> Unit,
) {
    val complete = completedCount == lesson.challenges.size
    val shape = RoundedCornerShape(30.dp)
    Box(
        Modifier.fillMaxWidth().heightIn(min = 372.dp).shadow(14.dp, shape, spotColor = Color(0x24345A72))
            .clip(shape).background(Brush.linearGradient(listOf(Sky, Color(0xFFF0FAFF), SunSoft))),
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(Sun.copy(alpha = 0.72f), 42.dp.toPx(), Offset(size.width - 54.dp.toPx(), 52.dp.toPx()))
            drawOval(Color(0xFF9AD496), Offset(-60.dp.toPx(), size.height - 100.dp.toPx()), Size(size.width + 180.dp.toPx(), 190.dp.toPx()))
            drawOval(Color(0xFF79C37C), Offset(120.dp.toPx(), size.height - 70.dp.toPx()), Size(size.width + 80.dp.toPx(), 160.dp.toPx()))
        }
        Column(Modifier.fillMaxWidth().padding(24.dp).padding(end = 68.dp)) {
            Text(
                lesson.bookLabel.uppercase(),
                Modifier.clip(CircleShape).background(Color.White.copy(alpha = 0.82f)).padding(horizontal = 11.dp, vertical = 7.dp),
                color = subjectAccent(lesson.subject), fontSize = 11.sp, fontWeight = FontWeight.Black,
            )
            Spacer(Modifier.height(14.dp))
            Text(lesson.title, style = MaterialTheme.typography.headlineMedium, color = Ink, maxLines = 3)
            Spacer(Modifier.height(7.dp))
            Text(lesson.strand, style = MaterialTheme.typography.bodyMedium, color = Muted, maxLines = 2)
            Spacer(Modifier.height(18.dp))
            Button(
                onClick = onStart,
                modifier = Modifier.heightIn(min = 52.dp),
                shape = RoundedCornerShape(17.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Violet),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            ) {
                MamIcon(if (complete) MamIconType.Replay else MamIconType.Play, Color.White, Modifier.size(18.dp))
                Spacer(Modifier.width(9.dp))
                Text(if (complete) "Chơi lại bài" else "Học bài hôm nay", fontWeight = FontWeight.ExtraBold)
            }
        }
        Image(
            painter = painterResource(R.drawable.mam_mascot),
            contentDescription = "Linh vật Mầm cổ vũ bé",
            modifier = Modifier.align(Alignment.BottomEnd).size(205.dp).padding(end = 2.dp),
            contentScale = ContentScale.Fit,
        )
        Row(
            Modifier.align(Alignment.BottomStart).padding(start = 20.dp, bottom = 18.dp).clip(RoundedCornerShape(16.dp))
                .background(Color.White.copy(alpha = 0.92f)).padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MamIcon(if (complete) MamIconType.Check else MamIconType.Journey, if (complete) Mint else Violet, Modifier.size(20.dp))
            Spacer(Modifier.width(7.dp))
            Column {
                Text("$completedCount/${lesson.challenges.size} chặng", fontSize = 13.sp, fontWeight = FontWeight.Black)
                Text("$completedLessonTotal bài đã hoàn thành", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun ChallengePreviewCard(
    number: Int,
    stage: LearningStage,
    title: String,
    description: String,
    done: Boolean,
    accent: Color,
    softAccent: Color,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().heightIn(min = 108.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = if (done) MintSoft else Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(52.dp).clip(RoundedCornerShape(17.dp)).background(if (done) Mint else softAccent), contentAlignment = Alignment.Center) {
                if (done) MamIcon(MamIconType.Check, Color.White, Modifier.size(25.dp))
                else MamIcon(learningStageIcon(stage), accent, Modifier.size(25.dp))
            }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f)) {
                Text("CHẶNG $number · ${stage.label.uppercase()}", color = accent, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                Spacer(Modifier.height(3.dp))
                Text(title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(3.dp))
                Text(description, color = Muted, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
            }
            Spacer(Modifier.width(8.dp))
            MamIcon(MamIconType.ArrowRight, if (done) Mint else accent, Modifier.size(22.dp))
        }
    }
}

@Composable
fun JourneyScreen(
    lessons: List<CurriculumLesson>,
    selectedLessonId: String,
    completedLessonIds: Set<String>,
    onSelectLesson: (String) -> Unit,
) {
    val initial = lessons.first { it.id == selectedLessonId }
    var subjectName by rememberSaveable { mutableStateOf(initial.subject.name) }
    val subject = SchoolSubject.valueOf(subjectName)
    var volume by rememberSaveable(subjectName) { mutableIntStateOf(initial.takeIf { it.subject == subject }?.volume ?: 1) }
    val availableVolumes = lessons.filter { it.subject == subject }.map { it.volume }.distinct().sorted()
    val filtered = lessons.filter { it.subject == subject && it.volume == volume }
    CenteredLazyColumn(
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 30.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            PageHeading(
                eyebrow = "CHƯƠNG TRÌNH 2026–2027",
                title = "Thư viện theo sách",
                subtitle = "${lessons.size} bài · $totalCurriculumChallenges thử thách mới · đúng thứ tự Kết nối tri thức",
            )
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SchoolSubject.entries) { item ->
                    FilterChip(
                        selected = subject == item,
                        onClick = { subjectName = item.name },
                        label = { Text(item.label, fontWeight = FontWeight.ExtraBold) },
                        leadingIcon = { Text(subjectMonogram(item), fontWeight = FontWeight.Black) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = subjectSoftAccent(item),
                            selectedLabelColor = subjectAccent(item),
                        ),
                    )
                }
            }
        }
        if (availableVolumes.size > 1) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    availableVolumes.forEach { item ->
                        FilterChip(
                            selected = volume == item,
                            onClick = { volume = item },
                            label = { Text("Tập $item", fontWeight = FontWeight.Bold) },
                        )
                    }
                }
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("${filtered.size} bài theo thứ tự sách", style = MaterialTheme.typography.titleMedium)
                Text("${completedLessonIds.count { done -> filtered.any { it.id == done } }} đã xong", color = Mint, fontWeight = FontWeight.ExtraBold)
            }
        }
        items(filtered, key = { it.id }) { lesson ->
            CurriculumLessonCard(
                lesson = lesson,
                selected = lesson.id == selectedLessonId,
                completed = lesson.id in completedLessonIds,
                onClick = { onSelectLesson(lesson.id) },
            )
        }
    }
}

@Composable
private fun CurriculumLessonCard(
    lesson: CurriculumLesson,
    selected: Boolean,
    completed: Boolean,
    onClick: () -> Unit,
) {
    val accent = subjectAccent(lesson.subject)
    Card(
        onClick = onClick,
        Modifier.fillMaxWidth().heightIn(min = 120.dp).semantics {
            contentDescription = "${lesson.bookLabel}, ${lesson.title}, ${if (completed) "đã hoàn thành" else "chưa hoàn thành"}"
        },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = when {
            completed -> MintSoft
            selected -> subjectSoftAccent(lesson.subject)
            else -> Color.White
        }),
        elevation = CardDefaults.cardElevation(defaultElevation = if (selected) 5.dp else 2.dp),
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(55.dp).clip(RoundedCornerShape(18.dp)).background(if (completed) Mint else accent), contentAlignment = Alignment.Center) {
                if (completed) MamIcon(MamIconType.Check, Color.White, Modifier.size(25.dp))
                else Text(lesson.bookOrder.toString(), color = Color.White, fontWeight = FontWeight.Black, fontSize = 17.sp)
            }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f)) {
                Text(lesson.bookLabel.uppercase(), color = accent, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.7.sp)
                Spacer(Modifier.height(4.dp))
                Text(lesson.title, style = MaterialTheme.typography.titleMedium, maxLines = 2)
                Spacer(Modifier.height(3.dp))
                Text(lesson.strand, color = Muted, fontSize = 12.sp, maxLines = 1)
            }
            Spacer(Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                MamIcon(MamIconType.Play, if (completed) Mint else accent, Modifier.size(22.dp))
                Spacer(Modifier.height(4.dp))
                Text("3 chặng", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun GardenScreen(
    completedLessonTotal: Int,
    totalLessonCount: Int,
    lesson: CurriculumLesson,
    progressMask: Int,
) {
    val currentDone = completedChallengeCount(progressMask, lesson.challenges.size)
    CenteredLazyColumn(PaddingValues(18.dp, 18.dp, 18.dp, 30.dp), Arrangement.spacedBy(18.dp)) {
        item { PageHeading("KHU VƯỜN TÍ HON", "Mỗi bài nở một bông", "Tiến độ được lưu ngay trên thiết bị, không cần mạng.") }
        item {
            Card(shape = RoundedCornerShape(30.dp), colors = CardDefaults.cardColors(containerColor = SunSoft)) {
                Column(Modifier.fillMaxWidth().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    GardenBloomRow(completedLessonTotal)
                    Spacer(Modifier.height(13.dp))
                    Text("$completedLessonTotal bông đã nở", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(5.dp))
                    Text("trên $totalLessonCount bài của 8 môn học lớp 1", color = Muted, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(17.dp))
                    LinearProgressIndicator(
                        progress = { completedLessonTotal / totalLessonCount.toFloat() },
                        Modifier.fillMaxWidth().height(9.dp).clip(CircleShape), color = Mint, trackColor = Color.White,
                    )
                }
            }
        }
        item { SectionHeading("BÀI ĐANG HỌC", lesson.title) }
        item { LessonProgressCard(lesson, progressMask) }
        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(50.dp).clip(RoundedCornerShape(16.dp)).background(SunSoft), contentAlignment = Alignment.Center) {
                        MamIcon(if (currentDone == 3) MamIconType.Check else MamIconType.Sun, if (currentDone == 3) Mint else SunDark, Modifier.size(29.dp))
                    }
                    Spacer(Modifier.width(13.dp))
                    Column {
                        Text(if (currentDone == 3) "Huy hiệu bài học!" else "Còn ${3 - currentDone} hạt nắng", style = MaterialTheme.typography.titleMedium)
                        Text("Hoàn thành đủ ba chặng để bài này nở hoa.", color = Muted, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun GardenBloomRow(completedLessonTotal: Int) {
    val bloomCount = completedLessonTotal.coerceIn(1, 3)
    Row(
        Modifier.clearAndSetSemantics { },
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        repeat(bloomCount) { index ->
            Box(
                Modifier.size(if (index == 1) 68.dp else 58.dp).clip(CircleShape)
                    .background(if (completedLessonTotal == 0) MintSoft else Color.White),
                contentAlignment = Alignment.Center,
            ) {
                MamIcon(
                    MamIconType.Garden,
                    if (completedLessonTotal == 0) Mint else listOf(Violet, Coral, Mint)[index],
                    Modifier.size(if (index == 1) 40.dp else 34.dp),
                )
            }
        }
    }
}

@Composable
fun ParentScreen(
    completedLessonTotal: Int,
    totalLessonCount: Int,
    lesson: CurriculumLesson,
    progressMask: Int,
) {
    val currentDone = completedChallengeCount(progressMask, lesson.challenges.size)
    CenteredLazyColumn(PaddingValues(18.dp, 18.dp, 18.dp, 30.dp), Arrangement.spacedBy(18.dp)) {
        item { PageHeading("GÓC BA MẸ", "Một cái nhìn thật rõ", "Nội dung offline, không quảng cáo và không cần tài khoản.") }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryTile("Bài đã xong", "$completedLessonTotal/$totalLessonCount", Mint, MintSoft, Modifier.weight(1f))
                SummaryTile("Bài hiện tại", "$currentDone/3 chặng", Coral, CoralSoft, Modifier.weight(1f))
            }
        }
        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(19.dp)) {
                    Text("ĐANG HỌC THEO SÁCH", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.9.sp)
                    Spacer(Modifier.height(7.dp))
                    Text("${lesson.subject.label} · ${lesson.bookLabel}", color = subjectAccent(lesson.subject), fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(5.dp))
                    Text(lesson.title, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(5.dp))
                    Text(lesson.strand, color = Muted)
                }
            }
        }
        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = VioletSoft)) {
                Column(Modifier.padding(19.dp)) {
                    Text("GỢI Ý HỌC CÙNG CON", color = Violet, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.9.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Mỗi lần chỉ nên chơi một bài khoảng 8–12 phút. Sau đó, mời con chỉ lại một ví dụ quanh nhà bằng lời của mình.", style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("Các câu hỏi trong app là bài luyện mới bám mạch sách, không sao chép nguyên văn bài tập SGK.", color = Muted, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun LessonProgressCard(lesson: CurriculumLesson, progressMask: Int) {
    val count = completedChallengeCount(progressMask, lesson.challenges.size)
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(Modifier.padding(19.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.weight(1f)) {
                    Text("TIẾN ĐỘ BÀI NÀY", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 0.9.sp)
                    Spacer(Modifier.height(5.dp))
                    Text(if (count == 3) "Đã hoàn thành cả ba chặng" else "Mỗi chặng là một bước nhỏ", style = MaterialTheme.typography.titleMedium)
                }
                Text("$count/3", Modifier.clip(CircleShape).background(MintSoft).padding(horizontal = 10.dp, vertical = 7.dp), color = Mint, fontWeight = FontWeight.Black)
            }
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                lesson.challenges.forEachIndexed { index, challenge ->
                    val done = isChallengeCompleted(progressMask, index, lesson.challenges.size)
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(46.dp).clip(RoundedCornerShape(15.dp)).background(if (done) Mint else VioletSoft), contentAlignment = Alignment.Center) {
                            if (done) MamIcon(MamIconType.Check, Color.White, Modifier.size(23.dp))
                            else MamIcon(learningStageIcon(challenge.stage), Violet, Modifier.size(23.dp))
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(challenge.title, color = if (done) Mint else Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, maxLines = 2)
                    }
                }
            }
        }
    }
}

@Composable
private fun GardenTeaser(completedLessonTotal: Int, onClick: () -> Unit) {
    Card(onClick, Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = SunSoft)) {
        Row(Modifier.fillMaxWidth().padding(19.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("KHU VƯỜN CỦA BÔNG", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                Spacer(Modifier.height(5.dp))
                Text("$completedLessonTotal bông kiến thức", style = MaterialTheme.typography.titleMedium)
                Text("Mỗi bài hoàn thành sẽ nở một bông mới.", color = Muted, style = MaterialTheme.typography.bodyMedium)
            }
            Box(Modifier.size(54.dp).clip(RoundedCornerShape(18.dp)).background(Color.White), contentAlignment = Alignment.Center) {
                MamIcon(MamIconType.Garden, if (completedLessonTotal == 0) Mint else SunDark, Modifier.size(33.dp))
            }
        }
    }
}

@Composable
private fun SummaryTile(label: String, value: String, color: Color, soft: Color, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = soft)) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Box(Modifier.size(38.dp).clip(RoundedCornerShape(13.dp)).background(Color.White), contentAlignment = Alignment.Center) {
                MamIcon(MamIconType.Check, color, Modifier.size(21.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(value, color = color, fontSize = 21.sp, fontWeight = FontWeight.Black)
            Text(label, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun CenteredLazyColumn(
    contentPadding: PaddingValues,
    verticalArrangement: Arrangement.Vertical,
    content: LazyListScope.() -> Unit,
) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            Modifier.fillMaxHeight().widthIn(max = 720.dp).fillMaxWidth(),
            contentPadding = contentPadding,
            verticalArrangement = verticalArrangement,
            content = content,
        )
    }
}

@Composable
private fun PageHeading(eyebrow: String, title: String, subtitle: String) {
    Column {
        Text(eyebrow, color = Violet, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.9.sp)
        Spacer(Modifier.height(9.dp))
        Text(title, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineMedium, color = Ink)
        Spacer(Modifier.height(5.dp))
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = Muted)
    }
}

@Composable
private fun SectionHeading(label: String, title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.SpaceBetween) {
        Column(Modifier.weight(1f)) {
            Text(label, color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
            Spacer(Modifier.height(4.dp))
            Text(title, Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
        }
        if (action != null && onAction != null) {
            TextButton(onAction, Modifier.heightIn(min = 48.dp)) {
                Text(action, color = Violet, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.width(5.dp))
                MamIcon(MamIconType.ArrowRight, Violet, Modifier.size(16.dp))
            }
        }
    }
}

private fun subjectAccent(subject: SchoolSubject): Color = when (subject) {
    SchoolSubject.Vietnamese -> Violet
    SchoolSubject.Math -> Coral
    else -> Mint
}

private fun subjectSoftAccent(subject: SchoolSubject): Color = when (subject) {
    SchoolSubject.Vietnamese -> VioletSoft
    SchoolSubject.Math -> CoralSoft
    else -> MintSoft
}

private fun subjectMonogram(subject: SchoolSubject): String = when (subject) {
    SchoolSubject.Vietnamese -> "Aa"
    SchoolSubject.Math -> "123"
    SchoolSubject.NatureAndSociety -> "TN"
    SchoolSubject.Ethics -> "ĐĐ"
    SchoolSubject.ExperientialActivities -> "HĐ"
    SchoolSubject.Music -> "AN"
    SchoolSubject.Art -> "MT"
    SchoolSubject.PhysicalEducation -> "TC"
}

private fun learningStageIcon(stage: LearningStage): MamIconType = when (stage) {
    LearningStage.Explore -> MamIconType.Book
    LearningStage.Practice -> MamIconType.Sound
    LearningStage.Apply -> MamIconType.Sun
}
