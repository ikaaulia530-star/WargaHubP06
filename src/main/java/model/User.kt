package id.antasari.p06.wargahub.model

data class User(
    val id: Int = 0,
    val name: String,
    val email: String,
    val role: String = "warga"
)