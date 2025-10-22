package com.example.quizandhistorydashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class QuizandGames : ComponentActivity() {

    companion object {
        var gamesPlayed = 0
        var quizzesDone = 0
        var perfectScores = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MyXmlLayout()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Manually update the view when the activity is resumed
        findViewById<TextView>(R.id.gamesPlayedCounter)?.let {
            it.text = "Games Played: ${Companion.gamesPlayed}/3"
        }
        findViewById<TextView>(R.id.quizzesDoneCounter)?.let {
            it.text = "Quizzes Done: ${Companion.quizzesDone}/3"
        }
        findViewById<CheckBox>(R.id.checkBoxPlayGames)?.isChecked = gamesPlayed >= 3
        findViewById<CheckBox>(R.id.checkBoxFinishQuizzes)?.isChecked = quizzesDone >= 1
        findViewById<CheckBox>(R.id.checkBoxPerfectScores)?.isChecked = perfectScores >= 1
    }
}

@Composable
fun MyXmlLayout(modifier: Modifier = Modifier) {
    AndroidView(
        factory = { context ->
            val view = LayoutInflater.from(context).inflate(R.layout.activity_quizandgames, null, false)
            val drawerLayout = view.findViewById<DrawerLayout>(R.id.drawer_layout)
            val btnMenu = view.findViewById<ImageView>(R.id.btnMenu)
            val navView = view.findViewById<NavigationView>(R.id.nav_view)

            val gamesPlayedCounter = view.findViewById<TextView>(R.id.gamesPlayedCounter)
            val quizzesDoneCounter = view.findViewById<TextView>(R.id.quizzesDoneCounter)

            gamesPlayedCounter.text = "Games Played: ${QuizandGames.gamesPlayed}/3"
            quizzesDoneCounter.text = "Quizzes Done: ${QuizandGames.quizzesDone}/3"

            val checkBoxPlayGames = view.findViewById<CheckBox>(R.id.checkBoxPlayGames)
            val checkBoxFinishQuizzes = view.findViewById<CheckBox>(R.id.checkBoxFinishQuizzes)
            val checkBoxPerfectScores = view.findViewById<CheckBox>(R.id.checkBoxPerfectScores)

            checkBoxPlayGames.isChecked = QuizandGames.gamesPlayed >= 3
            checkBoxFinishQuizzes.isChecked = QuizandGames.quizzesDone >= 1
            checkBoxPerfectScores.isChecked = QuizandGames.perfectScores >= 1


            btnMenu.setOnClickListener {
                drawerLayout.openDrawer(GravityCompat.START)
            }

            val headerView = navView.getHeaderView(0)
            val navAbout = headerView.findViewById<LinearLayout>(R.id.nav_about)
            val navFaqs = headerView.findViewById<LinearLayout>(R.id.nav_faqs)
            val navLogout = headerView.findViewById<LinearLayout>(R.id.nav_logout)

            navAbout?.setOnClickListener {
                val intent = Intent(context, AboutUsActivity::class.java)
                intent.putExtra("FROM_ACTIVITY", QuizandGames::class.java.name)
                context.startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
            }

            navFaqs?.setOnClickListener {
                val intent = Intent(context, FaqsActivity::class.java)
                intent.putExtra("FROM_ACTIVITY", QuizandGames::class.java.name)
                context.startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
            }

            navLogout?.setOnClickListener {
                val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_logout, null)
                val dialog = AlertDialog.Builder(context)
                    .setView(dialogView)
                    .create()

                dialogView.findViewById<Button>(R.id.btn_yes).setOnClickListener {
                    val intent = Intent(context, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    context.startActivity(intent)
                }
                dialogView.findViewById<Button>(R.id.btn_no).setOnClickListener {
                    dialog.dismiss()
                }

                dialog.show()
            }


            val historyBtn = view.findViewById<Button>(R.id.btnHistoryQuiz)
            val natureBtn = view.findViewById<Button>(R.id.btnNatureQuiz)
            val climateBtn = view.findViewById<Button>(R.id.btnClimateQuiz)
            val btnGunkMatch = view.findViewById<ImageButton>(R.id.btnGunkMatch)
            val btnGarboLine = view.findViewById<ImageButton>(R.id.btnGarboLine)
            val btnTrashCrash = view.findViewById<ImageButton>(R.id.btnTrashCrash)

            historyBtn?.setOnClickListener {
                QuizandGames.quizzesDone = if (QuizandGames.quizzesDone >= 3) 0 else QuizandGames.quizzesDone + 1
                quizzesDoneCounter.text = "Quizzes Done: ${QuizandGames.quizzesDone}/3"
                checkBoxFinishQuizzes.isChecked = QuizandGames.quizzesDone >= 1
                val intent = Intent(context, HistoryQuizActivity::class.java)
                context.startActivity(intent)
            }

            natureBtn?.setOnClickListener {
                QuizandGames.quizzesDone = if (QuizandGames.quizzesDone >= 3) 0 else QuizandGames.quizzesDone + 1
                quizzesDoneCounter.text = "Quizzes Done: ${QuizandGames.quizzesDone}/3"
                checkBoxFinishQuizzes.isChecked = QuizandGames.quizzesDone >= 1
                val intent = Intent(context, NatureQuizActivity::class.java)
                context.startActivity(intent)
            }
            climateBtn?.setOnClickListener {
                QuizandGames.quizzesDone = if (QuizandGames.quizzesDone >= 3) 0 else QuizandGames.quizzesDone + 1
                quizzesDoneCounter.text = "Quizzes Done: ${QuizandGames.quizzesDone}/3"
                checkBoxFinishQuizzes.isChecked = QuizandGames.quizzesDone >= 1
                val intent = Intent(context, ClimateQuizActivity::class.java)
                context.startActivity(intent)
            }

            btnGunkMatch?.setOnClickListener {
                QuizandGames.gamesPlayed = if (QuizandGames.gamesPlayed >= 3) 0 else QuizandGames.gamesPlayed + 1
                gamesPlayedCounter.text = "Games Played: ${QuizandGames.gamesPlayed}/3"
                checkBoxPlayGames.isChecked = QuizandGames.gamesPlayed >= 3
                val intent = Intent(context, MemoryGame::class.java)
                context.startActivity(intent)
            }

            btnGarboLine?.setOnClickListener {
                QuizandGames.gamesPlayed = if (QuizandGames.gamesPlayed >= 3) 0 else QuizandGames.gamesPlayed + 1
                gamesPlayedCounter.text = "Games Played: ${QuizandGames.gamesPlayed}/3"
                checkBoxPlayGames.isChecked = QuizandGames.gamesPlayed >= 3
                val intent = Intent(context, SnakeGame::class.java)
                context.startActivity(intent)
            }

            btnTrashCrash?.setOnClickListener {
                QuizandGames.gamesPlayed = if (QuizandGames.gamesPlayed >= 3) 0 else QuizandGames.gamesPlayed + 1
                gamesPlayedCounter.text = "Games Played: ${QuizandGames.gamesPlayed}/3"
                checkBoxPlayGames.isChecked = QuizandGames.gamesPlayed >= 3
                val intent = Intent(context, MatchThree::class.java)
                context.startActivity(intent)
            }

            val bottomNavView = view.findViewById<BottomNavigationView>(R.id.bottomNav)
            bottomNavView.selectedItemId = R.id.nav_button_quizandgames

            bottomNavView?.setOnItemSelectedListener { menuItem ->
                val currentActivity = context as? Activity
                if (currentActivity != null && currentActivity.javaClass != QuizandGames::class.java && menuItem.itemId == R.id.nav_button_quizandgames) {
                    currentActivity.finish()
                } else {
                    val intent = when (menuItem.itemId) {
                        R.id.nav_badges -> Intent(context, Badges::class.java)
                        R.id.nav_cleanup -> Intent(context, Cleanup::class.java)
                        R.id.nav_leaderboard -> Intent(context, Leaderboard::class.java)
                        else -> null
                    }
                    intent?.let {
                        it.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
                        context.startActivity(it)
                    }
                }
                true
            }
            view
        },
        modifier = modifier
    )
}

@Preview(showBackground = true, device = Devices.PIXEL_4)
@Composable
fun DefaultPreview() {
    MaterialTheme {
        MyXmlLayout()
    }
}
