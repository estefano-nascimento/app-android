package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcn extends com.google.android.gms.internal.gtm.zzas implements zzcp {
    zzcn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.IMeasurementProxy");
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final Map zzb() throws RemoteException {
        Parcel parcelZzk = zzk(11, zza());
        HashMap mapZzb = com.google.android.gms.internal.gtm.zzau.zzb(parcelZzk);
        parcelZzk.recycle();
        return mapZzb;
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zzc(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        com.google.android.gms.internal.gtm.zzau.zzd(parcelZza, bundle);
        parcelZza.writeLong(j);
        zzl(2, parcelZza);
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zzd(zzcj zzcjVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcjVar);
        zzl(22, parcelZza);
    }

    @Override // com.google.android.gms.tagmanager.zzcp
    public final void zze(zzcm zzcmVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcmVar);
        zzl(21, parcelZza);
    }
}
