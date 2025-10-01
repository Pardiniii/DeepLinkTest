package com.example.deeplinktest

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.deeplinktest.databinding.ActivityMainBinding
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val openGovBrButton = binding.openGovBrButton

        openGovBrButton.setOnClickListener {
            val packageName = "br.gov.meugovbr"
            val launcherIntent = packageManager.getLaunchIntentForPackage(packageName)
            if (launcherIntent != null) {
                //se tiver instalado, abre o app
                launcherIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                Log.d("MainActivityaa", "Launch intent: $launcherIntent")
                startActivity(launcherIntent)
            } else {
                try {
                    //se nao estiver instalado, abre a play store
                    val intent =
                        Intent(
                            Intent.ACTION_VIEW,
                            "market://details?id=$packageName".toUri()
                        )
                    intent.setPackage("com.android.vending")
                    startActivity(intent)
                } catch (e: Exception) {
                    //se nao tiver play store abre na web
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        "https://play.google.com/store/apps/details?id=$packageName".toUri()
                    )
                    startActivity(intent)
                }

            }
        }
    }
}