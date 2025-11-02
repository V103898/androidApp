// HomeViewModel.kt
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val apiService: ApiService,
    private val favoritesDao: FavoriteCoursesDao
) : ViewModel() {

    private val _coursesState = MutableStateFlow(CoursesState())
    val coursesState: StateFlow<CoursesState> = _coursesState.asStateFlow()

    init {
        loadCourses()
    }

    fun loadCourses() {
        viewModelScope.launch {
            _coursesState.update { it.copy(isLoading = true) }
            try {
                val response = apiService.getCourses()
                _coursesState.update {
                    it.copy(
                        courses = response.courses,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _coursesState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }

    fun toggleFavorite(course: Course) {
        viewModelScope.launch {
            try {
                if (course.hasLike) {
                    // Remove from favorites
                    favoritesDao.removeFromFavorites(course.toFavoriteCourse())
                } else {
                    // Add to favorites
                    favoritesDao.addToFavorites(course.toFavoriteCourse())
                }
                // Update local state
                updateCourseFavoriteStatus(course.id, !course.hasLike)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun sortByPublishDate() {
        val currentCourses = _coursesState.value.courses
        val sortedCourses = currentCourses.sortedByDescending { it.publishDate }
        _coursesState.update { it.copy(courses = sortedCourses) }
    }

    private fun updateCourseFavoriteStatus(courseId: Long, isFavorite: Boolean) {
        val updatedCourses = _coursesState.value.courses.map { course ->
            if (course.id == courseId) {
                course.copy(hasLike = isFavorite)
            } else {
                course
            }
        }
        _coursesState.update { it.copy(courses = updatedCourses) }
    }
}

data class CoursesState(
    val courses: List<Course> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

// Extension function
private fun Course.toFavoriteCourse(): FavoriteCourse {
    return FavoriteCourse(
        courseId = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        publishDate = publishDate
    )
}