package com.example.quizandhistorydashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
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

class Cleanup : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CleanupScreen()
            }
        }
    }
}

@Composable
fun CleanupScreen(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context).inflate(R.layout.activity_cleanup, null, false)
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
                intent.putExtra("FROM_ACTIVITY", Cleanup::class.java.name)
                context.startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
            }

            navFaqs?.setOnClickListener {
                val intent = Intent(context, FaqsActivity::class.java)
                intent.putExtra("FROM_ACTIVITY", Cleanup::class.java.name)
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

            val cleanup1btn = view.findViewById<Button>(R.id.btnCleanup1)
            cleanup1btn?.setOnClickListener {
                val intent = Intent(context, cleanup1::class.java)
                context.startActivity(intent)
            }
            val cleanup2btn = view.findViewById<Button>(R.id.btnCleanup2)
            cleanup2btn?.setOnClickListener {
                val intent = Intent(context, cleanup2::class.java)
                context.startActivity(intent)
            }
            val cleanup3btn = view.findViewById<Button>(R.id.btnCleanup3)
            cleanup3btn?.setOnClickListener {
                val intent = Intent(context, cleanup3::class.java)
                context.startActivity(intent)
            }
            val cleanup4btn = view.findViewById<Button>(R.id.btnCleanup4)
            cleanup4btn?.setOnClickListener {
                val intent = Intent(context, cleanup4::class.java)
                context.startActivity(intent)
            }
            val cleanup5btn = view.findViewById<Button>(R.id.btnCleanup5)
            cleanup5btn?.setOnClickListener {
                val intent = Intent(context, cleanup5::class.java)
                context.startActivity(intent)
            }
            val cleanup6btn = view.findViewById<Button>(R.id.btnCleanup6)
            cleanup6btn?.setOnClickListener {
                val intent = Intent(context, cleanup6::class.java)
                context.startActivity(intent)
            }
            val cleanup7btn = view.findViewById<Button>(R.id.btnCleanup7)
            cleanup7btn?.setOnClickListener {
                val intent = Intent(context, cleanup7::class.java)
                context.startActivity(intent)
            }
            val cleanup8btn = view.findViewById<Button>(R.id.btnCleanup8)
            cleanup8btn?.setOnClickListener {
                val intent = Intent(context, cleanup8::class.java)
                context.startActivity(intent)
            }
            val cleanup9btn = view.findViewById<Button>(R.id.btnCleanup9)
            cleanup9btn?.setOnClickListener {
                val intent = Intent(context, cleanup9::class.java)
                context.startActivity(intent)
            }
            val cleanup110btn = view.findViewById<Button>(R.id.btnCleanup11)
            cleanup110btn?.setOnClickListener {
                val intent = Intent(context, cleanup11::class.java)
                context.startActivity(intent)
            }
            val cleanup11btn = view.findViewById<Button>(R.id.btnCleanup11)
            cleanup11btn?.setOnClickListener {
                val intent = Intent(context, cleanup11::class.java)
                context.startActivity(intent)
            }
            val bottomNavView = view.findViewById<BottomNavigationView>(R.id.bottomNav)
            bottomNavView.selectedItemId = R.id.nav_cleanup

            bottomNavView?.setOnItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.nav_badges -> {
                        val intent = Intent(context, Badges::class.java)
                        context.startActivity(intent)
                        (context as? Activity)?.finish()
                        true
                    }
                    R.id.nav_cleanup -> {
                        true // Do nothing, already on this screen
                    }
                    R.id.nav_button_quizandgames -> {
                        val intent = Intent(context, QuizandGames::class.java)
                        context.startActivity(intent)
                        (context as? Activity)?.finish()
                        true
                    }
                    R.id.nav_leaderboard -> {
                        val intent = Intent(context, Leaderboard::class.java)
                        context.startActivity(intent)
                        (context as? Activity)?.finish()
                        true
                    }
                    else -> false
                }
            }
            view
        },
    )
}

@Preview(showBackground = true)
@Composable
fun CleanupPreview() {
    MaterialTheme {
        CleanupScreen()
    }
}
