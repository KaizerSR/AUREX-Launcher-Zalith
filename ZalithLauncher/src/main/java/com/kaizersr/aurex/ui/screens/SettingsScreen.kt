package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun SettingsScreen(cb:AurexCallbacks){Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){AurexTitle("Settings","Only what matters.")
 listOf("Video & renderer" to listOf("Holy GL4ES","GL4ES","LTW","Zink"),"Java tweaks" to listOf("Java 8","Java 21","Java 25"),"Miscellaneous" to listOf("Verify files","Fast startup","Check for updates")).forEach{(cat,items)->AurexCard(Modifier.fillMaxWidth()){AurexTitle(cat);items.forEach{item->var on by remember(item){mutableStateOf(item=="Holy GL4ES"||item=="Java 21")};AurexRow(item){AurexSwitch(on){on=it;cb.onSettingChanged(cat,item)}}}}}}}
