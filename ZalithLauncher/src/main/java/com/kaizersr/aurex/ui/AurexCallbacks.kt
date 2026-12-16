package com.kaizersr.aurex.ui
/** UI only. Wire these to your engine/app. */
data class AurexCallbacks(
 val onPlay:()->Unit={},val onQuit:()->Unit={},val onGetStarted:()->Unit={},
 val onCreateInstance:()->Unit={},val onSelectInstance:(String)->Unit={},val onEditInstance:(String)->Unit={},val onDeleteInstance:(String)->Unit={},
 val onLoginMicrosoft:()->Unit={},val onLoginElyBy:(String,String)->Unit={_,_->},val onAddLocalAccount:(String)->Unit={},val onSelectAccount:(String)->Unit={},
 val onImportSkin:()->Unit={},val onImportCape:()->Unit={},val onSaveWardrobe:()->Unit={},
 val onInstallMod:(String)->Unit={},val onToggleMod:(String,Boolean)->Unit={_,_->},val onOptimize:()->Unit={},val onDefaultPerformance:()->Unit={},
 val onTool:(String)->Unit={},val onSettingChanged:(String,String)->Unit={_,_->},val onPaletteSelected:(String)->Unit={},
 val onCancelLaunch:()->Unit={},val onStopGame:()->Unit={},val onAutoFixCrash:()->Unit={},val onDownloadUpdate:()->Unit={})
data class AurexUiState(val username:String?=null,val accountType:String="Local · offline",val instanceName:String="Kaizer SR Lean Pack",val instanceMeta:String="Fabric 1.21.11",val mods:Int=35,val renderer:String="Holy GL4ES",val ramGb:Int=4,val fps:Int?=null)
