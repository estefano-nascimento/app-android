package com.google.maps.android.ktx.utils;

import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.PolyUtil;
import com.google.maps.android.SphericalUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0013\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0003\u001a&\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a*\u0010\r\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001a\u0010\u000f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00000\tH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a4\u0010\u0012\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a4\u0010\u0014\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u001a\u0010\u0016\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00000\tH\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\t*\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0011\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001c\u0010\u001b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001e\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u001e\u0010\u001c\u001a\u001a\u0010\u001f\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00000\tH\u0086\b¢\u0006\u0004\b\u001f\u0010 \u001a\u001a\u0010!\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00000\tH\u0086\b¢\u0006\u0004\b!\u0010 \u001a\u001a\u0010\"\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00000\tH\u0086\b¢\u0006\u0004\b\"\u0010 \u001a\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00000\t*\u00020\u0015H\u0086\b¢\u0006\u0004\b#\u0010$\u001a$\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b&\u0010'\u001a$\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b(\u0010\b"}, d2 = {"Lcom/google/android/gms/maps/model/LatLng;", "", "component1", "(Lcom/google/android/gms/maps/model/LatLng;)D", "component2", "distance", "heading", "computeSphericalOffsetOrigin", "(Lcom/google/android/gms/maps/model/LatLng;DD)Lcom/google/android/gms/maps/model/LatLng;", "", "latLng", "", "geodesic", "containsLocation", "(Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;Z)Z", "isClosedPolygon", "(Ljava/util/List;)Z", "tolerance", "isLocationOnPath", "(Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;ZD)Z", "isOnEdge", "", "latLngListEncode", "(Ljava/util/List;)Ljava/lang/String;", "simplify", "(Ljava/util/List;D)Ljava/util/List;", "to", "sphericalDistance", "(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;)D", "toLatLng", "sphericalHeading", "sphericalPathLength", "(Ljava/util/List;)D", "sphericalPolygonArea", "sphericalPolygonSignedArea", "toLatLngList", "(Ljava/lang/String;)Ljava/util/List;", "fraction", "withSphericalLinearInterpolation", "(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;D)Lcom/google/android/gms/maps/model/LatLng;", "withSphericalOffset"}, k = 2, mv = {1, 4, 0})
public final class LatLngKt {
    public static final double component1(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "");
        return latLng.latitude;
    }

    public static final double component2(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "");
        return latLng.longitude;
    }

    public static /* synthetic */ boolean isLocationOnPath$default(List list, LatLng latLng, boolean z, double d, int i, Object obj) {
        if ((i & 4) != 0) {
            d = 0.1d;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnPath(latLng, list, z, d);
    }

    public static final boolean isLocationOnPath(List<LatLng> list, LatLng latLng, boolean z, double d) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnPath(latLng, list, z, d);
    }

    public static /* synthetic */ boolean isOnEdge$default(List list, LatLng latLng, boolean z, double d, int i, Object obj) {
        if ((i & 4) != 0) {
            d = 0.1d;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnEdge(latLng, list, z, d);
    }

    public static final boolean isOnEdge(List<LatLng> list, LatLng latLng, boolean z, double d) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.isLocationOnEdge(latLng, list, z, d);
    }

    public static final boolean containsLocation(List<LatLng> list, LatLng latLng, boolean z) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(latLng, "");
        return PolyUtil.containsLocation(latLng, list, z);
    }

    public static final List<LatLng> simplify(List<LatLng> list, double d) {
        Intrinsics.checkNotNullParameter(list, "");
        List<LatLng> listSimplify = PolyUtil.simplify(list, d);
        Intrinsics.checkNotNullExpressionValue(listSimplify, "");
        return listSimplify;
    }

    public static final List<LatLng> toLatLngList(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        List<LatLng> listDecode = PolyUtil.decode(str);
        Intrinsics.checkNotNullExpressionValue(listDecode, "");
        return listDecode;
    }

    public static final String latLngListEncode(List<LatLng> list) {
        Intrinsics.checkNotNullParameter(list, "");
        String strEncode = PolyUtil.encode(list);
        Intrinsics.checkNotNullExpressionValue(strEncode, "");
        return strEncode;
    }

    public static final boolean isClosedPolygon(List<LatLng> list) {
        Intrinsics.checkNotNullParameter(list, "");
        return PolyUtil.isClosedPolygon(list);
    }

    public static final double sphericalPathLength(List<LatLng> list) {
        Intrinsics.checkNotNullParameter(list, "");
        return SphericalUtil.computeLength(list);
    }

    public static final double sphericalPolygonArea(List<LatLng> list) {
        Intrinsics.checkNotNullParameter(list, "");
        return SphericalUtil.computeArea(list);
    }

    public static final double sphericalPolygonSignedArea(List<LatLng> list) {
        Intrinsics.checkNotNullParameter(list, "");
        return SphericalUtil.computeSignedArea(list);
    }

    public static final double sphericalHeading(LatLng latLng, LatLng latLng2) {
        Intrinsics.checkNotNullParameter(latLng, "");
        Intrinsics.checkNotNullParameter(latLng2, "");
        return SphericalUtil.computeHeading(latLng, latLng2);
    }

    public static final LatLng withSphericalOffset(LatLng latLng, double d, double d2) {
        Intrinsics.checkNotNullParameter(latLng, "");
        LatLng latLngComputeOffset = SphericalUtil.computeOffset(latLng, d, d2);
        Intrinsics.checkNotNullExpressionValue(latLngComputeOffset, "");
        return latLngComputeOffset;
    }

    public static final LatLng computeSphericalOffsetOrigin(LatLng latLng, double d, double d2) {
        Intrinsics.checkNotNullParameter(latLng, "");
        return SphericalUtil.computeOffsetOrigin(latLng, d, d2);
    }

    public static final LatLng withSphericalLinearInterpolation(LatLng latLng, LatLng latLng2, double d) {
        Intrinsics.checkNotNullParameter(latLng, "");
        Intrinsics.checkNotNullParameter(latLng2, "");
        LatLng latLngInterpolate = SphericalUtil.interpolate(latLng, latLng2, d);
        Intrinsics.checkNotNullExpressionValue(latLngInterpolate, "");
        return latLngInterpolate;
    }

    public static final double sphericalDistance(LatLng latLng, LatLng latLng2) {
        Intrinsics.checkNotNullParameter(latLng, "");
        Intrinsics.checkNotNullParameter(latLng2, "");
        return SphericalUtil.computeDistanceBetween(latLng, latLng2);
    }
}
