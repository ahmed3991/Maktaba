sealed interface BookUiEvent {

    data class ShowMessage(
        val message: String
    ) : BookUiEvent

}