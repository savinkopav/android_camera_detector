package com.savinkopav.android_camera_detector

import android.content.Context
import android.hardware.camera2.CameraManager
import android.util.Log

class AndroidCameraDetectorApiImpl(private val applicationContext: Context) : AndroidCameraDetectorApi {

    companion object {

        private const val TAG = "AndroidCameraDetector"
    }

    override fun hasAvailableCamera(): Boolean {
        Log.d(TAG, "hasAvailableCamera called")

        try {
            val cameraManager = applicationContext.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            return cameraManager.cameraIdList.isNotEmpty()
        } catch (e: Exception) {
            throw CameraServiceException("CameraServiceIsUnavailable")
        }
    }
}