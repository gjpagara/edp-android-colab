package com.example.lab_activity_10.domain

data class Message(
    val id: String,
    val sender: String,
    val text: String,
    val createdAt: Long
)
