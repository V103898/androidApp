// LoginViewModel.kt
@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    fun onEmailChanged(email: String) {
        _loginState.update { it.copy(email = email) }
        validateForm()
    }

    fun onPasswordChanged(password: String) {
        _loginState.update { it.copy(password = password) }
        validateForm()
    }

    private fun validateForm() {
        val state = _loginState.value
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(state.email).matches()
        val isPasswordValid = state.password.isNotBlank()
        val isFormValid = isEmailValid && isPasswordValid

        _loginState.update { it.copy(isFormValid = isFormValid) }
    }

    fun login() {
        // Handle login logic
        _loginState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            delay(1000) // Simulate network call
            _loginState.update {
                it.copy(
                    isLoading = false,
                    isLoginSuccess = true
                )
            }
        }
    }
}

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isFormValid: Boolean = false,
    val isLoading: Boolean = false,
    val isLoginSuccess: Boolean = false
)