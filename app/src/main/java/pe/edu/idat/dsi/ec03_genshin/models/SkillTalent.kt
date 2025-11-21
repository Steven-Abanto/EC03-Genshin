package pe.edu.idat.dsi.ec03_genshin.models

data class SkillTalent(
    val name: String,
    val unlock: String,
    val description: String,
    val upgrades: List<Upgrade>,
    val type: String
)
