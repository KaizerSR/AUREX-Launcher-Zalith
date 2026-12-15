package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
import com.kaizersr.aurex.ui.theme.LocalAurexPalette
@Composable fun HomeScreen(state:AurexUiState,cb:AurexCallbacks){val c=LocalAurexPalette.current;Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){
 Row(verticalAlignment=Alignment.CenterVertically){AurexLogo();Spacer(Modifier.width(12.dp));Column(Modifier.weight(1f)){Text("AUREX",color=c.pale,fontWeight=FontWeight.Black,fontSize=24.sp);Text("LAUNCHER · BY KAIZERSR",color=c.pink,fontSize=11.sp)}
 if(state.username!=null)Text("${state.username}\n${state.accountType}",color=c.pale) else AurexButton("LOGIN"){cb.onSelectAccount("")}
 Spacer(Modifier.width(10.dp));AurexButton("QUIT",primary=false){cb.onQuit()}}
 AurexTitle("Hello, ${state.username?:"Guest"} 👋","Your pack is set — renderer, RAM and mods are all ready. Just hit PLAY.")
 AurexCard(Modifier.fillMaxWidth()){Text("Selected instance",color=c.pink);Text(state.instanceName,color=c.pale,fontSize=24.sp,fontWeight=FontWeight.Black);Text(state.instanceMeta,color=c.pink);Spacer(Modifier.height(14.dp));AurexButton("▶  PLAY",Modifier.fillMaxWidth()){cb.onPlay()}}
 Row(horizontalArrangement=Arrangement.spacedBy(12.dp)){AurexCard(Modifier.weight(1f)){Text("Performance",color=c.pale,fontWeight=FontWeight.Bold);Text(state.fps?.let{"$it FPS"}?:"— FPS",color=c.pink)};AurexCard(Modifier.weight(1f)){Text("Memory",color=c.pale,fontWeight=FontWeight.Bold);Text("${state.ramGb} GB allocated",color=c.pink)};AurexCard(Modifier.weight(1f)){Text("Mods loaded",color=c.pale,fontWeight=FontWeight.Bold);Text("${state.mods} / ${state.mods}",color=c.pink)}}
 AurexCard(Modifier.fillMaxWidth()){Text("Tools",color=c.pale,fontWeight=FontWeight.Black);listOf("Wiki","Discord","Custom Controls","Execute .jar","Share log file","Open game directory").forEach{t->AurexRow(t){AurexButton("OPEN",primary=false){cb.onTool(t)}}}}
}}
