package com.maxrave.simpmusic.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.maxrave.simpmusic.Platform
import com.maxrave.simpmusic.getPlatform
import com.maxrave.simpmusic.ui.theme.typo

/**
 * Platform-adaptive alert dialog: renders a clean Cupertino/iOS-style frosted card on iOS,
 * and delegates to Material 3 [AlertDialog] on Android and Desktop.
 */
@Composable
fun PlatformAlertDialog(
    onDismissRequest: () -> Unit,
    confirmText: String,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    dismissText: String? = null,
    onDismiss: (() -> Unit)? = null,
    title: String? = null,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    if (getPlatform() != Platform.iOS) {
        AlertDialog(
            onDismissRequest = onDismissRequest,
            properties = properties,
            modifier = modifier,
            title = title?.let { { androidx.compose.material3.Text(it) } },
            text = content,
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = onConfirm) {
                    androidx.compose.material3.Text(confirmText)
                }
            },
            dismissButton =
                dismissText?.let { label ->
                    {
                        androidx.compose.material3.TextButton(onClick = onDismiss ?: onDismissRequest) {
                            androidx.compose.material3.Text(label)
                        }
                    }
                },
        )
        return
    }

    val isLight = MaterialTheme.colorScheme.background.luminance() > 0.5f
    val containerColor =
        if (isLight) Color(0xFFF7F7FA).copy(alpha = 0.96f) else Color(0xFF1E1E22).copy(alpha = 0.95f)
    val dividerColor =
        if (isLight) Color.Black.copy(alpha = 0.10f) else Color.White.copy(alpha = 0.12f)
    val borderColor =
        if (isLight) Color.Black.copy(alpha = 0.08f) else Color.White.copy(alpha = 0.14f)

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = properties,
    ) {
        Surface(
            modifier = modifier.widthIn(min = 270.dp, max = 310.dp),
            shape = RoundedCornerShape(20.dp),
            color = containerColor,
            border = BorderStroke(0.5.dp, borderColor),
            tonalElevation = 0.dp,
            shadowElevation = 16.dp,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (title != null) {
                        androidx.compose.material3.Text(
                            text = title,
                            style =
                                typo().titleMedium.copy(
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    lineHeight = 22.sp,
                                ),
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.height(6.dp))
                    }
                    CompositionLocalProvider(
                        LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant,
                        LocalTextStyle provides
                            typo().bodySmall.copy(
                                fontSize = 13.5.sp,
                                lineHeight = 18.sp,
                                textAlign = TextAlign.Center,
                            ),
                    ) {
                        content()
                    }
                }

                HorizontalDivider(thickness = 0.5.dp, color = dividerColor)

                if (dismissText != null) {
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                    ) {
                        Box(
                            modifier =
                                Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(bottomStart = 20.dp))
                                    .clickable(onClick = onDismiss ?: onDismissRequest)
                                    .padding(vertical = 12.dp, horizontal = 8.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            androidx.compose.material3.Text(
                                text = dismissText,
                                style = typo().labelLarge.copy(fontSize = 15.sp, fontWeight = FontWeight.Normal),
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                            )
                        }
                        VerticalDivider(
                            modifier = Modifier.fillMaxHeight().width(0.5.dp),
                            thickness = 0.5.dp,
                            color = dividerColor,
                        )
                        Box(
                            modifier =
                                Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(bottomEnd = 20.dp))
                                    .clickable(onClick = onConfirm)
                                    .padding(vertical = 12.dp, horizontal = 8.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            androidx.compose.material3.Text(
                                text = confirmText,
                                style = typo().labelLarge.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                            )
                        }
                    }
                } else {
                    Box(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                                .clickable(onClick = onConfirm)
                                .padding(vertical = 12.dp, horizontal = 16.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        androidx.compose.material3.Text(
                            text = confirmText,
                            style = typo().labelLarge.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}
