package com.example.quizapp.data

import com.example.quizapp.model.AnswerOption
import com.example.quizapp.model.Category
import com.example.quizapp.model.Difficulty
import com.example.quizapp.model.Question
import kotlin.random.Random

interface QuizRepository {
    fun getCategories(): List<Category>
    fun getQuestions(categoryId: String?, difficulty: Difficulty?, limit: Int): List<Question>
}

class InMemoryQuizRepository : QuizRepository {
    private val categories: List<Category> = listOf(
        Category(id = "gen", name = "General Knowledge"),
        Category(id = "sci", name = "Science"),
        Category(id = "his", name = "History"),
        Category(id = "geo", name = "Geography"),
        Category(id = "tech", name = "Technology")
    )

    private val questions: List<Question> = buildList {
        // General Knowledge
        addAll(
            listOf(
                Question(
                    id = "q1",
                    categoryId = "gen",
                    difficulty = Difficulty.EASY,
                    text = "What is the capital of France?",
                    options = listOf(
                        AnswerOption("a", "Paris"),
                        AnswerOption("b", "London"),
                        AnswerOption("c", "Berlin"),
                        AnswerOption("d", "Madrid")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q1b",
                    categoryId = "gen",
                    difficulty = Difficulty.EASY,
                    text = "What is 2 + 2?",
                    options = listOf(
                        AnswerOption("a", "3"),
                        AnswerOption("b", "4"),
                        AnswerOption("c", "5"),
                        AnswerOption("d", "6")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q1d",
                    categoryId = "gen",
                    difficulty = Difficulty.EASY,
                    text = "What is the largest planet in our solar system?",
                    options = listOf(
                        AnswerOption("a", "Earth"),
                        AnswerOption("b", "Jupiter"),
                        AnswerOption("c", "Saturn"),
                        AnswerOption("d", "Neptune")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q1g",
                    categoryId = "gen",
                    difficulty = Difficulty.EASY,
                    text = "What is the fastest land animal?",
                    options = listOf(
                        AnswerOption("a", "Lion"),
                        AnswerOption("b", "Cheetah"),
                        AnswerOption("c", "Leopard"),
                        AnswerOption("d", "Tiger")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q2",
                    categoryId = "gen",
                    difficulty = Difficulty.MEDIUM,
                    text = "Which planet is known as the Red Planet?",
                    options = listOf(
                        AnswerOption("a", "Venus"),
                        AnswerOption("b", "Mars"),
                        AnswerOption("c", "Jupiter"),
                        AnswerOption("d", "Saturn")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q2b",
                    categoryId = "gen",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the largest mammal?",
                    options = listOf(
                        AnswerOption("a", "Elephant"),
                        AnswerOption("b", "Blue Whale"),
                        AnswerOption("c", "Giraffe"),
                        AnswerOption("d", "Hippopotamus")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q2d",
                    categoryId = "gen",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the chemical symbol for gold?",
                    options = listOf(
                        AnswerOption("a", "Go"),
                        AnswerOption("b", "Au"),
                        AnswerOption("c", "Gd"),
                        AnswerOption("d", "Ag")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q2g",
                    categoryId = "gen",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the largest organ in the human body?",
                    options = listOf(
                        AnswerOption("a", "Liver"),
                        AnswerOption("b", "Skin"),
                        AnswerOption("c", "Lungs"),
                        AnswerOption("d", "Heart")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q3",
                    categoryId = "gen",
                    difficulty = Difficulty.HARD,
                    text = "Who painted the ceiling of the Sistine Chapel?",
                    options = listOf(
                        AnswerOption("a", "Leonardo da Vinci"),
                        AnswerOption("b", "Michelangelo"),
                        AnswerOption("c", "Raphael"),
                        AnswerOption("d", "Donatello")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q3b",
                    categoryId = "gen",
                    difficulty = Difficulty.HARD,
                    text = "What is the smallest country in the world?",
                    options = listOf(
                        AnswerOption("a", "Monaco"),
                        AnswerOption("b", "Vatican City"),
                        AnswerOption("c", "Liechtenstein"),
                        AnswerOption("d", "San Marino")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q3d",
                    categoryId = "gen",
                    difficulty = Difficulty.HARD,
                    text = "What is the longest river in Europe?",
                    options = listOf(
                        AnswerOption("a", "Danube"),
                        AnswerOption("b", "Volga"),
                        AnswerOption("c", "Rhine"),
                        AnswerOption("d", "Seine")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q3g",
                    categoryId = "gen",
                    difficulty = Difficulty.HARD,
                    text = "What is the smallest unit of matter?",
                    options = listOf(
                        AnswerOption("a", "Atom"),
                        AnswerOption("b", "Molecule"),
                        AnswerOption("c", "Cell"),
                        AnswerOption("d", "Particle")
                    ),
                    correctOptionId = "a"
                ),
            )
        )

        // Science
        addAll(
            listOf(
                Question(
                    id = "q4",
                    categoryId = "sci",
                    difficulty = Difficulty.EASY,
                    text = "What is H2O commonly known as?",
                    options = listOf(
                        AnswerOption("a", "Salt"),
                        AnswerOption("b", "Water"),
                        AnswerOption("c", "Oxygen"),
                        AnswerOption("d", "Hydrogen")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q4b",
                    categoryId = "sci",
                    difficulty = Difficulty.EASY,
                    text = "What is the chemical symbol for oxygen?",
                    options = listOf(
                        AnswerOption("a", "O"),
                        AnswerOption("b", "Ox"),
                        AnswerOption("c", "Og"),
                        AnswerOption("d", "O2")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q4d",
                    categoryId = "sci",
                    difficulty = Difficulty.EASY,
                    text = "What is the freezing point of water in Celsius?",
                    options = listOf(
                        AnswerOption("a", "0°C"),
                        AnswerOption("b", "32°C"),
                        AnswerOption("c", "100°C"),
                        AnswerOption("d", "-10°C")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q4g",
                    categoryId = "sci",
                    difficulty = Difficulty.EASY,
                    text = "What is the chemical symbol for sodium?",
                    options = listOf(
                        AnswerOption("a", "So"),
                        AnswerOption("b", "Na"),
                        AnswerOption("c", "Sd"),
                        AnswerOption("d", "Sm")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q5",
                    categoryId = "sci",
                    difficulty = Difficulty.MEDIUM,
                    text = "What gas do plants absorb from the atmosphere?",
                    options = listOf(
                        AnswerOption("a", "Oxygen"),
                        AnswerOption("b", "Nitrogen"),
                        AnswerOption("c", "Carbon Dioxide"),
                        AnswerOption("d", "Helium")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q5b",
                    categoryId = "sci",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the speed of light?",
                    options = listOf(
                        AnswerOption("a", "300,000 km/s"),
                        AnswerOption("b", "300,000,000 m/s"),
                        AnswerOption("c", "3,000,000 km/s"),
                        AnswerOption("d", "30,000 km/s")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q5d",
                    categoryId = "sci",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the most abundant gas in Earth's atmosphere?",
                    options = listOf(
                        AnswerOption("a", "Oxygen"),
                        AnswerOption("b", "Nitrogen"),
                        AnswerOption("c", "Carbon Dioxide"),
                        AnswerOption("d", "Argon")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q5g",
                    categoryId = "sci",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the boiling point of water in Celsius?",
                    options = listOf(
                        AnswerOption("a", "90°C"),
                        AnswerOption("b", "100°C"),
                        AnswerOption("c", "110°C"),
                        AnswerOption("d", "120°C")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q6",
                    categoryId = "sci",
                    difficulty = Difficulty.HARD,
                    text = "What particle has a negative charge?",
                    options = listOf(
                        AnswerOption("a", "Proton"),
                        AnswerOption("b", "Neutron"),
                        AnswerOption("c", "Electron"),
                        AnswerOption("d", "Positron")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q6b",
                    categoryId = "sci",
                    difficulty = Difficulty.HARD,
                    text = "What is the atomic number of carbon?",
                    options = listOf(
                        AnswerOption("a", "6"),
                        AnswerOption("b", "12"),
                        AnswerOption("c", "14"),
                        AnswerOption("d", "16")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q6d",
                    categoryId = "sci",
                    difficulty = Difficulty.HARD,
                    text = "What is the Heisenberg Uncertainty Principle?",
                    options = listOf(
                        AnswerOption("a", "Energy cannot be created or destroyed"),
                        AnswerOption("b", "You cannot know position and momentum simultaneously"),
                        AnswerOption("c", "Light behaves as both wave and particle"),
                        AnswerOption("d", "Matter and energy are equivalent")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q6g",
                    categoryId = "sci",
                    difficulty = Difficulty.HARD,
                    text = "What is the formula for Einstein's mass-energy equivalence?",
                    options = listOf(
                        AnswerOption("a", "E = mc²"),
                        AnswerOption("b", "E = mc"),
                        AnswerOption("c", "E = m²c"),
                        AnswerOption("d", "E = mc³")
                    ),
                    correctOptionId = "a"
                ),
            )
        )

        // History
        addAll(
            listOf(
                Question(
                    id = "q7",
                    categoryId = "his",
                    difficulty = Difficulty.EASY,
                    text = "Who was the first President of the United States?",
                    options = listOf(
                        AnswerOption("a", "Abraham Lincoln"),
                        AnswerOption("b", "George Washington"),
                        AnswerOption("c", "Thomas Jefferson"),
                        AnswerOption("d", "John Adams")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q7b",
                    categoryId = "his",
                    difficulty = Difficulty.EASY,
                    text = "In which year did Christopher Columbus discover America?",
                    options = listOf(
                        AnswerOption("a", "1492"),
                        AnswerOption("b", "1498"),
                        AnswerOption("c", "1502"),
                        AnswerOption("d", "1506")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q7d",
                    categoryId = "his",
                    difficulty = Difficulty.EASY,
                    text = "Which war was fought from 1914 to 1918?",
                    options = listOf(
                        AnswerOption("a", "World War II"),
                        AnswerOption("b", "World War I"),
                        AnswerOption("c", "Korean War"),
                        AnswerOption("d", "Vietnam War")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q7g",
                    categoryId = "his",
                    difficulty = Difficulty.EASY,
                    text = "Who invented the telephone?",
                    options = listOf(
                        AnswerOption("a", "Thomas Edison"),
                        AnswerOption("b", "Alexander Graham Bell"),
                        AnswerOption("c", "Nikola Tesla"),
                        AnswerOption("d", "Guglielmo Marconi")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q8",
                    categoryId = "his",
                    difficulty = Difficulty.MEDIUM,
                    text = "In which year did World War II end?",
                    options = listOf(
                        AnswerOption("a", "1942"),
                        AnswerOption("b", "1945"),
                        AnswerOption("c", "1948"),
                        AnswerOption("d", "1950")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q8b",
                    categoryId = "his",
                    difficulty = Difficulty.MEDIUM,
                    text = "Who wrote the Declaration of Independence?",
                    options = listOf(
                        AnswerOption("a", "George Washington"),
                        AnswerOption("b", "Thomas Jefferson"),
                        AnswerOption("c", "Benjamin Franklin"),
                        AnswerOption("d", "John Adams")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q8d",
                    categoryId = "his",
                    difficulty = Difficulty.MEDIUM,
                    text = "Which ancient wonder was located in Egypt?",
                    options = listOf(
                        AnswerOption("a", "Hanging Gardens"),
                        AnswerOption("b", "Great Pyramid of Giza"),
                        AnswerOption("c", "Colossus of Rhodes"),
                        AnswerOption("d", "Temple of Artemis")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q8g",
                    categoryId = "his",
                    difficulty = Difficulty.MEDIUM,
                    text = "Which ancient wonder was located in Greece?",
                    options = listOf(
                        AnswerOption("a", "Colossus of Rhodes"),
                        AnswerOption("b", "Statue of Zeus at Olympia"),
                        AnswerOption("c", "Temple of Artemis"),
                        AnswerOption("d", "Mausoleum at Halicarnassus")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q9",
                    categoryId = "his",
                    difficulty = Difficulty.HARD,
                    text = "Which empire was ruled by Genghis Khan?",
                    options = listOf(
                        AnswerOption("a", "Roman Empire"),
                        AnswerOption("b", "Ottoman Empire"),
                        AnswerOption("c", "Mongol Empire"),
                        AnswerOption("d", "Persian Empire")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q9b",
                    categoryId = "his",
                    difficulty = Difficulty.HARD,
                    text = "In which year did the Berlin Wall fall?",
                    options = listOf(
                        AnswerOption("a", "1987"),
                        AnswerOption("b", "1989"),
                        AnswerOption("c", "1991"),
                        AnswerOption("d", "1993")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q9d",
                    categoryId = "his",
                    difficulty = Difficulty.HARD,
                    text = "Which battle ended Napoleon's rule?",
                    options = listOf(
                        AnswerOption("a", "Battle of Austerlitz"),
                        AnswerOption("b", "Battle of Waterloo"),
                        AnswerOption("c", "Battle of Borodino"),
                        AnswerOption("d", "Battle of Leipzig")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q9g",
                    categoryId = "his",
                    difficulty = Difficulty.HARD,
                    text = "Which dynasty built the Great Wall of China?",
                    options = listOf(
                        AnswerOption("a", "Tang Dynasty"),
                        AnswerOption("b", "Ming Dynasty"),
                        AnswerOption("c", "Qin Dynasty"),
                        AnswerOption("d", "Han Dynasty")
                    ),
                    correctOptionId = "c"
                ),
            )
        )

        // Geography
        addAll(
            listOf(
                Question(
                    id = "q10",
                    categoryId = "geo",
                    difficulty = Difficulty.EASY,
                    text = "Which is the largest ocean on Earth?",
                    options = listOf(
                        AnswerOption("a", "Atlantic Ocean"),
                        AnswerOption("b", "Indian Ocean"),
                        AnswerOption("c", "Pacific Ocean"),
                        AnswerOption("d", "Arctic Ocean")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q10b",
                    categoryId = "geo",
                    difficulty = Difficulty.EASY,
                    text = "What is the longest river in the world?",
                    options = listOf(
                        AnswerOption("a", "Amazon River"),
                        AnswerOption("b", "Nile River"),
                        AnswerOption("c", "Mississippi River"),
                        AnswerOption("d", "Yangtze River")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q10d",
                    categoryId = "geo",
                    difficulty = Difficulty.EASY,
                    text = "What is the smallest country in the world?",
                    options = listOf(
                        AnswerOption("a", "Monaco"),
                        AnswerOption("b", "Vatican City"),
                        AnswerOption("c", "Liechtenstein"),
                        AnswerOption("d", "San Marino")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q10g",
                    categoryId = "geo",
                    difficulty = Difficulty.EASY,
                    text = "What is the capital of Canada?",
                    options = listOf(
                        AnswerOption("a", "Toronto"),
                        AnswerOption("b", "Vancouver"),
                        AnswerOption("c", "Ottawa"),
                        AnswerOption("d", "Montreal")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q11",
                    categoryId = "geo",
                    difficulty = Difficulty.MEDIUM,
                    text = "Mount Everest lies on the border of Nepal and which country?",
                    options = listOf(
                        AnswerOption("a", "India"),
                        AnswerOption("b", "China"),
                        AnswerOption("c", "Bhutan"),
                        AnswerOption("d", "Pakistan")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q11b",
                    categoryId = "geo",
                    difficulty = Difficulty.MEDIUM,
                    text = "Which desert is the largest in the world?",
                    options = listOf(
                        AnswerOption("a", "Sahara Desert"),
                        AnswerOption("b", "Arabian Desert"),
                        AnswerOption("c", "Gobi Desert"),
                        AnswerOption("d", "Kalahari Desert")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q11d",
                    categoryId = "geo",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the capital of Japan?",
                    options = listOf(
                        AnswerOption("a", "Osaka"),
                        AnswerOption("b", "Tokyo"),
                        AnswerOption("c", "Kyoto"),
                        AnswerOption("d", "Hiroshima")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q11g",
                    categoryId = "geo",
                    difficulty = Difficulty.MEDIUM,
                    text = "Which country has the most islands?",
                    options = listOf(
                        AnswerOption("a", "Indonesia"),
                        AnswerOption("b", "Philippines"),
                        AnswerOption("c", "Sweden"),
                        AnswerOption("d", "Japan")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q12",
                    categoryId = "geo",
                    difficulty = Difficulty.HARD,
                    text = "What is the capital of Australia?",
                    options = listOf(
                        AnswerOption("a", "Sydney"),
                        AnswerOption("b", "Melbourne"),
                        AnswerOption("c", "Canberra"),
                        AnswerOption("d", "Perth")
                    ),
                    correctOptionId = "c"
                ),
                Question(
                    id = "q12b",
                    categoryId = "geo",
                    difficulty = Difficulty.HARD,
                    text = "Which country has the most time zones?",
                    options = listOf(
                        AnswerOption("a", "Russia"),
                        AnswerOption("b", "United States"),
                        AnswerOption("c", "China"),
                        AnswerOption("d", "Brazil")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q12d",
                    categoryId = "geo",
                    difficulty = Difficulty.HARD,
                    text = "Which country has the longest coastline?",
                    options = listOf(
                        AnswerOption("a", "Russia"),
                        AnswerOption("b", "Canada"),
                        AnswerOption("c", "United States"),
                        AnswerOption("d", "Australia")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q12g",
                    categoryId = "geo",
                    difficulty = Difficulty.HARD,
                    text = "Which river is known as the 'Cradle of Civilization'?",
                    options = listOf(
                        AnswerOption("a", "Nile River"),
                        AnswerOption("b", "Tigris-Euphrates"),
                        AnswerOption("c", "Indus River"),
                        AnswerOption("d", "Yellow River")
                    ),
                    correctOptionId = "b"
                ),
            )
        )

        // Technology
        addAll(
            listOf(
                Question(
                    id = "q13",
                    categoryId = "tech",
                    difficulty = Difficulty.EASY,
                    text = "What does CPU stand for?",
                    options = listOf(
                        AnswerOption("a", "Central Processing Unit"),
                        AnswerOption("b", "Computer Personal Unit"),
                        AnswerOption("c", "Central Performance Utility"),
                        AnswerOption("d", "Compute Power Unit")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q13b",
                    categoryId = "tech",
                    difficulty = Difficulty.EASY,
                    text = "What does HTML stand for?",
                    options = listOf(
                        AnswerOption("a", "HyperText Markup Language"),
                        AnswerOption("b", "High Tech Modern Language"),
                        AnswerOption("c", "Home Tool Markup Language"),
                        AnswerOption("d", "Hyperlink Text Markup Language")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q13d",
                    categoryId = "tech",
                    difficulty = Difficulty.EASY,
                    text = "What does URL stand for?",
                    options = listOf(
                        AnswerOption("a", "Uniform Resource Locator"),
                        AnswerOption("b", "Universal Resource Link"),
                        AnswerOption("c", "Uniform Resource Link"),
                        AnswerOption("d", "Universal Resource Locator")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q13g",
                    categoryId = "tech",
                    difficulty = Difficulty.EASY,
                    text = "What does SSD stand for?",
                    options = listOf(
                        AnswerOption("a", "Solid State Drive"),
                        AnswerOption("b", "Super Speed Drive"),
                        AnswerOption("c", "System Storage Device"),
                        AnswerOption("d", "Secure Storage Drive")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q14",
                    categoryId = "tech",
                    difficulty = Difficulty.MEDIUM,
                    text = "Which language runs on the JVM?",
                    options = listOf(
                        AnswerOption("a", "JavaScript"),
                        AnswerOption("b", "Kotlin"),
                        AnswerOption("c", "Python"),
                        AnswerOption("d", "C")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q14b",
                    categoryId = "tech",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the main purpose of a firewall?",
                    options = listOf(
                        AnswerOption("a", "Speed up internet"),
                        AnswerOption("b", "Block unauthorized access"),
                        AnswerOption("c", "Store files"),
                        AnswerOption("d", "Connect to WiFi")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q14d",
                    categoryId = "tech",
                    difficulty = Difficulty.MEDIUM,
                    text = "What does RAM stand for?",
                    options = listOf(
                        AnswerOption("a", "Random Access Memory"),
                        AnswerOption("b", "Read Access Memory"),
                        AnswerOption("c", "Rapid Access Memory"),
                        AnswerOption("d", "Real Access Memory")
                    ),
                    correctOptionId = "a"
                ),
                Question(
                    id = "q14g",
                    categoryId = "tech",
                    difficulty = Difficulty.MEDIUM,
                    text = "What is the purpose of a VPN?",
                    options = listOf(
                        AnswerOption("a", "Speed up internet"),
                        AnswerOption("b", "Secure and private connection"),
                        AnswerOption("c", "Store files"),
                        AnswerOption("d", "Block ads")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q15",
                    categoryId = "tech",
                    difficulty = Difficulty.HARD,
                    text = "What is the time complexity of binary search?",
                    options = listOf(
                        AnswerOption("a", "O(n)"),
                        AnswerOption("b", "O(log n)"),
                        AnswerOption("c", "O(n log n)"),
                        AnswerOption("d", "O(1)")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q15b",
                    categoryId = "tech",
                    difficulty = Difficulty.HARD,
                    text = "What is the difference between HTTP and HTTPS?",
                    options = listOf(
                        AnswerOption("a", "HTTPS is faster"),
                        AnswerOption("b", "HTTPS is encrypted"),
                        AnswerOption("c", "HTTP is newer"),
                        AnswerOption("d", "No difference")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q15d",
                    categoryId = "tech",
                    difficulty = Difficulty.HARD,
                    text = "What is the difference between TCP and UDP?",
                    options = listOf(
                        AnswerOption("a", "TCP is faster"),
                        AnswerOption("b", "TCP is reliable, UDP is not"),
                        AnswerOption("c", "UDP is more secure"),
                        AnswerOption("d", "No difference")
                    ),
                    correctOptionId = "b"
                ),
                Question(
                    id = "q15g",
                    categoryId = "tech",
                    difficulty = Difficulty.HARD,
                    text = "What is the difference between HTTP and HTTPS?",
                    options = listOf(
                        AnswerOption("a", "HTTPS is faster"),
                        AnswerOption("b", "HTTPS is encrypted"),
                        AnswerOption("c", "HTTP is newer"),
                        AnswerOption("d", "No difference")
                    ),
                    correctOptionId = "b"
                ),
            )
        )
    }

    override fun getCategories(): List<Category> = categories

    override fun getQuestions(categoryId: String?, difficulty: Difficulty?, limit: Int): List<Question> {
        val filtered = questions.filter { q ->
            (categoryId == null || q.categoryId == categoryId) &&
            (difficulty == null || q.difficulty == difficulty)
        }
        val shuffled = filtered.shuffled(Random(System.currentTimeMillis()))
        return if (limit <= 0) shuffled else shuffled.take(limit)
    }
}


