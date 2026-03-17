package com.google.maps.android.ktx.utils.heatmaps;

import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.maps.android.heatmaps.Gradient;
import com.google.maps.android.heatmaps.HeatmapTileProvider;
import com.google.maps.android.heatmaps.WeightedLatLng;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\u000b\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\u000b\u0010\f\u001aF\u0010\u000e\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\u000e\u0010\f\u001a\u001e\u0010\u0010\u001a\u00020\r*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"", "Lcom/google/android/gms/maps/model/LatLng;", "latLngs", "", "radius", "Lcom/google/maps/android/heatmaps/Gradient;", "gradient", "", "opacity", "maxIntensity", "Lcom/google/maps/android/heatmaps/HeatmapTileProvider;", "heatmapTileProviderWithData", "(Ljava/util/Collection;ILcom/google/maps/android/heatmaps/Gradient;DD)Lcom/google/maps/android/heatmaps/HeatmapTileProvider;", "Lcom/google/maps/android/heatmaps/WeightedLatLng;", "heatmapTileProviderWithWeightedData", "intensity", "toWeightedLatLng", "(Lcom/google/android/gms/maps/model/LatLng;D)Lcom/google/maps/android/heatmaps/WeightedLatLng;"}, k = 2, mv = {1, 4, 0})
public final class HeatmapKt {
    public static /* synthetic */ WeightedLatLng toWeightedLatLng$default(LatLng latLng, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 1.0d;
        }
        Intrinsics.checkNotNullParameter(latLng, "");
        return new WeightedLatLng(latLng, d);
    }

    public static final WeightedLatLng toWeightedLatLng(LatLng latLng, double d) {
        Intrinsics.checkNotNullParameter(latLng, "");
        return new WeightedLatLng(latLng, d);
    }

    public static /* synthetic */ HeatmapTileProvider heatmapTileProviderWithData$default(Collection collection, int i, Gradient gradient, double d, double d2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 20;
        }
        if ((i2 & 4) != 0) {
            gradient = HeatmapTileProvider.DEFAULT_GRADIENT;
            Intrinsics.checkNotNullExpressionValue(gradient, "");
        }
        if ((i2 & 8) != 0) {
            d = 0.7d;
        }
        if ((i2 & 16) != 0) {
            d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        Intrinsics.checkNotNullParameter(collection, "");
        Intrinsics.checkNotNullParameter(gradient, "");
        HeatmapTileProvider heatmapTileProviderBuild = new HeatmapTileProvider.Builder().data(collection).radius(i).gradient(gradient).opacity(d).maxIntensity(d2).build();
        Intrinsics.checkNotNullExpressionValue(heatmapTileProviderBuild, "");
        return heatmapTileProviderBuild;
    }

    public static final HeatmapTileProvider heatmapTileProviderWithData(Collection<LatLng> collection, int i, Gradient gradient, double d, double d2) {
        Intrinsics.checkNotNullParameter(collection, "");
        Intrinsics.checkNotNullParameter(gradient, "");
        HeatmapTileProvider heatmapTileProviderBuild = new HeatmapTileProvider.Builder().data(collection).radius(i).gradient(gradient).opacity(d).maxIntensity(d2).build();
        Intrinsics.checkNotNullExpressionValue(heatmapTileProviderBuild, "");
        return heatmapTileProviderBuild;
    }

    public static /* synthetic */ HeatmapTileProvider heatmapTileProviderWithWeightedData$default(Collection collection, int i, Gradient gradient, double d, double d2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 20;
        }
        if ((i2 & 4) != 0) {
            gradient = HeatmapTileProvider.DEFAULT_GRADIENT;
            Intrinsics.checkNotNullExpressionValue(gradient, "");
        }
        if ((i2 & 8) != 0) {
            d = 0.7d;
        }
        if ((i2 & 16) != 0) {
            d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        Intrinsics.checkNotNullParameter(collection, "");
        Intrinsics.checkNotNullParameter(gradient, "");
        HeatmapTileProvider heatmapTileProviderBuild = new HeatmapTileProvider.Builder().weightedData(collection).radius(i).gradient(gradient).opacity(d).maxIntensity(d2).build();
        Intrinsics.checkNotNullExpressionValue(heatmapTileProviderBuild, "");
        return heatmapTileProviderBuild;
    }

    public static final HeatmapTileProvider heatmapTileProviderWithWeightedData(Collection<? extends WeightedLatLng> collection, int i, Gradient gradient, double d, double d2) {
        Intrinsics.checkNotNullParameter(collection, "");
        Intrinsics.checkNotNullParameter(gradient, "");
        HeatmapTileProvider heatmapTileProviderBuild = new HeatmapTileProvider.Builder().weightedData(collection).radius(i).gradient(gradient).opacity(d).maxIntensity(d2).build();
        Intrinsics.checkNotNullExpressionValue(heatmapTileProviderBuild, "");
        return heatmapTileProviderBuild;
    }
}
