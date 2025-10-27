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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
 * Screen for initiating password reset via email or SMS.
 *
 * UI flow:
 * - User enters an email; basic non-empty validation is applied.
 * - Submit triggers navigation to [VerifyCodeScreen] with a mocked code.
 * - Errors are shown via a Snackbar using [snackbarHostState].
 */
@Composable
fun ForgotPasswordScreen(navController: NavController, snackbarHostState: SnackbarHostState) {
    var email by remember { mutableStateOf("") } // Two-way bound text input state
    var isEmailValid by remember { mutableStateOf(true) } // Validation flag

    Column {
        // Back navigation using the NavController
        IconButton(onClick = { navController.navigateUp() }, modifier = Modifier.align(Alignment.Start)) {
            Icon(Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Back", tint = RedPrimary)
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Text("Forgot Password", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Please enter your registered email to reset your password.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                isError = isEmailValid, // NOTE: isError expects "true when invalid"; ensure logic pairs accordingly
                supportingText = {
                    if (!isEmailValid)
                        Text("Must not be empty!", color = RedPrimary)
                },
                leadingIcon = { Icon(Icons.Default.Email, null) },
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
                    isEmailValid = validateEmail(email) // Update validity
                    navigateToOTP(isEmailValid, email, navController, snackbarHostState, "1234")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Submit")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("OR")
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = {
                    isEmailValid = validateEmail(email)
                    navigateToOTP(isEmailValid, email, navController, snackbarHostState, "6789")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Send SMS")
            }
        }
    }
}

/**
 * Navigates to OTP verification when input is valid; otherwise shows a Snackbar error.
 *
 * Important lines:
 * - navController.navigate("verify-code/$code"): pushes a route with the code as a path argument.
 * - snackbarHostState.showSnackbar(...): coroutine call to display transient feedback.
 */
private fun navigateToOTP(
    isEmailValid: Boolean, email: String, navController: NavController, snackbarHostState: SnackbarHostState, code: String
) {
    if (isEmailValid)
        navController.navigate("verify-code/$code")
    else
        CoroutineScope(Dispatchers.IO).launch {
            snackbarHostState.showSnackbar("You have errors in your inputs!")
        }
}


@Preview(showBackground = true)
@Composable
fun ForgotPasswordScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        ForgotPasswordScreen(navController = rememberNavController(), snackbarHostState = remember { SnackbarHostState() })
    }
}