package gbcorp.c242.globalsurge.hub.ui.state

sealed class GLSRDataUiState<out T> {

    object Initial : GLSRDataUiState<Nothing>()
    object Empty : GLSRDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : GLSRDataUiState<T>()

    companion object {

        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): GLSRDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}