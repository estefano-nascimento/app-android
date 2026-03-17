package com.google.maps.android.ktx.utils.kml;

import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.collections.GroundOverlayManager;
import com.google.maps.android.collections.MarkerManager;
import com.google.maps.android.collections.PolygonManager;
import com.google.maps.android.collections.PolylineManager;
import com.google.maps.android.data.Renderer;
import com.google.maps.android.data.kml.KmlLayer;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\\\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\\\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0015"}, d2 = {"Lcom/google/android/gms/maps/GoogleMap;", "map", "Ljava/io/InputStream;", "stream", "Landroid/content/Context;", "context", "Lcom/google/maps/android/collections/MarkerManager;", "markerManager", "Lcom/google/maps/android/collections/PolygonManager;", "polygonManager", "Lcom/google/maps/android/collections/PolylineManager;", "polylineManager", "Lcom/google/maps/android/collections/GroundOverlayManager;", "groundOverlayManager", "Lcom/google/maps/android/data/Renderer$ImagesCache;", "imagesCache", "Lcom/google/maps/android/data/kml/KmlLayer;", "kmlLayer", "(Lcom/google/android/gms/maps/GoogleMap;Ljava/io/InputStream;Landroid/content/Context;Lcom/google/maps/android/collections/MarkerManager;Lcom/google/maps/android/collections/PolygonManager;Lcom/google/maps/android/collections/PolylineManager;Lcom/google/maps/android/collections/GroundOverlayManager;Lcom/google/maps/android/data/Renderer$ImagesCache;)Lcom/google/maps/android/data/kml/KmlLayer;", "", "resourceId", "(Lcom/google/android/gms/maps/GoogleMap;ILandroid/content/Context;Lcom/google/maps/android/collections/MarkerManager;Lcom/google/maps/android/collections/PolygonManager;Lcom/google/maps/android/collections/PolylineManager;Lcom/google/maps/android/collections/GroundOverlayManager;Lcom/google/maps/android/data/Renderer$ImagesCache;)Lcom/google/maps/android/data/kml/KmlLayer;"}, k = 2, mv = {1, 4, 0})
public final class KmlKt {
    public static /* synthetic */ KmlLayer kmlLayer$default(GoogleMap googleMap, int i, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache, int i2, Object obj) {
        MarkerManager markerManager2 = (i2 & 8) != 0 ? new MarkerManager(googleMap) : markerManager;
        PolygonManager polygonManager2 = (i2 & 16) != 0 ? new PolygonManager(googleMap) : polygonManager;
        PolylineManager polylineManager2 = (i2 & 32) != 0 ? new PolylineManager(googleMap) : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i2 & 64) != 0 ? new GroundOverlayManager(googleMap) : groundOverlayManager;
        Renderer.ImagesCache imagesCache2 = (i2 & 128) != 0 ? null : imagesCache;
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(markerManager2, "");
        Intrinsics.checkNotNullParameter(polygonManager2, "");
        Intrinsics.checkNotNullParameter(polylineManager2, "");
        Intrinsics.checkNotNullParameter(groundOverlayManager2, "");
        return new KmlLayer(googleMap, i, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2, imagesCache2);
    }

    public static final KmlLayer kmlLayer(GoogleMap googleMap, int i, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache) {
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(markerManager, "");
        Intrinsics.checkNotNullParameter(polygonManager, "");
        Intrinsics.checkNotNullParameter(polylineManager, "");
        Intrinsics.checkNotNullParameter(groundOverlayManager, "");
        return new KmlLayer(googleMap, i, context, markerManager, polygonManager, polylineManager, groundOverlayManager, imagesCache);
    }

    public static /* synthetic */ KmlLayer kmlLayer$default(GoogleMap googleMap, InputStream inputStream, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache, int i, Object obj) {
        MarkerManager markerManager2 = (i & 8) != 0 ? new MarkerManager(googleMap) : markerManager;
        PolygonManager polygonManager2 = (i & 16) != 0 ? new PolygonManager(googleMap) : polygonManager;
        PolylineManager polylineManager2 = (i & 32) != 0 ? new PolylineManager(googleMap) : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i & 64) != 0 ? new GroundOverlayManager(googleMap) : groundOverlayManager;
        Renderer.ImagesCache imagesCache2 = (i & 128) != 0 ? null : imagesCache;
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(inputStream, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(markerManager2, "");
        Intrinsics.checkNotNullParameter(polygonManager2, "");
        Intrinsics.checkNotNullParameter(polylineManager2, "");
        Intrinsics.checkNotNullParameter(groundOverlayManager2, "");
        return new KmlLayer(googleMap, inputStream, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2, imagesCache2);
    }

    public static final KmlLayer kmlLayer(GoogleMap googleMap, InputStream inputStream, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache) {
        Intrinsics.checkNotNullParameter(googleMap, "");
        Intrinsics.checkNotNullParameter(inputStream, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(markerManager, "");
        Intrinsics.checkNotNullParameter(polygonManager, "");
        Intrinsics.checkNotNullParameter(polylineManager, "");
        Intrinsics.checkNotNullParameter(groundOverlayManager, "");
        return new KmlLayer(googleMap, inputStream, context, markerManager, polygonManager, polylineManager, groundOverlayManager, imagesCache);
    }
}
