// Book dependencies
val bookRepository = BookRepositoryImpl()
val getBooksUseCase = GetBooksUseCase(bookRepository)
val bookViewModel = BookViewModel(getBooksUseCase)

// Category dependencies
val categoryRepository = CategoryRepositoryImpl()
val getCategoriesUseCase = GetCategoriesUseCase(categoryRepository)
val categoryViewModel = CategoryViewModel(getCategoriesUseCase)s