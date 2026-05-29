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
fun TermsAndConditionsScreen(onBack: () -> Unit) {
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
                    text = "Terms & Conditions",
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
                text = "Terms & Conditions",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Terms & Conditions",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Last Updated: February 2026",
                fontSize = 16.sp,
                color = Color.Gray.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "By using this app, you agree to the following terms and conditions:",
                fontSize = 16.sp,
                color = Color.DarkGray,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            TermsSection(
                title = "Educational Purpose",
                content = "This application is an academic student research project intended for educational and research purposes only. It is not a medical device and does not provide medical diagnosis, treatment, or clinical advice."
            )

            Spacer(modifier = Modifier.height(24.dp))

            TermsSection(
                title = "Use of Information",
                content = "Any information or analysis provided by the app is for general educational awareness only and should not be used for medical decision-making."
            )

            Spacer(modifier = Modifier.height(24.dp))

            TermsSection(
                title = "Professional Consultation",
                content = "Users should always consult qualified healthcare professionals for any medical concerns or treatment decisions."
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            TermsSection(
                title = "Liability",
                content = "The developers are not responsible for any actions taken based on the information provided in this application."
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            TermsSection(
                title = "Updates",
                content = "We may update these terms periodically. Continued use of the app indicates acceptance of any updated terms."
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun TermsSection(title: String, content: String) {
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
fun TermsAndConditionsPreview() {
    SIMATSRENALCALCULITheme {
        TermsAndConditionsScreen(onBack = {})
    }
}
