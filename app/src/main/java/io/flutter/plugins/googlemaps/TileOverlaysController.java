package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.GoogleMap;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class TileOverlaysController {
    private GoogleMap googleMap;
    private final MethodChannel methodChannel;
    private final Map<String, TileOverlayController> tileOverlayIdToController = new HashMap();

    TileOverlaysController(MethodChannel methodChannel) {
        this.methodChannel = methodChannel;
    }

    void addTileOverlays(List<Map<String, ?>> list) {
        if (list == null) {
            return;
        }
        Iterator<Map<String, ?>> it = list.iterator();
        while (it.hasNext()) {
            addTileOverlay(it.next());
        }
    }

    void changeTileOverlays(List<Map<String, ?>> list) {
        if (list == null) {
            return;
        }
        Iterator<Map<String, ?>> it = list.iterator();
        while (it.hasNext()) {
            changeTileOverlay(it.next());
        }
    }

    void removeTileOverlays(List<String> list) {
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str != null) {
                removeTileOverlay(str);
            }
        }
    }

    void clearTileCache(String str) {
        TileOverlayController tileOverlayController;
        if (str == null || (tileOverlayController = this.tileOverlayIdToController.get(str)) == null) {
            return;
        }
        tileOverlayController.clearTileCache();
    }

    Map<String, Object> getTileOverlayInfo(String str) {
        TileOverlayController tileOverlayController;
        if (str == null || (tileOverlayController = this.tileOverlayIdToController.get(str)) == null) {
            return null;
        }
        return tileOverlayController.getTileOverlayInfo();
    }

    private void addTileOverlay(Map<String, ?> map) {
        if (map == null) {
            return;
        }
        TileOverlayBuilder tileOverlayBuilder = new TileOverlayBuilder();
        String strInterpretTileOverlayOptions = Convert.interpretTileOverlayOptions(map, tileOverlayBuilder);
        tileOverlayBuilder.setTileProvider(new TileProviderController(this.methodChannel, strInterpretTileOverlayOptions));
        this.tileOverlayIdToController.put(strInterpretTileOverlayOptions, new TileOverlayController(this.googleMap.addTileOverlay(tileOverlayBuilder.build())));
    }

    private void changeTileOverlay(Map<String, ?> map) {
        if (map == null) {
            return;
        }
        TileOverlayController tileOverlayController = this.tileOverlayIdToController.get(getTileOverlayId(map));
        if (tileOverlayController != null) {
            Convert.interpretTileOverlayOptions(map, tileOverlayController);
        }
    }

    private void removeTileOverlay(String str) {
        TileOverlayController tileOverlayController = this.tileOverlayIdToController.get(str);
        if (tileOverlayController != null) {
            tileOverlayController.remove();
            this.tileOverlayIdToController.remove(str);
        }
    }

    private static String getTileOverlayId(Map<String, ?> map) {
        return (String) map.get("tileOverlayId");
    }

    void setGoogleMap(GoogleMap googleMap) {
        this.googleMap = googleMap;
    }
}
