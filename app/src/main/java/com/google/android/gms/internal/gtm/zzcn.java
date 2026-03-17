package com.google.android.gms.internal.gtm;

import com.dynatrace.android.agent.AdkSettings;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcn extends zzbs {
    private volatile String zza;
    private Future<String> zzb;

    protected zzcn(zzbv zzbvVar) {
        super(zzbvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004b A[EXC_TOP_SPLITTER, PHI: r4
      0x004b: PHI (r4v3 java.io.FileOutputStream) = (r4v2 java.io.FileOutputStream), (r4v4 java.io.FileOutputStream) binds: [B:16:0x0049, B:23:0x0057] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zzf() {
        /*
            r7 = this;
            java.lang.String r0 = "0"
            java.lang.String r1 = "Failed to close clientId writing stream"
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r2 = r2.toString()
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r2 = r2.toLowerCase(r3)
            com.google.android.gms.analytics.zzr r3 = r7.zzq()     // Catch: java.lang.Exception -> L69
            android.content.Context r3 = r3.zza()     // Catch: java.lang.Exception -> L69
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r2)     // Catch: java.lang.Exception -> L69
            java.lang.String r4 = "ClientId should be saved from worker thread"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r4)     // Catch: java.lang.Exception -> L69
            r4 = 0
            java.lang.String r5 = "Storing clientId"
            r7.zzP(r5, r2)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L51
            java.lang.String r5 = "gaClientId"
            r6 = 0
            java.io.FileOutputStream r4 = r3.openFileOutput(r5, r6)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L51
            byte[] r3 = r2.getBytes()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L51
            r4.write(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43 java.io.FileNotFoundException -> L51
            if (r4 == 0) goto L40
            r4.close()     // Catch: java.io.IOException -> L3c java.lang.Exception -> L69
            goto L40
        L3c:
            r3 = move-exception
            r7.zzK(r1, r3)     // Catch: java.lang.Exception -> L69
        L40:
            return r2
        L41:
            r2 = move-exception
            goto L5e
        L43:
            r2 = move-exception
            java.lang.String r3 = "Error writing to clientId file"
            r7.zzK(r3, r2)     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L5d
        L4b:
            r4.close()     // Catch: java.io.IOException -> L4f java.lang.Exception -> L69
            goto L5d
        L4f:
            r2 = move-exception
            goto L5a
        L51:
            r2 = move-exception
            java.lang.String r3 = "Error creating clientId file"
            r7.zzK(r3, r2)     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L5d
            goto L4b
        L5a:
            r7.zzK(r1, r2)     // Catch: java.lang.Exception -> L69
        L5d:
            return r0
        L5e:
            if (r4 == 0) goto L68
            r4.close()     // Catch: java.io.IOException -> L64 java.lang.Exception -> L69
            goto L68
        L64:
            r3 = move-exception
            r7.zzK(r1, r3)     // Catch: java.lang.Exception -> L69
        L68:
            throw r2     // Catch: java.lang.Exception -> L69
        L69:
            r1 = move-exception
            java.lang.String r2 = "Error saving clientId file"
            r7.zzK(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcn.zzf():java.lang.String");
    }

    public final String zzb() {
        String str;
        zzW();
        synchronized (this) {
            if (this.zza == null) {
                this.zzb = zzq().zzg(new zzcl(this));
            }
            Future<String> future = this.zzb;
            if (future != null) {
                try {
                    this.zza = future.get();
                } catch (InterruptedException e) {
                    zzS("ClientId loading or generation was interrupted", e);
                    this.zza = AdkSettings.PLATFORM_TYPE_MOBILE;
                } catch (ExecutionException e2) {
                    zzK("Failed to load or generate client id", e2);
                    this.zza = AdkSettings.PLATFORM_TYPE_MOBILE;
                }
                if (this.zza == null) {
                    this.zza = AdkSettings.PLATFORM_TYPE_MOBILE;
                }
                zzP("Loaded clientId", this.zza);
                this.zzb = null;
                str = this.zza;
            } else {
                str = this.zza;
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (r4 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0044, code lost:
    
        if (0 == 0) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0072 -> B:50:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0072 -> B:53:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.lang.String zzc() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "Failed to close client id reading stream"
            java.lang.String r1 = "gaClientId"
            com.google.android.gms.analytics.zzr r2 = r9.zzq()
            android.content.Context r2 = r2.zza()
            java.lang.String r3 = "ClientId should be loaded from worker thread"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r3)
            r3 = 0
            java.io.FileInputStream r4 = r2.openFileInput(r1)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L68 java.io.FileNotFoundException -> L80
            r5 = 36
            byte[] r6 = new byte[r5]     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            r7 = 0
            int r5 = r4.read(r6, r7, r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            int r8 = r4.available()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            if (r8 <= 0) goto L33
            java.lang.String r5 = "clientId file seems corrupted, deleting it."
            r9.zzR(r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            r4.close()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            r2.deleteFile(r1)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            if (r4 == 0) goto L88
            goto L83
        L33:
            r8 = 14
            if (r5 >= r8) goto L48
            java.lang.String r5 = "clientId file is empty, deleting it."
            r9.zzR(r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            r4.close()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            r2.deleteFile(r1)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            if (r4 == 0) goto L88
        L44:
            r4.close()     // Catch: java.io.IOException -> L84
            goto L88
        L48:
            r4.close()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            r8.<init>(r6, r7, r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            java.lang.String r5 = "Read client id from disk"
            r9.zzP(r5, r8)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.io.FileNotFoundException -> L81
            if (r4 == 0) goto L5f
            r4.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r1 = move-exception
            r9.zzK(r0, r1)
        L5f:
            r3 = r8
            goto L88
        L61:
            r1 = move-exception
            r3 = r4
            goto L75
        L64:
            r5 = move-exception
            goto L6a
        L66:
            r1 = move-exception
            goto L75
        L68:
            r5 = move-exception
            r4 = r3
        L6a:
            java.lang.String r6 = "Error reading client id file, deleting it"
            r9.zzK(r6, r5)     // Catch: java.lang.Throwable -> L61
            r2.deleteFile(r1)     // Catch: java.lang.Throwable -> L61
            if (r4 == 0) goto L88
            goto L83
        L75:
            if (r3 == 0) goto L7f
            r3.close()     // Catch: java.io.IOException -> L7b
            goto L7f
        L7b:
            r2 = move-exception
            r9.zzK(r0, r2)
        L7f:
            throw r1
        L80:
            r4 = r3
        L81:
            if (r4 == 0) goto L88
        L83:
            goto L44
        L84:
            r1 = move-exception
            r9.zzK(r0, r1)
        L88:
            if (r3 != 0) goto L8f
            java.lang.String r0 = r9.zzf()
            return r0
        L8f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcn.zzc():java.lang.String");
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    protected final void zzd() {
    }

    final String zze() {
        synchronized (this) {
            this.zza = null;
            this.zzb = zzq().zzg(new zzcm(this));
        }
        return zzb();
    }
}
