package com.android.gpstest.map

import org.junit.Assert.assertEquals
import org.junit.Test
import org.osmdroid.util.MapTileIndex

class SelfHostedSatelliteTileSourceTest {
    private val source = SelfHostedSatelliteTileSource()

    @Test
    fun usesXyzOrderWithoutFlippingY() {
        assertEquals(
            "https://map.remote-id.cn/wmts/satellite/webmercator/3/2/5.png",
            source.getTileURLString(MapTileIndex.getTileIndex(3, 2, 5))
        )
    }

    @Test
    fun supportsWorldTileAndHighestZoomBoundary() {
        assertEquals(
            "https://map.remote-id.cn/wmts/satellite/webmercator/0/0/0.png",
            source.getTileURLString(MapTileIndex.getTileIndex(0, 0, 0))
        )
        assertEquals(
            "https://map.remote-id.cn/wmts/satellite/webmercator/19/524287/524287.png",
            source.getTileURLString(MapTileIndex.getTileIndex(19, 524287, 524287))
        )
    }
}
