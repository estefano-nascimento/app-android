package com.google.android.gms.internal.gtm;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
final class zzjc extends zzhf {
    final /* synthetic */ zzje zza;

    @Override // com.google.android.gms.internal.gtm.zzhg
    public final void zze(boolean z, String str) throws RemoteException {
        this.zza.zzh.execute(new zzja(this, z, str));
    }
}
