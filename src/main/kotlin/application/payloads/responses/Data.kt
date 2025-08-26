package application.payloads.responses


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Data(
    @SerialName("authorization")
    val authorization: Boolean
)