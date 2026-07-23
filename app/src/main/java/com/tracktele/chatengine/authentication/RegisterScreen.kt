package com.tracktele.chatengine.authentication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tracktele.chatengine.authentication.components.AuthButton
import com.tracktele.chatengine.authentication.components.EmailField
import com.tracktele.chatengine.authentication.components.PasswordField

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val state by viewModel.state.collectAsState()

    LaunchedEffect(state) {
        if (state is AuthState.Success && email.isNotEmpty()) {
            onRegisterSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Créer un compte",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(40.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nom") },
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))

        EmailField(value = email, onValueChange = { email = it })

        Spacer(Modifier.height(16.dp))

        PasswordField(value = password, onValueChange = { password = it })

        Spacer(Modifier.height(30.dp))

        if (state is AuthState.Loading) {
            CircularProgressIndicator()
        } else {
            AuthButton(text = "Créer mon compte", onClick = {
                viewModel.register(name, email, password)
            })

            Spacer(Modifier.height(16.dp))

            TextButton(onClick = onNavigateToLogin) {
                Text("Déjà un compte ? Connexion")
            }
        }

        if (state is AuthState.Error) {
            Text(
                text = (state as AuthState.Error).message,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}
