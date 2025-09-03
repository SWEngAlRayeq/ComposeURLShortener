package app.url_shortener.data.repo_impl

import app.url_shortener.data.remote.UrlShortenerApi
import app.url_shortener.domain.repo.UrlShortenerRepository
import javax.inject.Inject

class UrlShortenerRepositoryImpl @Inject constructor(
    private val api: UrlShortenerApi
) : UrlShortenerRepository {
    override suspend fun shortenUrl(url: String): String {
        return api.shortenUrl(url).string()
    }
}