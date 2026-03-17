package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes9.dex */
final class zzgj implements Runnable {
    private static final byte[] $$a = {Ascii.ESC, 106, -47, 60, 8, -7};
    private static final int $$b = 70;
    final /* synthetic */ zzgq zza;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r0 = com.google.android.gms.internal.gtm.zzgj.$$a
            int r8 = r8 * 4
            int r8 = r8 + 97
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r5 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r7]
        L28:
            int r7 = r7 + 1
            int r8 = r8 + r3
            int r8 = r8 + 7
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzgj.a(byte, short, byte, java.lang.Object[]):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzm = 3;
        String str = this.zza.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26);
        sb.append("Container ");
        sb.append(str);
        sb.append(" loading failed.");
        zzhl.zze(sb.toString());
        if (this.zza.zzn != null) {
            for (zzgx zzgxVar : this.zza.zzn) {
                if (zzgxVar.zzf()) {
                    try {
                        com.google.android.gms.tagmanager.zzcp zzcpVar = this.zza.zzi;
                        String strZzb = zzgxVar.zzb();
                        Bundle bundleZza = zzgxVar.zza();
                        long jCurrentTimeMillis = zzgxVar.currentTimeMillis();
                        byte b = (byte) 0;
                        byte b2 = b;
                        Object[] objArr = new Object[1];
                        a(b, b2, b2, objArr);
                        zzcpVar.zzc((String) objArr[0], strZzb, bundleZza, jCurrentTimeMillis);
                        String strZzb2 = zzgxVar.zzb();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb2).length() + 50);
                        sb2.append("Logged event ");
                        sb2.append(strZzb2);
                        sb2.append(" to Firebase (marked as passthrough).");
                        zzhl.zzd(sb2.toString());
                    } catch (RemoteException e) {
                        zzgt.zzb("Error logging event with measurement proxy:", e, this.zza.zza);
                    }
                } else {
                    String strZzb3 = zzgxVar.zzb();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strZzb3).length() + 45);
                    sb3.append("Discarded event ");
                    sb3.append(strZzb3);
                    sb3.append(" (marked as non-passthrough).");
                    zzhl.zzd(sb3.toString());
                }
            }
            this.zza.zzn = null;
        }
    }

    /* synthetic */ zzgj(zzgq zzgqVar, zzgi zzgiVar) {
        this.zza = zzgqVar;
    }
}
