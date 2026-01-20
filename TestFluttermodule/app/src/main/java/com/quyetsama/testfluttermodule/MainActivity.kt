package com.quyetsama.testfluttermodule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.quyetsama.testfluttermodule.ui.theme.TestFlutterModuleTheme
import io.flutter.embedding.android.FlutterActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestFlutterModuleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Column {
                            MyButton(
                                "Main Flutter Screen", onClick = {
                                    // SỬ DỤNG CACHED ENGINE ĐÃ TẠO Ở MYAPPLICATION
                                    startActivity(
                                        FlutterActivity.withCachedEngine("main_engine")
                                            .build(this@MainActivity)
                                    )
                                })
                            MyButton(
                                "Settings Flutter Screen", onClick = {
                                    startActivity(
                                        FlutterActivity.withCachedEngine("settings_engine")
                                            .build(this@MainActivity)
                                    )
                                })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MyButton(text: String, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text)
    }
}