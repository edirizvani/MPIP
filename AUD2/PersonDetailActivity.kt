package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class PersonDetailActivity : ComponentActivity() {

    private val TAG = "PersonDetail_Lifecycle"

    // Data class to hold person information
    data class PersonInfo(
        val name: String,
        val age: Int,
        val occupation: String,
        val bio: String,
        val hobbies: List<String>
    )

    // Sample data for each person
    private fun getPersonInfo(name: String): PersonInfo {
        return when (name) {
            "John" -> PersonInfo(
                name = "John",
                age = 28,
                occupation = "Software Engineer",
                bio = "John is a passionate software engineer who loves building Android applications. " +
                        "He has been coding for over 5 years and specializes in Kotlin and Jetpack Compose. " +
                        "In his free time, he enjoys contributing to open-source projects and mentoring junior developers.",
                hobbies = listOf("Coding", "Reading tech blogs", "Playing guitar", "Hiking")
            )
            "Luke" -> PersonInfo(
                name = "Luke",
                age = 32,
                occupation = "UX/UI Designer",
                bio = "Luke is a creative UX/UI designer with a keen eye for detail and user experience. " +
                        "He has worked on numerous mobile and web applications, always putting the user first. " +
                        "Luke believes that great design should be invisible and intuitive.",
                hobbies = listOf("Sketching", "Photography", "Traveling", "Coffee tasting")
            )
            "Eduard" -> PersonInfo(
                name = "Eduard",
                age = 25,
                occupation = "Data Scientist",
                bio = "Eduard is a data scientist who loves turning data into actionable insights. " +
                        "With a background in mathematics and computer science, he excels at building " +
                        "machine learning models and data visualization dashboards. He's always curious " +
                        "about new algorithms and techniques.",
                hobbies = listOf("Machine Learning", "Chess", "Running", "Reading sci-fi novels")
            )
            else -> PersonInfo(
                name = name,
                age = 0,
                occupation = "Unknown",
                bio = "No information available for this person.",
                hobbies = emptyList()
            )
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(TAG, "1. onCreate() called - PersonDetailActivity is being created")

        // Get the person name from the Intent
        val personName = intent.getStringExtra("PERSON_NAME") ?: "Unknown"
        Log.d(TAG, "   Received person name: $personName")

        val personInfo = getPersonInfo(personName)

        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text(personInfo.name) },
                            navigationIcon = {
                                IconButton(onClick = {
                                    Log.d(TAG, "Back button clicked - finishing activity")
                                    finish() // This closes the activity and returns to MainActivity
                                }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back"
                                    )
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Profile picture
                        Image(
                            painter = painterResource(id = R.drawable.baseline_person_24),
                            contentDescription = "Photo of ${personInfo.name}",
                            modifier = Modifier.size(150.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Name
                        Text(
                            text = personInfo.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Age and Occupation
                        Text(
                            text = "${personInfo.age} years old",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Text(
                            text = personInfo.occupation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Biography section
                        Text(
                            text = "Biography",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = personInfo.bio,
                            style = MaterialTheme.typography.bodyMedium,
                            lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Hobbies section
                        if (personInfo.hobbies.isNotEmpty()) {
                            Text(
                                text = "Hobbies & Interests",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            personInfo.hobbies.forEach { hobby ->
                                Text(
                                    text = "• $hobby",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "2. onStart() called - PersonDetailActivity is becoming visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "3. onResume() called - PersonDetailActivity is now in foreground")
        Log.d(TAG, "   MainActivity should now be in onPause() and onStop() states")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "4. onPause() called - PersonDetailActivity is losing focus")
        Log.d(TAG, "   User is navigating back to MainActivity")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "5. onStop() called - PersonDetailActivity is no longer visible")
        Log.d(TAG, "   MainActivity's onRestart() and onStart() will be called next")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "6. onDestroy() called - PersonDetailActivity is being destroyed")
        Log.d(TAG, "   MainActivity will now call onResume() and become active again")
    }
}