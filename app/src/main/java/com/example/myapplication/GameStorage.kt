package com.example.myapplication

import android.content.Context

object GameStorage {
    private const val PREFS_NAME = "animal_facts_prefs"
    private const val KEY_UNLOCKED = "unlocked_ids"
    private const val KEY_BEST_SCORE = "best_score"

    fun unlockAnimal(context: Context, id: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = getUnlockedIds(context).toMutableSet()
        current.add(id.toString())
        prefs.edit().putStringSet(KEY_UNLOCKED, current).apply()
    }

    fun getUnlockedIds(context: Context): Set<String> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_UNLOCKED, emptySet()) ?: emptySet()
    }

    fun isUnlocked(context: Context, id: Int): Boolean {
        return getUnlockedIds(context).contains(id.toString())
    }

    fun saveBestScore(context: Context, score: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val best = getBestScore(context)
        if (score > best) {
            prefs.edit().putInt(KEY_BEST_SCORE, score).apply()
        }
    }

    fun getBestScore(context: Context): Int {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_BEST_SCORE, 0)
    }
}
