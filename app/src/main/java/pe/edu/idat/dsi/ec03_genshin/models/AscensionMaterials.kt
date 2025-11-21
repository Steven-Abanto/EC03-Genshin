package pe.edu.idat.dsi.ec03_genshin.models

import com.google.gson.annotations.SerializedName

data class AscensionMaterials(
    @SerializedName("level_20")
    val level20: List<Level>,

    @SerializedName("level_40")
    val level40: List<Level>,

    @SerializedName("level_50")
    val level50: List<Level>,

    @SerializedName("level_60")
    val level60: List<Level>,

    @SerializedName("level_70")
    val level70: List<Level>,

    @SerializedName("level_80")
    val level80: List<Level>
)