package com.google.maps.android.ktx.model;

import com.google.android.gms.maps.model.GroundOverlayOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0005\u001a\u00020\u00012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/GroundOverlayOptions;", "", "Lkotlin/ExtensionFunctionType;", "optionsActions", "groundOverlayOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/google/android/gms/maps/model/GroundOverlayOptions;"}, k = 2, mv = {1, 4, 0})
public final class GroundOverlayOptionsKt {
    public static final GroundOverlayOptions groundOverlayOptions(Function1<? super GroundOverlayOptions, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
        function1.invoke(groundOverlayOptions);
        return groundOverlayOptions;
    }
}
