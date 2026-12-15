package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
import com.kaizersr.aurex.ui.theme.AurexPalettes
@Composable fun PaletteScreen(cb:AurexCallbacks){Column(Modifier.fillMaxSize().padding(22.dp)){AurexTitle("Colour themes","Crimson Night is the AUREX default.");Spacer(Modifier.height(16.dp))
 LazyVerticalGrid(GridCells.Fixed(2),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){items(AurexPalettes){p->Column(Modifier.clip(RoundedCornerShape(18.dp)).background(p.surface).clickable{cb.onPaletteSelected(p.id)}.padding(16.dp)){Row{listOf(p.bg,p.surface,p.deep,p.accent,p.pink,p.pale).forEach{Box(Modifier.size(22.dp).clip(RoundedCornerShape(6.dp)).background(it))}};Text(p.name,color=p.pale);Text(p.sub,color=p.pink)}}}}}
