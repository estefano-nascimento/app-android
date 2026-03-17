package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class MarkersController {
    private GoogleMap googleMap;
    private final MethodChannel methodChannel;
    private final Map<String, MarkerController> markerIdToController = new HashMap();
    private final Map<String, String> googleMapsMarkerIdToDartMarkerId = new HashMap();

    MarkersController(MethodChannel methodChannel) {
        this.methodChannel = methodChannel;
    }

    void addMarkers(List<Object> list) {
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                addMarker(it.next());
            }
        }
    }

    void changeMarkers(List<Object> list) {
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                changeMarker(it.next());
            }
        }
    }

    void removeMarkers(List<Object> list) {
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            if (obj != null) {
                MarkerController markerControllerRemove = this.markerIdToController.remove((String) obj);
                if (markerControllerRemove != null) {
                    markerControllerRemove.remove();
                    this.googleMapsMarkerIdToDartMarkerId.remove(markerControllerRemove.getGoogleMapsMarkerId());
                }
            }
        }
    }

    void showMarkerInfoWindow(String str, MethodChannel.Result result) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController != null) {
            markerController.showInfoWindow();
            result.success(null);
        } else {
            result.error("Invalid markerId", "showInfoWindow called with invalid markerId", null);
        }
    }

    void hideMarkerInfoWindow(String str, MethodChannel.Result result) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController != null) {
            markerController.hideInfoWindow();
            result.success(null);
        } else {
            result.error("Invalid markerId", "hideInfoWindow called with invalid markerId", null);
        }
    }

    void isInfoWindowShown(String str, MethodChannel.Result result) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController != null) {
            result.success(Boolean.valueOf(markerController.isInfoWindowShown()));
        } else {
            result.error("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
        }
    }

    boolean onMarkerTap(String str) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return false;
        }
        this.methodChannel.invokeMethod("marker#onTap", Convert.markerIdToJson(str2));
        MarkerController markerController = this.markerIdToController.get(str2);
        if (markerController != null) {
            return markerController.consumeTapEvents();
        }
        return false;
    }

    void onMarkerDragStart(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("markerId", str2);
        map.put("position", Convert.latLngToJson(latLng));
        this.methodChannel.invokeMethod("marker#onDragStart", map);
    }

    void onMarkerDrag(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("markerId", str2);
        map.put("position", Convert.latLngToJson(latLng));
        this.methodChannel.invokeMethod("marker#onDrag", map);
    }

    void onMarkerDragEnd(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("markerId", str2);
        map.put("position", Convert.latLngToJson(latLng));
        this.methodChannel.invokeMethod("marker#onDragEnd", map);
    }

    void onInfoWindowTap(String str) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.methodChannel.invokeMethod("infoWindow#onTap", Convert.markerIdToJson(str2));
    }

    private void addMarker(Object obj) {
        if (obj == null) {
            return;
        }
        MarkerBuilder markerBuilder = new MarkerBuilder();
        addMarker(Convert.interpretMarkerOptions(obj, markerBuilder), markerBuilder.build(), markerBuilder.consumeTapEvents());
    }

    private void addMarker(String str, MarkerOptions markerOptions, boolean z) {
        Marker markerAddMarker = this.googleMap.addMarker(markerOptions);
        this.markerIdToController.put(str, new MarkerController(markerAddMarker, z));
        this.googleMapsMarkerIdToDartMarkerId.put(markerAddMarker.getId(), str);
    }

    private void changeMarker(Object obj) {
        if (obj == null) {
            return;
        }
        MarkerController markerController = this.markerIdToController.get(getMarkerId(obj));
        if (markerController != null) {
            Convert.interpretMarkerOptions(obj, markerController);
        }
    }

    private static String getMarkerId(Object obj) {
        return (String) ((Map) obj).get("markerId");
    }

    void setGoogleMap(GoogleMap googleMap) {
        this.googleMap = googleMap;
    }
}
