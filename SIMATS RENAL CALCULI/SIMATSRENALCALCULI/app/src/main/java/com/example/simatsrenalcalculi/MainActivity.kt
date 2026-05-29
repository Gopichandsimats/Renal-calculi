package com.example.simatsrenalcalculi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simatsrenalcalculi.ui.theme.SIMATSRENALCALCULITheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainNavigation()
        }
    }
}

@Composable
fun MainNavigation() {
    var currentScreen by remember { mutableStateOf("logo_splash") }
    var isDarkMode by remember { mutableStateOf(false) }

    SIMATSRENALCALCULITheme(darkTheme = isDarkMode) {
        when (currentScreen) {
            "logo_splash" -> LogoSplashScreen { currentScreen = "initializing" }
            "initializing" -> InitializingScreen { currentScreen = "portal" }
            "portal" -> PortalSelectionScreen(
                onDoctorPortalClick = { currentScreen = "doctor_login" },
                onPatientPortalClick = { currentScreen = "patient_login" }
            )
            "doctor_login" -> DoctorLoginScreen(
                onBack = { currentScreen = "portal" },
                onForgotPasswordClick = { currentScreen = "forgot_password" },
                onRegisterClick = { currentScreen = "doctor_registration" },
                onLoginSuccess = { currentScreen = "doctor_dashboard" }
            )
            "patient_login" -> PatientLoginScreen(
                onBack = { currentScreen = "portal" },
                onForgotPasswordClick = { currentScreen = "forgot_password" },
                onRegisterClick = { currentScreen = "patient_registration" },
                onLoginSuccess = { currentScreen = "patient_dashboard" }
            )
            "patient_registration" -> PatientRegistrationScreen(
                onBack = { currentScreen = "patient_login" },
                onLoginClick = { currentScreen = "patient_login" }
            )
            "patient_dashboard" -> PatientDashboardScreen(
                onLogout = { currentScreen = "portal" }
            )
            "forgot_password" -> ForgotPasswordScreen(
                onBack = { 
                    currentScreen = "portal" 
                }
            )
            "doctor_registration" -> DoctorRegistrationScreen(
                onBack = { currentScreen = "doctor_login" },
                onLoginClick = { currentScreen = "doctor_login" }
            )
            "doctor_dashboard" -> DoctorDashboardScreen(
                isDarkMode = isDarkMode,
                onDarkModeToggle = { isDarkMode = it },
                onLogout = { currentScreen = "doctor_login" },
                onHelpClick = { currentScreen = "academic_resources" },
                onPrivacyPolicyClick = { currentScreen = "privacy_policy" },
                onTermsAndConditionsClick = { currentScreen = "terms_conditions" },
                onAboutClick = { currentScreen = "about_renal_calculi" }
            )
            "academic_resources" -> AcademicResourcesScreen(
                onBack = { currentScreen = "doctor_dashboard" }
            )
            "privacy_policy" -> PrivacyPolicyScreen(
                onBack = { currentScreen = "doctor_dashboard" }
            )
            "terms_conditions" -> TermsAndConditionsScreen(
                onBack = { currentScreen = "doctor_dashboard" }
            )
            "about_renal_calculi" -> AboutRenalCalculiScreen(
                onBack = { currentScreen = "doctor_dashboard" }
            )
        }
    }
}

@Composable
fun LogoSplashScreen(onNext: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    val iconContainerColor = Color.White.copy(alpha = 0.2f)

    LaunchedEffect(Unit) {
        delay(2000)
        onNext()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brandBlue),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(horizontal = 40.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(44.dp))
                    .background(iconContainerColor)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(100.dp)
                )
            }
            Spacer(modifier = Modifier.height(60.dp))
            Text(text = "SIMATS RENAL", color = Color.White, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 44.sp)
            Text(text = "CALCULI", color = Color.White, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 44.sp)
        }
    }
}

@Composable
fun InitializingScreen(onFinished: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)

    LaunchedEffect(Unit) {
        delay(3000)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brandBlue),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    modifier = Modifier.size(120.dp),
                    color = Color.White,
                    strokeWidth = 2.dp,
                    trackColor = Color.White.copy(alpha = 0.1f)
                )
                CircularProgressIndicator(
                    modifier = Modifier.size(80.dp),
                    color = Color.White.copy(alpha = 0.6f),
                    strokeWidth = 2.dp,
                    trackColor = Color.Transparent
                )
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Text(
                text = "Initializing System",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Preparing your medical records...",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun PortalSelectionScreen(
    onDoctorPortalClick: () -> Unit = {},
    onPatientPortalClick: () -> Unit = {}
) {
    val brandBlue = Color(0xFF00ADEF)
    val whiteTranslucent = Color(0x33FFFFFF)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brandBlue)
            .padding(24.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(whiteTranslucent),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Logo",
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "SIMATS RENAL CALCULI",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )
            
            Text(
                text = "AI Review System",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(60.dp))

            PortalCard(
                title = "Doctor Portal",
                description = "Review & Diagnose Cases",
                icon = Icons.Default.MedicalServices,
                containerColor = Color.White,
                contentColor = Color.Black,
                onClick = onDoctorPortalClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            PortalCard(
                title = "Patient Portal",
                description = "View Results & History",
                icon = Icons.Default.Person,
                containerColor = whiteTranslucent,
                contentColor = Color.White,
                onClick = onPatientPortalClick
            )

            Spacer(modifier = Modifier.weight(1f))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "© 2025 SIMATS Renal Calculi",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 12.sp
                )
                Text(
                    text = "v1.0.0",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun PortalCard(
    title: String,
    description: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(if (contentColor == Color.White) Color.White.copy(alpha = 0.1f) else Color(0xFFE8F6FB)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (contentColor == Color.White) Color.White else Color(0xFF00ADEF),
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = contentColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = description,
                    color = contentColor.copy(alpha = 0.6f),
                    fontSize = 14.sp
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = contentColor.copy(alpha = 0.4f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InitializingPreview() {
    SIMATSRENALCALCULITheme {
        InitializingScreen {}
    }
}

@Preview(showBackground = true)
@Composable
fun PortalSelectionPreview() {
    SIMATSRENALCALCULITheme {
        PortalSelectionScreen()
    }
}
