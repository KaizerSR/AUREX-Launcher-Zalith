package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.components.*
import com.kaizersr.aurex.ui.theme.*
@Composable fun DesignPreviewScreen(){
 val c=LocalAurexPalette.current
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(28.dp),verticalArrangement=Arrangement.spacedBy(16.dp)){
  AurexTitle("Design System","Stage 1 · HTML source of truth")
  AurexCard(Modifier.fillMaxWidth()){Row(horizontalArrangement=Arrangement.spacedBy(16.dp)){AurexLogo(72.dp);Column{Text("AUREX",color=c.pale,style=AurexType.display);Text("Archivo + IBM Plex Mono",color=c.muted,style=AurexType.mono)}}}
  AurexCard(Modifier.fillMaxWidth()){Text("PALETTES",color=c.faint,style=AurexType.label);Spacer(Modifier.height(10.dp));AurexPalettes.forEach{Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){listOf(it.bg,it.surface,it.deep0,it.accent,it.pink,it.pale).forEach{col->Box(Modifier.size(28.dp).background(col))};Text(it.name,color=c.pale,style=AurexType.small)}}}
  AurexCard(Modifier.fillMaxWidth()){Text("COMPONENTS",color=c.faint,style=AurexType.label);Spacer(Modifier.height(10.dp));Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){AurexButton("PLAY"){};AurexButton("SECONDARY",primary=false){};AurexChip("Fabric 1.21.11",true)};AurexRow("Renderer","Holy GL4ES"){AurexSwitch(true){}}}
 }
}
