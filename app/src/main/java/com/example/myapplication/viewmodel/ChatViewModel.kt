package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.api.GeminiService
import com.example.myapplication.api.Content
import com.example.myapplication.api.Part
import com.example.myapplication.data.ChatMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                "Hello! I'm your AI health assistant. I can help you learn about diseases, symptoms, prevention, and general health information. How can I help you today?",
                isUser = false
            )
        )
    )
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // Gemini API key
    private val apiKey = "AIzaSyB4SgQUO7pxgfHBcGIQKl9lp7u4oqJiVEY"
    
    fun sendMessage(userMessage: String) {
        if (userMessage.isBlank()) {
            val errorMessage = ChatMessage(
                "Please enter your Gemini API key in ChatViewModel.kt (line 29) to use this app.",
                isUser = false
            )
            _messages.value = _messages.value + errorMessage
            return
        }
        
        if (apiKey == "YOUR_GEMINI_API_KEY") {
            val errorMessage = ChatMessage(
                "Please set your Gemini API key in ChatViewModel.kt. Get your API key from: https://makersuite.google.com/app/apikey",
                isUser = false
            )
            _messages.value = _messages.value + errorMessage
            return
        }
        
        val userChatMessage = ChatMessage(userMessage, isUser = true)
        _messages.value = _messages.value + userChatMessage
        _isLoading.value = true
        
        viewModelScope.launch {
            try {
                val systemPrompt = "You are a helpful AI health assistant focused on disease awareness and public health education. Provide accurate, clear, and helpful information about diseases, symptoms, prevention, and general health. Always remind users to consult healthcare professionals for medical advice."
                
                val fullPrompt = "$systemPrompt\n\nUser: $userMessage\nAssistant:"
                
                val request = com.example.myapplication.api.GeminiRequest(
                    contents = listOf(
                        Content(listOf(Part(fullPrompt)))
                    )
                )
                
                val response = GeminiService.api.generateContent(apiKey, request)
                
                val responseBody = response.body()
                if (response.isSuccessful && responseBody?.candidates?.isNotEmpty() == true) {
                    val candidates = responseBody.candidates
                    if (candidates.isNotEmpty() && candidates[0].content.parts.isNotEmpty()) {
                        val botResponse = candidates[0].content.parts[0].text
                        val botMessage = ChatMessage(botResponse, isUser = false)
                        _messages.value = _messages.value + botMessage
                    } else {
                        val errorMessage = ChatMessage(
                            "Sorry, I couldn't get a valid response. Please try again.",
                            isUser = false
                        )
                        _messages.value = _messages.value + errorMessage
                    }
                } else {
                    val errorCode = response.code()
                    val errorMessage = ChatMessage(
                        "API Error $errorCode: ${response.message()}. Please check your API key and try again.",
                        isUser = false
                    )
                    _messages.value = _messages.value + errorMessage
                }
            } catch (e: Exception) {
                val errorMessage = ChatMessage(
                    "Error: ${e.message ?: "Unknown error"}. Please check your API key and internet connection.",
                    isUser = false
                )
                _messages.value = _messages.value + errorMessage
            } finally {
                _isLoading.value = false
            }
        }
    }
}

