// Course.kt
data class Course(
    val id: Long,
    val title: String,
    val text: String,
    val price: Double,
    val rate: Double,
    @Json(name = "start_date")
    val startDate: String,
    @Json(name = "has_like")
    val hasLike: Boolean,
    @Json(name = "publish_date")
    val publishDate: String
)

// CoursesResponse.kt
data class CoursesResponse(
    val courses: List<Course>
)