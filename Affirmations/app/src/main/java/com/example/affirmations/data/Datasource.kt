package com.example.affirmations.data

import com.example.affirmations.model.Affirmation
import com.example.affirmations.R

class Datasource() {
    fun loadAffirmations(): List<Affirmation> {
        return listOf<Affirmation>(
            Affirmation(
                affirmationResourceId = R.string.affirmation1,
                authorResourceId = R.string.author1
            ),
            Affirmation(
                affirmationResourceId = R.string.affirmation2,
                authorResourceId = R.string.author2
            ),
            Affirmation(
                affirmationResourceId = R.string.affirmation3,
                authorResourceId = R.string.author3
            )
        )
    }
}