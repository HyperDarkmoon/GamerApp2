package tn.esprit.gamerapp.models

/**
 * UI model for a news item displayed in the News screen.
 *
 * - Pure data holder used by composables. Not persisted in Room.
 */
data class News(
	/** Headline of the news card. */
	val title: String,
	/** Short description or teaser text. */
	val description: String,
	/** Drawable resource ID for the illustrative image. */
	val imageRes: Int
)
