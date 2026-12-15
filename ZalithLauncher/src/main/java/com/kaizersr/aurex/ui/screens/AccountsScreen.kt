package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun AccountsScreen(cb:AurexCallbacks){var name by remember{mutableStateOf("")};var user by remember{mutableStateOf("")};var pass by remember{mutableStateOf("")}
 Column(Modifier.fillMaxSize().padding(22.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){AurexTitle("Accounts","Switch player, add an account, or dress up in the wardrobe.")
 AurexCard(Modifier.fillMaxWidth()){AurexRow("Microsoft account","Premium servers & Realms"){AurexButton("SIGN IN"){cb.onLoginMicrosoft()}}}
 AurexCard(Modifier.fillMaxWidth()){Text("Ely.by account");OutlinedTextField(user,{user=it},label={Text("Email or Username")});OutlinedTextField(pass,{pass=it},label={Text("Password")});AurexButton("LOGIN"){cb.onLoginElyBy(user,pass)}}
 AurexCard(Modifier.fillMaxWidth()){Text("Local account");OutlinedTextField(name,{name=it},label={Text("Local player name")});AurexButton("ADD LOCAL"){cb.onAddLocalAccount(name)}}}}
