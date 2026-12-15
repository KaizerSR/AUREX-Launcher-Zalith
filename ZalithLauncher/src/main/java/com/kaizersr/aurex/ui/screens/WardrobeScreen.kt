package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun WardrobeScreen(username:String,cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(22.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){AurexTitle("Skin & Cape","Skin, cape and model for $username.")
 AurexCard(Modifier.fillMaxWidth().height(300.dp)){Box(Modifier.fillMaxSize(),contentAlignment=Alignment.Center){Text("3D PREVIEW\nDRAG TO ROTATE · PINCH TO ZOOM")}}
 Row(horizontalArrangement=Arrangement.spacedBy(12.dp)){AurexButton("Import skin",Modifier.weight(1f)){cb.onImportSkin()};AurexButton("Import cape",Modifier.weight(1f)){cb.onImportCape()}}
 AurexCard(Modifier.fillMaxWidth()){AurexRow("Wide (Steve)","CLASSIC · 4PX ARMS");AurexRow("Slim (Alex)","3PX ARMS")}
 AurexButton("Save",Modifier.fillMaxWidth()){cb.onSaveWardrobe()}}}
