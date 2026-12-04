package com.android.gpstest.map

import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase
import org.osmdroid.util.MapTileIndex

internal class SelfHostedSatelliteTileSource : OnlineTileSourceBase(
    "SelfHostedSatellite",
    0,
    19,
    256,
    ".png",
    arrayOf("https://map.remote-id.cn/wmts/satellite/webmercator/")
) {
    override fun getTileURLString(pMapTileIndex: Long): String {
        return baseUrl +
            MapTileIndex.getZoom(pMapTileIndex) + "/" +
            MapTileIndex.getX(pMapTileIndex) + "/" +
            MapTileIndex.getY(pMapTileIndex) + mImageFilenameEnding
    }
}
