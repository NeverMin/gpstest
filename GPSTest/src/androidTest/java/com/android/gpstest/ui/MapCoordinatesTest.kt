package com.android.gpstest.ui

import android.content.Context
import android.content.res.Configuration
import android.location.Location
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Locale

@RunWith(AndroidJUnit4::class)
class MapCoordinatesTest {
    private val context = ApplicationProvider.getApplicationContext<Context>()
        .createConfigurationContext(Configuration().apply { setLocale(Locale.US) })

    @Test
    fun formatsSignedWgs84Coordinates() {
        val location = Location("test").apply {
            latitude = 28.384738512345678
            longitude = -0.0000000123456789
            altitude = 123.46
        }
        val (summary, coordinates) = formatMapCoordinates(context, location, 135).lines()
        assertEquals("123.5 m 135°", summary)
        val (latitude, longitude) = coordinates.removePrefix("Lat: ").split("° Long: ")
        assertEquals(location.latitude, latitude.toDouble(), 0.0)
        assertEquals("-0.0000000123456789°", longitude)
    }

    @Test
    fun displaysCoordinatesAtZero() {
        val location = Location("test")
        assertEquals(
            "0°\nLat: 0° Long: 0°",
            formatMapCoordinates(context, location, 0)
        )
    }

    @Test
    fun displaysAltitudeWhileHeadingIsUnavailable() {
        val location = Location("test").apply { altitude = 0.0 }
        assertEquals(
            "0.0 m\nLat: 0° Long: 0°",
            formatMapCoordinates(context, location, null)
        )
    }

    @Test
    fun omitsSummaryWhenNeitherAltitudeNorHeadingIsAvailable() {
        assertEquals("Lat: 0° Long: 0°", formatMapCoordinates(context, Location("test"), null))
    }
}
