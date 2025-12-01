package com.emad.task.features.home.presentation.ui.items

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.emad.core.presentation.ui.Image

@Composable
fun WalletItem(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 15.dp)
        ,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .size(32.dp),
            url = "https://picsum.photos/200"
        )
        Column(
            modifier = Modifier
                .weight(1f)
        ) {
            Text(text = "۶۲۱۹ ۸۶۱۹ ۳۷۲۳ ۵۷۷۲")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "مهدی اقدم")
                Text(text = "۱۲۰٬۸۳۱٬۰۰۰ ریال")
            }
        }
    }
}