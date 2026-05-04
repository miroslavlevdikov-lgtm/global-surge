package gbcorp.c242.globalsurge.hub.ui.composable.screen.portfolio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRPortfolioViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun PortfolioScreen(
    modifier: Modifier = Modifier,
    viewModel: GLSRPortfolioViewModel = koinViewModel(),
    onNavigateToCaseDetails: (caseId: Int) -> Unit,
) {
    val cases by viewModel.portfolioState.collectAsState()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(cases) { case ->
            PortfolioItem(
                case = case,
                onClick = { onNavigateToCaseDetails(case.id) }
            )
        }
    }
}
