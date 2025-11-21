package pe.edu.idat.dsi.ec03_genshin.models

import com.google.gson.annotations.SerializedName

data class CharacterInfo(
    val name: String,
    val title: String,
    val vision: String,
    val weapon: String,
    val gender: String,
    val nation: String,
    val affiliation: String,
    val rarity: Long,
    val release: String,
    val constellation: String,
    val birthday: String,
    val description: String,
    val skillTalents: List<SkillTalent>,
    val passiveTalents: List<Constellation>,
    val constellations: List<Constellation>,

    @SerializedName("vision_key")
    val visionKey: String,

    @SerializedName("weapon_type")
    val weaponType: String,

    @SerializedName("ascension_materials")
    val ascensionMaterials: AscensionMaterials,

    val id: String
)
