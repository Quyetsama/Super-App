package com.quyetsama.testfluttermodule

// MyApplication.kt
import android.app.Application
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineCache
import io.flutter.embedding.engine.dart.DartExecutor

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // 1. Tạo FlutterEngine đầu tiên (Ví dụ cho màn hình chính)
        val engineMain = FlutterEngine(this)
        engineMain.navigationChannel.setInitialRoute("/") // Set route mặc định
        engineMain.dartExecutor.executeDartEntrypoint(
            DartExecutor.DartEntrypoint.createDefault()
        )
        // Cache lại với ID "main_engine"
        FlutterEngineCache.getInstance().put("main_engine", engineMain)

        // 2. Tạo FlutterEngine thứ hai (Nếu muốn màn hình Setting mở tức thì)
        val engineSettings = FlutterEngine(this)
        engineSettings.navigationChannel.setInitialRoute("/settings")
        engineSettings.dartExecutor.executeDartEntrypoint(
            DartExecutor.DartEntrypoint.createDefault()
        )
        // Cache lại với ID "settings_engine"
        FlutterEngineCache.getInstance().put("settings_engine", engineSettings)
    }
}