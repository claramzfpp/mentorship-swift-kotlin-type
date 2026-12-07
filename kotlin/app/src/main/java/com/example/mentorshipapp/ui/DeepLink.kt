package com.example.mentorshipapp.ui

import android.content.Intent
import androidx.navigation3.runtime.NavKey

// Article 4, section 6.2: Navigation 3 does not parse URLs, the app maps myapp://profiles/42 to keys.
// The whole stack is built (list + detail) so Back leads to the list.
fun initialKeys(intent: Intent?): Array<NavKey> {
    val id = intent?.data
        ?.takeIf { it.scheme == "myapp" && it.host == "profiles" }
        ?.lastPathSegment
        ?.takeIf { it.isNotBlank() }
    return if (id != null) arrayOf(ProfileList, ProfileDetail(id)) else arrayOf(ProfileList)
}
