package com.kaizersr.aurex.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.kaizersr.aurex.ui.*
import com.kaizersr.aurex.ui.components.*
import com.kaizersr.aurex.ui.theme.LocalAurexPalette
@Composable fun WelcomeScreen(cb:AurexCallbacks){val c=LocalAurexPalette.current;AurexBackground{Column(Modifier.fillMaxSize().padding(32.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){AurexLogo(120.dp);Spacer(Modifier.height(18.dp));Text("AUREX",color=c.pale,fontSize=54.sp,fontWeight=FontWeight.Black,letterSpacing=6.sp);Text("LAUNCHER · BY KAIZERSR",color=c.pink,letterSpacing=3.sp);Spacer(Modifier.height(14.dp));Text("Welcome to AUREX",color=c.pale,fontSize=22.sp);Spacer(Modifier.height(28.dp));AurexButton("GET STARTED",Modifier.width(280.dp)){cb.onGetStarted()}}}}
