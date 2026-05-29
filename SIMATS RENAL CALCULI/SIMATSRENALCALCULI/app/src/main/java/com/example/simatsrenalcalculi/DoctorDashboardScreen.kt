package com.example.simatsrenalcalculi

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simatsrenalcalculi.ui.theme.SIMATSRENALCALCULITheme
import kotlinx.coroutines.launch

data class PatientCase(
    val id: String,
    val name: String,
    val status: String, // "In-review" or "Completed"
    val age: Int,
    val gender: String,
    val aiScore: String,
    val stoneFound: String,
    val size: String,
    val stoneCount: String,
    val sizesList: List<String>,
    val locations: List<String>
)

val sampleCases = listOf(
    PatientCase(
        "43", "Tyso", "In-review", 34, "Male", "99%", "Found", "22.8 mm", "5 stones", 
        listOf("14.1 mm", "22.8 mm", "14.2 mm", "15.2 mm", "12.1 mm"), 
        listOf("Right Kidney", "Right Kidney", "Right Kidney", "Right Kidney", "Right Kidney")
    ),
    PatientCase(
        "44", "John Doe", "In-review", 45, "Male", "85%", "Found", "15.2 mm", "2 stones", 
        listOf("15.2 mm", "10.1 mm"), 
        listOf("Left Kidney", "Left Kidney")
    ),
    PatientCase(
        "45", "Sarah Smith", "In-review", 29, "Female", "92%", "Found", "18.5 mm", "3 stones", 
        listOf("18.5 mm", "12.3 mm", "8.4 mm"), 
        listOf("Right Kidney", "Right Kidney", "Right Kidney")
    ),
    PatientCase(
        "26", "Michael Brown", "Completed", 52, "Male", "95%", "Found", "20.1 mm", "1 stone", 
        listOf("20.1 mm"), 
        listOf("Left Kidney")
    ),
    PatientCase(
        "27", "Emily Davis", "Completed", 38, "Female", "88%", "Found", "12.4 mm", "2 stones", 
        listOf("12.4 mm", "9.2 mm"), 
        listOf("Right Kidney", "Right Kidney")
    ),
    PatientCase(
        "28", "James Wilson", "Completed", 61, "Male", "76%", "Not Found", "0 mm", "0 stones", 
        listOf("-"), 
        listOf("None")
    ),
    PatientCase(
        "29", "Linda Taylor", "Completed", 42, "Female", "91%", "Found", "16.8 mm", "1 stone", 
        listOf("16.8 mm"), 
        listOf("Left Kidney")
    ),
    PatientCase(
        "30", "Robert Miller", "Completed", 55, "Male", "82%", "Found", "14.3 mm", "4 stones", 
        listOf("14.3 mm", "11.2 mm", "9.5 mm", "7.1 mm"), 
        listOf("Right Kidney", "Right Kidney", "Right Kidney", "Right Kidney")
    ),
    PatientCase(
        "31", "Jennifer Garcia", "Completed", 31, "Female", "94%", "Found", "25.2 mm", "1 stone", 
        listOf("25.2 mm"), 
        listOf("Left Kidney")
    ),
    PatientCase(
        "32", "David Martinez", "Completed", 48, "Male", "89%", "Found", "19.7 mm", "2 stones", 
        listOf("19.7 mm", "15.4 mm"), 
        listOf("Right Kidney", "Right Kidney")
    ),
    PatientCase(
        "33", "Susan Anderson", "Completed", 65, "Female", "72%", "Not Found", "0 mm", "0 stones", 
        listOf("-"), 
        listOf("None")
    ),
    PatientCase(
        "34", "Thomas Lee", "Completed", 39, "Male", "93%", "Found", "21.5 mm", "3 stones", 
        listOf("21.5 mm", "18.2 mm", "14.1 mm"), 
        listOf("Left Kidney", "Left Kidney", "Left Kidney")
    ),
    PatientCase(
        "35", "Jessica White", "Completed", 27, "Female", "86%", "Found", "13.8 mm", "1 stone", 
        listOf("13.8 mm"), 
        listOf("Right Kidney")
    ),
    PatientCase(
        "36", "Charles Harris", "Completed", 50, "Male", "90%", "Found", "17.4 mm", "2 stones", 
        listOf("17.4 mm", "12.8 mm"), 
        listOf("Left Kidney", "Left Kidney")
    ),
    PatientCase(
        "37", "Karen Clark", "Completed", 44, "Female", "96%", "Found", "23.1 mm", "1 stone", 
        listOf("23.1 mm"), 
        listOf("Right Kidney")
    ),
    PatientCase(
        "38", "Matthew Lewis", "Completed", 58, "Male", "84%", "Found", "15.9 mm", "5 stones", 
        listOf("15.9 mm", "13.2 mm", "11.5 mm", "9.2 mm", "7.8 mm"), 
        listOf("Left Kidney", "Left Kidney", "Left Kidney", "Left Kidney", "Left Kidney")
    ),
    PatientCase(
        "39", "Nancy Young", "Completed", 33, "Female", "81%", "Found", "11.2 mm", "1 stone", 
        listOf("11.2 mm"), 
        listOf("Right Kidney")
    ),
    PatientCase(
        "40", "Anthony Hall", "Completed", 47, "Male", "87%", "Found", "18.9 mm", "2 stones", 
        listOf("18.9 mm", "14.2 mm"), 
        listOf("Left Kidney", "Left Kidney")
    ),
    PatientCase(
        "41", "Margaret Allen", "Completed", 60, "Female", "75%", "Not Found", "0 mm", "0 stones", 
        listOf("-"), 
        listOf("None")
    ),
    PatientCase(
        "42", "Joseph Wright", "Completed", 36, "Male", "98%", "Found", "24.6 mm", "1 stone", 
        listOf("24.6 mm"), 
        listOf("Right Kidney")
    )
)

@Composable
fun DoctorDashboardScreen(
    isDarkMode: Boolean = false,
    onDarkModeToggle: (Boolean) -> Unit = {},
    onLogout: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
    onTermsAndConditionsClick: () -> Unit = {},
    onAboutClick: () -> Unit = {}
) {
    val lightBlueBg = if (isDarkMode) Color(0xFF121212) else Color(0xFFF8FBFF)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    // Navigation and Filter States
    var selectedTab by remember { mutableStateOf("Dashboard") }
    var selectedFilter by remember { mutableStateOf("All") }
    var selectedCase by remember { mutableStateOf<PatientCase?>(null) }
    
    val inReviewCount = sampleCases.count { it.status == "In-review" }
    val completedCount = sampleCases.count { it.status == "Completed" }
    val allCount = sampleCases.size

    val filteredCases = when (selectedFilter) {
        "All" -> sampleCases
        "In-review" -> sampleCases.filter { it.status == "In-review" }
        "Completed" -> sampleCases.filter { it.status == "Completed" }
        else -> sampleCases
    }

    if (selectedCase != null) {
        CaseDetailView(
            case = selectedCase!!,
            onBack = { selectedCase = null }
        )
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    drawerContainerColor = if (isDarkMode) Color(0xFF1E1E1E) else Color.White,
                    modifier = Modifier.width(320.dp)
                ) {
                    DrawerContentSection(
                        isDarkMode = isDarkMode,
                        onDarkModeToggle = onDarkModeToggle,
                        onProfileClick = {
                            scope.launch { drawerState.close() }
                            selectedTab = "Profile"
                        },
                        onHelpClick = {
                            scope.launch { drawerState.close() }
                            onHelpClick()
                        },
                        onPrivacyPolicyClick = {
                            scope.launch { drawerState.close() }
                            onPrivacyPolicyClick()
                        },
                        onTermsAndConditionsClick = {
                            scope.launch { drawerState.close() }
                            onTermsAndConditionsClick()
                        },
                        onAboutClick = {
                            scope.launch { drawerState.close() }
                            onAboutClick()
                        }
                    )
                }
            }
        ) {
            Scaffold(
                bottomBar = {
                    BottomNavigationBar(
                        selectedTab = selectedTab,
                        onTabSelected = { 
                            selectedTab = it
                            if (it == "Dashboard") {
                                selectedFilter = "All"
                            }
                        }
                    )
                },
                containerColor = lightBlueBg
            ) { padding ->
                Box(modifier = Modifier.padding(padding)) {
                    when (selectedTab) {
                        "Dashboard", "Patients" -> {
                            DashboardMainContent(
                                selectedTab = selectedTab,
                                selectedFilter = selectedFilter,
                                onFilterSelected = { selectedFilter = it },
                                filteredCases = filteredCases,
                                inReviewCount = inReviewCount,
                                completedCount = completedCount,
                                allCount = allCount,
                                onMenuClick = { scope.launch { drawerState.open() } },
                                onCaseClick = { selectedCase = it }
                            )
                        }
                        "Profile" -> ProfileView(onLogout = onLogout)
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardMainContent(
    selectedTab: String,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit,
    filteredCases: List<PatientCase>,
    inReviewCount: Int,
    completedCount: Int,
    allCount: Int,
    onMenuClick: () -> Unit,
    onCaseClick: (PatientCase) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        
        HeaderSection(onMenuClick = onMenuClick)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Summary Cards Section - Styled like the image
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SummaryCard(
                title = "All\nCases",
                count = allCount.toString(),
                icon = Icons.Default.Folder,
                containerColor = Color(0xFFCBEAF8),
                iconColor = Color(0xFF00ADEF),
                isSelected = if (selectedTab == "Dashboard") true else selectedFilter == "All",
                onClick = { onFilterSelected("All") },
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                title = "In-\nreview",
                count = inReviewCount.toString(),
                icon = Icons.Default.PendingActions,
                containerColor = Color(0xFFFCE6DB),
                iconColor = Color(0xFFFF9800),
                isSelected = selectedFilter == "In-review",
                onClick = { onFilterSelected("In-review") },
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                title = "Com-\npleted",
                count = completedCount.toString(),
                icon = Icons.Default.CheckCircle,
                containerColor = Color(0xFFE8F5E9),
                iconColor = Color(0xFF4CAF50),
                isSelected = selectedFilter == "Completed",
                onClick = { onFilterSelected("Completed") },
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Section Title
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when(selectedFilter) {
                    "In-review" -> Icons.Default.PendingActions
                    "Completed" -> Icons.Default.CheckCircle
                    else -> Icons.Default.Description
                },
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = when(selectedFilter) {
                    "In-review" -> "In-review Cases"
                    "Completed" -> "Completed Cases"
                    else -> "All Cases"
                },
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                color = Color(0xFFE3F2FD),
                shape = CircleShape
            ) {
                Text(
                    text = filteredCases.size.toString(),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    color = Color(0xFF00ADEF),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Case Cards List
        filteredCases.forEach { patientCase ->
            DetailedCaseCard(patientCase, onClick = { onCaseClick(patientCase) })
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun DetailedCaseCard(case: PatientCase, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE1F5FE)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF0288D1),
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = case.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Diamond,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "ID: ${case.id}",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }
                Surface(
                    color = if (case.status == "In-review") Color(0xFFFCE6DB) else Color(0xFFE8F5E9),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (case.status == "In-review") Icons.Default.PendingActions else Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = if (case.status == "In-review") Color(0xFFFF9800) else Color(0xFF4CAF50),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = case.status,
                            color = if (case.status == "In-review") Color(0xFFFF9800) else Color(0xFF4CAF50),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // Grid layout matching the image
            Row(modifier = Modifier.fillMaxWidth()) {
                GridInfoItem(
                    label = "Age",
                    value = "${case.age}",
                    icon = Icons.Default.CalendarToday,
                    tint = Color(0xFF1976D2),
                    modifier = Modifier.weight(1f)
                )
                GridInfoItem(
                    label = "Gender",
                    value = case.gender,
                    icon = Icons.Default.Person,
                    tint = Color(0xFF7B1FA2),
                    modifier = Modifier.weight(1f)
                )
                GridInfoItem(
                    label = "AI Score",
                    value = case.aiScore,
                    icon = Icons.Default.AutoGraph,
                    tint = Color(0xFF00796B),
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(10.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                GridInfoItem(
                    label = "Stone Found",
                    value = case.stoneFound,
                    icon = Icons.Default.CheckCircle,
                    tint = Color(0xFF388E3C),
                    modifier = Modifier.weight(1f)
                )
                GridInfoItem(
                    label = "Size",
                    value = case.size,
                    icon = Icons.Default.Straighten,
                    tint = Color(0xFF0097A7),
                    modifier = Modifier.weight(1f)
                )
                GridInfoItem(
                    label = "Stones",
                    value = case.stoneCount,
                    icon = Icons.Default.DataUsage,
                    tint = Color(0xFFF57C00),
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Sizes Row
            Surface(
                color = Color(0xFFE3F2FD),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = null,
                        tint = Color(0xFF1976D2),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Sizes: ${case.sizesList.take(2).joinToString(", ")}${if (case.sizesList.size > 2) " (+${case.sizesList.size - 2} more)" else ""}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF0277BD)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Location Badge bottom center
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Surface(
                    color = Color(0xFFFFE0F0),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Error,
                            contentDescription = null,
                            tint = Color(0xFFD81B60),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = case.locations.first(),
                            color = Color(0xFFD81B60),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GridInfoItem(
    label: String,
    value: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.padding(4.dp),
        color = tint.copy(alpha = 0.08f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = label, fontSize = 10.sp, color = Color.Gray)
            }
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun SummaryCard(
    title: String,
    count: String,
    icon: ImageVector,
    containerColor: Color,
    iconColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(130.dp),
        shape = RoundedCornerShape(24.dp),
        color = containerColor,
        border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, iconColor) else null
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(iconColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.DarkGray.copy(alpha = 0.6f),
                    lineHeight = 18.sp
                )
            }
            Text(
                text = count,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun BottomNavigationBar(selectedTab: String, onTabSelected: (String) -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp,
        modifier = Modifier
            .height(85.dp)
            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
    ) {
        NavigationBarItem(
            icon = { 
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selectedTab == "Dashboard") brandBlue else Color.Transparent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Assignment,
                        contentDescription = "Dashboard",
                        tint = if (selectedTab == "Dashboard") Color.White else Color.Gray,
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            label = { Text("Dashboard", color = if (selectedTab == "Dashboard") brandBlue else Color.Gray) },
            selected = selectedTab == "Dashboard",
            onClick = { onTabSelected("Dashboard") },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            icon = { 
                Icon(
                    imageVector = Icons.Default.Groups,
                    contentDescription = "Patients",
                    tint = if (selectedTab == "Patients") brandBlue else Color.Gray,
                    modifier = Modifier.size(28.dp)
                )
            },
            label = { Text("Patients", color = if (selectedTab == "Patients") brandBlue else Color.Gray) },
            selected = selectedTab == "Patients",
            onClick = { onTabSelected("Patients") },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            icon = { 
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    tint = if (selectedTab == "Profile") brandBlue else Color.Gray,
                    modifier = Modifier.size(28.dp)
                )
            },
            label = { Text("Profile", color = if (selectedTab == "Profile") brandBlue else Color.Gray) },
            selected = selectedTab == "Profile",
            onClick = { onTabSelected("Profile") },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
        )
    }
}

@Composable
fun ProfileView(onLogout: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    
    var isEditing by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("Nara Gopichand") }
    var email by remember { mutableStateOf("narragopichand26@gmail.com") }
    var gender by remember { mutableStateOf("Male") }
    var specialization by remember { mutableStateOf("Annan") }
    var hospital by remember { mutableStateOf("Haha") }
    var phone by remember { mutableStateOf("7093654691") }

    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Account") },
            text = { Text("Are you sure you want to delete your account? This action cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onLogout()
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = Color.Red)
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        // Profile Picture
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .border(4.dp, brandBlue.copy(alpha = 0.2f), CircleShape)
                .background(brandBlue.copy(alpha = 0.05f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = brandBlue,
                modifier = Modifier.size(80.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.MedicalServices,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = specialization,
                fontSize = 16.sp,
                color = Color.Gray
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Edit Profile Button
        Button(
            onClick = { isEditing = !isEditing },
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (isEditing) Color(0xFF4CAF50) else brandBlue)
        ) {
            Icon(if (isEditing) Icons.Default.Save else Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (isEditing) "Save Changes" else "Edit Profile", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Info Cards
        ProfileInfoCardStyled(icon = Icons.Default.Person, label = "Name", value = name, isEditing = isEditing, onValueChange = { name = it })
        ProfileInfoCardStyled(icon = Icons.Default.Email, label = "Email", value = email, isEditing = isEditing, onValueChange = { email = it })
        ProfileInfoCardStyled(icon = Icons.Default.Groups, label = "Gender", value = gender, isEditing = isEditing, onValueChange = { gender = it })
        ProfileInfoCardStyled(icon = Icons.Default.MedicalServices, label = "Specialization", value = specialization, isEditing = isEditing, onValueChange = { specialization = it })
        ProfileInfoCardStyled(icon = Icons.Default.LocationCity, label = "Hospital", value = hospital, isEditing = isEditing, onValueChange = { hospital = it })
        ProfileInfoCardStyled(icon = Icons.Default.Phone, label = "Phone", value = phone, isEditing = isEditing, onValueChange = { phone = it })
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Account Management
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.ReportProblem, contentDescription = null, tint = Color(0xFFFF5252), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Account Management",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Button(
            onClick = { showDeleteDialog = true },
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5252))
        ) {
            Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Delete Account", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun ProfileInfoCardStyled(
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
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFE3F2FD)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = null, tint = Color(0xFF00ADEF), modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = label, fontSize = 14.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(12.dp))
            
            if (isEditing) {
                OutlinedTextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = Color(0xFF00ADEF),
                        unfocusedBorderColor = Color.Transparent
                    ),
                    singleLine = true
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(text = value, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun HeaderSection(onMenuClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onMenuClick) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menu",
                modifier = Modifier.size(28.dp),
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = "Good morning,",
                color = Color.Gray,
                fontSize = 14.sp
            )
            Text(
                text = "Nara Gopichand",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
                .background(Color(0xFFE3F2FD)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.MedicalServices,
                contentDescription = "Profile",
                tint = Color(0xFF00ADEF),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun DrawerContentSection(
    isDarkMode: Boolean = false,
    onDarkModeToggle: (Boolean) -> Unit = {},
    onProfileClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
    onTermsAndConditionsClick: () -> Unit = {},
    onAboutClick: () -> Unit = {}
) {
    val brandBlue = Color(0xFF00ADEF)
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        
        // Profile Info
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
                    .background(brandBlue.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = brandBlue,
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "Nara Gopichand",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "narragopichand...",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        // Status Badge Row
        Surface(
            color = brandBlue,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.MedicalServices,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Annan",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(Color.Green)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Online",
                    color = Color.White,
                    fontSize = 13.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
        Spacer(modifier = Modifier.height(16.dp))
        
        // Menu Items
        DrawerMenuItem(
            icon = Icons.Default.AccountCircle,
            title = "My Profile",
            subtitle = "View & edit your profile",
            onClick = onProfileClick
        )
        
        // Dark Mode Toggle
        DrawerDarkModeToggle(
            isDarkMode = isDarkMode,
            onToggle = onDarkModeToggle
        )
        
        DrawerMenuItem(
            icon = Icons.AutoMirrored.Filled.Help,
            title = "Help & Support",
            subtitle = "Get help using the app",
            onClick = onHelpClick
        )
        DrawerMenuItem(
            icon = Icons.Default.Shield,
            title = "Privacy Policy",
            subtitle = "View our privacy policy",
            onClick = onPrivacyPolicyClick
        )
        DrawerMenuItem(
            icon = Icons.AutoMirrored.Filled.Notes,
            title = "Terms & Conditions",
            subtitle = "App terms of service",
            onClick = onTermsAndConditionsClick
        )
        DrawerMenuItem(
            icon = Icons.Default.Info,
            title = "About Renal Calculi",
            subtitle = "App information & details",
            onClick = onAboutClick
        )
    }
}

@Composable
fun DrawerDarkModeToggle(
    isDarkMode: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode,
                    contentDescription = null,
                    tint = Color(0xFF00ADEF),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Dark Mode",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (isDarkMode) "Currently On" else "Currently Off",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            Switch(
                checked = isDarkMode,
                onCheckedChange = onToggle,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF00ADEF),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color.LightGray
                )
            )
        }
    }
}

@Composable
fun DrawerMenuItem(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit = {}) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFF00ADEF),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaseDetailView(case: PatientCase, onBack: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    val lightBlueBg = MaterialTheme.colorScheme.background
    var reviewNotes by remember { mutableStateOf("") }
    var isSubmitted by remember { mutableStateOf(false) }

    if (isSubmitted) {
        ReviewSuccessScreen(onBackToDashboard = onBack)
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(case.name, fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = brandBlue)
                                Text("Back", color = brandBlue, fontSize = 16.sp, modifier = Modifier.padding(start = 4.dp))
                            }
                        }
                    },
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
                Spacer(modifier = Modifier.height(16.dp))
                
                // Annotated Analysis header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = brandBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Annotated Analysis",
                        color = brandBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Medical Scan Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground), // Placeholder
                        contentDescription = "Medical Scan",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                    Box(
                        modifier = Modifier
                            .padding(16.dp)
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.3f))
                            .align(Alignment.TopEnd),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.OpenInFull,
                            contentDescription = "Expand",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Patient Information
                Text(
                    text = "Patient Information",
                    modifier = Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    InfoItemSmall(icon = Icons.Default.Person, label = "Name", value = case.name, modifier = Modifier.weight(1f))
                    InfoItemSmall(icon = Icons.Default.CalendarToday, label = "Age", value = "${case.age}", modifier = Modifier.weight(1f))
                    InfoItemSmall(icon = Icons.Default.Wc, label = "Gender", value = case.gender, modifier = Modifier.weight(1f))
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // AI Suggested Results
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "AI Suggested Results",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Confidence: ", color = Color.Gray, fontSize = 14.sp)
                        Surface(
                            color = brandBlue,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = case.aiScore,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryBadge(
                        label = "Detection",
                        value = "Stone Found",
                        icon = Icons.Default.CheckCircle,
                        containerColor = Color(0xFFE8F5E9),
                        contentColor = Color(0xFF4CAF50),
                        modifier = Modifier.weight(1f)
                    )
                    SummaryBadge(
                        label = "# Count",
                        value = case.stoneCount.split(" ").first(),
                        icon = Icons.Default.Numbers,
                        containerColor = Color(0xFFF3E5F5),
                        contentColor = Color(0xFF9C27B0),
                        modifier = Modifier.weight(1f)
                    )
                    SummaryBadge(
                        label = "Largest",
                        value = case.size,
                        icon = Icons.Default.ArrowUpward,
                        containerColor = Color(0xFFFFF3E0),
                        contentColor = Color(0xFFFF9800),
                        modifier = Modifier.weight(1f)
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // All Stone Sizes
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.GridView, contentDescription = null, tint = brandBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "All Stone Sizes:", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = case.stoneCount, color = brandBlue, fontSize = 14.sp)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // List of stone sizes with circles
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    case.sizesList.take(5).forEachIndexed { index, size ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(brandBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${index + 1}", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Text(text = size, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 4.dp), color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Locations
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = brandBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Locations:", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "${case.locations.toSet().size} location(s)", color = Color.Gray, fontSize = 14.sp)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Bullet points for locations
                Column(modifier = Modifier.fillMaxWidth()) {
                    case.locations.forEachIndexed { index, loc ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                            Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Color(0xFF4CAF50)))
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(text = "${index + 1}. $loc", fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Doctor Confirmation Section
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 1.dp
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.MedicalServices, contentDescription = null, tint = brandBlue, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Doctor Confirmation", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
                        }
                        
                        Text(text = "Review Notes", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(top = 16.dp))
                        
                        OutlinedTextField(
                            value = reviewNotes,
                            onValueChange = { reviewNotes = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(top = 8.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                focusedBorderColor = brandBlue,
                                unfocusedBorderColor = Color.LightGray.copy(alpha = 0.3f)
                            )
                        )
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        Button(
                            onClick = { isSubmitted = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B8A99))
                        ) {
                            Icon(imageVector = Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Submit Review", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                        
                        Text(
                            text = "Please write your Review notes before submitting.",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun ReviewSuccessScreen(onBackToDashboard: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))
        
        // Success Icon - Matching the image's scalloped badge style
        Box(
            modifier = Modifier.size(140.dp),
            contentAlignment = Alignment.Center
        ) {
            // Using Verified icon which looks like a badge/scalloped circle
            Icon(
                imageVector = Icons.Default.Verified,
                contentDescription = null,
                tint = Color(0xFF4CAF50),
                modifier = Modifier.size(120.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Review Submitted\nSuccessfully",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            lineHeight = 34.sp
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Your Review has been saved to the patient's medical record and the patient will be notified.",
            fontSize = 16.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp),
            lineHeight = 22.sp
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = onBackToDashboard,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = brandBlue)
        ) {
            Text(text = "Back to Dashboard", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun InfoItemSmall(icon: ImageVector, label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = Color(0xFF00ADEF), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = label, fontSize = 12.sp, color = Color.Gray)
            }
            Text(text = value, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
fun SummaryBadge(label: String, value: String, icon: ImageVector, containerColor: Color, contentColor: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = containerColor,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = contentColor.copy(alpha = 0.7f))
            }
            Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = contentColor, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    SIMATSRENALCALCULITheme {
        DoctorDashboardScreen()
    }
}
