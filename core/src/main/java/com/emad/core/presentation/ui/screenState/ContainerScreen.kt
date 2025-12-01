package com.emad.core.presentation.ui.screenState

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.emad.core.presentation.model.UIState
import com.emad.core.presentation.theme.appColorScheme


@Composable
fun BoxScope.LoadingScreen(modifier: Modifier) {
    Text(
        text = "Loading...",
        color = MaterialTheme.appColorScheme.textPrimary,
        modifier = Modifier
            .align(Alignment.Center)
    )
}

@Composable
fun BoxScope.NoDataScreen(modifier: Modifier) {
    val theme = MaterialTheme.appColorScheme
    Text(
        text = "No Data",
        color = theme.textPrimary,
        modifier = Modifier
            .align(Alignment.Center)
    )
}


@Composable
fun BoxScope.FailureScreen(modifier: Modifier) {
    val theme = MaterialTheme.appColorScheme
        Text(
            text = "Error",
            color = theme.textPrimary,
            modifier = Modifier
                .align(Alignment.Center)
        )
}


@Composable
fun ContainerScreen(
    state: UIState,
    modifier: Modifier = Modifier,
    loading: @Composable (BoxScope.() -> Unit)? = { LoadingScreen(Modifier) },
    failure: @Composable (BoxScope.() -> Unit)? = { FailureScreen(Modifier) },
    noData: @Composable (BoxScope.() -> Unit)? = { NoDataScreen(Modifier) },
    content: @Composable (BoxScope.() -> Unit)? = null,
) {
    Box(modifier = modifier.background(MaterialTheme.appColorScheme.background)) {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading?.invoke(this)
                } else {
                    content?.invoke(this)
                }
            }

            is UIState.Failure -> failure?.invoke(this)
            UIState.NoData -> noData?.invoke(this)
        }
    }
}