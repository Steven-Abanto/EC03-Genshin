package pe.edu.idat.dsi.ec03_genshin.network

import pe.edu.idat.dsi.ec03_genshin.models.CharacterInfo
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("characters/{id}/")
    suspend fun getCharacter(
        @Path("id") id: String
    ): CharacterInfo
}