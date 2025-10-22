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

class Badges : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BadgeScreen()
            }
        }
    }
}

@Composable
fun BadgeScreen(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            val view = LayoutInflater.from(context).inflate(R.layout.activity_badges, null, false)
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
                intent.putExtra("FROM_ACTIVITY", Badges::class.java.name)
                context.startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
            }

            navFaqs?.setOnClickListener {
                val intent = Intent(context, FaqsActivity::class.java)
                intent.putExtra("FROM_ACTIVITY", Badges::class.java.name)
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

            val EcoStarterBtn = view.findViewById<Button>(R.id.ecostarter)
            EcoStarterBtn?.setOnClickListener {
                val intent = Intent(context, EcoStarter::class.java)
                context.startActivity(intent)
            }
            val EcoHelperBtn = view.findViewById<Button>(R.id.ecohelper)
            EcoHelperBtn?.setOnClickListener {
                val intent = Intent(context, EcoHelper::class.java)
                context.startActivity(intent)
            }
            val EcoChampionBtn = view.findViewById<Button>(R.id.ecochampion)
            EcoChampionBtn?.setOnClickListener {
                val intent = Intent(context, EcoChampion::class.java)
                context.startActivity(intent)
            }
            val EcoLegendBtn = view.findViewById<Button>(R.id.ecolegend)
            EcoLegendBtn?.setOnClickListener {
                val intent = Intent(context, EcoLegend::class.java)
                context.startActivity(intent)
            }
            val bottomNavView = view.findViewById<BottomNavigationView>(R.id.bottomNav)
            bottomNavView.selectedItemId = R.id.nav_badges

            bottomNavView.setOnItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.nav_badges -> {
                        true // Do nothing, already on this screen
                    }
                    R.id.nav_cleanup -> {
                        val intent = Intent(context, Cleanup::class.java)
                        context.startActivity(intent)
                        (context as? Activity)?.finish()
                        true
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
fun BadgesPreview() {
    MaterialTheme {
        BadgeScreen()
    }
}
