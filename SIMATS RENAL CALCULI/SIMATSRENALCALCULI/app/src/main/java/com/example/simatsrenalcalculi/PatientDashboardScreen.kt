package com.example.simatsrenalcalculi

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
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
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PatientDashboardScreen(
    isDarkMode: Boolean = false,
    onDarkModeToggle: (Boolean) -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val lightBlueBg = if (isDarkMode) Color(0xFF121212) else Color(0xFFF8FBFF)
    var selectedTab by remember { mutableStateOf("Profile") }
    var hasAnalysis by remember { mutableStateOf(false) }
    var showUploadScreen by remember { mutableStateOf(false) }
    
    // Profile State
    var pName by remember { mutableStateOf("Narra") }
    var pAge by remember { mutableStateOf(21) }
    var pGender by remember { mutableStateOf("Male") }
    var pPhone by remember { mutableStateOf("7063654691") }
    var pEmail by remember { mutableStateOf("narragopichand26@gmail.com") }
    var pAddress by remember { mutableStateOf("Dogs") }
    var pNatureOfWork by remember { mutableStateOf("Software Engineer") }
    
    val patientData = PatientCase(
        id = "PID009",
        name = pName,
        status = "Verified Patient",
        age = pAge,
        gender = pGender,
        aiScore = "99%",
        stoneFound = "Found",
        size = "22.8 mm",
        stoneCount = "5 stones",
        sizesList = listOf("14.1 mm", "22.8 mm", "14.2 mm", "15.2 mm", "12.1 mm"),
        locations = listOf("Right Kidney")
    )

    if (showUploadScreen) {
        UploadScanView(
            onBack = { showUploadScreen = false },
            onAnalysisComplete = {
                hasAnalysis = true
                showUploadScreen = false
            }
        )
    } else {
        Scaffold(
            bottomBar = {
                PatientBottomNavigationBar(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it }
                )
            },
            containerColor = lightBlueBg
        ) { padding ->
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {
                when (selectedTab) {
                    "Home" -> PatientHomeContent(
                        case = patientData,
                        isAnalyzed = hasAnalysis,
                        onUploadClick = { showUploadScreen = true },
                        onViewReports = { selectedTab = "Reports" }
                    )
                    "Reports" -> PatientReportsContent(patientData, hasAnalysis)
                    "Profile" -> PatientProfileView(
                        case = patientData, 
                        onLogout = onLogout,
                        initialPhone = pPhone,
                        initialEmail = pEmail,
                        initialAddress = pAddress,
                        initialNatureOfWork = pNatureOfWork,
                        onSave = { newName, newAge, newGender, newPhone, newEmail, newAddress, newNatureOfWork ->
                            pName = newName
                            pAge = newAge
                            pGender = newGender
                            pPhone = newPhone
                            pEmail = newEmail
                            pAddress = newAddress
                            pNatureOfWork = newNatureOfWork
                        }
                    )
                    "Settings" -> PatientSettingsContent(
                        case = patientData,
                        email = pEmail,
                        onLogout = onLogout
                    )
                }
            }
        }
    }
}

@Composable
fun PatientProfileView(
    case: PatientCase, 
    onLogout: () -> Unit,
    initialPhone: String,
    initialEmail: String,
    initialAddress: String,
    initialNatureOfWork: String,
    onSave: (String, Int, String, String, String, String, String) -> Unit
) {
    val brandBlue = Color(0xFF00ADEF)
    var isEditing by remember { mutableStateOf(false) }
    
    var name by remember(case.name) { mutableStateOf(case.name) }
    var age by remember(case.age) { mutableStateOf(case.age.toString()) }
    var gender by remember(case.gender) { mutableStateOf(case.gender) }
    var phone by remember(initialPhone) { mutableStateOf(initialPhone) }
    var email by remember(initialEmail) { mutableStateOf(initialEmail) }
    var address by remember(initialAddress) { mutableStateOf(initialAddress) }
    var natureOfWork by remember(initialNatureOfWork) { mutableStateOf(initialNatureOfWork) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        // Profile Image Section
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(Color(0xFFE3F2FD)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(brandBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(60.dp),
                    tint = Color.White
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = name, 
            fontSize = 26.sp, 
            fontWeight = FontWeight.Bold, 
            color = Color.Black
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = brandBlue,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Verified Patient", 
                color = Color.Gray, 
                fontSize = 14.sp
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Profile Info Cards
        PatientProfileInfoCard(Icons.Default.Person, "FULL NAME", name, isEditing) { name = it }
        PatientProfileInfoCard(Icons.Default.CalendarToday, "AGE", age, isEditing) { age = it }
        PatientProfileInfoCard(Icons.Default.Group, "GENDER", gender, isEditing) { gender = it }
        PatientProfileInfoCard(Icons.Default.Phone, "PHONE", phone, isEditing) { phone = it }
        PatientProfileInfoCard(Icons.Default.Email, "EMAIL", email, isEditing) { email = it }
        PatientProfileInfoCard(Icons.Default.NearMe, "ADDRESS", address, isEditing) { address = it }
        PatientProfileInfoCard(Icons.Default.Work, "NATURE OF WORK", natureOfWork, isEditing) { natureOfWork = it }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Edit Profile Button
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clickable { 
                    if (isEditing) {
                        onSave(name, age.toIntOrNull() ?: case.age, gender, phone, email, address, natureOfWork)
                    }
                    isEditing = !isEditing
                },
            color = if (isEditing) Color(0xFF4CAF50) else brandBlue,
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(if (isEditing) Icons.Default.Save else Icons.Default.Edit, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (isEditing) "Save Changes" else "Edit Profile", 
                    color = Color.White, 
                    fontWeight = FontWeight.Bold, 
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(if (isEditing) Icons.Default.CheckCircle else Icons.Default.ArrowCircleRight, contentDescription = null, tint = Color.White)
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Medical Information Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.MedicalServices, contentDescription = null, tint = brandBlue, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Medical Information", 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp,
                color = Color.Black
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = 0.5.dp
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Patient ID", color = Color.Gray, fontSize = 12.sp)
                    Text(case.id, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Icon(Icons.Default.QrCode2, contentDescription = null, tint = Color.LightGray.copy(alpha = 0.5f), modifier = Modifier.size(44.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Account Management Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFFF5252), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Account Management", 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp,
                color = Color.Black
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFFFF8F8),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Permanently delete your account and all associated medical data. This action cannot be undone.",
                    color = Color.Gray,
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = onLogout, // Assuming logout for now, or you could have a separate onAccountDelete
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5252))
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Delete Account", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(120.dp))
    }
}

@Composable
fun PatientProfileInfoCard(
    icon: ImageVector, 
    label: String, 
    value: String,
    isEditing: Boolean = false,
    onValueChange: (String) -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        color = Color.White,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 0.5.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF5F9FF)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon, 
                    contentDescription = null, 
                    tint = Color(0xFF00ADEF), 
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = label, color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                if (isEditing) {
                    OutlinedTextField(
                        value = value,
                        onValueChange = onValueChange,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = androidx.compose.ui.text.TextStyle(fontWeight = FontWeight.Bold, fontSize = 15.sp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00ADEF),
                            unfocusedBorderColor = Color.LightGray.copy(alpha = 0.5f)
                        ),
                        singleLine = true
                    )
                } else {
                    Text(text = value, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
                }
            }
            if (!isEditing) {
                Icon(
                    imageVector = Icons.Default.ChevronRight, 
                    contentDescription = null, 
                    tint = Color.LightGray, 
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun PatientHomeContent(
    case: PatientCase,
    isAnalyzed: Boolean,
    onUploadClick: () -> Unit,
    onViewReports: () -> Unit
) {
    val brandBlue = Color(0xFF00ADEF)
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Welcome, ${case.name} 👋", 
                    fontSize = 28.sp, 
                    fontWeight = FontWeight.Bold, 
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Your Health, Our Priority.", 
                    color = Color.Gray, 
                    fontSize = 16.sp
                )
            }
            Surface(
                modifier = Modifier.size(52.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFE3F2FD)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Assignment,
                        contentDescription = null,
                        tint = brandBlue,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clickable { onUploadClick() },
            color = brandBlue,
            shape = RoundedCornerShape(32.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.FileUpload,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = if (isAnalyzed) "Try Again" else "Upload CT Scan",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(32.dp),
            shadowElevation = 1.dp
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFE3F2FD)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Assignment,
                                contentDescription = null,
                                tint = brandBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Last Report Summary",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                AnimatedContent(targetState = isAnalyzed, label = "ReportContent") { targetAnalyzed ->
                    if (targetAnalyzed) {
                        Column {
                            ReportSummaryRow(Icons.Default.AutoGraph, "AI Confidence", case.aiScore, Color(0xFF1976D2))
                            ReportSummaryRow(Icons.Default.CheckCircle, "Detection", "Stone Found", Color(0xFF388E3C))
                            ReportSummaryRow(Icons.Default.Straighten, "Largest Size", case.size, Color(0xFF0097A7))
                            ReportSummaryRow(Icons.Default.FormatListNumbered, "Stone Count", case.stoneCount, Color(0xFFF57C00))
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            Button(
                                onClick = onViewReports,
                                modifier = Modifier.fillMaxWidth().height(50.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = brandBlue)
                            ) {
                                Text("View Full Detailed Report", fontWeight = FontWeight.Bold)
                            }
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                tint = Color(0xFFF57C00).copy(alpha = 0.8f),
                                modifier = Modifier.size(52.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "No reports available",
                                color = Color.Gray,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(120.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadScanView(onBack: () -> Unit, onAnalysisComplete: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    val lightBlueBg = Color(0xFFF8FBFF)
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var isAnalyzing by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
    }

    LaunchedEffect(isAnalyzing) {
        if (isAnalyzing) {
            delay(3000)
            isAnalyzing = false
            onAnalysisComplete()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("Upload Scan", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = brandBlue)
                            Text("Back", color = brandBlue, fontSize = 16.sp, modifier = Modifier.padding(start = 4.dp))
                        }
                    }
                },
                actions = { Spacer(modifier = Modifier.width(60.dp)) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = lightBlueBg)
            )
        },
        containerColor = lightBlueBg
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(brandBlue.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = null,
                    tint = brandBlue,
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(text = "CT Scan Analysis", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(
                text = "Upload kidney CT scan for AI-powered Result",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
            Spacer(modifier = Modifier.height(32.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clickable { launcher.launch("image/*") },
                color = Color.White,
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, brandBlue.copy(alpha = 0.3f)) 
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (selectedImageUri != null) {
                        AsyncImage(
                            model = selectedImageUri,
                            contentDescription = "Selected Scan",
                            modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp)),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier.size(60.dp).clip(CircleShape).background(brandBlue.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Image, contentDescription = null, tint = brandBlue, modifier = Modifier.size(28.dp))
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(text = "No CT Scan Selected", fontWeight = FontWeight.Bold, color = Color.Gray)
                            Text(text = "Tap below to upload", fontSize = 12.sp, color = Color.LightGray)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { launcher.launch("image/*") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = brandBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Image, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Choose CT Scan", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(Icons.Default.ChevronRight, contentDescription = null)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = { isAnalyzing = true },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                enabled = selectedImageUri != null && !isAnalyzing,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedImageUri != null) brandBlue else Color(0xFFE0E0E0)
                )
            ) {
                if (isAnalyzing) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Start AI Analysis", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(Icons.Default.ChevronRight, contentDescription = null)
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
            
            // Analysis Information Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Info, contentDescription = null, tint = brandBlue, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Analysis Information", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Info Cards
            AnalysisInfoCard(
                icon = Icons.Default.CheckCircle,
                title = "Detection Mode",
                subtitle = "AI-powered detection",
                iconColor = Color(0xFF4CAF50),
                bgColor = Color(0xFFE8F5E9)
            )
            AnalysisInfoCard(
                icon = Icons.Default.Public,
                title = "Connection",
                subtitle = "Online mode available",
                iconColor = brandBlue,
                bgColor = Color(0xFFE3F2FD)
            )
            AnalysisInfoCard(
                icon = Icons.Default.Shield,
                title = "Privacy",
                subtitle = "Secure & confidential",
                iconColor = Color(0xFFFF9800),
                bgColor = Color(0xFFFFF3E0)
            )
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun AnalysisInfoCard(icon: ImageVector, title: String, subtitle: String, iconColor: Color, bgColor: Color) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        color = bgColor,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontSize = 12.sp, color = Color.Gray)
                Text(text = subtitle, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
            }
        }
    }
}

@Composable
fun PatientReportsContent(case: PatientCase, isAnalyzed: Boolean) {
    val brandBlue = Color(0xFF00ADEF)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    
    var isLoading by remember { mutableStateOf(true) }
    var reportsList by remember { mutableStateOf<List<com.example.simatsrenalcalculi.network.StoneHistoryRecord>>(emptyList()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    LaunchedEffect(case.id) {
        try {
            isLoading = true
            val response = com.example.simatsrenalcalculi.network.RetrofitClient.instance.patientReports(
                com.example.simatsrenalcalculi.network.ReportRequest(pid = case.id)
            )
            if (response.success) {
                reportsList = response.history ?: emptyList()
            } else {
                errorMessage = response.error ?: "Failed to fetch reports"
                scope.launch { snackbarHostState.showSnackbar(errorMessage!!) }
            }
        } catch (e: Exception) {
            errorMessage = "Network error: ${e.message}"
            scope.launch { snackbarHostState.showSnackbar(errorMessage!!) }
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        containerColor = Color.Transparent
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(40.dp))
            Text(text = "Medical Reports", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(24.dp))
            
            if (isLoading) {
                Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = brandBlue)
                }
            } else if (errorMessage != null) {
                Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.ErrorOutline, contentDescription = null, tint = Color.Red, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = errorMessage!!, color = Color.Red, textAlign = TextAlign.Center)
                    }
                }
            } else if (reportsList.isEmpty() && !isAnalyzed) {
                Column(
                    modifier = Modifier.fillMaxWidth().height(300.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.History, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No Analysis History", fontSize = 18.sp, color = Color.Gray)
                }
            } else {
                if (reportsList.isEmpty() && isAnalyzed) {
                    // Fallback to static case if newly analyzed but not yet in backend
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(24.dp),
                        shadowElevation = 2.dp
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Description, contentDescription = null, tint = brandBlue)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(text = "Detailed Analysis", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            ReportRow("AI Score", case.aiScore)
                            ReportRow("Status", "Calculi Found")
                            ReportRow("Total Count", case.stoneCount)
                            ReportRow("Primary Kidney", case.locations.firstOrNull() ?: "Unknown")
                            ReportRow("Largest Diameter", case.size)
                        }
                    }
                }
                
                reportsList.forEach { record ->
                    Surface(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(24.dp),
                        shadowElevation = 2.dp
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Description, contentDescription = null, tint = brandBlue)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(text = "Report on ${record.createdAt.take(10)}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            ReportRow("Status", record.status)
                            ReportRow("Total Count", "${record.stoneCount} stones")
                            if (record.stoneLocations.isNotEmpty()) {
                                ReportRow("Primary Location", record.stoneLocations.first())
                            }
                            if (record.stoneSizes.isNotEmpty()) {
                                ReportRow("Largest Size", record.stoneSizes.first())
                            }
                            
                            if (!record.diagnosisNotes.isNullOrEmpty()) {
                                Spacer(modifier = Modifier.height(16.dp))
                                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(text = "Doctor's Notes", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = record.diagnosisNotes,
                                    color = Color.Gray,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

@Composable
fun PatientSettingsContent(
    case: PatientCase,
    email: String,
    onLogout: () -> Unit
) {
    val brandBlue = Color(0xFF00ADEF)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        // Profile Section
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color(0xFFE3F2FD)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
                    .background(brandBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = Color.White
                )
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Text(
            text = case.name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        
        Text(
            text = email,
            fontSize = 14.sp,
            color = Color.Gray
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // General Settings Section
        SettingsSectionHeader(Icons.Default.Settings, "General Settings")
        Spacer(modifier = Modifier.height(12.dp))
        SettingsInfoCard(Icons.Default.Fingerprint, "Patient ID", case.id)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Account Information Section
        SettingsSectionHeader(Icons.Default.Person, "Account Information")
        Spacer(modifier = Modifier.height(12.dp))
        SettingsInfoCard(Icons.Default.Badge, "Name", case.name)
        SettingsInfoCard(Icons.Default.Email, "Email", email)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // About Section
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { },
            color = Color.White,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = 0.5.dp
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE3F2FD)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = brandBlue, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "About Renal Calculi", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text(text = "App Information & Details", fontSize = 12.sp, color = Color.Gray)
                }
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Account Actions Section
        SettingsSectionHeader(Icons.Default.Warning, "Account Actions")
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onLogout() },
            color = Color(0xFFFFF8F8),
            shape = RoundedCornerShape(20.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "Logout", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Red.copy(alpha = 0.3f))
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(text = "Version 1.0.0", color = Color.Gray, fontSize = 12.sp)
        
        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun SettingsSectionHeader(icon: ImageVector, title: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color(0xFF00ADEF), modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
    }
}

@Composable
fun SettingsInfoCard(icon: ImageVector, label: String, value: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        color = Color.White,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 0.2.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF00ADEF).copy(alpha = 0.6f), modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = label, fontSize = 11.sp, color = Color.Gray)
                Text(text = value, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}

@Composable
fun ReportSummaryRow(icon: ImageVector, label: String, value: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = label, color = Color.Gray, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text(text = value, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface, fontSize = 16.sp)
    }
}

@Composable
fun ReportRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, color = Color.Gray, fontSize = 14.sp)
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
fun PatientBottomNavigationBar(selectedTab: String, onTabSelected: (String) -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 24.dp)
            .height(80.dp)
            .clip(RoundedCornerShape(40.dp))
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PatientNavItem(
                icon = Icons.Default.Home,
                label = "Home",
                selected = selectedTab == "Home",
                onClick = { onTabSelected("Home") }
            )
            PatientNavItem(
                icon = Icons.AutoMirrored.Filled.Assignment,
                label = "Reports",
                selected = selectedTab == "Reports",
                onClick = { onTabSelected("Reports") }
            )
            PatientNavItem(
                icon = Icons.Default.Person,
                label = "Profile",
                selected = selectedTab == "Profile",
                onClick = { onTabSelected("Profile") }
            )
            PatientNavItem(
                icon = Icons.Default.Settings,
                label = "Settings",
                selected = selectedTab == "Settings",
                onClick = { onTabSelected("Settings") }
            )
        }
    }
}

@Composable
fun PatientNavItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val brandBlue = Color(0xFF00ADEF)
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(if (selected) brandBlue.copy(alpha = 0.1f) else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) brandBlue else Color.Gray,
                modifier = Modifier.size(26.dp)
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) brandBlue else Color.Gray
        )
    }
}
