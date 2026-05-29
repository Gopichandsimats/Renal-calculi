package com.example.simatsrenalcalculi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simatsrenalcalculi.ui.theme.SIMATSRENALCALCULITheme

@Composable
fun PrivacyPolicyScreen(onBack: () -> Unit) {
    val brandBlue = Color(0xFF00ADEF)
    val lightBlueBg = Color(0xFFF8FBFF)

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onBack,
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ChevronLeft,
                        contentDescription = "Back",
                        tint = brandBlue,
                        modifier = Modifier.size(28.dp)
                    )
                    Text(text = "Back", color = brandBlue, fontSize = 17.sp)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Privacy Policy",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 1
                )
            }
        },
        containerColor = lightBlueBg
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Privacy Policy",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Privacy Policy",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Effective Date: February 2026",
                fontSize = 16.sp,
                color = Color.Gray.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Your privacy is important to us. This application is an academic student research project intended for educational purposes only. It does not provide medical diagnosis, treatment, or clinical advice.",
                fontSize = 16.sp,
                color = Color.DarkGray,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            PrivacySection(
                title = "Data Collection",
                content = "We may collect user-provided information such as medical images, reports, or notes strictly for educational research and app functionality. Providing such data is optional."
            )

            Spacer(modifier = Modifier.height(24.dp))

            PrivacySection(
                title = "Data Usage",
                content = "Collected data is used only for educational research support, app functionality, and improving user experience. We do not use this information for medical diagnosis or treatment."
            )

            Spacer(modifier = Modifier.height(24.dp))

            PrivacySection(
                title = "Security",
                content = "We implement reasonable security practices such as encrypted storage and access controls to help protect your information."
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun PrivacySection(title: String, content: String) {
    Column {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = content,
            fontSize = 16.sp,
            color = Color.DarkGray,
            lineHeight = 24.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PrivacyPolicyPreview() {
    SIMATSRENALCALCULITheme {
        PrivacyPolicyScreen(onBack = {})
    }
}
