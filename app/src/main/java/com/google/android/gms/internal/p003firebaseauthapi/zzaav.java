package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.LibraryVersion;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaav {
    private final int zza;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0061 -> B:15:0x0062). Please report as a decompilation issue!!! */
    public zzaav(String str) {
        List listZzd;
        char c = 0;
        int i = 2;
        i = 2;
        i = 2;
        ?? r1 = 2;
        ?? r2 = 3;
        r2 = 3;
        r2 = 3;
        ?? r22 = 3;
        try {
            listZzd = zzaf.zzc("[.-]").zzd(str);
        } catch (IllegalArgumentException e) {
            boolean zIsLoggable = Log.isLoggable("LibraryVersionContainer", r2);
            r1 = i;
            r22 = zIsLoggable;
            if (zIsLoggable) {
                ?? r12 = new Object[i];
                r12[c] = str;
                r12[1] = e;
                Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", r12));
                r1 = r12;
                r22 = zIsLoggable;
            }
        }
        if (listZzd.size() == 1) {
            str = Integer.parseInt(str);
        } else if (listZzd.size() >= 3) {
            c = 16960;
            str = Integer.parseInt((String) listZzd.get(2)) + (Integer.parseInt((String) listZzd.get(0)) * 1000000) + (Integer.parseInt((String) listZzd.get(1)) * 1000);
        } else {
            str = -1;
            i = r1;
            r2 = r22;
        }
        this.zza = str;
    }

    public static zzaav zza() throws Throwable {
        String version = LibraryVersion.getInstance().getVersion("firebase-auth");
        if (TextUtils.isEmpty(version) || version.equals("UNKNOWN")) {
            version = "-1";
        }
        return new zzaav(version);
    }

    public final String zzb() {
        return String.format("X%s", Integer.toString(this.zza));
    }
}
