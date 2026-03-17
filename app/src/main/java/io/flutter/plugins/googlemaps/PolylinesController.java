package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class PolylinesController {
    private final float density;
    private GoogleMap googleMap;
    private final MethodChannel methodChannel;
    private final Map<String, PolylineController> polylineIdToController = new HashMap();
    private final Map<String, String> googleMapsPolylineIdToDartPolylineId = new HashMap();

    PolylinesController(MethodChannel methodChannel, float f) {
        this.methodChannel = methodChannel;
        this.density = f;
    }

    void addPolylines(List<Object> list) {
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                addPolyline(it.next());
            }
        }
    }

    void changePolylines(List<Object> list) {
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                changePolyline(it.next());
            }
        }
    }

    void removePolylines(List<Object> list) {
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            if (obj != null) {
                PolylineController polylineControllerRemove = this.polylineIdToController.remove((String) obj);
                if (polylineControllerRemove != null) {
                    polylineControllerRemove.remove();
                    this.googleMapsPolylineIdToDartPolylineId.remove(polylineControllerRemove.getGoogleMapsPolylineId());
                }
            }
        }
    }

    boolean onPolylineTap(String str) {
        String str2 = this.googleMapsPolylineIdToDartPolylineId.get(str);
        if (str2 == null) {
            return false;
        }
        this.methodChannel.invokeMethod("polyline#onTap", Convert.polylineIdToJson(str2));
        PolylineController polylineController = this.polylineIdToController.get(str2);
        if (polylineController != null) {
            return polylineController.consumeTapEvents();
        }
        return false;
    }

    private void addPolyline(Object obj) {
        if (obj == null) {
            return;
        }
        PolylineBuilder polylineBuilder = new PolylineBuilder(this.density);
        addPolyline(Convert.interpretPolylineOptions(obj, polylineBuilder), polylineBuilder.build(), polylineBuilder.consumeTapEvents());
    }

    private void addPolyline(String str, PolylineOptions polylineOptions, boolean z) {
        Polyline polylineAddPolyline = this.googleMap.addPolyline(polylineOptions);
        this.polylineIdToController.put(str, new PolylineController(polylineAddPolyline, z, this.density));
        this.googleMapsPolylineIdToDartPolylineId.put(polylineAddPolyline.getId(), str);
    }

    private void changePolyline(Object obj) {
        if (obj == null) {
            return;
        }
        PolylineController polylineController = this.polylineIdToController.get(getPolylineId(obj));
        if (polylineController != null) {
            Convert.interpretPolylineOptions(obj, polylineController);
        }
    }

    private static String getPolylineId(Object obj) {
        return (String) ((Map) obj).get("polylineId");
    }

    void setGoogleMap(GoogleMap googleMap) {
        this.googleMap = googleMap;
    }
}
