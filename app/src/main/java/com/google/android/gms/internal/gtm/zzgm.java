package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes9.dex */
final class zzgm implements Runnable {
    private static final byte[] $$a = {91, -10, 103, -36, -8, 7};
    private static final int $$b = 210;
    final /* synthetic */ zzgq zza;
    private final zzgx zzb;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 97
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = com.google.android.gms.internal.gtm.zzgm.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = -r6
            int r3 = r3 + r6
            int r6 = r8 + 1
            int r8 = r3 + 7
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzgm.a(short, short, int, java.lang.Object[]):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzm == 2) {
            String strValueOf = String.valueOf(this.zzb.zzb());
            zzhl.zzd(strValueOf.length() != 0 ? "Evaluating tags for event ".concat(strValueOf) : new String("Evaluating tags for event "));
            this.zza.zzl.zzf(this.zzb);
            return;
        }
        if (this.zza.zzm == 1) {
            this.zza.zzn.add(this.zzb);
            String strZzb = this.zzb.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 30);
            sb.append("Added event ");
            sb.append(strZzb);
            sb.append(" to pending queue.");
            zzhl.zzd(sb.toString());
            return;
        }
        if (this.zza.zzm == 3) {
            String strZzb2 = this.zzb.zzb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb2).length() + 61);
            sb2.append("Failed to evaluate tags for event ");
            sb2.append(strZzb2);
            sb2.append(" (container failed to load)");
            zzhl.zzd(sb2.toString());
            if (!this.zzb.zzf()) {
                String strValueOf2 = String.valueOf(this.zzb.zzb());
                zzhl.zzd(strValueOf2.length() != 0 ? "Discarded non-passthrough event ".concat(strValueOf2) : new String("Discarded non-passthrough event "));
                return;
            }
            try {
                com.google.android.gms.tagmanager.zzcp zzcpVar = this.zza.zzi;
                String strZzb3 = this.zzb.zzb();
                Bundle bundleZza = this.zzb.zza();
                long jCurrentTimeMillis = this.zzb.currentTimeMillis();
                byte b = (byte) 0;
                byte b2 = b;
                Object[] objArr = new Object[1];
                a(b, b2, b2, objArr);
                zzcpVar.zzc((String) objArr[0], strZzb3, bundleZza, jCurrentTimeMillis);
                String strZzb4 = this.zzb.zzb();
                StringBuilder sb3 = new StringBuilder(String.valueOf(strZzb4).length() + 38);
                sb3.append("Logged passthrough event ");
                sb3.append(strZzb4);
                sb3.append(" to Firebase.");
                zzhl.zzd(sb3.toString());
            } catch (RemoteException e) {
                zzgt.zzb("Error logging event with measurement proxy:", e, this.zza.zza);
            }
        }
    }

    public zzgm(zzgq zzgqVar, zzgx zzgxVar) {
        this.zza = zzgqVar;
        this.zzb = zzgxVar;
    }
}
