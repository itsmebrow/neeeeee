package com.example.ui.screens

import com.example.data.model.StreamItem
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class PlayerDebugJsonTest {

    @Test
    fun buildPlayerDebugJson_containsAllExpectedFields() {
        val streams = listOf(
            StreamItem(
                quality = "1080p",
                url = "https://cdn.example.com/video_1080.m3u8?token=abc&sig=123",
                size = "1.8 GB",
                cookie = "Referer=https://example.com/;session=xyz"
            ),
            StreamItem(
                quality = "720p",
                url = "https://cdn.example.com/video_720.mp4",
                size = "900 MB",
                cookie = ""
            )
        )

        val jsonText = buildPlayerDebugJson(
            activeUrl = "https://cdn.example.com/video_1080.m3u8?token=abc&sig=123",
            selectedQuality = "1080p",
            exoVideoWidth = 1920,
            exoVideoHeight = 1080,
            streams = streams,
            cookie = "Referer=https://example.com/;session=xyz"
        )

        val obj = JSONObject(jsonText)
        assertEquals("https://cdn.example.com/video_1080.m3u8?token=abc&sig=123", obj.getString("activeUrl"))
        assertEquals("1080p", obj.getString("selectedQuality"))
        assertEquals(1920, obj.getInt("exoVideoWidth"))
        assertEquals(1080, obj.getInt("exoVideoHeight"))
        assertEquals("1920x1080", obj.getString("exoVideoSize"))
        assertEquals("Referer=https://example.com/;session=xyz", obj.getString("cookie"))

        val streamsJson = obj.getJSONArray("streams")
        assertEquals(2, streamsJson.length())
        assertEquals("1080p", streamsJson.getJSONObject(0).getString("quality"))
        assertEquals("https://cdn.example.com/video_1080.m3u8?token=abc&sig=123", streamsJson.getJSONObject(0).getString("url"))
        assertEquals("1.8 GB", streamsJson.getJSONObject(0).getString("size"))
        assertEquals("Referer=https://example.com/;session=xyz", streamsJson.getJSONObject(0).getString("cookie"))
        assertEquals("720p", streamsJson.getJSONObject(1).getString("quality"))
        assertEquals("", streamsJson.getJSONObject(1).getString("cookie"))
    }
}
