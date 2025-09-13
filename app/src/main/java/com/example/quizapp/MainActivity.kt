package com.example.quizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.quizapp.ui.theme.QuizAppTheme
import com.example.quizapp.quiz.QuizScreenState
import com.example.quizapp.quiz.QuizViewModel
//import com.example.quizapp.ui.HomeScreen
import com.example.quizapp.ui.QuizScreen
import com.example.quizapp.ui.ResultScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quizapp.ui.CategoryScreen
import com.example.quizapp.ui.DifficultyScreen
import androidx.compose.runtime.LaunchedEffect

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text("Quiz App") },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors()
                        )
                    }
                ) { innerPadding ->
                    val viewModel = androidx.compose.runtime.remember { QuizViewModel() }
                    val state by viewModel.screenState.collectAsState()
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "categories", modifier = Modifier.padding(innerPadding)) {
                        composable("categories") {
                            CategoryScreen(
                                categories = viewModel.getCategories(),
                                onSelect = {
                                    viewModel.setCategory(it)
                                    navController.navigate("difficulty")
                                }
                            )
                        }
                        composable("difficulty") {
                            DifficultyScreen(
                                onStart = { diff ->
                                    viewModel.setDifficulty(diff)
                                    viewModel.startQuiz()
                                    navController.navigate("quiz")
                                }
                            )
                        }
                        composable("quiz") {
                            when (val s = state) {
                                is QuizScreenState.Quiz -> {
                                    QuizScreen(
                                        question = s.questions[s.currentIndex],
                                        index = s.currentIndex,
                                        total = s.questions.size,
                                        selectedOptionId = s.selectedOptionId,
                                        onSelect = { viewModel.selectOption(it) },
                                        onNext = { viewModel.submitAnswerAndNext() },
                                        canProceed = s.canProceed
                                    )
                                }
                                is QuizScreenState.Result -> {
                                    LaunchedEffect(Unit) {
                                        navController.navigate("result") { launchSingleTop = true }
                                    }
                                }
                                else -> { /* no-op */ }
                            }
                        }
                        composable("result") {
                            when (val r = state) {
                                is QuizScreenState.Result -> {
                                    ResultScreen(result = r.result, onRestart = {
                                        viewModel.restart()
                                        navController.navigate("categories") {
                                            popUpTo("categories") { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    })
                                }
                                else -> { /* no-op */ }
                            }
                        }
                    }
                }
            }
        }
    }
}