package com.example.nomemo.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Hub
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private data class GuideSlide(
    val step: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tips: List<Pair<String, String>>,
)

@Composable
fun NothingOnboardingOverlay(
    onComplete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    val slides = listOf(
        GuideSlide(
            step = "01 // WORKSPACE",
            title = "ZERO-BLOAT CAPTURE",
            subtitle = "100% offline-first notes, checklists, media, and voice memos stored locally on your device.",
            icon = Icons.Outlined.Bolt,
            tips = listOf(
                "SHAKE TO CAPTURE" to "Shake your phone anywhere in the app to pop open the Flash Quick Note HUD.",
                "FLOATING DOCK" to "Use the bottom capsule dock for Text, Checklists, Photos, or Voice-to-Text.",
                "#TAG FILTERING" to "Type #tags in any note to auto-group and filter your Bento grid.",
            ),
        ),
        GuideSlide(
            step = "02 // INLINE LEDGER",
            title = "TEXT-DRIVEN EXPENSES",
            subtitle = "Turn any note into a live budget tracker without opening a single spreadsheet menu.",
            icon = Icons.Outlined.Calculate,
            tips = listOf(
                "NATURAL ENTRIES" to "Type lines like 'Coffee -180 #food' or 'Fuel 650 #fuel' directly in a note.",
                "/cap <amount>" to "Sets a budget cap and draws a live Nothing Red progress rail on the tile.",
                "/split <n>  •  /repeat" to "Auto-calculates per-person shares or marks recurring monthly entries.",
            ),
        ),
        GuideSlide(
            step = "03 // STRING BOARD",
            title = "SPATIAL PINBOARD",
            subtitle = "Switch from Grid to String Board via the top Hub icon to connect ideas visually.",
            icon = Icons.Outlined.Hub,
            tips = listOf(
                "AUTO THREADS" to "Cards sharing #tags automatically link with Nothing Red Bezier threads.",
                "MANUAL LINKING" to "Drag from any 6dp red pin-dot to another card to link them manually.",
                "SEVER CONNECTION" to "Double-tap any red thread to cut the link with a crisp haptic tick.",
            ),
        ),
        GuideSlide(
            step = "04 // PRIVACY & SYNC",
            title = "BURN, LOCK & MIRROR",
            subtitle = "Control note lifespan and keep clean Markdown backups in your own local folder.",
            icon = Icons.Outlined.LocalFireDepartment,
            tips = listOf(
                "24H BURN ENGINE" to "Flag ephemeral notes to auto-dissolve and purge after 24 hours.",
                "GLYPH-LOCK" to "Lock sensitive memos behind biometric / device authentication.",
                "MARKDOWN MIRROR" to "Open ⋮ → MIRROR TO FOLDER (.MD) to mirror active notes as .md files.",
            ),
        ),
    )

    val pagerState = rememberPagerState(pageCount = { slides.size })
    val isLastPage = pagerState.currentPage == slides.lastIndex

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xF5000000))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top bar: NO MEMO // FIELD GUIDE + SKIP
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFD71921)),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "NO MEMO // FIELD GUIDE",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 1.5.sp,
                    )
                }

                Text(
                    text = "SKIP",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF888888),
                    letterSpacing = 1.2.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onComplete()
                        }
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Pager slides
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) { page ->
                val slide = slides[page]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF101010))
                        .border(1.dp, Color(0xFF242424), RoundedCornerShape(20.dp))
                        .padding(22.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = slide.step,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD71921),
                                letterSpacing = 1.5.sp,
                            )
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF1A1A1A))
                                    .border(1.dp, Color(0xFF2D2D2D), CircleShape),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = slide.icon,
                                    contentDescription = slide.title,
                                    tint = Color(0xFFD71921),
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = slide.title,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 1.sp,
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = slide.subtitle,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = Color(0xFFA0A0A0),
                        )

                        Spacer(modifier = Modifier.height(22.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            slide.tips.forEach { (label, desc) ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFF161616))
                                        .border(1.dp, Color(0xFF232323), RoundedCornerShape(12.dp))
                                        .padding(12.dp),
                                ) {
                                    Text(
                                        text = label,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        letterSpacing = 1.sp,
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = desc,
                                        fontSize = 12.sp,
                                        lineHeight = 17.sp,
                                        color = Color(0xFF9A9A9A),
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = "RE-OPEN ANYTIME FROM ⋮ → FIELD GUIDE",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.sp,
                        color = Color(0xFF666666),
                        letterSpacing = 1.sp,
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Bottom indicator + Next / Start button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(slides.size) { index ->
                        val active = index == pagerState.currentPage
                        Box(
                            modifier = Modifier
                                .width(if (active) 22.dp else 8.dp)
                                .height(8.dp)
                                .clip(CircleShape)
                                .background(if (active) Color(0xFFD71921) else Color(0xFF2E2E2E)),
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(if (isLastPage) Color(0xFFD71921) else Color(0xFF1A1A1A))
                        .border(
                            1.dp,
                            if (isLastPage) Color(0xFFD71921) else Color(0xFF333333),
                            RoundedCornerShape(24.dp),
                        )
                        .clickable {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            if (isLastPage) {
                                onComplete()
                            } else {
                                scope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                }
                            }
                        }
                        .padding(horizontal = 22.dp, vertical = 12.dp),
                ) {
                    Text(
                        text = if (isLastPage) "START WORKSPACE" else "NEXT →",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 1.2.sp,
                    )
                }
            }
        }
    }
}
