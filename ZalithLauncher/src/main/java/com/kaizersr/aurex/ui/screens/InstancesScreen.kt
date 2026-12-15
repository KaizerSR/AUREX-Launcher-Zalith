package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
@Composable fun InstancesScreen(instances:List<String>,cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(22.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){AurexTitle("Instances","Saved instances");AurexButton("+ Create new instance",Modifier.fillMaxWidth()){cb.onCreateInstance()};instances.forEach{name->AurexCard(Modifier.fillMaxWidth()){AurexRow(name,"Fabric 1.21.11"){Row{AurexButton("PLAY"){cb.onSelectInstance(name);cb.onPlay()};Spacer(Modifier.width(8.dp));AurexButton("EDIT",primary=false){cb.onEditInstance(name)}}}}}}}
