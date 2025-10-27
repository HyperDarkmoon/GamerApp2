package tn.esprit.gamerapp.models

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing a game in the local database.
 *
 * Notes:
 * - @Entity marks this data class as a SQLite table managed by Room.
 * - @PrimaryKey(autoGenerate = true) creates an INTEGER PRIMARY KEY AUTOINCREMENT column.
 * - Other properties become columns with names matching the property names by default.
 */
@Entity
data class Game(
	/** Auto-generated unique identifier for each row. */
	@PrimaryKey(autoGenerate = true) val id: Int = 0,
	/** Human-readable game title; consider a unique index if you rely on unique titles. */
	val title: String,
	/** Platform or console label (e.g., "PS4", "Xbox", "Switch"). */
	val console: String,
	/** Price in USD (float for demo; prefer BigDecimal for currency in production). */
	val price: Float,
	/** Drawable resource ID for the game's cover image. */
	val imageRes: Int
)
