package com.google.maps.android.ktx.utils.geojson;

import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.collections.GroundOverlayManager;
import com.google.maps.android.collections.MarkerManager;
import com.google.maps.android.collections.PolygonManager;
import com.google.maps.android.collections.PolylineManager;
import com.google.maps.android.data.geojson.GeoJsonLayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aX\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010\u001aP\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lcom/google/android/gms/maps/GoogleMap;", "map", "", "resourceId", "Landroid/content/Context;", "context", "Lcom/google/maps/android/collections/MarkerManager;", "markerManager", "Lcom/google/maps/android/collections/PolygonManager;", "polygonManager", "Lcom/google/maps/android/collections/PolylineManager;", "polylineManager", "Lcom/google/maps/android/collections/GroundOverlayManager;", "groundOverlayManager", "Lcom/google/maps/android/data/geojson/GeoJsonLayer;", "geoJsonLayer", "(Lcom/google/android/gms/maps/GoogleMap;ILandroid/content/Context;Lcom/google/maps/android/collections/MarkerManager;Lcom/google/maps/android/collections/PolygonManager;Lcom/google/maps/android/collections/PolylineManager;Lcom/google/maps/android/collections/GroundOverlayManager;)Lcom/google/maps/android/data/geojson/GeoJsonLayer;", "Lorg/json/JSONObject;", "geoJsonFile", "(Lcom/google/android/gms/maps/GoogleMap;Lorg/json/JSONObject;Lcom/google/maps/android/collections/MarkerManager;Lcom/google/maps/android/collections/PolygonManager;Lcom/google/maps/android/collections/PolylineManager;Lcom/google/maps/android/collections/GroundOverlayManager;)Lcom/google/maps/android/data/geojson/GeoJsonLayer;"}, k = 2, mv = {1, 4, 0})
public final class GeoJsonKt {
    public static /* synthetic */ GeoJsonLayer geoJsonLayer$default(GoogleMap googleMap, JSONObject jSONObject, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, int i, Object obj) {
        MarkerManager markerManager2 = (i & 4) != 0 ? null : markerManager;
        PolygonManager polygonManager2 = (i & 8) != 0 ? null : polygonManager;
        PolylineManager polylineManager2 = (i & 16) != 0 ? null : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i & 32) != 0 ? null : groundOverlayManager;
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(jSONObject, "");
        return new GeoJsonLayer(googleMap, jSONObject, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2);
    }

    public static final GeoJsonLayer geoJsonLayer(GoogleMap googleMap, JSONObject jSONObject, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager) {
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(jSONObject, "");
        return new GeoJsonLayer(googleMap, jSONObject, markerManager, polygonManager, polylineManager, groundOverlayManager);
    }

    public static /* synthetic */ GeoJsonLayer geoJsonLayer$default(GoogleMap googleMap, int i, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, int i2, Object obj) {
        MarkerManager markerManager2 = (i2 & 8) != 0 ? null : markerManager;
        PolygonManager polygonManager2 = (i2 & 16) != 0 ? null : polygonManager;
        PolylineManager polylineManager2 = (i2 & 32) != 0 ? null : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i2 & 64) != 0 ? null : groundOverlayManager;
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(context, "");
        return new GeoJsonLayer(googleMap, i, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2);
    }

    public static final GeoJsonLayer geoJsonLayer(GoogleMap googleMap, int i, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager) {
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(context, "");
        return new GeoJsonLayer(googleMap, i, context, markerManager, polygonManager, polylineManager, groundOverlayManager);
    }
}
