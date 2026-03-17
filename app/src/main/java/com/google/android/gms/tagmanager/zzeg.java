package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.gtm.zzse;

/* JADX INFO: loaded from: classes9.dex */
final class zzeg implements Runnable {
    private final Context zza;
    private final zzse zzb;
    private final String zzc;
    private final String zzd;
    private zzdg<com.google.android.gms.internal.gtm.zzai> zze;
    private volatile zzap zzf;
    private volatile String zzg;
    private volatile String zzh;

    public zzeg(Context context, String str, zzap zzapVar) {
        zzse zzseVar = new zzse();
        this.zza = context;
        this.zzb = zzseVar;
        this.zzc = str;
        this.zzf = zzapVar;
        String strValueOf = String.valueOf(str);
        String strConcat = strValueOf.length() != 0 ? "/r?id=".concat(strValueOf) : new String("/r?id=");
        this.zzd = strConcat;
        this.zzg = strConcat;
        this.zzh = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x020f A[Catch: all -> 0x0222, TryCatch #0 {, blocks: (B:124:0x0186, B:126:0x018c, B:128:0x019b, B:129:0x01b4, B:131:0x01b6, B:132:0x01d2, B:134:0x020f, B:135:0x0216), top: B:155:0x0186 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzeg.run():void");
    }

    final void zza(String str) {
        if (str == null) {
            this.zzg = this.zzd;
        } else {
            zzdh.zzb.zza(str.length() != 0 ? "Setting CTFE URL path: ".concat(str) : new String("Setting CTFE URL path: "));
            this.zzg = str;
        }
    }

    final void zzc(String str) {
        String strValueOf = String.valueOf(str);
        zzdh.zzb.zza(strValueOf.length() != 0 ? "Setting previous container version: ".concat(strValueOf) : new String("Setting previous container version: "));
        this.zzh = str;
    }

    final void zzb(zzdg<com.google.android.gms.internal.gtm.zzai> zzdgVar) {
        this.zze = zzdgVar;
    }
}
