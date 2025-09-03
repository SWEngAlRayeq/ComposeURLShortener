package app.url_shortener.data.remote

import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Query

interface UrlShortenerApi {

    @GET("create.php?format=simple")
    suspend fun shortenUrl(@Query("url") longUrl: String): ResponseBody

}