package com.example.chatbot_gemini_test

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.launch

class ChatViewModel: ViewModel() {

    val messageList by lazy {
        mutableStateListOf<MessageModel>()
    }

    val generativeModel: GenerativeModel = GenerativeModel(
        Constants.GeminiModelName,
        Constants.GeminiapiKey
    )

    fun sendMessage(question : String){
        //Log.i("Teste De Sent String", question)
        //TODO (Since it will take some time to load the data from the API temos que lancar em coroutine
        viewModelScope.launch {
            val chat = generativeModel.startChat(
                history = messageList.map {
                    content(it.role){text(it.message)}
                }.toList()
            )
            messageList.add(MessageModel(question,"user"))
            messageList.add(MessageModel("Typing...", "gemini"))

            val response = chat.sendMessage(question)
            messageList.removeLast()//remove o Typing... pq inserimos na list

            messageList.add(MessageModel(response.text.toString(),"gemini"))

            //Log.i("Resposta Gemini", respose.text.toString()) teste para ver as respostas


            for(value in messageList){
                Log.i("StateList Chat Ovla", "${value.message} & ${value.role}")
            }

        }

    }

}