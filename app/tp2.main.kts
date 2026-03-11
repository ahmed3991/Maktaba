#!/usr/bin/env kotlin
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bookInput = findViewById<EditText>(R.id.bookName)
        val addButton = findViewById<Button>(R.id.addBook)

        addButton.setOnClickListener {
            val bookName = bookInput.text.toString()
            Toast.makeText(this, "Book Added: $bookName", Toast.LENGTH_SHORT).show()
        }
    }
}
