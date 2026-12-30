package com.karuhundeveloper.template.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karuhundeveloper.template.R
import com.karuhundeveloper.template.engine.AppMode
import com.karuhundeveloper.template.ui.theme.AppTheme
import kotlin.math.roundToInt

/**
 * Minimal placeholder brand mark matching the clean geometric style of CameraTranslate & TeddyGuard.
 * TODO(template): Replace with your app's own mark.
 */
@Composable
fun AppMark(
    active: Boolean,
    modifier: Modifier = Modifier,
) {
    val palette = AppTheme.palette
    val bodyColor = if (active) palette.accent else palette.surfaceMuted
    val innerColor = palette.text
    val dotColor = if (active) palette.surface else palette.accent

    Canvas(modifier = modifier) {
        val sx = size.width / 108f
        val sy = size.height / 108f
        val s = minOf(sx, sy)

        drawRoundRect(
            color = bodyColor,
            topLeft = Offset(14f * sx, 22f * sy),
            size = Size(80f * sx, 64f * sy),
            cornerRadius = CornerRadius(24f * s, 24f * s),
        )
        drawRoundRect(
            color = palette.border,
            topLeft = Offset(14f * sx, 22f * sy),
            size = Size(80f * sx, 64f * sy),
            cornerRadius = CornerRadius(24f * s, 24f * s),
            style = Stroke(width = 1.6f * s),
        )
        drawRoundRect(
            color = innerColor,
            topLeft = Offset(34f * sx, 40f * sy),
            size = Size(40f * sx, 28f * sy),
            cornerRadius = CornerRadius(9f * s, 9f * s),
        )
        drawCircle(
            color = dotColor,
            radius = 6f * s,
            center = Offset(54f * sx, 54f * sy),
        )
    }
}

/** Smooth 3-option segmented pill with spring thumb animation. */
@Composable
fun ModeSegmentedPill(
    selected: AppMode,
    onSelect: (AppMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = AppTheme.palette
    val items = AppMode.entries
    val selectedIndex = items.indexOf(selected).coerceAtLeast(0)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(46.dp)
            .clip(RoundedCornerShape(23.dp))
            .background(palette.surfaceMuted)
            .padding(4.dp),
    ) {
        val segWidth = maxWidth / items.size
        val thumbOffset by animateDpAsState(
            targetValue = segWidth * selectedIndex,
            animationSpec = spring(stiffness = 500f, dampingRatio = 0.85f),
            label = "modeThumb",
        )

        Box(
            modifier = Modifier
                .offset { IntOffset(thumbOffset.toPx().roundToInt(), 0) }
                .fillMaxHeight()
                .fillMaxWidth(1f / items.size)
                .shadow(elevation = 1.dp, shape = RoundedCornerShape(19.dp))
                .clip(RoundedCornerShape(19.dp))
                .background(palette.surface),
        )

        Row(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
            items.forEach { mode ->
                val isSelected = mode == selected
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) palette.accentText else palette.muted,
                    label = "modeTextColor",
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(19.dp))
                        .clickable { onSelect(mode) },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = modeLabel(mode),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        ),
                        color = textColor,
                    )
                }
            }
        }
    }
}

@Composable
fun modeLabel(mode: AppMode): String = when (mode) {
    AppMode.STANDARD -> stringResource(R.string.mode_one)
    AppMode.COMPACT -> stringResource(R.string.mode_two)
    AppMode.FOCUS -> stringResource(R.string.mode_three)
}

@Composable
fun StatusPill(
    label: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = bg,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.6.sp,
            ),
            color = fg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}
