package com.jarvis.assistant.persona

import java.util.Locale

/**
 * The language Jarvis answers in. French by default: the voice speaks French and the offline recognizer listens in
 * French. In Hindi mode only the listening changes (Google's Hindi recognizer) and the reply stays English; in
 * English mode the reply stays English. Models are told so explicitly, because a request, a remembered note or the
 * screen (Hindi video titles, say) in another language otherwise makes them switch.
 */
object ReplyLanguage {

    /** One line for the model, given with every request. [speechLanguage] is "fr", "en" or "hi" (see Settings). */
    fun instruction(speechLanguage: String): String = when (speechLanguage) {
        "hi" -> "The user may speak Hindi or Hinglish. Understand it, but always answer in English, in Latin letters, " +
            "because your voice speaks English only."
        "en" -> "Always answer in English, even when the request, the screen or earlier messages contain Hindi or another language."
        else -> "Réponds toujours en français, même si la demande, l'écran ou les messages précédents contiennent de l'anglais ou une autre langue."
    }

    /**
     * The language Google's recognizer listens for. English is asked for by name: left unset, the recognizer uses the
     * phone's language, so a phone set to Hindi heard English commands as Hindi.
     */
    fun recognizerTag(speechLanguage: String, phone: Locale = Locale.getDefault()): String = when {
        speechLanguage == "hi" -> "hi-IN"
        speechLanguage == "fr" -> "fr-FR"
        else -> englishTag(phone)
    }

    /** English for the phone's region where that is a common variant (India, UK...), otherwise US English. */
    fun englishTag(phone: Locale = Locale.getDefault()): String = when {
        phone.language == "en" && phone.country.isNotEmpty() -> "en-${phone.country}"
        phone.country == "IN" -> "en-IN"
        else -> "en-US"
    }
}
