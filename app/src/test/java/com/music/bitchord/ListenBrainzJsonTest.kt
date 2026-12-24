package com.music.bitchord

import com.music.bitchord.data.scrobbling.ListenBrainzManager
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Test

class ListenBrainzJsonTest {

    private fun roundTrip(value: String): String {
        val parsed = Json.parseToJsonElement("""{"track":"${ListenBrainzManager.escapeJson(value)}"}""").jsonObject
        return parsed.getValue("track").jsonPrimitive.content
    }

    @Test
    fun `control characters survive JSON escaping`() {
        val value = "line1\rline2\tTabbed\\path\"quoted\"\u0001"
        assertEquals(value, roundTrip(value))
    }

    @Test
    fun `client label is sent as media_player and submission_client`() {
        val metadata = ListenBrainzManager.trackMetadata(
            artist = "Artist",
            track = "Track",
            album = null,
            durationMs = 180_000,
            extra = "",
            clientLabel = "BitChord Fork",
        )
        val info = Json.parseToJsonElement("{$metadata}").jsonObject
            .getValue("track_metadata").jsonObject
            .getValue("additional_info").jsonObject
        assertEquals("BitChord Fork", info.getValue("media_player").jsonPrimitive.content)
        assertEquals("BitChord Fork", info.getValue("submission_client").jsonPrimitive.content)
    }

    @Test
    fun `blank client label falls back to BitChord`() {
        val metadata = ListenBrainzManager.trackMetadata("Artist", "Track", null, 0, "", "  ")
        val info = Json.parseToJsonElement("{$metadata}").jsonObject
            .getValue("track_metadata").jsonObject
            .getValue("additional_info").jsonObject
        assertEquals("BitChord", info.getValue("media_player").jsonPrimitive.content)
        assertEquals("BitChord", info.getValue("submission_client").jsonPrimitive.content)
    }

    @Test
    fun `newlines and unicode survive JSON escaping`() {
        val value = "First\nSecond — 日本語"
        assertEquals(value, roundTrip(value))
    }
}
