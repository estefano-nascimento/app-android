package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
final class zziq extends com.google.android.gms.tagmanager.zzcl {
    final /* synthetic */ zzje zza;

    zziq(zzje zzjeVar) {
        this.zza = zzjeVar;
    }

    @Override // com.google.android.gms.tagmanager.zzcm
    public final void zze(String str, String str2, Bundle bundle, long j) throws RemoteException {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4);
        sb.append(str);
        sb.append("+gtm");
        this.zza.zzh.execute(new zzip(this, str2, bundle, sb.toString(), j, str));
    }
}
