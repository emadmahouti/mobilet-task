package com.emad.core.presentation.ui.screenState

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.emad.core.domain.model.UIState
import com.emad.core.presentation.theme.appColorScheme

@Composable
fun LoadingItem(modifier: Modifier) {
    val theme = MaterialTheme.appColorScheme

    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = modifier.fillMaxWidth(),
            text = "Loading",
            color = theme.textPrimary,
            textAlign = TextAlign.Center
        )
    }
}
@Composable
fun FailureItem(modifier: Modifier) {
    val theme = MaterialTheme.appColorScheme
    Text(
        modifier = modifier.fillMaxWidth(),
        text = "Error",
        color = theme.textPrimary,
        textAlign = TextAlign.Center
    )
}


fun LazyListScope.state(
    state: UIState,
    content: @Composable (() -> Unit)? = null,
    loading: @Composable () -> Unit = { LoadingItem(modifier = Modifier) },
    failure: @Composable () -> Unit = { FailureItem(modifier = Modifier) },
) {
    item() {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading()
                } else {
                    content?.invoke()
                }
            }

            is UIState.Failure -> failure()
            UIState.NoData -> {
                return@item
            }
        }
    }
}

fun LazyGridScope.state(
    state: UIState,
    loading: @Composable () -> Unit = { LoadingItem(modifier = Modifier) },
    failure: @Composable () -> Unit = { FailureItem(modifier = Modifier) },
) {
    item(span = { GridItemSpan(this.maxLineSpan) }) {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading()
                } else {
                    return@item
                }
            }

            is UIState.Failure -> failure()
            UIState.NoData -> {
                return@item
            }
        }
    }
}