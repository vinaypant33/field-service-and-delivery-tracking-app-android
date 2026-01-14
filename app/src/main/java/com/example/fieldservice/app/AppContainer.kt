// NOT BUILT LOCALLY (see settings.gradle.kts)
package com.example.fieldservice.app

import android.content.Context

/** Manual dependency wiring. Filled in as the data, sync and location layers are added. */
class AppContainer(val context: Context) {
    /** Signed-in driver; a real app takes this from the login session. */
    val driverId: String = "driver-1"
}
