package tn.esprit.gamerapp.screens


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import tn.esprit.gamerapp.ui.theme.GamerAppTheme
import tn.esprit.gamerapp.ui.theme.RedPrimary

/**
 * Code verification screen that compares user input with [actualCode].
 */
@Composable
fun VerifyCodeScreen(navController: NavController, actualCode: String, snackbarHostState: SnackbarHostState) {
    var code by remember { mutableStateOf("") }
    Column {
        IconButton(onClick = { navController.navigateUp() }, modifier = Modifier.align(Alignment.Start)) {
            Icon(Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Back", tint = RedPrimary)
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Text(
                "Enter the code sent to you by Email or Mobile number",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = code,
                onValueChange = { code = it },
                label = { Text("Code") },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                    focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.primary,
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (code.equals(actualCode))
                        navController.navigate("reset-password")
                    else
                        CoroutineScope(Dispatchers.IO).launch {
                            snackbarHostState.showSnackbar("Invalid code")
                        }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Verify")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Didn’t receive a verification code?")
            TextButton(onClick = {}) {
                Text("Resend code", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Preview
@Composable
fun VerifyCodeScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        VerifyCodeScreen(navController = rememberNavController(), actualCode = "1234", snackbarHostState = remember { SnackbarHostState() })
    }
}