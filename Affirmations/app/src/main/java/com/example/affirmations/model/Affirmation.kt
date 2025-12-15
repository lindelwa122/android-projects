package com.example.affirmations.model

import androidx.annotation.StringRes

data class Affirmation(
    @StringRes val affirmationResourceId: Int,
    @StringRes val authorResourceId: Int
)
