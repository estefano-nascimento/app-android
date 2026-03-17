package com.google.maps.android.ktx.utils.geometry;

import com.google.maps.android.geometry.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0003"}, d2 = {"Lcom/google/maps/android/geometry/Point;", "", "component1", "(Lcom/google/maps/android/geometry/Point;)D", "component2"}, k = 2, mv = {1, 4, 0})
public final class PointKt {
    public static final double component1(Point point) {
        Intrinsics.checkNotNullParameter(point, "");
        return point.f226x;
    }

    public static final double component2(Point point) {
        Intrinsics.checkNotNullParameter(point, "");
        return point.y;
    }
}
