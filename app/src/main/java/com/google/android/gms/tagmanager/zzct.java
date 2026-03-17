package com.google.android.gms.tagmanager;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.gtm.zzhi;
import com.google.android.gms.internal.gtm.zzhj;

/* JADX INFO: loaded from: classes5.dex */
public final class zzct extends com.google.android.gms.internal.gtm.zzas implements zzcv {
    zzct(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.ITagManagerServiceProvider");
    }

    @Override // com.google.android.gms.tagmanager.zzcv
    public final zzhj getService(IObjectWrapper iObjectWrapper, zzcp zzcpVar, zzcg zzcgVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, iObjectWrapper);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcpVar);
        com.google.android.gms.internal.gtm.zzau.zze(parcelZza, zzcgVar);
        Parcel parcelZzk = zzk(1, parcelZza);
        zzhj zzhjVarZzb = zzhi.zzb(parcelZzk.readStrongBinder());
        parcelZzk.recycle();
        return zzhjVarZzb;
    }
}
