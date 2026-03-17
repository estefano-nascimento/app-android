package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public final class zzah {
    public static final zzag zza = new zzag(null);
    private static zzkx zzb;
    private final String zzc;
    private final zzr zzd;
    private final zzll zze;
    private final long zzf;

    public zzah(zzaf zzafVar, String str, zzr zzrVar) {
        this.zzc = str;
        this.zzd = zzrVar;
        zzll zzllVarZzi = zzlo.zzi();
        this.zze = zzllVarZzi;
        this.zzf = System.currentTimeMillis();
        zzllVarZzi.zzq(zzafVar.zza());
        zzllVarZzi.zze(zzafVar.zzb());
        zzllVarZzi.zzs(zzafVar.zzc());
        zzllVarZzi.zzv(zzafVar.zzd());
        zzllVarZzi.zzu(zzkr.zzc(zzkr.zzb(System.currentTimeMillis())));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0045 -> B:27:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final com.google.android.recaptcha.internal.zzkx zzd(android.content.Context r8) {
        /*
            java.lang.String r0 = "unknown"
            r1 = 33
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            java.lang.String r3 = "com.google.android.gms.version"
            r4 = -1
            if (r2 < r1) goto L2a
            android.content.pm.PackageManager r2 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            java.lang.String r5 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            r6 = 128(0x80, double:6.3E-322)
            android.content.pm.PackageManager$ApplicationInfoFlags r6 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            android.content.pm.ApplicationInfo r2 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r2, r5, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            int r2 = r2.getInt(r3, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            if (r2 == r4) goto L45
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            goto L46
        L2a:
            android.content.pm.PackageManager r2 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            java.lang.String r5 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            r6 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo(r5, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            int r2 = r2.getInt(r3, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            if (r2 == r4) goto L45
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L45
            goto L46
        L45:
            r2 = r0
        L46:
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            if (r3 < r1) goto L65
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            java.lang.String r8 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            r3 = 0
            android.content.pm.PackageManager$PackageInfoFlags r3 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m736m(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            android.content.pm.PackageInfo r8 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r1, r8, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            long r3 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            goto L93
        L65:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            r3 = 28
            r4 = 0
            if (r1 < r3) goto L81
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            java.lang.String r8 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            android.content.pm.PackageInfo r8 = r1.getPackageInfo(r8, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            long r3 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            goto L93
        L81:
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            java.lang.String r8 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            android.content.pm.PackageInfo r8 = r1.getPackageInfo(r8, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            int r8 = r8.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
            java.lang.String r0 = java.lang.String.valueOf(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93
        L93:
            com.google.android.recaptcha.internal.zzkw r8 = com.google.android.recaptcha.internal.zzkx.zzf()
            int r1 = android.os.Build.VERSION.SDK_INT
            r8.zzd(r1)
            r8.zzq(r2)
            java.lang.String r1 = "18.2.1"
            r8.zzs(r1)
            java.lang.String r1 = android.os.Build.MODEL
            r8.zzp(r1)
            java.lang.String r1 = android.os.Build.MANUFACTURER
            r8.zzr(r1)
            r8.zze(r0)
            com.google.android.recaptcha.internal.zzhf r8 = r8.zzj()
            com.google.android.recaptcha.internal.zzkx r8 = (com.google.android.recaptcha.internal.zzkx) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzah.zzd(android.content.Context):com.google.android.recaptcha.internal.zzkx");
    }

    public final zzlo zzc(int i, zzla zzlaVar, Context context) {
        zzll zzllVar = this.zze;
        zzllVar.zzp(System.currentTimeMillis() - this.zzf);
        zzllVar.zzw(i);
        if (zzlaVar != null) {
            this.zze.zzr(zzlaVar);
        }
        if (zzb == null) {
            zzb = zzd(context);
        }
        zzll zzllVar2 = this.zze;
        zzlz zzlzVarZzf = zzma.zzf();
        zzlzVarZzf.zzq(this.zzc);
        zzkx zzkxVarZzd = zzb;
        if (zzkxVarZzd == null) {
            zzkxVarZzd = zzd(context);
        }
        zzlzVarZzf.zzd(zzkxVarZzd);
        zzlzVarZzf.zzp(Locale.getDefault().getISO3Language());
        zzlzVarZzf.zze(Locale.getDefault().getISO3Country());
        zzllVar2.zzt((zzma) zzlzVarZzf.zzj());
        return (zzlo) this.zze.zzj();
    }

    public final zzll zzb() {
        return this.zze;
    }

    public final long zza() {
        return this.zzf;
    }
}
