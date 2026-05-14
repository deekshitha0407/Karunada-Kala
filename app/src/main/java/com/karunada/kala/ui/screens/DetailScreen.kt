package com.karunada.kala.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.karunada.kala.R
import com.karunada.kala.data.MockData
import com.karunada.kala.service.GeminiService
import kotlinx.coroutines.launch

@Composable
fun DetailScreen(artisanId: String) {
    val artisan = MockData.artisans.find { it.id == artisanId } ?: return
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    // API key should be injected from BuildConfig/Secrets
    val geminiService = remember { GeminiService("YOUR_GEMINI_API_KEY") }
    var culturalContext by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(artisan.artForm) {
        culturalContext = geminiService.getCulturalContext(artisan.artForm)
        isLoading = false
    }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        AsyncImage(
            model = artisan.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(250.dp),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = artisan.name, style = MaterialTheme.typography.headlineMedium)
            Text(text = artisan.artForm, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleLarge)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${artisan.phone}")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.call_artisan))
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            Text(text = "Artist Bio", fontWeight = FontWeight.Bold)
            Text(text = artisan.bio)

            Spacer(modifier = Modifier.height(24.dp))
            
            Text(text = "Cultural Significance (AI Powered)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp))
                Text(stringResource(R.string.ai_loading), style = MaterialTheme.typography.bodySmall)
            } else {
                Text(text = culturalContext, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
