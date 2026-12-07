package com.savinkopav.android_camera_detector

import io.flutter.embedding.engine.plugins.FlutterPlugin

/** AndroidCameraDetectorPlugin */
class AndroidCameraDetectorPlugin : FlutterPlugin {

  override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
    AndroidCameraDetectorApi.setUp(
      binding.binaryMessenger,
      AndroidCameraDetectorApiImpl(binding.applicationContext)
    )
  }

  override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
    AndroidCameraDetectorApi.setUp(binding.binaryMessenger, null)
  }
}
