package com.example.quizapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.quizapp.model.Question
import com.example.quizapp.model.QuizResult

@Composable
fun QuizScreen(
    question: Question,
    index: Int,
    total: Int,
    selectedOptionId: String?,
    onSelect: (String) -> Unit,
    onNext: () -> Unit,
    canProceed: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        LinearProgressIndicator(progress = (index + 1f) / total, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Text("Question ${index + 1} of $total", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Text(question.text, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(16.dp))
        }
        Spacer(Modifier.height(12.dp))

        question.options.forEach { option ->
            val selected = selectedOptionId == option.id
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                onClick = { onSelect(option.id) }
            ) {
                Text(
                    text = option.text,
                    modifier = Modifier.padding(16.dp),
                    style = if (selected) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        Button(onClick = onNext, enabled = canProceed, modifier = Modifier.fillMaxWidth()) { Text(if (index + 1 == total) "Submit" else "Next") }
    }
}

@Composable
fun ResultScreen(result: QuizResult, onRestart: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Your Score", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("${result.correctCount} / ${result.totalQuestions}", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(progress = result.scorePercent / 100f, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Text("${result.scorePercent}%", style = MaterialTheme.typography.titleMedium)
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onRestart, modifier = Modifier.fillMaxWidth()) { Text("Play Again") }
    }
}


