package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun LaunchingScreen(state:AurexUiState,cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(32.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){AurexLogo(100.dp);AurexTitle("LAUNCHING",state.instanceName);Text("JAVA · LOADER · MODS · RENDERER");AurexButton("CANCEL LAUNCH",primary=false){cb.onCancelLaunch()}}}
@Composable fun CrashScreen(cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(32.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){AurexTitle("Game crashed","Renderer buffer error.");AurexButton("Auto fix",Modifier.fillMaxWidth()){cb.onAutoFixCrash()};AurexButton("BACK TO LAUNCHER",Modifier.fillMaxWidth(),primary=false){cb.onQuit()}}}
@Composable fun UpdateScreen(cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(32.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){AurexTitle("New update available","Version 1.1.0 is ready to download.");AurexButton("Download",Modifier.fillMaxWidth()){cb.onDownloadUpdate()}}}
