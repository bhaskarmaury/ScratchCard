package com.example.scratchcard

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun ScratchCard(
    modifier: Modifier = Modifier,
    onScratchComplete: () -> Unit = {}
) {
    val path = remember { androidx.compose.ui.graphics.Path() }

    val gridSize = 30
    val scratchedCells = remember { mutableStateSetOf<Pair<Int, Int>>() }

    var isCompleted: kotlin.Boolean by remember { mutableStateOf(false) }

    val overlayAlpha by animateFloatAsState(
        targetValue = if (isCompleted) 0f else 1f,
        animationSpec = tween(600),
        label = "overlayFade"
    )

    Box(
        modifier = modifier
            .size(200.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {


        Image(
            painter = painterResource(R.drawable.scratch_bg),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.4f),
            contentScale = ContentScale.Crop
        )


        Image(
            painter = painterResource(R.drawable.reward_image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentScale = ContentScale.Fit
        )

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(isCompleted) {
                    if (!isCompleted) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                path.moveTo(offset.x, offset.y)
                            },
                            onDrag = { change, _ ->
                                path.lineTo(
                                    change.position.x,
                                    change.position.y
                                )

                                val x =
                                    (change.position.x / size.width * gridSize).toInt()
                                val y =
                                    (change.position.y / size.height * gridSize).toInt()

                                scratchedCells.add(x to y)

                                val percent =
                                    scratchedCells.size.toFloat() /
                                            (gridSize * gridSize)

                                if (percent >= 0.7f) {
                                    isCompleted = true
                                    onScratchComplete()
                                }
                            }
                        )
                    }
                }
        ) {

            drawRect(
                color = Color(0xFF2ECC71).copy(alpha = overlayAlpha),
                size = size
            )


            drawPath(
                path = path,
                color = Color.Transparent,
                style = Stroke(
                    width = 60f,
                    cap = StrokeCap.Round
                ),
                blendMode = BlendMode.Clear
            )
        }
    }
}
