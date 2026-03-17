package com.google.android.gms.tagmanager;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcq extends com.google.android.gms.internal.gtm.zzas implements zzcs {
    zzcq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.ITagManagerApi");
    }

    @Override // com.google.android.gms.tagmanager.zzcs
    public final void initialize(IObjectWrapper iObjectWrapper, zzcp zzcpVar, zzcg zzcgVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, iObjectWrapper);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcpVar);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcgVar);
        zzl(1, parcelZza);
    }

    @Override // com.google.android.gms.tagmanager.zzcs
    public final void previewIntent(Intent intent, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, zzcp zzcpVar, zzcg zzcgVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.gtm.zzau.zzd(parcelZza, intent);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, iObjectWrapper);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, iObjectWrapper2);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcpVar);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcgVar);
        zzl(3, parcelZza);
    }

    @Override // com.google.android.gms.tagmanager.zzcs
    public final void preview(Intent intent, IObjectWrapper iObjectWrapper) throws RemoteException {
        throw null;
    }
}
