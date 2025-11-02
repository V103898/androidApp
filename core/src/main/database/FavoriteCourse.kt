// FavoriteCourse.kt
@Entity(tableName = "favorite_courses")
data class FavoriteCourse(
    @PrimaryKey
    val courseId: Long,
    val title: String,
    val text: String,
    val price: Double,
    val rate: Double,
    val startDate: String,
    val publishDate: String,
    val addedAt: Long = System.currentTimeMillis()
)