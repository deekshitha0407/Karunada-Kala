package com.karunada.kala.service

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiService(apiKey: String) {
    private val generativeModel = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = apiKey
    )

    suspend fun getCulturalContext(artForm: String): String = withContext(Dispatchers.IO) {
        try {
            val response = generativeModel.generateContent(
                content {
                    text("Provide a short 3-sentence historical summary of the Karnataka art form: $artForm. Focus on its origins and cultural significance.")
                }
            )
            response.text ?: "No details available."
        } catch (e: Exception) {
            "Unable to fetch cultural context at this time."
        }
    }
}
