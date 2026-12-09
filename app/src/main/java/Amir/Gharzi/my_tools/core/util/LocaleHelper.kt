// 1.20
// ═══════════════════════════════════
// SECTION: App Locale Helper
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.util

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/**
 * Forces the app language independently from the phone language.
 * Default language is Persian (fa). Latin digits are kept until step 2.3.
 */
object LocaleHelper {

    // ───────── Constants ─────────
    const val LANG_FA = "fa"
    const val LANG_EN = "en"
    private const val PREFS_NAME = "app_locale_prefs"
    private const val KEY_LANGUAGE = "language"
    private const val TAG_FA_LATIN_DIGITS = "fa-u-nu-latn"

    // ───────── Saved language ─────────
    fun getSavedLanguage(context: Context): String {
        val value = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LANGUAGE, LANG_FA)
        return if (value == LANG_EN) LANG_EN else LANG_FA
    }

    fun saveLanguage(context: Context, language: String) {
        val safe = if (language == LANG_EN) LANG_EN else LANG_FA
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LANGUAGE, safe)
            .apply()
    }

    // ········ Context wrapping ········
    /** Wraps the base context of an Activity with the saved language. */
    fun wrap(base: Context): Context {
        val language = getSavedLanguage(base)
        Locale.setDefault(localeFor(language))
        return localizedContext(base, language)
    }

    /** Returns a context whose resources use [language]; no global side effects. */
    fun localizedContext(base: Context, language: String): Context {
        val config = Configuration(base.resources.configuration)
        config.setLocale(localeFor(language))
        // The app layout is always left-to-right (no RTL support)
        config.setLayoutDirection(Locale.ENGLISH)
        return base.createConfigurationContext(config)
    }

    private fun localeFor(language: String): Locale {
        return if (language == LANG_EN) Locale.ENGLISH else Locale.forLanguageTag(TAG_FA_LATIN_DIGITS)
    }
}
