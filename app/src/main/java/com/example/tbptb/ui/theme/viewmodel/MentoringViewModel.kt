package com.example.tbptb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import com.example.tbptb.model.MentoringSession

class MentoringViewModel : ViewModel() {
    val sessions = mutableStateListOf<MentoringSession>()

    fun addSession(session: MentoringSession) {
        sessions.add(session)
    }
}