package org.example.todoapp.domain.model

import kotlin.js.Date

actual fun currentTimeMillis(): Long = Date.now().toLong()
