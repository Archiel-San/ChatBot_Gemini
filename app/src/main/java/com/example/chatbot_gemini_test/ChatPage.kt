package com.example.chatbot_gemini_test


import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatbot_gemini_test.ui.theme.ModelBc
import com.example.chatbot_gemini_test.ui.theme.UserBc

@Composable
fun ChatPage(modifier : Modifier =Modifier, viewModel: ChatViewModel){

    Column (modifier = modifier){
        TopAppBar()
        MessageList(modifier = Modifier.weight(1f),messageList = viewModel.messageList)
        MessageInput(onMessageSent = {
            viewModel.sendMessage(it)
        })
    }
}

@Composable
fun MessageList( modifier:Modifier = Modifier, messageList: List<MessageModel>){
    LazyColumn(
        modifier = modifier,
        reverseLayout = true//inverte o sentido de todos dos componetes
    // entao na lista de msg tmb temos que fazer reverse
    ){
        items(messageList.reversed()){//inverter o layout
            //Text(text = it.message)mudou se para que aparecam a direita e a esquerda
        // para os respectivos inputers(gemini e user)
            messageObject ->
            MessageRow(messageModel = messageObject)

        }
    }
}

@Composable
fun MessageRow(messageModel: MessageModel){
    val isModel = messageModel.role == "gemini"

    Row (
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(modifier = Modifier.fillMaxWidth()){

            Box(
                modifier = Modifier
                    .align(if (isModel) Alignment.BottomStart else Alignment.BottomEnd)
                    .padding(
                        start = if(isModel) 8.dp else 70.dp,
                        end = if(isModel) 70.dp else 8.dp,
                        top = 8.dp,
                        bottom = 8.dp
                    )
                    .clip(RoundedCornerShape(48f))
                    .background(if(isModel) ModelBc else UserBc)
                    .padding(16.dp)


            ){
                Text(
                    text = messageModel.message,
                    fontWeight = FontWeight.W500,
                    color = Color.White
                )
            }
        }

    }
}


@Composable
fun TopAppBar(){
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
        .background(Color.Black)){
        Text(
            text = "ChatBot Gemini",
            style = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White, fontStyle = FontStyle.Italic),
            modifier = Modifier.padding(top = 6.dp),
        )
    }
}


@Composable
fun MessageInput(onMessageSent: (String) -> Unit){

    var message by remember{ mutableStateOf("") }

    Row (
        modifier = Modifier.padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        OutlinedTextField(value = message, onValueChange = {
            message = it
        },
            modifier = Modifier.weight(1f)
        )

        IconButton(onClick = {
            onMessageSent(message)//Nao ha necessidade disto
            message = ""
        }) {
            Icon(imageVector = Icons.Default.Send, contentDescription = "Send")
        }
    }
}
