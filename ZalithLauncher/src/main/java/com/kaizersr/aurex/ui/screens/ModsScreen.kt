package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun ModsScreen(mods:List<String>,cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(22.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){AurexTitle("Mods","Library · Modrinth · CurseForge · Resource Packs")
 mods.forEach{mod->var on by remember(mod){mutableStateOf(true)};AurexCard(Modifier.fillMaxWidth()){AurexRow(mod){AurexSwitch(on){on=it;cb.onToggleMod(mod,it)}}}}}}
