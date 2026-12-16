package com.kaizersr.aurex.ui
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.kaizersr.aurex.ui.components.*
import com.kaizersr.aurex.ui.screens.*
import com.kaizersr.aurex.ui.theme.*
enum class AurexScreen{Welcome,Home,Instances,Accounts,Wardrobe,Mods,Performance,Settings,Palettes,Preview}
/** Stage 1 design-system shell: left rail + header, 4 main tabs. No engine wiring yet. */
@Composable fun AurexApp(state:AurexUiState=AurexUiState(),callbacks:AurexCallbacks=AurexCallbacks()){
 var palette by remember{mutableStateOf(AurexPalettes[0])};var screen by remember{mutableStateOf(AurexScreen.Welcome)}
 val cb=callbacks.copy(onGetStarted={screen=AurexScreen.Home;callbacks.onGetStarted()},onPaletteSelected={id->palette=AurexPalettes.first{it.id==id};callbacks.onPaletteSelected(id)})
 AurexTheme(palette){AurexBackground{
  if(screen==AurexScreen.Welcome){WelcomeScreen(cb)}
  else Row(Modifier.fillMaxSize()){
   AurexRail(screen.name){screen=AurexScreen.valueOf(it)}
   Column(Modifier.weight(1f)){
    AurexHeader(state.username,{screen=AurexScreen.Palettes},callbacks.onQuit,{screen=AurexScreen.Accounts},{screen=AurexScreen.Preview})
    Box(Modifier.weight(1f)){when(screen){
     AurexScreen.Welcome->WelcomeScreen(cb);AurexScreen.Home->HomeScreen(state,cb);AurexScreen.Instances->InstancesScreen(listOf(state.instanceName),cb)
     AurexScreen.Accounts->AccountsScreen(cb);AurexScreen.Wardrobe->WardrobeScreen(state.username?:"Guest",cb);AurexScreen.Mods->ModsScreen(emptyList(),cb)
     AurexScreen.Performance->PerformanceScreen(state,cb);AurexScreen.Settings->SettingsScreen(cb);AurexScreen.Palettes->PaletteScreen(cb);AurexScreen.Preview->DesignPreviewScreen()}}
   }
  }
 }}
}
