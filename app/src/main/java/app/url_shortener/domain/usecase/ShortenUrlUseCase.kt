package app.url_shortener.domain.usecase

import app.url_shortener.domain.repo.UrlShortenerRepository
import javax.inject.Inject

class ShortenUrlUseCase @Inject constructor(
    private val repository: UrlShortenerRepository
) {
    suspend operator fun invoke(longUrl: String): String {
        return repository.shortenUrl(longUrl)
    }
}