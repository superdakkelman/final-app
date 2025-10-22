package com.example.quizandhistorydashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import java.util.Calendar

class Leaderboard : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                LeaderboardScreen()
            }
        }
    }
}

@Composable
fun LeaderboardScreen(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            val view = LayoutInflater.from(context).inflate(R.layout.activity_leaderboard, null, false)

            // Standard navigation and UI setup
            val drawerLayout = view.findViewById<DrawerLayout>(R.id.drawer_layout)
            val btnMenu = view.findViewById<ImageView>(R.id.btnMenu)
            val navView = view.findViewById<NavigationView>(R.id.nav_view)

            btnMenu.setOnClickListener {
                drawerLayout.openDrawer(GravityCompat.START)
            }

            val headerView = navView.getHeaderView(0)
            val navAbout = headerView.findViewById<LinearLayout>(R.id.nav_about)
            val navFaqs = headerView.findViewById<LinearLayout>(R.id.nav_faqs)
            val navLogout = headerView.findViewById<LinearLayout>(R.id.nav_logout)

            navAbout?.setOnClickListener {
                val intent = Intent(context, AboutUsActivity::class.java)
                context.startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
            }

            navFaqs?.setOnClickListener {
                val intent = Intent(context, FaqsActivity::class.java)
                context.startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
            }

            navLogout?.setOnClickListener {
                val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_logout, null)
                val dialog = AlertDialog.Builder(context).setView(dialogView).create()

                dialogView.findViewById<Button>(R.id.btn_yes).setOnClickListener {
                    val intent = Intent(context, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    context.startActivity(intent)
                }
                dialogView.findViewById<Button>(R.id.btn_no).setOnClickListener { dialog.dismiss() }
                dialog.show()
            }

            val profile1btn = view.findViewById<Button>(R.id.profile1)
            profile1btn.setOnClickListener { context.startActivity(Intent(context, Profile::class.java)) }
            // ... (rest of profile button listeners)

            val bottomNavView = view.findViewById<BottomNavigationView>(R.id.bottomNav)
            bottomNavView.selectedItemId = R.id.nav_leaderboard
            bottomNavView.setOnItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.nav_badges -> {
                        context.startActivity(Intent(context, Badges::class.java))
                        (context as? Activity)?.finish()
                        true
                    }
                    R.id.nav_cleanup -> {
                        context.startActivity(Intent(context, Cleanup::class.java))
                        (context as? Activity)?.finish()
                        true
                    }
                    R.id.nav_button_quizandgames -> {
                        context.startActivity(Intent(context, QuizandGames::class.java))
                        (context as? Activity)?.finish()
                        true
                    }
                    R.id.nav_leaderboard -> true
                    else -> false
                }
            }

            val weeklyButton = view.findViewById<Button>(R.id.weekly_button)
            val monthlyButton = view.findViewById<Button>(R.id.monthly_button)
            val monthlyLeaderboard = view.findViewById<ScrollView>(R.id.leaderboard_scroll_view)
            val weeklyLeaderboard = view.findViewById<ScrollView>(R.id.weekly_leaderboard_scroll_view)

            weeklyButton.setOnClickListener {
                monthlyLeaderboard.visibility = View.GONE
                weeklyLeaderboard.visibility = View.VISIBLE
            }

            monthlyButton.setOnClickListener {
                monthlyLeaderboard.visibility = View.VISIBLE
                weeklyLeaderboard.visibility = View.GONE
            }

            // Crash-proof timer implementation
            val weeklyResetTextView = view.findViewById<TextView>(R.id.weekly_reset_date)
            val monthlyResetTextView = view.findViewById<TextView>(R.id.monthly_reset_date)
            var weeklyTimer: CountDownTimer? = null
            var monthlyTimer: CountDownTimer? = null

            view.addOnAttachStateChangeListener(object : View.OnAttachStateChangeListener {
                override fun onViewAttachedToWindow(v: View) {
                    // Weekly Timer
                    val weeklyCalendar = Calendar.getInstance().apply {
                        set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY)
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                        if (timeInMillis < System.currentTimeMillis()) {
                            add(Calendar.DAY_OF_YEAR, 7)
                        }
                    }
                    val weeklyTimeRemaining = weeklyCalendar.timeInMillis - System.currentTimeMillis()
                    weeklyTimer = object : CountDownTimer(weeklyTimeRemaining, 1000) {
                        override fun onTick(millisUntilFinished: Long) {
                            val days = millisUntilFinished / (1000 * 60 * 60 * 24)
                            val hours = (millisUntilFinished % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60)
                            val minutes = (millisUntilFinished % (1000 * 60 * 60)) / (1000 * 60)
                            val seconds = (millisUntilFinished % (1000 * 60)) / 1000
                            weeklyResetTextView.text = "$days d, $hours h, $minutes m, $seconds s"
                        }

                        override fun onFinish() {
                            weeklyResetTextView.text = "0 d, 0 h, 0 m, 0 s"
                        }
                    }.start()

                    // Monthly Timer
                    val monthlyCalendar = Calendar.getInstance().apply {
                        add(Calendar.MONTH, 1)
                        set(Calendar.DAY_OF_MONTH, 1)
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }
                    val monthlyTimeRemaining = monthlyCalendar.timeInMillis - System.currentTimeMillis()
                    monthlyTimer = object : CountDownTimer(monthlyTimeRemaining, 1000) {
                        override fun onTick(millisUntilFinished: Long) {
                            val days = millisUntilFinished / (1000 * 60 * 60 * 24)
                            val hours = (millisUntilFinished % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60)
                            val minutes = (millisUntilFinished % (1000 * 60 * 60)) / (1000 * 60)
                            val seconds = (millisUntilFinished % (1000 * 60)) / 1000
                            monthlyResetTextView.text = "$days d, $hours h, $minutes m, $seconds s"
                        }

                        override fun onFinish() {
                            monthlyResetTextView.text = "0 d, 0 h, 0 m, 0 s"
                        }
                    }.start()
                }

                override fun onViewDetachedFromWindow(v: View) {
                    weeklyTimer?.cancel()
                    monthlyTimer?.cancel()
                }
            })

            view
        }
    )
}

@Preview(showBackground = true)
@Composable
fun LeaderboardPreview() {
    MaterialTheme {
        LeaderboardScreen()
    }
}
