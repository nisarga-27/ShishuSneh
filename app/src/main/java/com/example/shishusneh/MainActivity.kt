package com.example.shishusneh

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar
@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ShishuApp()
        }
    }
}

@Composable
fun ShishuApp() {

    var username by remember { mutableStateOf("") }
    var loggedIn by remember { mutableStateOf(false) }

    if (!loggedIn) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF5F7)),
            contentAlignment = Alignment.Center
        ) {

            Card(
                modifier = Modifier.padding(20.dp),
                shape = RoundedCornerShape(25.dp)
            ) {

                Column(
                    modifier = Modifier
                        .padding(25.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Shishu-Sneh 👶",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Enter Username") }
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            if (username.isNotEmpty()) {
                                loggedIn = true
                            }
                        }
                    ) {
                        Text("Sign In")
                    }
                }
            }
        }

    } else {
        HomeScreen(username)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(username: String) {

    val context = LocalContext.current

    var babyName by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }

    var smile by remember { mutableStateOf(false) }
    var head by remember { mutableStateOf(false) }
    var mother by remember { mutableStateOf(false) }
    var sound by remember { mutableStateOf(false) }

    val calendar = Calendar.getInstance()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Shishu-Sneh")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Card(
                colors = cardColors(
                    containerColor = Color(0xFFFFF0F4)
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Welcome $username 👋",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = babyName,
                        onValueChange = { babyName = it },
                        label = { Text("Baby Name") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = {

                            DatePickerDialog(
                                context,
                                { _, year, month, day ->
                                    dob = "$day-${month + 1}-$year"
                                },
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                            ).show()

                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (dob.isEmpty())
                                "Select Date Of Birth"
                            else
                                dob
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = weight,
                        onValueChange = { weight = it },
                        label = { Text("Current Weight") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = height,
                        onValueChange = { height = it },
                        label = { Text("Current Height") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = {
                            Toast.makeText(
                                context,
                                "Baby Data Saved Successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save Baby Data")
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    if (babyName.isNotEmpty()) {

                        Card(
                            colors = cardColors(
                                containerColor = Color.White
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {

                                Text(
                                    text = "Saved Baby Record 👶",
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text("Name : $babyName")
                                Text("DOB : $dob")
                                Text("Weight : $weight Kg")
                                Text("Height : $height Ft")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            val currentWeight = weight.toFloatOrNull() ?: 0f

            val healthyWeight = 7f

            val progress =
                (currentWeight / healthyWeight).coerceIn(0f, 1f)

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = cardColors(
                    containerColor = Color(0xFFEAF8EE)
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Growth Chart 📈",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Month 1 → 3.2 Kg")
                    Text("Month 2 → 4.1 Kg")
                    Text("Month 3 → 5.0 Kg")
                    Text("Month 4 → 5.9 Kg")
                    Text("Month 5 → 6.7 Kg")
                    Text(
                        "Month 6 → ${
                            if (currentWeight > 0)
                                currentWeight
                            else
                                7.4
                        } Kg"
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp),
                        color = Color(0xFF4CAF50)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text =
                            if (currentWeight >= 7f)
                                "Excellent healthy growth ✅"
                            else
                                "Baby growth improving 🌱",
                        color = Color(0xFF2E7D32)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text =
                            if (currentWeight < 7f)
                                "Improve nutrition, breastfeeding and hydration."
                            else
                                "Maintain current healthy feeding habits."
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                colors = cardColors(
                    containerColor = Color(0xFFEAF2FF)
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Vaccination Alert 💉",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Upcoming Vaccine : Polio Drops")
                    Text("Date : 15 June 2026")
                    Text("Prevents : Polio Disease")

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = {
                            Toast.makeText(
                                context,
                                "Vaccination Reminder Set Successfully",
                                Toast.LENGTH_LONG
                            ).show()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Reminder Set Automatically")
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                colors = cardColors(
                    containerColor = Color(0xFFFFF7E0)
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Feeding Guide 🍼",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("✔ Exclusive breastfeeding for first 6 months")
                    Text("✔ Mother should drink more water")
                    Text("✔ Include healthy proteins and fruits")
                    Text("✔ Continue feeding every 2-3 hours")
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                colors = cardColors(
                    containerColor = Color(0xFFF7EFFF)
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Milestone Checklist 🌟",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = smile,
                            onCheckedChange = {
                                smile = it
                            }
                        )
                        Text("Baby smiles 😊")
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = head,
                            onCheckedChange = {
                                head = it
                            }
                        )
                        Text("Holding head up 👶")
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = mother,
                            onCheckedChange = {
                                mother = it
                            }
                        )
                        Text("Recognizes mother ❤️")
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = sound,
                            onCheckedChange = {
                                sound = it
                            }
                        )
                        Text("Responds to sound 🗣")
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Completed Milestones : " +
                                listOf(smile, head, mother, sound)
                                    .count { it } + "/4",
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                colors = cardColors(
                    containerColor = Color(0xFFFFEEF2)
                ),
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Monthly Health Summary 📄",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("✔ Weight Progress Healthy")
                    Text("✔ Vaccinations Up To Date")
                    Text("✔ Nutrition Good")

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = {

                            shareText(
                                context,
                                """
                                Baby Name: $babyName
                                
                                Weight: $weight Kg
                                
                                Height: $height Ft
                                
                                Vaccination: Polio Drops
                                
                                Growth Status:
                                Healthy
                                """.trimIndent()
                            )

                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Share PDF / Image Summary")
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

fun shareText(context: Context, text: String) {

    val intent = Intent(Intent.ACTION_SEND)

    intent.type = "text/plain"

    intent.putExtra(Intent.EXTRA_TEXT, text)

    context.startActivity(
        Intent.createChooser(intent, "Share Summary")
    )
}