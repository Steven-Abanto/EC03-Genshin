package pe.edu.idat.dsi.ec03_genshin.models

data class Constellation(
    val name: String,
    val unlock: String,
    val description: String,
    val level: Long? = null
)
