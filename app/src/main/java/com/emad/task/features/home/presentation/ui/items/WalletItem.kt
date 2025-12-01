package com.emad.task.features.home.presentation.ui.items

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.emad.core.presentation.theme.appColorScheme
import com.emad.core.presentation.theme.appTypography
import com.emad.task.R
import com.emad.task.features.home.presentation.model.WalletUiModel

@Composable
fun WalletItem(
    item: WalletUiModel,
    modifier: Modifier = Modifier
) {
    val color = MaterialTheme.appColorScheme
    val typography = MaterialTheme.appTypography
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color = color.surface)
            .padding(horizontal = 16.dp, vertical = 15.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
       Image(
           painter = painterResource(item.bankIcon),
           contentDescription = item.bank,
            modifier = Modifier
                .size(32.dp),
        )
        Column(
            modifier = Modifier
                .weight(1f)
        ) {
            Text(
                text = item.number,
                color = color.textPrimary,
                style = typography.bodyLarge,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    color = color.textTertiary,
                    style = typography.bodyMedium,
                    text = item.label
                )
                Text(
                    color = color.textPrimary,
                    style = typography.bodyLarge,
                    text = "${item.balance} ${item.currency}"
                )
            }
        }
    }
}