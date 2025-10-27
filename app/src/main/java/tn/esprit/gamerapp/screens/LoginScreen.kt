package tn.esprit.gamerapp.screens


import android.content.Context
import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import tn.esprit.gamerapp.R
import tn.esprit.gamerapp.ui.theme.GamerAppTheme
import tn.esprit.gamerapp.ui.theme.RedPrimary
import tn.esprit.gamerapp.utils.saveUserData

/**
 * Sign-in screen with email/password inputs and social placeholders.
 *
 * Validates email and password, supports "Remember me" via SharedPreferences,
 * and navigates to the home tab on success.
 */
@Composable
fun LoginScreen(navController: NavController, snackbarHostState: SnackbarHostState) {
    val ctx = LocalContext.current
    var email by remember { mutableStateOf("") } // Text field state
    var password by remember { mutableStateOf("") } // Text field state
    var passwordVisible by remember { mutableStateOf(false) } // Toggles masking
    var isEmailValid by remember { mutableStateOf(true) } // Validation flags
    var isPasswordValid by remember { mutableStateOf(true) }
    var rememberMe by remember { mutableStateOf(false) } // Persist credentials if true


    Surface(
        modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.gamer_logo), contentDescription = "Logo", modifier = Modifier
                    .padding(16.dp)
                    .size(150.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Email, contentDescription = ""
                    )
                },
                isError = !isEmailValid, // Show error style when invalid
                supportingText = {
                    if (!isEmailValid) Text("Please provide a valid email")
                },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                    focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.primary,
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Lock, contentDescription = ""
                    )
                },
                isError = !isPasswordValid, // Show error style when invalid
                supportingText = {
                    if (!isPasswordValid) Text("Please provide a valid password")
                },
                trailingIcon = {
                    // Toggle visibility icon for password field
                    IconButton({ passwordVisible = !passwordVisible }) {
                        Icon(
                            painter = if (passwordVisible) painterResource(R.drawable.ic_visibility_on) else painterResource(R.drawable.ic_visibility_off),
                            contentDescription = "",
                            tint = RedPrimary
                        )
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                    focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.primary,
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(rememberMe, { value -> rememberMe = value }) // Persist credentials toggle
                Text("Remember me", color = RedPrimary, style = TextStyle(fontWeight = FontWeight.Bold))
                Spacer(modifier = Modifier.weight(1f))
                Text("Forgot Password ?", color = RedPrimary, style = TextStyle(fontWeight = FontWeight.Bold), modifier = Modifier.clickable {
                    navController.navigate("forgot-password") // Navigate to reset flow
                })
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (!validateEmail(email) || !validatePassword(password)) {
                        isEmailValid = false
                        isPasswordValid = false
                        return@Button
                    }

                    navigateToHome(ctx, navController, rememberMe, email, password) // Save and go to home

                }, colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ), shape = RoundedCornerShape(12.dp), modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Sign In", style = MaterialTheme.typography.titleMedium)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Or continue with", color = RedPrimary, style = TextStyle(fontWeight = FontWeight.Bold))

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = {
                        CoroutineScope(Dispatchers.IO).launch {
                            snackbarHostState.showSnackbar("Coming soon!")
                        }
                    }, shape = RoundedCornerShape(12.dp), modifier = Modifier.weight(1f)
                ) {
                    Text("Google")
                }

                OutlinedButton(
                    onClick = {
                        CoroutineScope(Dispatchers.IO).launch {
                            snackbarHostState.showSnackbar("Coming soon!")
                        }
                    }, shape = RoundedCornerShape(12.dp), modifier = Modifier.weight(1f)
                ) {
                    Text("Facebook")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row {
                Text("Don't have an account ?", color = RedPrimary, style = TextStyle(fontWeight = FontWeight.Bold))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Register Now",
                    color = RedPrimary,
                    style = TextStyle(fontWeight = FontWeight.Bold, textDecoration = TextDecoration.Underline),
                    modifier = Modifier.clickable {
                        navController.navigate("register") // Move to registration screen
                    })
            }

        }
    }
}

/**
 * Navigates to the home tab (news) and optionally persists credentials via SharedPreferences.
 */
fun navigateToHome(ctx: Context, navController: NavController, rememberMe: Boolean, email: String, password: String) {
    if (rememberMe) {
        saveUserData(ctx, email, password) // Store values under KEY_EMAIL/KEY_PASSWORD
    }
    navController.navigate("news") // Navigate to home tab
}

/**
 * Returns true if [email] is not blank and matches Android's EMAIL_ADDRESS regex.
 */
fun validateEmail(email: String): Boolean {
    return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

/**
 * Returns true if [password] is not blank. Expand for length/complexity as needed.
 */
fun validatePassword(password: String): Boolean {
    return password.isNotBlank()
}


@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        LoginScreen(navController = rememberNavController(), snackbarHostState = remember { SnackbarHostState() })
    }
}