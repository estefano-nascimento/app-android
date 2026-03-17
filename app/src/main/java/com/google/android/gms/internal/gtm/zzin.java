package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.dynatrace.android.agent.Global;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
final class zzin implements zzgw {
    private final String zza;
    private final Context zzb;
    private final zzim zzc;
    private final zzil zzd = new zzil();

    zzin(Context context, zzim zzimVar) {
        String string;
        this.zzb = context.getApplicationContext();
        this.zzc = zzimVar;
        Locale locale = Locale.getDefault();
        if (locale == null || locale.getLanguage() == null || locale.getLanguage().length() == 0) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(locale.getLanguage().toLowerCase());
            if (locale.getCountry() != null && locale.getCountry().length() != 0) {
                sb.append(Global.HYPHEN);
                sb.append(locale.getCountry().toLowerCase());
            }
            string = sb.toString();
        }
        this.zza = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleTagManager", "5.06", Build.VERSION.RELEASE, string, Build.MODEL, Build.ID);
    }

    static final URL zzc(zzgz zzgzVar) {
        try {
            return new URL(zzgzVar.zze());
        } catch (MalformedURLException unused) {
            zzhl.zza("Error trying to parse the GTM url.");
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x023f A[Catch: all -> 0x015b, TRY_ENTER, TryCatch #10 {all -> 0x015b, blocks: (B:82:0x016a, B:87:0x018d, B:88:0x01d4, B:106:0x023f, B:107:0x0242, B:117:0x0259, B:118:0x025c, B:73:0x014f, B:81:0x0167), top: B:155:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0266 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[Catch: all -> 0x0261, TryCatch #0 {all -> 0x0261, blocks: (B:14:0x0056, B:16:0x005f, B:17:0x0067, B:19:0x006d, B:21:0x0085, B:26:0x00a9), top: B:135:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085 A[Catch: all -> 0x0261, TRY_LEAVE, TryCatch #0 {all -> 0x0261, blocks: (B:14:0x0056, B:16:0x005f, B:17:0x0067, B:19:0x006d, B:21:0x0085, B:26:0x00a9), top: B:135:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a9 A[Catch: all -> 0x0261, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0261, blocks: (B:14:0x0056, B:16:0x005f, B:17:0x0067, B:19:0x006d, B:21:0x0085, B:26:0x00a9), top: B:135:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7 A[Catch: all -> 0x025d, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x025d, blocks: (B:29:0x00b5, B:31:0x00bb, B:33:0x00c1, B:35:0x00c7, B:40:0x00e7), top: B:157:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d4 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #10 {all -> 0x015b, blocks: (B:82:0x016a, B:87:0x018d, B:88:0x01d4, B:106:0x023f, B:107:0x0242, B:117:0x0259, B:118:0x025c, B:73:0x014f, B:81:0x0167), top: B:155:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0207 A[Catch: all -> 0x0254, TRY_LEAVE, TryCatch #6 {all -> 0x0254, blocks: (B:89:0x0201, B:91:0x0207), top: B:147:0x0201 }] */
    @Override // com.google.android.gms.internal.gtm.zzgw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(java.util.List<com.google.android.gms.internal.gtm.zzgz> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzin.zza(java.util.List):void");
    }

    @Override // com.google.android.gms.internal.gtm.zzgw
    public final boolean zzb() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zzb.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzhl.zzd("...no network connectivity");
        return false;
    }
}
