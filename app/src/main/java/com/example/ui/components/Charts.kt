package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun LineChart(modifier: Modifier = Modifier) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val accentColor = MaterialTheme.colorScheme.secondary
    
    Canvas(modifier = modifier.fillMaxWidth().height(200.dp)) {
        val width = size.width
        val height = size.height
        
        val points = listOf(
            0f to height,
            width * 0.2f to height * 0.6f,
            width * 0.4f to height * 0.8f,
            width * 0.6f to height * 0.3f,
            width * 0.8f to height * 0.5f,
            width to height * 0.1f
        )
        
        val path = Path().apply {
            moveTo(points.first().first, points.first().second)
            for (i in 1 until points.size) {
                val p = points[i]
                lineTo(p.first, p.second)
            }
        }
        
        drawPath(
            path = path,
            color = primaryColor,
            style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
        )
        
        val gradientPath = Path().apply {
            addPath(path)
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }
        
        drawPath(
            path = gradientPath,
            brush = Brush.verticalGradient(
                colors = listOf(primaryColor.copy(alpha = 0.3f), Color.Transparent)
            )
        )
    }
}

@Composable
fun BarChart(modifier: Modifier = Modifier) {
    val primaryColor = MaterialTheme.colorScheme.primary
    
    Canvas(modifier = modifier.fillMaxWidth().height(150.dp)) {
        val width = size.width
        val height = size.height
        
        val bars = 6
        val padding = 16.dp.toPx()
        val barWidth = (width - (bars + 1) * padding) / bars
        
        val heights = listOf(0.4f, 0.7f, 0.5f, 0.9f, 0.6f, 0.8f)
        
        heights.forEachIndexed { index, h ->
            val x = padding + index * (barWidth + padding)
            val barHeight = height * h
            val y = height - barHeight
            
            drawRoundRect(
                color = primaryColor.copy(alpha = if (index == 3) 1f else 0.4f),
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
            )
        }
    }
}
