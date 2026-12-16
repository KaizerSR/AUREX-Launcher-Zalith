package com.kaizersr.aurex.ui.components
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.kaizersr.aurex.ui.theme.*
import com.movtery.zalithlauncher.R
@Composable fun AurexBackground(content:@Composable BoxScope.()->Unit){val c=LocalAurexPalette.current;Box(Modifier.fillMaxSize().background(Brush.radialGradient(listOf(c.surface.copy(.85f),c.bg,c.ink),center=Offset(900f,0f),radius=1400f)),content=content)}
@Composable fun AurexLogo(size:Dp=54.dp){Image(painterResource(R.drawable.aurex_logo),null,Modifier.size(size).clip(RoundedCornerShape(size*.24f)))}
fun aurexIcon(name:String):ImageVector{val b=ImageVector.Builder(name,24.dp,24.dp,24f,24f)
 fun p(d:String){b.addPath(fill=SolidColor(Color.Black)){val tok=d.split(" ").filter{it.isNotEmpty()};var i=0;while(i<tok.size){when(tok[i]){"M"->{moveTo(tok[i+1].toFloat(),tok[i+2].toFloat());i+=3}"L"->{lineTo(tok[i+1].toFloat(),tok[i+2].toFloat());i+=3}"Z"->{close();i+=1}"A"->{lineTo(tok[i+6].toFloat(),tok[i+7].toFloat());i+=8}else->i+=1}}}}
 when(name){
  "home"->p("M4 11 L12 4 L20 11 L18 11 L18 20 L14 20 L14 14 L10 14 L10 20 L6 20 L6 11 Z")
  "mods"->p("M12 3 L20 7 L20 17 L12 21 L4 17 L4 7 Z M12 12 L20 7 L12 3 L4 7 Z")
  "performance"->p("M4 14 A8 8 0 1 1 20 14 L17 14 A5 5 0 1 0 7 14 Z M12 14 L16 8 L17 9 L13 14 Z")
  "settings"->p("M11 4 L13 4 L13 7 L15 8 L17 6 L19 8 L17 10 L18 12 L21 12 L21 14 L18 14 L17 16 L19 18 L17 20 L15 18 L13 19 L13 22 L11 22 L11 19 L9 18 L7 20 L5 18 L7 16 L6 14 L3 14 L3 12 L6 12 L7 10 L5 8 L7 6 L9 8 L11 7 Z M12 10 A2 2 0 1 0 12 14 A2 2 0 1 0 12 10 Z")
  "play"->p("M7 4 L20 12 L7 20 Z")
  "palette"->p("M12 3 A9 9 0 1 0 12 21 A2 2 0 0 1 12 17 A3 3 0 0 1 15 14 L18 14 A3 3 0 0 0 21 11 A9 9 0 0 0 12 3 Z")
  "quit"->p("M11 3 L13 3 L13 12 L11 12 Z M6 6 A8 8 0 1 0 18 6 L16 8 A6 6 0 1 1 8 8 Z")
  else->p("M5 5 L19 5 L19 19 L5 19 Z")}
 return b.build()}
@Composable fun AurexIcon(name:String,tint:Color,size:Dp=21.dp){Icon(aurexIcon(name),null,Modifier.size(size),tint=tint)}
@Composable fun AurexCard(modifier:Modifier=Modifier,content:@Composable ColumnScope.()->Unit){val c=LocalAurexPalette.current;Column(modifier.shadow(10.dp,RoundedCornerShape(AurexSpace.radius)).clip(RoundedCornerShape(AurexSpace.radius)).background(Brush.linearGradient(listOf(c.surface.copy(.55f),c.surface2.copy(.78f)))).border(1.dp,c.line,RoundedCornerShape(AurexSpace.radius)).padding(15.dp),content=content)}
@Composable fun AurexButton(text:String,modifier:Modifier=Modifier,primary:Boolean=true,onClick:()->Unit){val c=LocalAurexPalette.current;Button(onClick,modifier.height(52.dp),shape=RoundedCornerShape(16.dp),colors=ButtonDefaults.buttonColors(containerColor=if(primary)c.accent else c.surface2,contentColor=if(primary)c.onAccent else c.pale)){Text(text,style=AurexType.heading)}}
@Composable fun AurexTitle(text:String,sub:String=""){val c=LocalAurexPalette.current;Column{Text(text,color=c.pale,style=AurexType.display);if(sub.isNotEmpty())Text(sub,color=c.muted,style=AurexType.body)}}
@Composable fun AurexRow(title:String,sub:String="",trailing:@Composable ()->Unit={}){val c=LocalAurexPalette.current;Row(Modifier.fillMaxWidth().padding(vertical=10.dp),verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text(title,color=c.pale,style=AurexType.heading);if(sub.isNotEmpty())Text(sub,color=c.muted,style=AurexType.small)};trailing()}}
@Composable fun AurexSwitch(checked:Boolean,onCheckedChange:(Boolean)->Unit){val c=LocalAurexPalette.current;Switch(checked,onCheckedChange,colors=SwitchDefaults.colors(checkedTrackColor=c.accent,checkedThumbColor=c.onAccent,uncheckedTrackColor=c.surface2,uncheckedThumbColor=c.faint))}
@Composable fun AurexChip(text:String,selected:Boolean=false,onClick:()->Unit={}){val c=LocalAurexPalette.current;Box(Modifier.clip(RoundedCornerShape(999.dp)).background(if(selected)c.accent else c.surface2).border(1.dp,c.line,RoundedCornerShape(999.dp)).clickable{onClick()}.padding(horizontal=12.dp,vertical=7.dp)){Text(text,color=if(selected)c.onAccent else c.soft,style=AurexType.label)}}
@Composable fun AurexRail(selected:String,onSelect:(String)->Unit){val c=LocalAurexPalette.current;Column(Modifier.width(AurexSpace.rail).fillMaxHeight().background(Brush.verticalGradient(listOf(c.deep,c.ink))).padding(horizontal=10.dp,vertical=16.dp),verticalArrangement=Arrangement.Center){
 listOf("Home" to "home","Mods" to "mods","Performance" to "performance","Settings" to "settings").forEach{(label,icon)->
  val on=selected==label;Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(17.dp)).background(if(on)Brush.linearGradient(listOf(c.accent,c.deep0)) else Brush.linearGradient(listOf(Color.Transparent,Color.Transparent))).clickable{onSelect(label)}.padding(vertical=13.dp,horizontal=1.dp),horizontalAlignment=Alignment.CenterHorizontally){AurexIcon(icon,if(on)c.onAccent else c.faint);Spacer(Modifier.height(5.dp));Text(label,color=if(on)c.onAccent else c.faint,style=AurexType.nav)}
  Spacer(Modifier.height(8.dp))}}}
@Composable fun AurexHeader(username:String?,onPalette:()->Unit,onQuit:()->Unit,onProfile:()->Unit,onPreview:()->Unit){val c=LocalAurexPalette.current;Row(Modifier.fillMaxWidth().padding(horizontal=28.dp,vertical=14.dp),verticalAlignment=Alignment.CenterVertically){
 AurexLogo(46.dp);Spacer(Modifier.width(12.dp));Column{Text("AUREX",color=c.pale,style=AurexType.title);Text("LAUNCHER · BY KAIZERSR",color=c.faint,style=AurexType.label)}
 Spacer(Modifier.weight(1f));AurexChip("DS",false,onPreview);Spacer(Modifier.width(8.dp))
 IconButton(onPalette){AurexIcon("palette",c.soft)};Spacer(Modifier.width(8.dp))
 Box(Modifier.clip(RoundedCornerShape(999.dp)).background(c.surface2).border(1.dp,c.line,RoundedCornerShape(999.dp)).clickable{onProfile()}.padding(horizontal=14.dp,vertical=9.dp)){Text(username?:"LOGIN",color=c.pale,style=AurexType.small)}
 Spacer(Modifier.width(8.dp));Box(Modifier.clip(RoundedCornerShape(999.dp)).background(c.surface2).border(1.dp,c.line,RoundedCornerShape(999.dp)).clickable{onQuit()}.padding(horizontal=14.dp,vertical=9.dp)){Row(verticalAlignment=Alignment.CenterVertically){AurexIcon("quit",c.soft,16.dp);Spacer(Modifier.width(6.dp));Text("QUIT",color=c.pale,style=AurexType.small)}}}}
