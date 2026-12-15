package com.kaizersr.aurex.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.kaizersr.aurex.ui.components.AurexBackground
import com.kaizersr.aurex.ui.screens.*
import com.kaizersr.aurex.ui.theme.*
enum class AurexScreen{Welcome,Home,Instances,Accounts,Wardrobe,Mods,Performance,Settings,Palettes}
/** UI shell only — no engine, no whole app. */
@Composable fun AurexApp(state:AurexUiState=AurexUiState(),callbacks:AurexCallbacks=AurexCallbacks()){
 var palette by remember{mutableStateOf(AurexPalettes[0])};var screen by remember{mutableStateOf(AurexScreen.Welcome)}
 val cb=callbacks.copy(onGetStarted={screen=AurexScreen.Home;callbacks.onGetStarted()},onPaletteSelected={id->palette=AurexPalettes.first{it.id==id};callbacks.onPaletteSelected(id)})
 AurexTheme(palette){AurexBackground{Column(Modifier.fillMaxSize()){
  if(screen!=AurexScreen.Welcome)NavigationBar(containerColor=palette.surface){listOf(AurexScreen.Home,AurexScreen.Mods,AurexScreen.Performance,AurexScreen.Settings,AurexScreen.Instances,AurexScreen.Accounts,AurexScreen.Wardrobe,AurexScreen.Palettes).forEach{s->NavigationBarItem(screen==s,{screen=s},icon={Text(s.name.take(1))},label={Text(s.name)})}}
  Box(Modifier.weight(1f)){when(screen){
   AurexScreen.Welcome->WelcomeScreen(cb);AurexScreen.Home->HomeScreen(state,cb);AurexScreen.Instances->InstancesScreen(listOf(state.instanceName),cb)
   AurexScreen.Accounts->AccountsScreen(cb);AurexScreen.Wardrobe->WardrobeScreen(state.username?:"Guest",cb);AurexScreen.Mods->ModsScreen(emptyList(),cb)
   AurexScreen.Performance->PerformanceScreen(state,cb);AurexScreen.Settings->SettingsScreen(cb);AurexScreen.Palettes->PaletteScreen(cb)}}}}}}
