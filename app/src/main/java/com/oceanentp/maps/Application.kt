package com.oceanentp.maps

import android.app.Application
import org.osmdroid.config.Configuration

class Application : Application(){
    override fun onCreate() {
        super.onCreate()
        Configuration.getInstance().userAgentValue = packageName
    }
}