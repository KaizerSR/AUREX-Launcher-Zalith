package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun PerformanceScreen(state:AurexUiState,cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(22.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){AurexTitle("Performance","YOUR MOBILE · Estimated FPS")
 AurexCard(Modifier.fillMaxWidth()){Text(state.fps?.let{"$it FPS"}?:"— FPS");Text("${state.renderer} · ${state.ramGb} GB · ${state.mods} mods")}
 Row(horizontalArrangement=Arrangement.spacedBy(12.dp)){AurexButton("DEFAULT",Modifier.weight(1f),primary=false){cb.onDefaultPerformance()};AurexButton("OPTIMIZE",Modifier.weight(1f)){cb.onOptimize()}}}}
