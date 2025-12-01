package com.emad.task.features.home.presentation.ui.items

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import com.emad.core.presentation.theme.appColorScheme

@Composable
fun TabItem(
    items: List<String>,
    selectedIndex: Int,
    onSelectedIndex: (Int) -> Unit
) {
    val color = MaterialTheme.appColorScheme

    Row(
        modifier = Modifier
            .padding(4.dp)
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(8.dp))
            .background(color = color.surface),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items.mapIndexed { index, item ->
            val tabColor = if(selectedIndex == index) Color("#0096EB".toColorInt()) else color.surface
            val textColor = if(selectedIndex == index) color.surface else Color("#0096EB".toColorInt())
            key(item) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(color = tabColor)
                        .clickable {
                            onSelectedIndex.invoke(index)
                        }
                        .padding(horizontal = 24.dp, vertical = 3.5.dp)
                    ,
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item,
                        color = textColor
                    )
                }

                if(index != items.size - 1)
                    VerticalDivider(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(color = Color("#EAEEF9".toColorInt())),
                        thickness = 1.dp
                    )
            }
        }
    }
}