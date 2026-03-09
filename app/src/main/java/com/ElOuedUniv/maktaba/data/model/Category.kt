package com.ElOuedUniv.maktaba.data.model

// ✅ Data class for Category
data class Category(
    val id: String,
    val name: String,
    val description: String
)

// Example list of categories
val categoriesList = listOf(
    Category(
        id = "1",
        name = "Programming",
        description = "Books about software development and coding"
    ),
    Category(
        id = "2",
        name = "Algorithms",
        description = "Books about data structures and algorithm design"
    ),
    Category(
        id = "3",
        name = "Databases",
        description = "Books about database systems and SQL"
    ),
    Category(
        id = "4",
        name = "Artificial Intelligence",
        description = "Books about AI concepts, machine learning, and neural networks"
    ),
    Category(
        id = "5",
        name = "Mobile Development",
        description = "Books about Android, iOS, and cross-platform development"
    ),
    Category(
        id = "6",
        name = "Web Development",
        description = "Books about front-end, back-end, and full-stack development"
    ),
    Category(
        id = "7",
        name = "Networking",
        description = "Books about computer networks, protocols, and security"
    ),
    Category(
        id = "8",
        name = "Cybersecurity",
        description = "Books about security principles, hacking, and protection"
    ),
    Category(
        id = "9",
        name = "Data Science",
        description = "Books about data analysis, visualization, and big data"
    ),
    Category(
        id = "10",
        name = "Cloud Computing",
        description = "Books about cloud platforms, AWS, Azure, and DevOps"
    )
)