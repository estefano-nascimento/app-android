package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzkx implements zzew {
    final /* synthetic */ String zza;
    final /* synthetic */ zzlg zzb;

    @Override // com.google.android.gms.measurement.internal.zzew
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.zzb.zzK(i, th, bArr, this.zza);
    }

    zzkx(zzlg zzlgVar, String str) {
        this.zzb = zzlgVar;
        this.zza = str;
    }
}
