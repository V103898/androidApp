// FavoriteCoursesDao.kt
@Dao
interface FavoriteCoursesDao {

    @Query("SELECT * FROM favorite_courses")
    fun getFavoriteCourses(): Flow<List<FavoriteCourse>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(course: FavoriteCourse)

    @Delete
    suspend fun removeFromFavorites(course: FavoriteCourse)

    @Query("SELECT EXISTS(SELECT * FROM favorite_courses WHERE courseId = :courseId)")
    suspend fun isCourseFavorite(courseId: Long): Boolean
}