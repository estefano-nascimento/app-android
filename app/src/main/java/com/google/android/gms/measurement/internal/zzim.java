package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzim implements Runnable {
    final /* synthetic */ zzin zza;
    private final URL zzb;
    private final String zzc;
    private final zzgc zzd;

    public zzim(zzin zzinVar, String str, URL url, byte[] bArr, Map map, zzgc zzgcVar) {
        this.zza = zzinVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzgcVar);
        this.zzb = url;
        this.zzd = zzgcVar;
        this.zzc = str;
    }

    private final void zzb(final int i, final Exception exc, final byte[] bArr, final Map map) {
        this.zza.zzt.zzaB().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzil
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(i, exc, bArr, map);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.measurement.internal.zzim] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r10 = this;
            com.google.android.gms.measurement.internal.zzin r0 = r10.zza
            r0.zzaz()
            r0 = 0
            r1 = 0
            com.google.android.gms.measurement.internal.zzin r2 = r10.zza     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            java.net.URL r3 = r10.zzb     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            java.net.URLConnection r3 = r3.openConnection()     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            com.dynatrace.android.callback.Callback.openConnection(r3)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            boolean r4 = r3 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            if (r4 == 0) goto L87
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r3.setDefaultUseCaches(r0)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            com.google.android.gms.measurement.internal.zzge r4 = r2.zzt     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r4.zzf()     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r4 = 60000(0xea60, float:8.4078E-41)
            r3.setConnectTimeout(r4)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            com.google.android.gms.measurement.internal.zzge r2 = r2.zzt     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r2.zzf()     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r2 = 61000(0xee48, float:8.5479E-41)
            r3.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r3.setInstanceFollowRedirects(r0)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            r2 = 1
            r3.setDoInput(r2)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            int r2 = com.dynatrace.android.callback.Callback.getResponseCode(r3)     // Catch: java.lang.Throwable -> L83 java.io.IOException -> L85
            java.util.Map r4 = r3.getHeaderFields()     // Catch: java.lang.Throwable -> L77 java.io.IOException -> L7d
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L6b
            r5.<init>()     // Catch: java.lang.Throwable -> L6b
            java.io.InputStream r6 = com.dynatrace.android.callback.Callback.getInputStream(r3)     // Catch: java.lang.Throwable -> L6b
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L69
        L4d:
            int r8 = r6.read(r7)     // Catch: java.lang.Throwable -> L69
            if (r8 <= 0) goto L57
            r5.write(r7, r0, r8)     // Catch: java.lang.Throwable -> L69
            goto L4d
        L57:
            byte[] r0 = r5.toByteArray()     // Catch: java.lang.Throwable -> L69
            if (r6 == 0) goto L60
            r6.close()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
        L60:
            if (r3 == 0) goto L65
            r3.disconnect()
        L65:
            r10.zzb(r2, r1, r0, r4)
            return
        L69:
            r0 = move-exception
            goto L6d
        L6b:
            r0 = move-exception
            r6 = r1
        L6d:
            if (r6 == 0) goto L72
            r6.close()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
        L72:
            throw r0     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L75
        L73:
            r0 = move-exception
            goto L79
        L75:
            r0 = move-exception
            goto L7f
        L77:
            r0 = move-exception
            r4 = r1
        L79:
            r9 = r2
            r2 = r0
            r0 = r9
            goto L92
        L7d:
            r0 = move-exception
            r4 = r1
        L7f:
            r9 = r2
            r2 = r0
            r0 = r9
            goto L9e
        L83:
            r2 = move-exception
            goto L91
        L85:
            r2 = move-exception
            goto L9d
        L87:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            java.lang.String r3 = "Failed to obtain HTTP connection"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
            throw r2     // Catch: java.lang.Throwable -> L8f java.io.IOException -> L9b
        L8f:
            r2 = move-exception
            r3 = r1
        L91:
            r4 = r1
        L92:
            if (r3 == 0) goto L97
            r3.disconnect()
        L97:
            r10.zzb(r0, r1, r1, r4)
            throw r2
        L9b:
            r2 = move-exception
            r3 = r1
        L9d:
            r4 = r1
        L9e:
            if (r3 == 0) goto La3
            r3.disconnect()
        La3:
            r10.zzb(r0, r2, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzim.run():void");
    }

    final /* synthetic */ void zza(int i, Exception exc, byte[] bArr, Map map) {
        zzgc zzgcVar = this.zzd;
        zzgcVar.zza.zzC(this.zzc, i, exc, bArr, map);
    }
}
