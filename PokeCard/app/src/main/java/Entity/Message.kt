package Entity

import java.util.Date

//Quiero añadir mensajes si se puede
class Message(
    var id: String,
    var senderId: String,
    var receiverId: String,
    var content: String,
    var timestamp: Date,
    var read: Boolean = false
)
