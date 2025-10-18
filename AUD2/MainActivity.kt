package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    // Tag for logging - helps identify your app in Logcat
    private val TAG = "MainActivity_Lifecycle"

    // Counter for button clicks - demonstrates state saving
    private var clickCounter = 0

    // Counter for onResume calls - demonstrates lifecycle
    private var resumeCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Log the lifecycle event
        Log.d(TAG, "1. onCreate() called - Activity is being created")
        Log.d(TAG, "   This is called when the activity is first created")

        // Restore saved state if exists
        if (savedInstanceState != null) {
            clickCounter = savedInstanceState.getInt("CLICK_COUNTER", 0)
            Log.d(TAG, "   Restored clickCounter: $clickCounter")
        } else {
            Log.d(TAG, "   No saved state - this is a fresh start")
        }

        enableEdgeToEdge()

        val people = listOf("John", "Luke", "Eduard")

        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Greeting(
                            name = "Android",
                            modifier = Modifier.padding(16.dp)
                        )

                        // Button to increment counter
                        Button(
                            onClick = {
                                clickCounter++
                                Log.d(TAG, "Button clicked! Counter: $clickCounter")
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Click Me! (Counter: $clickCounter)")
                        }

                        Text(
                            text = "Resume counter (onResume calls): $resumeCounter",
                            modifier = Modifier.padding(16.dp)
                        )

                        Text(
                            text = "Click on a person to see details:",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )

                        LazyColumn {
                            items(people) { person ->
                                PersonListItem(person) {
                                    // When person is clicked, start PersonDetailActivity
                                    Log.d(TAG, "Person clicked: $person - Starting PersonDetailActivity")
                                    val intent = Intent(this@MainActivity, PersonDetailActivity::class.java)
                                    intent.putExtra("PERSON_NAME", person)
                                    startActivity(intent)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "2. onStart() called - Activity is becoming visible")
        Log.d(TAG, "   The activity is about to become visible to the user")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "3. onResume() called - Activity is now in foreground")
        Log.d(TAG, "   User can now interact with the activity")
        Log.d(TAG, "   This is where you'd start animations, sensors, camera, etc.")

        // Increment resume counter to track lifecycle calls
        resumeCounter++
        Log.d(TAG, "   Resume counter: $resumeCounter")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "4. onPause() called - Activity is losing focus")
        Log.d(TAG, "   Another activity is about to come to foreground")
        Log.d(TAG, "   Release resources like camera, stop animations")
        Log.d(TAG, "   DON'T do heavy operations here - use onStop() instead")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "5. onStop() called - Activity is no longer visible")
        Log.d(TAG, "   User has navigated away from the activity")
        Log.d(TAG, "   Save data, release resources, stop location updates")
        Log.d(TAG, "   This is where you do heavier shutdown operations")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "6. onRestart() called - Activity is restarting")
        Log.d(TAG, "   Called after onStop() when activity is coming back")
        Log.d(TAG, "   Will be followed by onStart()")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "7. onDestroy() called - Activity is being destroyed")
        Log.d(TAG, "   Final cleanup happens here")
        Log.d(TAG, "   Activity is finishing: ${isFinishing}")

        if (isFinishing) {
            Log.d(TAG, "   User pressed back or finish() was called")
        } else {
            Log.d(TAG, "   Destroyed due to configuration change (rotation, etc.)")
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG, "onSaveInstanceState() called - Saving state")
        Log.d(TAG, "   Saving clickCounter: $clickCounter")
        Log.d(TAG, "   This saves data before activity might be destroyed")

        // Save your data
        outState.putInt("CLICK_COUNTER", clickCounter)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        Log.d(TAG, "onRestoreInstanceState() called - Restoring state")
        Log.d(TAG, "   Called after onStart() when state was saved")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun PersonListItem(name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
            .clickable { onClick() }
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            Image(
                painter = painterResource(id = R.drawable.baseline_person_24),
                contentDescription = "Photo of person",
                modifier = Modifier
                    .width(100.dp)
                    .height(100.dp)
            )
            Text(
                text = "Person: $name",
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}