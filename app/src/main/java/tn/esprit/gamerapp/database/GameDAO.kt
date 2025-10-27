package tn.esprit.gamerapp.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import tn.esprit.gamerapp.models.Game

/**
 * Data Access Object (DAO) for the [Game] entity.
 *
 * Room generates the implementation of this interface at compile time.
 * Each annotated method is translated into the corresponding SQL operation
 * against the underlying SQLite database table for Game.
 *
 * Notes for exams/interviews:
 * - @Dao marks this interface for Room code generation.
 * - @Insert/@Update/@Delete create and execute the appropriate SQL statements.
 * - @Query lets you write raw SQL (validated by Room at compile time).
 * - Return types can be synchronous (as here), or suspend/Flow/Rx to run off main thread.
 */
@Dao
interface GameDAO {

    /**
     * Inserts a new [Game] row into the database.
     *
     * - @Insert: Room generates an INSERT INTO ... statement.
     * - Parameter [game]: the entity object whose properties are mapped to table columns.
     * - Return: Unit (no value). Could also return Long for the new rowId, or List<Long> for multiples.
     * - Threading: This is a blocking call. Use suspend/Executor for production.
     */
    @Insert
    fun insert(game: Game)

    /**
     * Updates an existing [Game] row.
     *
     * - @Update: Room generates UPDATE ... WHERE primaryKey = ? using the entity's primary key.
     * - Requires that [Game] has a defined primary key; otherwise Room can't target the row.
     */
    @Update
    fun update(game: Game)

    /**
     * Deletes a [Game] row.
     *
     * - @Delete: Room generates DELETE FROM ... WHERE primaryKey = ?
     * - The row to delete is identified by the primary key of [game].
     */
    @Delete
    fun delete(game: Game)

    /**
     * Retrieves all games stored in the database.
     *
     * - @Query: Raw SQL validated by Room at compile time.
     * - "SELECT * FROM game": selects all columns from the table named exactly like the entity's @Entity(tableName).
     * - Return type: List<Game> is mapped from the cursor, column-by-column.
     */
    @Query("SELECT * FROM game")
    fun getAllGames(): List<Game>

    /**
     * Retrieves a single game by its title, or null if no match.
     *
     * - Named parameter [:title] is bound from the method parameter [title].
     * - SQL uses exact match; consider COLLATE NOCASE or LIKE for case-insensitive/partial search.
     * - If multiple rows match, Room returns the first; prefer a unique index on title if uniqueness is expected.
     */
    @Query("SELECT * FROM Game WHERE title = :title")
    fun getGameByTitle(title: String): Game?

}