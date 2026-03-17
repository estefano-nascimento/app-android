package com.google.maps.android.ktx.utils.collection;

import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.maps.android.collections.MarkerManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lcom/google/maps/android/collections/MarkerManager$Collection;", "Lcom/google/maps/android/collections/MarkerManager;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/MarkerOptions;", "", "Lkotlin/ExtensionFunctionType;", "optionsActions", "Lcom/google/android/gms/maps/model/Marker;", "addMarker", "(Lcom/google/maps/android/collections/MarkerManager$Collection;Lkotlin/jvm/functions/Function1;)Lcom/google/android/gms/maps/model/Marker;"}, k = 2, mv = {1, 4, 0})
public final class MarkerManagerKt {
    public static final Marker addMarker(MarkerManager.Collection collection, Function1<? super MarkerOptions, Unit> function1) {
        Intrinsics.checkNotNullParameter(collection, "");
        Intrinsics.checkNotNullParameter(function1, "");
        MarkerOptions markerOptions = new MarkerOptions();
        function1.invoke(markerOptions);
        Marker markerAddMarker = collection.addMarker(markerOptions);
        Intrinsics.checkNotNullExpressionValue(markerAddMarker, "");
        return markerAddMarker;
    }
}
