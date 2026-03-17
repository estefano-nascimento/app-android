package com.google.maps.android.ktx.utils;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Polygon;
import com.google.maps.android.PolyUtil;
import com.google.maps.android.SphericalUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a&\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\b\u0010\t\"\u0016\u0010\f\u001a\u00020\u0006*\u00020\u00008Ç\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0016\u0010\u000e\u001a\u00020\u0006*\u00020\u00008Ç\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b"}, d2 = {"Lcom/google/android/gms/maps/model/Polygon;", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "contains", "(Lcom/google/android/gms/maps/model/Polygon;Lcom/google/android/gms/maps/model/LatLng;)Z", "", "tolerance", "isOnEdge", "(Lcom/google/android/gms/maps/model/Polygon;Lcom/google/android/gms/maps/model/LatLng;D)Z", "getArea", "(Lcom/google/android/gms/maps/model/Polygon;)D", "area", "getSignedArea", "signedArea"}, k = 2, mv = {1, 4, 0})
public final class PolygonKt {
    public static final boolean contains(Polygon polygon, LatLng latLng) {
        Intrinsics.checkNotNullParameter(polygon, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.containsLocation(latLng, polygon.getPoints(), polygon.isGeodesic());
    }

    public static /* synthetic */ boolean isOnEdge$default(Polygon polygon, LatLng latLng, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.1d;
        }
        Intrinsics.checkNotNullParameter(polygon, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnEdge(latLng, polygon.getPoints(), polygon.isGeodesic(), d);
    }

    public static final boolean isOnEdge(Polygon polygon, LatLng latLng, double d) {
        Intrinsics.checkNotNullParameter(polygon, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnEdge(latLng, polygon.getPoints(), polygon.isGeodesic(), d);
    }

    public static final double getArea(Polygon polygon) {
        Intrinsics.checkNotNullParameter(polygon, "");
        return SphericalUtil.computeArea(polygon.getPoints());
    }

    public static final double getSignedArea(Polygon polygon) {
        Intrinsics.checkNotNullParameter(polygon, "");
        return SphericalUtil.computeSignedArea(polygon.getPoints());
    }
}
