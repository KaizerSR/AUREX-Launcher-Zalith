package com.kaizersr.aurex.ui.components
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.kaizersr.aurex.ui.theme.LocalAurexPalette
@Composable fun AurexBackground(content:@Composable BoxScope.()->Unit){val c=LocalAurexPalette.current;Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(c.bg,c.surface,c.deep))),content=content)}
@Composable fun AurexLogo(size:Dp=54.dp){val c=LocalAurexPalette.current;Box(Modifier.size(size).clip(RoundedCornerShape(14.dp)).background(Color.Black).border(1.dp,c.pink.copy(.35f),RoundedCornerShape(14.dp)),contentAlignment=Alignment.Center){Text("A",color=Color.White,fontSize=(size.value*.62f).sp,fontWeight=FontWeight.Black)}}
@Composable fun AurexCard(modifier:Modifier=Modifier,content:@Composable ColumnScope.()->Unit){val c=LocalAurexPalette.current;Column(modifier.clip(RoundedCornerShape(20.dp)).background(c.surface.copy(.72f)).border(1.dp,c.pink.copy(.22f),RoundedCornerShape(20.dp)).padding(18.dp),content=content)}
@Composable fun AurexButton(text:String,modifier:Modifier=Modifier,primary:Boolean=true,onClick:()->Unit){val c=LocalAurexPalette.current;Button(onClick,modifier.height(52.dp),shape=RoundedCornerShape(16.dp),colors=ButtonDefaults.buttonColors(containerColor=if(primary)c.accent else c.surface,contentColor=if(primary)c.onAccent else c.pale)){Text(text,fontWeight=FontWeight.Black,letterSpacing=1.sp)}}
@Composable fun AurexTitle(text:String,sub:String=""){val c=LocalAurexPalette.current;Column{Text(text,color=c.pale,fontSize=30.sp,fontWeight=FontWeight.Black);if(sub.isNotEmpty())Text(sub,color=c.pink,fontSize=14.sp)}}
@Composable fun AurexRow(title:String,sub:String="",trailing:@Composable ()->Unit={}){val c=LocalAurexPalette.current;Row(Modifier.fillMaxWidth().padding(vertical=10.dp),verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text(title,color=c.pale,fontWeight=FontWeight.Bold);if(sub.isNotEmpty())Text(sub,color=c.pink,fontSize=12.sp)};trailing()}}
@Composable fun AurexSwitch(checked:Boolean,onCheckedChange:(Boolean)->Unit){val c=LocalAurexPalette.current;Switch(checked,onCheckedChange,colors=SwitchDefaults.colors(checkedTrackColor=c.accent,checkedThumbColor=c.onAccent))}
