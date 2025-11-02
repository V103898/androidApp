// CourseAdapter.kt
class CourseAdapter(
    private val onFavoriteClick: (Course) -> Unit,
    private val onCourseClick: (Course) -> Unit
) : ListAdapter<CourseItem, RecyclerView.ViewHolder>(CourseDiffCallback) {

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is CourseItem.Course -> VIEW_TYPE_COURSE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_COURSE -> CourseViewHolder(
                ItemCourseBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                ),
                onFavoriteClick,
                onCourseClick
            )
            else -> throw IllegalArgumentException("Unknown view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is CourseViewHolder -> holder.bind(getItem(position) as CourseItem.Course)
        }
    }

    companion object {
        private const val VIEW_TYPE_COURSE = 0

        object CourseDiffCallback : DiffUtil.ItemCallback<CourseItem>() {
            override fun areItemsTheSame(oldItem: CourseItem, newItem: CourseItem): Boolean {
                return when {
                    oldItem is CourseItem.Course && newItem is CourseItem.Course ->
                        oldItem.course.id == newItem.course.id
                    else -> false
                }
            }

            override fun areContentsTheSame(oldItem: CourseItem, newItem: CourseItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}

// ViewHolder
class CourseViewHolder(
    private val binding: ItemCourseBinding,
    private val onFavoriteClick: (Course) -> Unit,
    private val onCourseClick: (Course) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(item: CourseItem.Course) {
        with(binding) {
            tvTitle.text = item.course.title
            tvDescription.text = item.course.text
            tvPrice.text = root.context.getString(R.string.price_format, item.course.price)
            tvRating.text = item.course.rate.toString()
            tvStartDate.text = item.course.startDate

            // Limit description to 2 lines
            tvDescription.maxLines = 2
            tvDescription.ellipsize = TextUtils.TruncateAt.END

            // Favorite button
            ivFavorite.setImageResource(
                if (item.course.hasLike) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_border
            )

            ivFavorite.setOnClickListener {
                onFavoriteClick(item.course)
            }

            root.setOnClickListener {
                onCourseClick(item.course)
            }
        }
    }
}

// Items for AdapterDelegates
sealed class CourseItem {
    data class Course(val course: Course) : CourseItem()
}