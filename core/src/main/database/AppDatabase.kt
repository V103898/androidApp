// AppDatabase.kt
@Database(
    entities = [FavoriteCourse::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteCoursesDao(): FavoriteCoursesDao
}