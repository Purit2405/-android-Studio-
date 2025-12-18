package com.purit.a23_purit

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.purit.a23_purit.fragments.ProductListFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction()
            .replace(R.id.container, ProductListFragment())
            .commit()
    }
}
