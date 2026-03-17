package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzax extends com.google.android.gms.internal.maps.zzb implements zzay {
    public zzax() {
        super("com.google.android.gms.maps.internal.IOnMyLocationButtonClickListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        boolean zZzb = zzb();
        parcel2.writeNoException();
        com.google.android.gms.internal.maps.zzc.zzd(parcel2, zZzb);
        return true;
    }
}
