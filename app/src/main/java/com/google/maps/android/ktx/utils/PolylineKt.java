package com.google.maps.android.ktx.utils;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Polyline;
import com.google.maps.android.PolyUtil;
import com.google.maps.android.SphericalUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007\"\u0016\u0010\n\u001a\u00020\u0003*\u00020\u00008Ç\u0002¢\u0006\u0006\u001a\u0004\b\b\u0010\t"}, d2 = {"Lcom/google/android/gms/maps/model/Polyline;", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "tolerance", "", "contains", "(Lcom/google/android/gms/maps/model/Polyline;Lcom/google/android/gms/maps/model/LatLng;D)Z", "getSphericalPathLength", "(Lcom/google/android/gms/maps/model/Polyline;)D", "sphericalPathLength"}, k = 2, mv = {1, 4, 0})
public final class PolylineKt {
    public static /* synthetic */ boolean contains$default(Polyline polyline, LatLng latLng, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.1d;
        }
        Intrinsics.checkNotNullParameter(polyline, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnPath(latLng, polyline.getPoints(), polyline.isGeodesic(), d);
    }

    public static final boolean contains(Polyline polyline, LatLng latLng, double d) {
        Intrinsics.checkNotNullParameter(polyline, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnPath(latLng, polyline.getPoints(), polyline.isGeodesic(), d);
    }

    public static final double getSphericalPathLength(Polyline polyline) {
        Intrinsics.checkNotNullParameter(polyline, "");
        return SphericalUtil.computeLength(polyline.getPoints());
    }
}
