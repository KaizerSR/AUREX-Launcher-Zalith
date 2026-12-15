package com.kaizersr.aurex.ui.theme
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
data class AurexPalette(val id:String,val name:String,val sub:String,val onAccent:Color,val bg:Color,val surface:Color,val deep:Color,val accent:Color,val pink:Color,val pale:Color)
private fun p(id:String,n:String,s:String,on:Long,c:List<Long>)=AurexPalette(id,n,s,Color(on),Color(c[0]),Color(c[1]),Color(c[2]),Color(c[3]),Color(c[4]),Color(c[5]))
val AurexPalettes=listOf(
p("crimson","Crimson Night","AUREX DEFAULT",0xFFFFFFFF,listOf(0xFF2B010B,0xFF540012,0xFF8F001A,0xFFD4193C,0xFFFF6B7A,0xFFFFE7EA)),
p("frostbite","Frostbite","ICE · BLUE",0xFF0A1F44,listOf(0xFF0A1F44,0xFF0D3E7C,0xFF1579E6,0xFF5BAFF9,0xFFB9DEFF,0xFFEAF6FF)),
p("ember","Ember Gold","FIRE · GOLD",0xFF241000,listOf(0xFF241000,0xFF542300,0xFF914000,0xFFD16A08,0xFFFFB13B,0xFFFFE7AE)),
p("royal","Royal Void","ROYAL · PURPLE",0xFFFFFFFF,listOf(0xFF160D24,0xFF30164D,0xFF54258A,0xFF8246C6,0xFFB88BE8,0xFFEBDDFA)),
p("steel","Steel Phantom","STEEL · GREY",0xFF101316,listOf(0xFF101316,0xFF282D32,0xFF505961,0xFF858F99,0xFFC1CAD2,0xFFF1F4F6)),
p("jade","Jade Forest","JADE · GREEN",0xFF1B3B1A,listOf(0xFF1B3B1A,0xFF2E5D2C,0xFF5B8F43,0xFF8FCF6A,0xFFC7E9A5,0xFFF3FBE6)),
p("abyss","Deep Abyss","DEEP · TEAL",0xFFFFFFFF,listOf(0xFF061B20,0xFF0A3540,0xFF116071,0xFF168D9D,0xFF65C6CE,0xFFD5F4F2)),
p("sakura","Neon Sakura","NEON · PINK",0xFFFFFFFF,listOf(0xFF21091D,0xFF50113E,0xFF8D1E68,0xFFD63B9B,0xFFF18BCB,0xFFFBE0F1)))
val LocalAurexPalette=staticCompositionLocalOf{AurexPalettes[0]}
@Composable fun AurexTheme(palette:AurexPalette=AurexPalettes[0],content:@Composable ()->Unit){CompositionLocalProvider(LocalAurexPalette provides palette){content()}}
