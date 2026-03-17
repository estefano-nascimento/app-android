package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzit implements zzjc {
    private final zzip zza;
    private final zzjw zzb;
    private final boolean zzc;
    private final zzgr zzd;

    @Override // com.google.android.recaptcha.internal.zzjc
    public final int zza(Object obj) {
        zzjw zzjwVar = this.zzb;
        int iZzb = zzjwVar.zzb(zzjwVar.zzd(obj));
        return this.zzc ? iZzb + this.zzd.zzb(obj).zzb() : iZzb;
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final int zzb(Object obj) {
        int iHashCode = this.zzb.zzd(obj).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zzb(obj).zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final Object zze() {
        zzip zzipVar = this.zza;
        return zzipVar instanceof zzhf ? ((zzhf) zzipVar).zzs() : zzipVar.zzV().zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final void zzf(Object obj) {
        this.zzb.zzm(obj);
        this.zzd.zzf(obj);
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final void zzg(Object obj, Object obj2) {
        zzje.zzD(this.zzb, obj, obj2);
        if (this.zzc) {
            zzje.zzC(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final void zzh(Object obj, zzjb zzjbVar, zzgq zzgqVar) throws IOException {
        boolean zZzO;
        zzjw zzjwVar = this.zzb;
        zzgr zzgrVar = this.zzd;
        Object objZzc = zzjwVar.zzc(obj);
        zzgv zzgvVarZzc = zzgrVar.zzc(obj);
        while (zzjbVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzjbVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZzd = zzgrVar.zzd(zzgqVar, this.zza, iZzd >>> 3);
                        if (objZzd != null) {
                            zzgrVar.zzg(zzjbVar, objZzd, zzgqVar, zzgvVarZzc);
                        } else {
                            zZzO = zzjwVar.zzr(objZzc, zzjbVar);
                        }
                    } else {
                        zZzO = zzjbVar.zzO();
                    }
                    if (!zZzO) {
                        return;
                    }
                } else {
                    Object objZzd2 = null;
                    int iZzj = 0;
                    zzfi zzfiVarZzp = null;
                    while (zzjbVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzjbVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzjbVar.zzj();
                            objZzd2 = zzgrVar.zzd(zzgqVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZzd2 != null) {
                                zzgrVar.zzg(zzjbVar, objZzd2, zzgqVar, zzgvVarZzc);
                            } else {
                                zzfiVarZzp = zzjbVar.zzp();
                            }
                        } else if (!zzjbVar.zzO()) {
                            break;
                        }
                    }
                    if (zzjbVar.zzd() != 12) {
                        throw zzhp.zzb();
                    }
                    if (zzfiVarZzp != null) {
                        if (objZzd2 != null) {
                            zzgrVar.zzh(zzfiVarZzp, objZzd2, zzgqVar, zzgvVarZzc);
                        } else {
                            zzjwVar.zzk(objZzc, iZzj, zzfiVarZzp);
                        }
                    }
                }
            } finally {
                zzjwVar.zzn(obj, objZzc);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0083 A[EDGE_INSN: B:55:0x0083->B:31:0x0083 BREAK  A[LOOP:1: B:17:0x0048->B:58:0x0048], SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(java.lang.Object r10, byte[] r11, int r12, int r13, com.google.android.recaptcha.internal.zzev r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.recaptcha.internal.zzhf r0 = (com.google.android.recaptcha.internal.zzhf) r0
            com.google.android.recaptcha.internal.zzjx r1 = r0.zzc
            com.google.android.recaptcha.internal.zzjx r2 = com.google.android.recaptcha.internal.zzjx.zzc()
            if (r1 != r2) goto L11
            com.google.android.recaptcha.internal.zzjx r1 = com.google.android.recaptcha.internal.zzjx.zzf()
            r0.zzc = r1
        L11:
            com.google.android.recaptcha.internal.zzhb r10 = (com.google.android.recaptcha.internal.zzhb) r10
            r10.zzi()
            r10 = 0
            r0 = r10
        L18:
            if (r12 >= r13) goto L8d
            int r4 = com.google.android.recaptcha.internal.zzew.zzj(r11, r12, r14)
            int r2 = r14.zza
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L46
            r12 = r2 & 7
            if (r12 != r3) goto L41
            com.google.android.recaptcha.internal.zzgr r12 = r9.zzd
            com.google.android.recaptcha.internal.zzgq r0 = r14.zzd
            com.google.android.recaptcha.internal.zzip r3 = r9.zza
            int r5 = r2 >>> 3
            java.lang.Object r0 = r12.zzd(r0, r3, r5)
            if (r0 != 0) goto L40
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.recaptcha.internal.zzew.zzi(r2, r3, r4, r5, r6, r7)
            goto L18
        L40:
            throw r10
        L41:
            int r12 = com.google.android.recaptcha.internal.zzew.zzp(r2, r11, r4, r13, r14)
            goto L18
        L46:
            r12 = 0
            r2 = r10
        L48:
            if (r4 >= r13) goto L83
            int r4 = com.google.android.recaptcha.internal.zzew.zzj(r11, r4, r14)
            int r5 = r14.zza
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L67
            r8 = 3
            if (r6 != r8) goto L7a
            if (r0 != 0) goto L66
            if (r7 != r3) goto L7a
            int r4 = com.google.android.recaptcha.internal.zzew.zza(r11, r4, r14)
            java.lang.Object r2 = r14.zzc
            com.google.android.recaptcha.internal.zzfi r2 = (com.google.android.recaptcha.internal.zzfi) r2
            goto L48
        L66:
            throw r10
        L67:
            if (r7 != 0) goto L7a
            int r4 = com.google.android.recaptcha.internal.zzew.zzj(r11, r4, r14)
            int r12 = r14.zza
            com.google.android.recaptcha.internal.zzgr r0 = r9.zzd
            com.google.android.recaptcha.internal.zzgq r5 = r14.zzd
            com.google.android.recaptcha.internal.zzip r6 = r9.zza
            java.lang.Object r0 = r0.zzd(r5, r6, r12)
            goto L48
        L7a:
            r6 = 12
            if (r5 == r6) goto L83
            int r4 = com.google.android.recaptcha.internal.zzew.zzp(r5, r11, r4, r13, r14)
            goto L48
        L83:
            if (r2 == 0) goto L8b
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.zzj(r12, r2)
        L8b:
            r12 = r4
            goto L18
        L8d:
            if (r12 != r13) goto L90
            return
        L90:
            com.google.android.recaptcha.internal.zzhp r10 = com.google.android.recaptcha.internal.zzhp.zzg()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzit.zzi(java.lang.Object, byte[], int, int, com.google.android.recaptcha.internal.zzev):void");
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final void zzj(Object obj, zzko zzkoVar) throws IOException {
        Iterator itZzf = this.zzd.zzb(obj).zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzgu zzguVar = (zzgu) entry.getKey();
            if (zzguVar.zze() != zzkn.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzguVar.zzg();
            zzguVar.zzf();
            if (entry instanceof zzhs) {
                zzkoVar.zzw(zzguVar.zza(), ((zzhs) entry).zza().zzb());
            } else {
                zzkoVar.zzw(zzguVar.zza(), entry.getValue());
            }
        }
        zzjw zzjwVar = this.zzb;
        zzjwVar.zzp(zzjwVar.zzd(obj), zzkoVar);
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final boolean zzk(Object obj, Object obj2) {
        if (!this.zzb.zzd(obj).equals(this.zzb.zzd(obj2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(obj).equals(this.zzd.zzb(obj2));
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzjc
    public final boolean zzl(Object obj) {
        return this.zzd.zzb(obj).zzk();
    }

    static zzit zzc(zzjw zzjwVar, zzgr zzgrVar, zzip zzipVar) {
        return new zzit(zzjwVar, zzgrVar, zzipVar);
    }

    private zzit(zzjw zzjwVar, zzgr zzgrVar, zzip zzipVar) {
        this.zzb = zzjwVar;
        this.zzc = zzgrVar.zzj(zzipVar);
        this.zzd = zzgrVar;
        this.zza = zzipVar;
    }
}
