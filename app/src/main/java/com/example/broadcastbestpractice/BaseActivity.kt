package com.example.broadcastbestpractice

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle

import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity(){

    lateinit var receiver:ForceOfflineReceiver

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ActivityCollector.addActivity(this)
    }




    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    override fun onResume() {
        super.onResume()
        val intentFilter= IntentFilter("com.example.broadcastbestpractice.FORCE_OFFLINE")

        receiver=ForceOfflineReceiver()
        //版本检查如果当前android设备的版本号大于等于Android13，动态广播接收器强制声明导出标志
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            //FORCE_OFFLINE广播是应用内部功能，所以用RECEIVER_NOT_EXPORTED表明广播接收器仅接受本应用发送的广播
            registerReceiver(receiver, intentFilter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            registerReceiver(receiver, intentFilter)
        }
    }

    override fun onPause() {
        super.onPause()
        unregisterReceiver(receiver)
    }
    override fun onDestroy() {
        super.onDestroy()
        ActivityCollector.removeActivity(this)
    }
    inner class ForceOfflineReceiver: BroadcastReceiver(){
        override fun onReceive(context: Context, intent: Intent?) {

                AlertDialog.Builder(context).apply{
                    setTitle("Warning")
                    setMessage("You are forced to be offline.Plz try to login again.")
                    setCancelable(false)
                    setPositiveButton("OK"){_,_->
                        ActivityCollector.finishAll()
                        val i=Intent(context, LoginActivity::class.java)
                        context.startActivity(i)
                    }
                    show()
                }

        }

    }
}