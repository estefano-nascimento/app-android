package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes9.dex */
final class zzy extends com.google.android.gms.maps.internal.zzal {
    final /* synthetic */ GoogleMap.OnMapClickListener zza;

    zzy(GoogleMap googleMap, GoogleMap.OnMapClickListener onMapClickListener) {
        this.zza = onMapClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzam
    public final void zzb(LatLng latLng) {
        this.zza.onMapClick(latLng);
    }
}
