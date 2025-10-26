package mx.edu.utng.fmoj.security01.models




data class LoginRequest(
    val email: String,
    val password: String
)