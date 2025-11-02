// ApiService.kt
interface ApiService {

    @GET("courses")
    suspend fun getCourses(): CoursesResponse

    companion object {
        const val BASE_URL = "https://your-api-base-url.com/"
    }
}