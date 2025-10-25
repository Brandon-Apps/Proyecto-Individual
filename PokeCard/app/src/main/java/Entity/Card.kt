package Entity

import android.graphics.Bitmap
import java.util.Date

class Card(
    var id: String,
    var name: String,
    var game: String,          // A que franquicia le pertenece kla carta
    var rarity: String,        // Rareza
    var edition: String,       // La edicion de la carta
    var condition: String,     // La condicion de la carta
    var language: String,      // El idioma de la carta
    var releaseDate: Date?,
    var image: Bitmap?,
    var price: Double,
    var ownerId: String        // A quien le pertenece (a que persona/usuario)
)
