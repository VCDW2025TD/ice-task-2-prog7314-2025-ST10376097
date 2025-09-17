package com.example.memestreamapp_icetask2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        BiometricUtil.showBiometricPrompt(
            this,
            onSuccess = { Toast.makeText(this, "Biometric success!", Toast.LENGTH_SHORT).show() },
            onFailure = { msg -> Toast.makeText(this, msg, Toast.LENGTH_SHORT).show() }
        )

        findViewById<Button>(R.id.btnSignOut).setOnClickListener {
            signOut()
        }
    }

    private fun signOut() {
        auth.signOut()
        PreferenceUtil.setBiometricEnabled(this, false)

        val googleSignInClient = GoogleSignIn.getClient(
            this,
            GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build()
        )

        googleSignInClient.signOut().addOnCompleteListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
