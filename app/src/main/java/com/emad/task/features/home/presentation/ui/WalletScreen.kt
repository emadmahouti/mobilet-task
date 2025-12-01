package com.emad.task.features.home.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.emad.core.domain.model.UIState
import com.emad.core.presentation.theme.appColorScheme
import com.emad.core.presentation.theme.appTypography
import com.emad.core.presentation.ui.TopBar
import com.emad.core.presentation.ui.screenState.ContainerScreen
import com.emad.task.features.home.presentation.WalletViewModel
import com.emad.task.features.home.presentation.ui.items.TabItem
import com.emad.task.features.home.presentation.ui.items.WalletItem
import org.koin.androidx.compose.koinViewModel

@Composable
fun WalletScreen() {
    val color = MaterialTheme.appColorScheme
    val typography = MaterialTheme.appTypography

    val viewModel: WalletViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    var tabStateIndex by rememberSaveable { mutableIntStateOf(0) }
    val tabItems = remember { listOf("سپرده", "کارت") }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            TopBar(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(vertical = 14.dp)
            ) {
                Text(text = "انتخاب مبدا")
            }
        }
    ) { innerPadding ->
        ContainerScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            state = UIState.Fetching(false),
        ) {
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TabItem(
                    items = tabItems,
                    selectedIndex = tabStateIndex,
                    onSelectedIndex = { index ->
                        tabStateIndex = index
                    }
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(vertical = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(count = 4) {
                        WalletItem()
                    }
                }
            }
        }
    }
}