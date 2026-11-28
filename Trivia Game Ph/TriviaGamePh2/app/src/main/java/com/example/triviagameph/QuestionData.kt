package com.example.triviagameph

object QuestionData {
    fun getQuestions(level: Int): List<Question> {
        return when (level) {
            1 -> listOf(
                Question(
                    "What is the capital of the Philippines?",
                    listOf("Cebu", "Manila", "Davao"),
                    "Manila",
                    "easy"
                ),
                Question(
                    "What is the national language of the Philippines?",
                    listOf("English", "Filipino", "Bisaya"),
                    "Filipino",
                    "easy"
                ),
                Question(
                    "Which island is the largest in the Philippines?",
                    listOf("Mindoro", "Luzon", "Cebu"),
                    "Luzon",
                    "easy"
                ),
                Question(
                    "What is the color of the top stripe of the Philippine flag during war?",
                    listOf("Red", "Blue", "Yellow"),
                    "Red",
                    "easy"
                ),
                Question(
                    "Which animal is the national bird?",
                    listOf("Carabao", "Tamaraw", "Eagle"),
                    "Eagle",
                    "easy"
                ),
                Question(
                    "What is the common term for jeepneys?",
                    listOf("Buses", "Jeeps", "Vans"),
                    "Jeeps",
                    "easy"
                ),
                Question(
                    "Which of these is a Filipino dish?",
                    listOf("Adobo", "Sushi", "Ramen"),
                    "Adobo",
                    "easy"
                ),
                Question(
                    "What currency is used in the Philippines?",
                    listOf("Peso", "Dollar", "Rupiah"),
                    "Peso",
                    "easy"
                ),
                Question(
                    "How many stars are on the Philippine flag?",
                    listOf("3", "4", "5"),
                    "3",
                    "easy"
                ),
                Question(
                    "What is the main religion in the Philippines?",
                    listOf("Islam", "Christianity", "Buddhism"),
                    "Christianity",
                    "easy"
                )
            )

            2 -> listOf(
                Question(
                    "Which festival is held in Cebu?",
                    listOf("Panagbenga", "Sinulog", "Kadayawan"),
                    "Sinulog",
                    "easy"
                ),
                Question(
                    "The Pahiyas Festival is celebrated in which province?",
                    listOf("Laguna", "Quezon", "Pampanga"),
                    "Quezon",
                    "easy"
                ),
                Question(
                    "Which landmark is found in Intramuros?",
                    listOf("Rizal Monument", "San Agustin Church", "Mayon Volcano"),
                    "San Agustin Church",
                    "easy"
                ),
                Question(
                    "Which mountain is considered the highest in the Philippines?",
                    listOf("Mt. Apo", "Mt. Pulag", "Mt. Banahaw"),
                    "Mt. Apo",
                    "easy"
                ),
                Question(
                    "Where is the Banaue Rice Terraces located?",
                    listOf("Benguet", "Ifugao", "Bohol"),
                    "Ifugao",
                    "easy"
                ),
                Question(
                    "What province is known for its giant lantern festival?",
                    listOf("Pampanga", "Tarlac", "Zambales"),
                    "Pampanga",
                    "easy"
                ),
                Question(
                    "What’s the main dance of Sinulog?",
                    listOf("Two-steps forward, one-step back", "Wave", "Skip"),
                    "Two-steps forward, one-step back",
                    "easy"
                ),
                Question(
                    "Which city is known as the ‘City of Pines’?",
                    listOf("Davao", "Tagaytay", "Baguio"),
                    "Baguio",
                    "easy"
                ),
                Question(
                    "The Kadayawan Festival is celebrated in?",
                    listOf("Davao", "Manila", "Cebu"),
                    "Davao",
                    "easy"
                ),
                Question(
                    "The Panagbenga Festival is a celebration of?",
                    listOf("Flowers", "Crops", "Lights"),
                    "Flowers",
                    "easy"
                )
            )

            3 -> listOf(
                Question(
                    "Who is considered the national hero of the Philippines?",
                    listOf("Andres Bonifacio", "Jose Rizal", "Lapu-Lapu"),
                    "Jose Rizal",
                    "medium"
                ),
                Question(
                    "In what year was the Declaration of Philippine Independence proclaimed?",
                    listOf("1898", "1901", "1946"),
                    "1898",
                    "medium"
                ),
                Question(
                    "Who led the Katipunan movement?",
                    listOf("Jose Rizal", "Andres Bonifacio", "Antonio Luna"),
                    "Andres Bonifacio",
                    "medium"
                ),
                Question(
                    "What was the name of the ship that brought Rizal to Dapitan?",
                    listOf("San Juan", "Cebu", "España"),
                    "Cebu",
                    "medium"
                ),
                Question(
                    "Which Philippine hero is known as the ‘Brains of the Revolution’?",
                    listOf("Apolinario Mabini", "Jose Rizal", "Manuel Quezon"),
                    "Apolinario Mabini",
                    "medium"
                ),
                Question(
                    "Where was Jose Rizal executed?",
                    listOf("Fort Santiago", "Luneta Park", "Cavite"),
                    "Luneta Park",
                    "medium"
                ),
                Question(
                    "Which battle marked the first victory of Filipino forces against the Spaniards?",
                    listOf("Battle of Mactan", "Battle of Balangiga", "Battle of Manila Bay"),
                    "Battle of Mactan",
                    "medium"
                ),
                Question(
                    "Who declared Philippine Independence on June 12, 1898?",
                    listOf("Andres Bonifacio", "Jose Rizal", "Emilio Aguinaldo"),
                    "Emilio Aguinaldo",
                    "medium"
                ),
                Question(
                    "Which Filipino general was known as the 'Fiery General'?",
                    listOf("Antonio Luna", "Gregorio del Pilar", "Macario Sakay"),
                    "Antonio Luna",
                    "medium"
                ),
                Question(
                    "Who was the youngest Filipino general in the revolution?",
                    listOf("Gregorio del Pilar", "Antonio Luna", "Apolinario Mabini"),
                    "Gregorio del Pilar",
                    "medium"
                )
            )

            4 -> listOf(
                Question(
                    "Which region is Metro Manila located in?",
                    listOf("Region IV-A", "NCR", "Region III"),
                    "NCR",
                    "medium"
                ),
                Question(
                    "What is the longest river in the Philippines?",
                    listOf("Cagayan River", "Pasig River", "Agusan River"),
                    "Cagayan River",
                    "medium"
                ),
                Question(
                    "Which island is known for its Chocolate Hills?",
                    listOf("Bohol", "Leyte", "Samar"),
                    "Bohol",
                    "medium"
                ),
                Question(
                    "The Taal Volcano is located in which province?",
                    listOf("Batangas", "Laguna", "Quezon"),
                    "Batangas",
                    "medium"
                ),
                Question(
                    "Which city is dubbed as the 'Walled City'?",
                    listOf("Intramuros", "Vigan", "Cebu"),
                    "Intramuros",
                    "medium"
                ),
                Question(
                    "What is the smallest province in the Philippines?",
                    listOf("Batanes", "Marinduque", "Biliran"),
                    "Batanes",
                    "medium"
                ),
                Question(
                    "Which body of water lies to the west of the Philippines?",
                    listOf("West Philippine Sea", "Pacific Ocean", "South China Sea"),
                    "West Philippine Sea",
                    "medium"
                ),
                Question(
                    "Which island group is Palawan part of?",
                    listOf("Visayas", "Luzon", "Mindoro"),
                    "Luzon",
                    "medium"
                ),
                Question(
                    "Where is Mount Mayon located?",
                    listOf("Albay", "Sorsogon", "Camarines Sur"),
                    "Albay",
                    "medium"
                ),
                Question(
                    "Which lake is the largest in the Philippines?",
                    listOf("Laguna de Bay", "Taal Lake", "Lanao Lake"),
                    "Laguna de Bay",
                    "medium"
                )
            )

            5 -> listOf(
                Question(
                    "What is the national tree of the Philippines?",
                    listOf("Narra", "Mahogany", "Acacia"),
                    "Narra",
                    "hard"
                ),
                Question(
                    "What is the national fish?",
                    listOf("Bangus", "Tilapia", "Galunggong"),
                    "Bangus",
                    "hard"
                ),
                Question(
                    "Who composed the Philippine national anthem?",
                    listOf("Julian Felipe", "Jose Palma", "Antonio Luna"),
                    "Julian Felipe",
                    "hard"
                ),
                Question(
                    "What is the national fruit?",
                    listOf("Mango", "Durian", "Banana"),
                    "Mango",
                    "hard"
                ),
                Question(
                    "Who designed the Philippine flag?",
                    listOf("Emilio Aguinaldo", "Marcela Agoncillo", "Andres Bonifacio"),
                    "Emilio Aguinaldo",
                    "hard"
                ),
                Question(
                    "What is the national leaf?",
                    listOf("Anahaw", "Banana", "Talisay"),
                    "Anahaw",
                    "hard"
                ),
                Question(
                    "Who wrote the lyrics of Lupang Hinirang?",
                    listOf("Julian Felipe", "Jose Palma", "Francisco Balagtas"),
                    "Jose Palma",
                    "hard"
                ),
                Question(
                    "Which hero is known for his bravery in Tirad Pass?",
                    listOf("Gregorio del Pilar", "Antonio Luna", "Macario Sakay"),
                    "Gregorio del Pilar",
                    "hard"
                ),
                Question(
                    "What is the national gem?",
                    listOf("South Sea Pearl", "Diamond", "Jade"),
                    "South Sea Pearl",
                    "hard"
                ),
                Question(
                    "What is the national animal of the Philippines?",
                    listOf("Carabao", "Tamaraw", "Philippine Eagle"),
                    "Carabao",
                    "hard"
                )
            )

            6 -> listOf(
                Question(
                    "Who is known as the 'Father of Filipino Literature'?",
                    listOf("Francisco Balagtas", "Jose Rizal", "Lope K. Santos"),
                    "Francisco Balagtas",
                    "hard"
                ),
                Question(
                    "What Filipino poem starts with 'Kay sakit pala ng umibig ng tunay'?",
                    listOf("Florante at Laura", "Sa Ugoy ng Duyan", "Bituing Marikit"),
                    "Florante at Laura",
                    "hard"
                ),
                Question(
                    "What is the Filipino word for 'freedom'?",
                    listOf("Kalayaan", "Kapayapaan", "Katarungan"),
                    "Kalayaan",
                    "hard"
                ),
                Question(
                    "What alphabet replaced the Alibata?",
                    listOf("Abakada", "Baybayin", "Latin Alphabet"),
                    "Abakada",
                    "hard"
                ),
                Question(
                    "Who popularized Balagtasan?",
                    listOf("Jose Corazon de Jesus", "Francisco Balagtas", "Julian Cruz Balmaceda"),
                    "Jose Corazon de Jesus",
                    "hard"
                ),
                Question(
                    "Which national artist wrote 'Mga Ibong Mandaragit'?",
                    listOf("Amado V. Hernandez", "Nick Joaquin", "Carlos P. Romulo"),
                    "Amado V. Hernandez",
                    "hard"
                ),
                Question(
                    "Which word means 'hope' in Filipino?",
                    listOf("Pag-asa", "Ligaya", "Tagumpay"),
                    "Pag-asa",
                    "hard"
                ),
                Question(
                    "What is the term for Filipino poetic debate?",
                    listOf("Balagtasan", "Karagatan", "Dalit"),
                    "Balagtasan",
                    "hard"
                ),
                Question(
                    "Which dialect is widely spoken in Visayas?",
                    listOf("Cebuano", "Ilocano", "Kapampangan"),
                    "Cebuano",
                    "hard"
                ),
                Question(
                    "What is the Filipino term for national anthem?",
                    listOf("Pambansang Awit", "Pambansang Watawat", "Bayaning Awit"),
                    "Pambansang Awit",
                    "hard"
                )
            )

            7 -> listOf(
                Question(
                    "Who was the first President of the Third Republic?",
                    listOf("Manuel Roxas", "Elpidio Quirino", "Sergio Osmeña"),
                    "Manuel Roxas",
                    "hard"
                ),
                Question(
                    "How many senators are there in the Philippine Senate?",
                    listOf("24", "12", "20"),
                    "24",
                    "hard"
                ),
                Question(
                    "What is the highest court in the Philippines?",
                    listOf("Supreme Court", "Court of Appeals", "Sandiganbayan"),
                    "Supreme Court",
                    "hard"
                ),
                Question(
                    "What branch of government enforces laws?",
                    listOf("Executive", "Judicial", "Legislative"),
                    "Executive",
                    "hard"
                ),
                Question(
                    "Which agency manages elections in the Philippines?",
                    listOf("COMELEC", "CHED", "DOJ"),
                    "COMELEC",
                    "hard"
                ),
                Question(
                    "Who was president during EDSA People Power?",
                    listOf("Ferdinand Marcos", "Corazon Aquino", "Fidel Ramos"),
                    "Corazon Aquino",
                    "hard"
                ),
                Question(
                    "What does LGU stand for?",
                    listOf(
                        "Local Government Unit",
                        "Liberal Government Union",
                        "Legal Government Unit"
                    ),
                    "Local Government Unit",
                    "hard"
                ),
                Question(
                    "Which government body creates laws?",
                    listOf("Congress", "Judiciary", "Executive"),
                    "Congress",
                    "hard"
                ),
                Question(
                    "What is the Philippine constitution called?",
                    listOf("1987 Constitution", "Republic Constitution", "Charter of Freedom"),
                    "1987 Constitution",
                    "hard"
                ),
                Question(
                    "Who is the current presiding officer of the Senate?",
                    listOf("Senate President", "Speaker", "Chief Justice"),
                    "Senate President",
                    "hard"
                )
            )

            8 -> listOf(
                Question(
                    "Which actress starred in 'Hello, Love, Goodbye'?",
                    listOf("Kathryn Bernardo", "Liza Soberano", "Nadine Lustre"),
                    "Kathryn Bernardo",
                    "very hard"
                ),
                Question(
                    "Which band performed 'Narda'?",
                    listOf("Kamikazee", "Parokya ni Edgar", "Eraserheads"),
                    "Kamikazee",
                    "very hard"
                ),
                Question(
                    "Who is known as 'Asia’s Songbird'?",
                    listOf("Regine Velasquez", "Sarah Geronimo", "Lea Salonga"),
                    "Regine Velasquez",
                    "very hard"
                ),
                Question(
                    "Which TV show popularized 'Eat Bulaga!'?",
                    listOf("GMA", "ABS-CBN", "TV5"),
                    "GMA",
                    "very hard"
                ),
                Question(
                    "Who played 'Darna' in 2023?",
                    listOf("Jane de Leon", "Angel Locsin", "Marian Rivera"),
                    "Jane de Leon",
                    "very hard"
                ),
                Question(
                    "Who won Miss Universe 2018?",
                    listOf("Catriona Gray", "Pia Wurtzbach", "Megan Young"),
                    "Catriona Gray",
                    "very hard"
                ),
                Question(
                    "What is the Filipino term for 'meme'?",
                    listOf("Pabebe", "Hugot", "Memes"),
                    "Memes",
                    "very hard"
                ),
                Question(
                    "What viral Filipino dance became a TikTok trend in 2022?",
                    listOf("Ting Ting Tang Tang", "Otso Otso", "Spaghetti Song"),
                    "Ting Ting Tang Tang",
                    "very hard"
                ),
                Question(
                    "Which Filipino artist is known for 'Buwan'?",
                    listOf("Juan Karlos", "Ben&Ben", "IV of Spades"),
                    "Juan Karlos",
                    "very hard"
                ),
                Question(
                    "Which YouTube personality created 'Cong TV'?",
                    listOf("Lincoln Velasquez", "Wil Dasovich", "Ranz Kyle"),
                    "Lincoln Velasquez",
                    "very hard"
                )
            )

            9 -> listOf(
                Question(
                    "Which province is home to the Butanding (whale shark)?",
                    listOf("Sorsogon", "Cebu", "Donsol"),
                    "Donsol",
                    "very hard"
                ),
                Question(
                    "What is the old name of Quezon City?",
                    listOf("Balintawak", "Diliman", "Novaliches"),
                    "Balintawak",
                    "very hard"
                ),
                Question(
                    "Which Philippine lake is shaped like a crocodile?",
                    listOf("Lake Danao", "Taal Lake", "Lanao Lake"),
                    "Lake Danao",
                    "very hard"
                ),
                Question(
                    "Which island is shaped like a snake?",
                    listOf("Snake Island", "Apo Island", "Camiguin"),
                    "Snake Island",
                    "very hard"
                ),
                Question(
                    "Which town in Ilocos is famous for hand-woven blankets?",
                    listOf("Vigan", "Paoay", "Bangar"),
                    "Bangar",
                    "very hard"
                ),
                Question(
                    "Which province speaks the Yakan language?",
                    listOf("Basilan", "Tawi-Tawi", "Sulu"),
                    "Basilan",
                    "very hard"
                ),
                Question(
                    "Which rare animal is endemic to Mindoro?",
                    listOf("Tamaraw", "Carabao", "Philippine Deer"),
                    "Tamaraw",
                    "very hard"
                ),
                Question(
                    "What is the traditional Filipino tattoo called?",
                    listOf("Batok", "Alibata", "Kambal"),
                    "Batok",
                    "very hard"
                ),
                Question(
                    "Which mountain range is in Northern Luzon?",
                    listOf("Cordillera", "Sierra Madre", "Zambales"),
                    "Cordillera",
                    "very hard"
                ),
                Question(
                    "What is the oldest city in the Philippines?",
                    listOf("Cebu", "Vigan", "Iloilo"),
                    "Cebu",
                    "very hard"
                )
            )

            10 -> listOf(
                Question(
                    "What is the rarest dialect spoken in the Philippines?",
                    listOf("Inagtâ Isarog", "Ivatan", "Itneg"),
                    "Inagtâ Isarog",
                    "extreme"
                ),
                Question(
                    "What is the native script of pre-colonial Filipinos?",
                    listOf("Baybayin", "Abakada", "Sanskrit"),
                    "Baybayin",
                    "extreme"
                ),
                Question(
                    "Which ancient boat was used by Filipinos?",
                    listOf("Balangay", "Bangka", "Bangkaan"),
                    "Balangay",
                    "extreme"
                ),
                Question(
                    "Where is the Tabon Man fossil found?",
                    listOf("Palawan", "Davao", "Zamboanga"),
                    "Palawan",
                    "extreme"
                ),
                Question(
                    "What is the estimated age of Tabon Man?",
                    listOf("22,000 years", "16,000 years", "10,000 years"),
                    "22,000 years",
                    "extreme"
                ),
                Question(
                    "What was the first written code in the Philippines?",
                    listOf("Code of Kalantiaw", "Katipunan Code", "Code of Mactan"),
                    "Code of Kalantiaw",
                    "extreme"
                ),
                Question(
                    "Which tribe practices fire-mummification?",
                    listOf("Ibaloi", "Ifugao", "Kalinga"),
                    "Ibaloi",
                    "extreme"
                ),
                Question(
                    "Which island has the most diverse languages?",
                    listOf("Luzon", "Mindanao", "Palawan"),
                    "Mindanao",
                    "extreme"
                ),
                Question(
                    "What is the longest recorded epic in the Philippines?",
                    listOf("Biag ni Lam-ang", "Hudhud", "Darangen"),
                    "Darangen",
                    "extreme"
                ),
                Question(
                    "Which Filipino deity was the god of war?",
                    listOf("Apolaki", "Bathala", "Mayari"),
                    "Apolaki",
                    "extreme"
                )
            )

            else -> listOf(
                Question(
                    "No questions available for this level.",
                    listOf("-", "-", "-"),
                    "-",
                    "unknown"
                )
            )
        }
    }

    fun getLastChanceQuestion(): Question {
        return Question(
            "First female president of the Philippines?",
            listOf("Cory Aquino", "Gloria Macapagal-Arroyo", "Imelda Marcos"),
            "Cory Aquino",
            "very_hard"
        )
    }
}
