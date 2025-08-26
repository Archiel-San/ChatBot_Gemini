package com.example.chatbot_gemini_test

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import com.example.chatbot_gemini_test.ui.theme.ChatBot_Gemini_TestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val chatViewModel = ViewModelProvider(this)[ChatViewModel::class.java]
        setContent {
            ChatBot_Gemini_TestTheme {
                // A surface container using the 'background' color from the theme
                Toast.makeText(this, "Hello", Toast.LENGTH_LONG).show()
                Scaffold (
                   modifier = Modifier.fillMaxSize()
               ){
                   innerPadding -> ChatPage(modifier = Modifier.padding(innerPadding), chatViewModel)

               }
            }
        }
    }
}



