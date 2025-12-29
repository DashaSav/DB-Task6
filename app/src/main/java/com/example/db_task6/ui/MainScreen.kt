package com.example.db_task6.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.db_task6.R
import kotlinx.coroutines.flow.filterNotNull

@Composable
fun MainScreen(
    viewModel: MainViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val lazyState = rememberLazyListState()

    LaunchedEffect(lazyState) {
        snapshotFlow {
            lazyState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
        }
            .filterNotNull()
            .collect { lastVisibleItemIndex ->
                if (lastVisibleItemIndex >= lazyState.layoutInfo.totalItemsCount - 2) {
                    viewModel.loadNewPage()
                }
            }
    }

    LazyColumn(
        state = lazyState,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .padding(5.dp)
    ) {
        stickyHeader {
            Column(
                modifier = Modifier
                    .background(color = MaterialTheme.colorScheme.primaryContainer),
            ) {
                if (state.isLoading) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TextField(
                        modifier = Modifier.weight(0.8f),
                        value = state.input,
                        onValueChange = viewModel::onInputChanged
                    )

                    IconButton(
                        modifier = Modifier.weight(0.2f),
                        onClick = viewModel::onSearchClicked
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.search_24px),
                            contentDescription = "Search",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        items(state.photos, key = { it.id }) {
            AsyncImage(
                model = "https://live.staticflickr.com/${it.server}/${it.id}_${it.secret}_b.jpg",
                contentDescription = null
            )
        }
    }
}
