package com.example.simatsrenalcalculi

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simatsrenalcalculi.ui.theme.SIMATSRENALCALCULITheme
import kotlinx.coroutines.delay

@Composable
fun DoctorRegistrationScreen(onBack: () -> Unit, onLoginClick: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    val scrollState = rememberScrollState()
    
    var gender by remember { mutableStateOf("") }
    var isGenderMenuExpanded by remember { mutableStateOf(false) }
    val genderOptions = listOf("Male", "Female", "Other")
    
    var isRegistering by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    // Simulation logic for creating account
    if (isRegistering) {
        LaunchedEffect(Unit) {
            delay(1500) // Simulate a network request
            isRegistering = false
            showSuccessDialog = true
        }
    }

    if (showSuccessDialog) {
        // Auto-redirect after success message is seen
        LaunchedEffect(Unit) {
            delay(2000)
            onLoginClick()
        }

        AlertDialog(
            onDismissRequest = { onLoginClick() },
            icon = { 
                Icon(
                    imageVector = Icons.Default.CheckCircle, 
                    contentDescription = null, 
                    tint = Color(0xFF4CAF50), 
                    modifier = Modifier.size(60.dp)
                ) 
            },
            title = { 
                Text(
                    text = "Account Created!", 
                    fontWeight = FontWeight.Bold, 
                    color = Color.Black,
                    fontSize = 22.sp
                ) 
            },
            text = { 
                Text(
                    text = "Your medical professional account has been created successfully. Redirecting you to login...",
                    fontSize = 16.sp
                ) 
            },
            confirmButton = {
                TextButton(onClick = { onLoginClick() }) {
                    Text("Go to Login", fontWeight = FontWeight.Bold, color = brandBlue)
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(24.dp)
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(brandBlue)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Navigation
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clickable { onBack() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = "Back",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }

            // Header Section
            Column(
                modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.MedicalServices,
                        contentDescription = null,
                        tint = brandBlue,
                        modifier = Modifier.size(40.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Doctor Registration",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Join our medical professional network",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 14.sp
                )
            }

            // Registration Form
            Surface(
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                        .verticalScroll(scrollState),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(32.dp))

                    RegistrationField(icon = Icons.Default.Person, placeholder = "Full Name")
                    Spacer(modifier = Modifier.height(16.dp))
                    RegistrationField(icon = Icons.Default.Email, placeholder = "Email Address")
                    Spacer(modifier = Modifier.height(16.dp))
                    RegistrationField(icon = Icons.Default.Work, placeholder = "Specialization / Nature of Work")
                    Spacer(modifier = Modifier.height(16.dp))
                    RegistrationField(icon = Icons.Default.Apartment, placeholder = "Hospital Name")
                    Spacer(modifier = Modifier.height(16.dp))
                    RegistrationField(icon = Icons.Default.Phone, placeholder = "Phone Number")
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Gender Selection Dropdown
                    Box(modifier = Modifier.fillMaxWidth()) {
                        RegistrationField(
                            icon = Icons.Default.Wc,
                            placeholder = "Select Gender",
                            value = gender,
                            isDropdown = true,
                            readOnly = true,
                            onClick = { isGenderMenuExpanded = true }
                        )
                        DropdownMenu(
                            expanded = isGenderMenuExpanded,
                            onDismissRequest = { isGenderMenuExpanded = false },
                            modifier = Modifier
                                .fillMaxWidth(0.87f)
                                .background(Color.White)
                        ) {
                            genderOptions.forEachIndexed { index, option ->
                                DropdownMenuItem(
                                    text = { 
                                        Text(
                                            text = option,
                                            modifier = Modifier.padding(vertical = 4.dp),
                                            fontSize = 16.sp,
                                            color = Color.Black
                                        ) 
                                    },
                                    onClick = {
                                        gender = option
                                        isGenderMenuExpanded = false
                                    }
                                )
                                if (index < genderOptions.size - 1) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 12.dp),
                                        color = Color.LightGray.copy(alpha = 0.3f)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    RegistrationField(icon = Icons.Default.Lock, placeholder = "Password (min. 6 characters)", isPassword = true)
                    Spacer(modifier = Modifier.height(16.dp))
                    RegistrationField(icon = Icons.Default.Shield, placeholder = "Confirm Password", isPassword = true)

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { isRegistering = true },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0078A1)),
                        enabled = !isRegistering
                    ) {
                        if (isRegistering) {
                            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "Create Account", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.clickable { onLoginClick() }.padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Already have an account? ", color = Color.Gray, fontSize = 14.sp)
                        Text(text = "Login", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }
    }
}

@Composable
fun RegistrationField(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    placeholder: String,
    value: String = "",
    isPassword: Boolean = false,
    isDropdown: Boolean = false,
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    var internalText by remember { mutableStateOf("") }
    val displayValue = if (onClick != null) value else internalText
    var passwordVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        TextField(
            value = displayValue,
            onValueChange = { if (onClick == null) internalText = it },
            modifier = Modifier.fillMaxWidth(),
            readOnly = readOnly,
            placeholder = { Text(placeholder, color = Color.Gray.copy(alpha = 0.6f), fontSize = 14.sp) },
            leadingIcon = { Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp)) },
            trailingIcon = {
                if (isPassword) {
                    val visibilityIcon = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(visibilityIcon, contentDescription = null, tint = Color.Gray)
                    }
                } else if (isDropdown) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.Gray)
                }
            },
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF2F2F2),
                unfocusedContainerColor = Color(0xFFF2F2F2),
                disabledContainerColor = Color(0xFFF2F2F2),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent
            )
        )
        
        if (onClick != null) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable { onClick() }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DoctorRegistrationPreview() {
    SIMATSRENALCALCULITheme {
        DoctorRegistrationScreen(onBack = {}, onLoginClick = {})
    }
}
