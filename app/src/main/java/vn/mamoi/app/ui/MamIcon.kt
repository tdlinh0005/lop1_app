package vn.mamoi.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import kotlin.math.min

enum class MamIconType {
    Home,
    Journey,
    Garden,
    Parent,
    Back,
    Sound,
    Play,
    Replay,
    ArrowRight,
    Sun,
    Check,
    Info,
    Book,
    Bag,
    Lock,
}

@Composable
fun MamIcon(
    type: MamIconType,
    tint: Color,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    val semanticsModifier = if (contentDescription == null) {
        modifier.clearAndSetSemantics { }
    } else {
        modifier.semantics { this.contentDescription = contentDescription }
    }

    Canvas(semanticsModifier) {
        val side = min(size.width, size.height)
        val origin = Offset((size.width - side) / 2f, (size.height - side) / 2f)
        fun point(x: Float, y: Float) = Offset(origin.x + side * x, origin.y + side * y)
        val stroke = Stroke(
            width = side * 0.09f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round,
        )

        when (type) {
            MamIconType.Home -> {
                val roof = Path().apply {
                    moveTo(point(0.14f, 0.48f).x, point(0.14f, 0.48f).y)
                    lineTo(point(0.50f, 0.18f).x, point(0.50f, 0.18f).y)
                    lineTo(point(0.86f, 0.48f).x, point(0.86f, 0.48f).y)
                }
                drawPath(roof, tint, style = stroke)
                drawRoundRect(
                    color = tint,
                    topLeft = point(0.24f, 0.43f),
                    size = Size(side * 0.52f, side * 0.41f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(side * 0.07f),
                    style = stroke,
                )
                drawLine(tint, point(0.50f, 0.65f), point(0.50f, 0.84f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Journey -> {
                val sparkle = Path().apply {
                    moveTo(point(0.50f, 0.10f).x, point(0.50f, 0.10f).y)
                    lineTo(point(0.61f, 0.39f).x, point(0.61f, 0.39f).y)
                    lineTo(point(0.90f, 0.50f).x, point(0.90f, 0.50f).y)
                    lineTo(point(0.61f, 0.61f).x, point(0.61f, 0.61f).y)
                    lineTo(point(0.50f, 0.90f).x, point(0.50f, 0.90f).y)
                    lineTo(point(0.39f, 0.61f).x, point(0.39f, 0.61f).y)
                    lineTo(point(0.10f, 0.50f).x, point(0.10f, 0.50f).y)
                    lineTo(point(0.39f, 0.39f).x, point(0.39f, 0.39f).y)
                    close()
                }
                drawPath(sparkle, tint, style = stroke)
            }

            MamIconType.Garden -> {
                drawLine(tint, point(0.50f, 0.86f), point(0.50f, 0.28f), stroke.width, StrokeCap.Round)
                drawOval(tint, topLeft = point(0.16f, 0.28f), size = Size(side * 0.35f, side * 0.24f), style = stroke)
                drawOval(tint, topLeft = point(0.49f, 0.16f), size = Size(side * 0.35f, side * 0.24f), style = stroke)
                drawArc(
                    color = tint,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = point(0.23f, 0.66f),
                    size = Size(side * 0.54f, side * 0.25f),
                    style = stroke,
                )
            }

            MamIconType.Parent -> {
                drawCircle(tint, radius = side * 0.16f, center = point(0.50f, 0.31f), style = stroke)
                drawArc(
                    color = tint,
                    startAngle = 198f,
                    sweepAngle = 144f,
                    useCenter = false,
                    topLeft = point(0.18f, 0.50f),
                    size = Size(side * 0.64f, side * 0.38f),
                    style = stroke,
                )
            }

            MamIconType.Back -> {
                drawLine(tint, point(0.78f, 0.50f), point(0.22f, 0.50f), stroke.width, StrokeCap.Round)
                drawLine(tint, point(0.22f, 0.50f), point(0.47f, 0.25f), stroke.width, StrokeCap.Round)
                drawLine(tint, point(0.22f, 0.50f), point(0.47f, 0.75f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Sound -> {
                val speaker = Path().apply {
                    moveTo(point(0.16f, 0.42f).x, point(0.16f, 0.42f).y)
                    lineTo(point(0.35f, 0.42f).x, point(0.35f, 0.42f).y)
                    lineTo(point(0.54f, 0.25f).x, point(0.54f, 0.25f).y)
                    lineTo(point(0.54f, 0.75f).x, point(0.54f, 0.75f).y)
                    lineTo(point(0.35f, 0.58f).x, point(0.35f, 0.58f).y)
                    lineTo(point(0.16f, 0.58f).x, point(0.16f, 0.58f).y)
                    close()
                }
                drawPath(speaker, tint, style = stroke)
                drawArc(tint, -50f, 100f, false, point(0.48f, 0.31f), Size(side * 0.28f, side * 0.38f), style = stroke)
                drawArc(tint, -50f, 100f, false, point(0.49f, 0.18f), Size(side * 0.40f, side * 0.64f), style = stroke)
            }

            MamIconType.Play -> {
                val triangle = Path().apply {
                    moveTo(point(0.31f, 0.20f).x, point(0.31f, 0.20f).y)
                    lineTo(point(0.80f, 0.50f).x, point(0.80f, 0.50f).y)
                    lineTo(point(0.31f, 0.80f).x, point(0.31f, 0.80f).y)
                    close()
                }
                drawPath(triangle, tint)
            }

            MamIconType.Replay -> {
                drawArc(tint, -65f, 285f, false, point(0.16f, 0.16f), Size(side * 0.68f, side * 0.68f), style = stroke)
                drawLine(tint, point(0.17f, 0.24f), point(0.18f, 0.49f), stroke.width, StrokeCap.Round)
                drawLine(tint, point(0.17f, 0.24f), point(0.41f, 0.25f), stroke.width, StrokeCap.Round)
            }

            MamIconType.ArrowRight -> {
                drawLine(tint, point(0.20f, 0.50f), point(0.80f, 0.50f), stroke.width, StrokeCap.Round)
                drawLine(tint, point(0.80f, 0.50f), point(0.56f, 0.26f), stroke.width, StrokeCap.Round)
                drawLine(tint, point(0.80f, 0.50f), point(0.56f, 0.74f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Sun -> {
                drawCircle(tint, side * 0.18f, point(0.50f, 0.50f), style = stroke)
                listOf(
                    0.50f to 0.08f, 0.50f to 0.22f,
                    0.50f to 0.78f, 0.50f to 0.92f,
                    0.08f to 0.50f, 0.22f to 0.50f,
                    0.78f to 0.50f, 0.92f to 0.50f,
                ).chunked(2).forEach { pair ->
                    drawLine(tint, point(pair[0].first, pair[0].second), point(pair[1].first, pair[1].second), stroke.width, StrokeCap.Round)
                }
            }

            MamIconType.Check -> {
                drawLine(tint, point(0.18f, 0.52f), point(0.42f, 0.75f), stroke.width, StrokeCap.Round)
                drawLine(tint, point(0.42f, 0.75f), point(0.84f, 0.25f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Info -> {
                drawCircle(tint, side * 0.36f, point(0.50f, 0.50f), style = stroke)
                drawCircle(tint, side * 0.045f, point(0.50f, 0.32f))
                drawLine(tint, point(0.50f, 0.47f), point(0.50f, 0.70f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Book -> {
                drawRoundRect(tint, point(0.14f, 0.20f), Size(side * 0.72f, side * 0.62f), style = stroke)
                drawLine(tint, point(0.50f, 0.20f), point(0.50f, 0.82f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Bag -> {
                drawRoundRect(tint, point(0.18f, 0.34f), Size(side * 0.64f, side * 0.50f), style = stroke)
                drawArc(tint, 180f, 180f, false, point(0.34f, 0.15f), Size(side * 0.32f, side * 0.38f), style = stroke)
                drawLine(tint, point(0.18f, 0.55f), point(0.82f, 0.55f), stroke.width, StrokeCap.Round)
            }

            MamIconType.Lock -> {
                drawRoundRect(tint, point(0.20f, 0.42f), Size(side * 0.60f, side * 0.43f), style = stroke)
                drawArc(tint, 180f, 180f, false, point(0.32f, 0.12f), Size(side * 0.36f, side * 0.50f), style = stroke)
            }
        }
    }
}
