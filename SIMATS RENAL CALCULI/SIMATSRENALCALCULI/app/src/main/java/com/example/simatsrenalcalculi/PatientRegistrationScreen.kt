package com.example.simatsrenalcalculi

import android.widget.Toast
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simatsrenalcalculi.network.RetrofitClient
import com.example.simatsrenalcalculi.ui.theme.SIMATSRENALCALCULITheme
import kotlinx.coroutines.launch

@Composable
fun PatientRegistrationScreen(onBack: () -> Unit, onLoginClick: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    val lightBlueBg = Color(0xFFF1F9FF)
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    
    // Form State
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var work by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    
    var isGenderMenuExpanded by remember { mutableStateOf(false) }
    val genderOptions = listOf("Male", "Female", "Other")
    
    var isRegistering by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { 
                showSuccessDialog = false
                onLoginClick() 
            },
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
                    text = "Your patient account has been created successfully. You can now login to your account.",
                    fontSize = 16.sp
                ) 
            },
            confirmButton = {
                TextButton(onClick = { 
                    showSuccessDialog = false
                    onLoginClick() 
                }) {
                    Text("Go to Login", fontWeight = FontWeight.Bold, color = brandBlue)
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(24.dp)
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(lightBlueBg)
                .statusBarsPadding()
                .padding(paddingValues)
                .verticalScroll(scrollState)
        ) {
            // Back Navigation
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable(enabled = !isRegistering) { onBack() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = brandBlue.copy(alpha = 0.7f),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Back",
                    color = brandBlue.copy(alpha = 0.7f),
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Header Section
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(brandBlue.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(85.dp)
                            .clip(CircleShape)
                            .background(brandBlue.copy(alpha = 0.35f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PersonAddAlt,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Create Account",
                    color = brandBlue,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Join us for better healthcare",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Form Fields
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PatientRegistrationField(
                    icon = Icons.Default.Person, 
                    placeholder = "Full Name",
                    value = name,
                    onValueChange = { name = it },
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                PatientRegistrationField(
                    icon = Icons.Default.CalendarToday, 
                    placeholder = "Age",
                    value = age,
                    onValueChange = { age = it },
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                // Gender Selection
                Box(modifier = Modifier.fillMaxWidth()) {
                    PatientRegistrationField(
                        icon = Icons.Default.Group,
                        placeholder = "Select Gender",
                        value = gender,
                        onValueChange = { gender = it },
                        isDropdown = true,
                        readOnly = true,
                        enabled = !isRegistering,
                        onClick = { if (!isRegistering) isGenderMenuExpanded = true }
                    )
                    DropdownMenu(
                        expanded = isGenderMenuExpanded,
                        onDismissRequest = { isGenderMenuExpanded = false },
                        modifier = Modifier
                            .fillMaxWidth(0.87f)
                            .background(Color.White)
                    ) {
                        genderOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    gender = option
                                    isGenderMenuExpanded = false
                                }
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                PatientRegistrationField(
                    icon = Icons.Default.Phone, 
                    placeholder = "Phone Number",
                    value = phone,
                    onValueChange = { phone = it },
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                PatientRegistrationField(
                    icon = Icons.Default.Email, 
                    placeholder = "Email",
                    value = email,
                    onValueChange = { email = it },
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                PatientRegistrationField(
                    icon = Icons.Default.Home, 
                    placeholder = "Address",
                    value = address,
                    onValueChange = { address = it },
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                PatientRegistrationField(
                    icon = Icons.Default.Work, 
                    placeholder = "Nature of Work",
                    value = work,
                    onValueChange = { work = it },
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                PatientRegistrationField(
                    icon = Icons.Default.Lock, 
                    placeholder = "Password", 
                    value = password,
                    onValueChange = { password = it },
                    isPassword = true,
                    enabled = !isRegistering
                )
                Spacer(modifier = Modifier.height(16.dp))
                PatientRegistrationField(
                    icon = Icons.Default.Lock, 
                    placeholder = "Confirm Password", 
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    isPassword = true,
                    enabled = !isRegistering
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Create Account Button
                Button(
                    onClick = {
                        if (name.isEmpty() || age.isEmpty() || gender.isEmpty() || phone.isEmpty() || 
                            email.isEmpty() || address.isEmpty() || work.isEmpty() || password.isEmpty()) {
                            scope.launch { snackbarHostState.showSnackbar("Please fill all fields") }
                            return@Button
                        }
                        if (password != confirmPassword) {
                            scope.launch { snackbarHostState.showSnackbar("Passwords do not match") }
                            return@Button
                        }
                        
                        isRegistering = true
                        scope.launch {
                            try {
                                val response = RetrofitClient.instance.patientSignup(
                                    name = name,
                                    age = age,
                                    gender = gender,
                                    phone = phone,
                                    email = email,
                                    address = address,
                                    work = work,
                                    password = password
                                )
                                isRegistering = false
                                if (response.status == "success") {
                                    showSuccessDialog = true
                                } else {
                                    snackbarHostState.showSnackbar(response.message)
                                }
                            } catch (e: Exception) {
                                isRegistering = false
                                snackbarHostState.showSnackbar("Error: ${e.message}")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B8A99)),
                    enabled = !isRegistering
                ) {
                    Crossfade(targetState = isRegistering, label = "RegButtonContent") { registering ->
                        if (registering) {
                            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Create Account", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier
                        .clickable(enabled = !isRegistering) { onLoginClick() }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Already have an account? ", color = Color.Gray, fontSize = 14.sp)
                    Text(text = "Login", color = brandBlue, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun PatientRegistrationField(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false,
    isDropdown: Boolean = false,
    readOnly: Boolean = false,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            readOnly = readOnly,
            enabled = enabled,
            placeholder = { Text(placeholder, color = Color.Gray.copy(alpha = 0.5f)) },
            leadingIcon = { Icon(icon, contentDescription = null, tint = Color(0xFF00ADEF)) },
            trailingIcon = {
                if (isPassword) {
                    val visibilityIcon = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }, enabled = enabled) {
                        Icon(visibilityIcon, contentDescription = null, tint = Color.Gray)
                    }
                } else if (isDropdown) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.Gray)
                }
            },
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White.copy(alpha = 0.6f),
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent
            )
        )
        
        if (onClick != null) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable(enabled = enabled) { onClick() }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PatientRegistrationPreview() {
    SIMATSRENALCALCULITheme {
        PatientRegistrationScreen(onBack = {}, onLoginClick = {})
    }
}
