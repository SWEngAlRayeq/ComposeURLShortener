package app.url_shortener.domain.repo

interface UrlShortenerRepository {

    suspend fun shortenUrl(longUrl: String): String
}