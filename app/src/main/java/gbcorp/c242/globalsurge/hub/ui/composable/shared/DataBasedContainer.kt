package gbcorp.c242.globalsurge.hub.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import gbcorp.c242.globalsurge.hub.ui.state.GLSRDataUiState

@Composable
fun <T> DataBasedContainer(
    modifier: Modifier = Modifier,
    dataState: GLSRDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is GLSRDataUiState.Populated -> {
                dataPopulated()
            }

            GLSRDataUiState.Empty -> {
                dataEmpty()
            }

            GLSRDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}