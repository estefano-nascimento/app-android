package com.google.maps.android.ktx.model;

import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/StreetViewPanoramaCamera$Builder;", "", "Lkotlin/ExtensionFunctionType;", "optionsActions", "Lcom/google/android/gms/maps/model/StreetViewPanoramaCamera;", "streetViewPanoramaCamera", "(Lkotlin/jvm/functions/Function1;)Lcom/google/android/gms/maps/model/StreetViewPanoramaCamera;"}, k = 2, mv = {1, 4, 0})
public final class StreetViewPanoramaCameraKt {
    public static final StreetViewPanoramaCamera streetViewPanoramaCamera(Function1<? super StreetViewPanoramaCamera.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        StreetViewPanoramaCamera.Builder builder = new StreetViewPanoramaCamera.Builder();
        function1.invoke(builder);
        StreetViewPanoramaCamera streetViewPanoramaCameraBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(streetViewPanoramaCameraBuild, "");
        return streetViewPanoramaCameraBuild;
    }
}
