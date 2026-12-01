package com.example.solweatherapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.solweatherapp.ui.model.WeatherConditionType

@Composable
fun WeatherConditionIcon(
    condition: WeatherConditionType,
    modifier: Modifier = Modifier,
    size: Dp = 28.dp
) {
    when (condition) {
        WeatherConditionType.SUNNY -> SunnyIcon(modifier = modifier.size(size))
        WeatherConditionType.PARTLY_CLOUDY -> PartlyCloudyIcon(modifier = modifier.size(size))
        WeatherConditionType.CLOUDY -> CloudyIcon(modifier = modifier.size(size))
        WeatherConditionType.RAINY -> RainyIcon(modifier = modifier.size(size))
        WeatherConditionType.THUNDERSTORM -> ThunderstormIcon(modifier = modifier.size(size))
        WeatherConditionType.SNOWY -> SnowyIcon(modifier = modifier.size(size))
    }
}

@Composable
fun SunnyIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.width * 0.28f

        // Sun center body
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFFF176), Color(0xFFFFB300)),
                center = center,
                radius = radius * 1.2f
            ),
            radius = radius,
            center = center
        )

        // Sun rays
        val rayCount = 8
        val rayLength = size.width * 0.12f
        val rayStart = radius + 4.dp.toPx()

        for (i in 0 until rayCount) {
            val angle = (i * (360f / rayCount)) * (Math.PI / 180f)
            val startX = center.x + rayStart * Math.cos(angle).toFloat()
            val startY = center.y + rayStart * Math.sin(angle).toFloat()
            val endX = center.x + (rayStart + rayLength) * Math.cos(angle).toFloat()
            val endY = center.y + (rayStart + rayLength) * Math.sin(angle).toFloat()

            drawLine(
                color = Color(0xFFFFC107),
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = 2.5.dp.toPx()
            )
        }
    }
}

@Composable
fun CloudyIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val path = Path().apply {
            val w = size.width
            val h = size.height

            moveTo(w * 0.25f, h * 0.65f)
            cubicTo(w * 0.1f, h * 0.65f, w * 0.1f, h * 0.45f, w * 0.25f, h * 0.42f)
            cubicTo(w * 0.25f, h * 0.25f, w * 0.55f, h * 0.22f, w * 0.6f, h * 0.38f)
            cubicTo(w * 0.75f, h * 0.32f, w * 0.88f, h * 0.45f, w * 0.82f, h * 0.65f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFECEFF1), Color(0xFFB0BEC5))
            )
        )
    }
}

@Composable
fun PartlyCloudyIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Sun background
        val sunCenter = Offset(w * 0.65f, h * 0.35f)
        val sunRadius = w * 0.22f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFFF59D), Color(0xFFFFB300)),
                center = sunCenter,
                radius = sunRadius
            ),
            radius = sunRadius,
            center = sunCenter
        )

        // Cloud in foreground
        val path = Path().apply {
            moveTo(w * 0.2f, h * 0.72f)
            cubicTo(w * 0.08f, h * 0.72f, w * 0.08f, h * 0.52f, w * 0.22f, h * 0.48f)
            cubicTo(w * 0.22f, h * 0.32f, w * 0.52f, h * 0.3f, w * 0.58f, h * 0.45f)
            cubicTo(w * 0.72f, h * 0.4f, w * 0.85f, h * 0.52f, w * 0.78f, h * 0.72f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFFFFFFF), Color(0xFFCFD8DC))
            )
        )
    }
}

@Composable
fun RainyIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Cloud
        val path = Path().apply {
            moveTo(w * 0.2f, h * 0.55f)
            cubicTo(w * 0.08f, h * 0.55f, w * 0.08f, h * 0.35f, w * 0.22f, h * 0.32f)
            cubicTo(w * 0.22f, h * 0.15f, w * 0.52f, h * 0.12f, w * 0.58f, h * 0.28f)
            cubicTo(w * 0.72f, h * 0.22f, w * 0.85f, h * 0.35f, w * 0.78f, h * 0.55f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFB0BEC5), Color(0xFF546E7A))
            )
        )

        // Raindrops
        val dropColor = Color(0xFF4FC3F7)
        val strokeW = 2.dp.toPx()

        drawLine(dropColor, Offset(w * 0.3f, h * 0.65f), Offset(w * 0.25f, h * 0.82f), strokeW)
        drawLine(dropColor, Offset(w * 0.5f, h * 0.65f), Offset(w * 0.45f, h * 0.85f), strokeW)
        drawLine(dropColor, Offset(w * 0.7f, h * 0.65f), Offset(w * 0.65f, h * 0.82f), strokeW)
    }
}

@Composable
fun ThunderstormIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Dark storm cloud
        val path = Path().apply {
            moveTo(w * 0.2f, h * 0.5f)
            cubicTo(w * 0.08f, h * 0.5f, w * 0.08f, h * 0.3f, w * 0.22f, h * 0.28f)
            cubicTo(w * 0.22f, h * 0.1f, w * 0.52f, h * 0.08f, w * 0.58f, h * 0.22f)
            cubicTo(w * 0.72f, h * 0.18f, w * 0.85f, h * 0.3f, w * 0.78f, h * 0.5f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF78909C), Color(0xFF37474F))
            )
        )

        // Lightning bolt
        val boltPath = Path().apply {
            moveTo(w * 0.52f, h * 0.48f)
            lineTo(w * 0.38f, h * 0.68f)
            lineTo(w * 0.48f, h * 0.68f)
            lineTo(w * 0.42f, h * 0.88f)
            lineTo(w * 0.62f, h * 0.62f)
            lineTo(w * 0.52f, h * 0.62f)
            close()
        }

        drawPath(
            path = boltPath,
            color = Color(0xFFFFEB3B)
        )
    }
}

@Composable
fun SnowyIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Cloud
        val path = Path().apply {
            moveTo(w * 0.2f, h * 0.55f)
            cubicTo(w * 0.08f, h * 0.55f, w * 0.08f, h * 0.35f, w * 0.22f, h * 0.32f)
            cubicTo(w * 0.22f, h * 0.15f, w * 0.52f, h * 0.12f, w * 0.58f, h * 0.28f)
            cubicTo(w * 0.72f, h * 0.22f, w * 0.85f, h * 0.35f, w * 0.78f, h * 0.55f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFE0E0E0), Color(0xFF9E9E9E))
            )
        )

        // Snowflakes
        drawCircle(Color.White, radius = 2.5.dp.toPx(), center = Offset(w * 0.3f, h * 0.72f))
        drawCircle(Color.White, radius = 2.5.dp.toPx(), center = Offset(w * 0.5f, h * 0.8f))
        drawCircle(Color.White, radius = 2.5.dp.toPx(), center = Offset(w * 0.7f, h * 0.72f))
    }
}

@Composable
fun LocationPinIcon(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFAB7BFF),
    size: Dp = 20.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        val pinPath = Path().apply {
            moveTo(w * 0.5f, h * 0.95f)
            cubicTo(w * 0.2f, h * 0.6f, w * 0.1f, h * 0.45f, w * 0.1f, h * 0.32f)
            cubicTo(w * 0.1f, h * 0.14f, w * 0.28f, 0f, w * 0.5f, 0f)
            cubicTo(w * 0.72f, 0f, w * 0.9f, h * 0.14f, w * 0.9f, h * 0.32f)
            cubicTo(w * 0.9f, h * 0.45f, w * 0.8f, h * 0.6f, w * 0.5f, h * 0.95f)
            close()
        }

        drawPath(path = pinPath, color = color)
        drawCircle(color = Color(0xFF161224), radius = w * 0.18f, center = Offset(w * 0.5f, h * 0.32f))
    }
}
