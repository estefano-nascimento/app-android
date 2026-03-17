package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class TileOverlayController implements TileOverlaySink {
    private final TileOverlay tileOverlay;

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTileProvider(TileProvider tileProvider) {
    }

    TileOverlayController(TileOverlay tileOverlay) {
        this.tileOverlay = tileOverlay;
    }

    void remove() {
        this.tileOverlay.remove();
    }

    void clearTileCache() {
        this.tileOverlay.clearTileCache();
    }

    Map<String, Object> getTileOverlayInfo() {
        HashMap map = new HashMap();
        map.put("fadeIn", Boolean.valueOf(this.tileOverlay.getFadeIn()));
        map.put("transparency", Float.valueOf(this.tileOverlay.getTransparency()));
        map.put("id", this.tileOverlay.getId());
        map.put("zIndex", Float.valueOf(this.tileOverlay.getZIndex()));
        map.put("visible", Boolean.valueOf(this.tileOverlay.isVisible()));
        return map;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setFadeIn(boolean z) {
        this.tileOverlay.setFadeIn(z);
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTransparency(float f) {
        this.tileOverlay.setTransparency(f);
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setZIndex(float f) {
        this.tileOverlay.setZIndex(f);
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setVisible(boolean z) {
        this.tileOverlay.setVisible(z);
    }
}
