package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class zzaa extends zzkt {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    zzaa(zzlg zzlgVar) {
        super(zzlgVar);
    }

    private final zzu zzd(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzu) this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza, null);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    private final boolean zzf(int i, int i2) {
        zzu zzuVar = (zzu) this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzuVar.zze.get(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:395:0x0a0f, code lost:
    
        r6 = r64.zzt.zzaA().zzk();
        r8 = com.google.android.gms.measurement.internal.zzeu.zzn(r64.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0a23, code lost:
    
        if (r7.zzj() == false) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0a25, code lost:
    
        r7 = java.lang.Integer.valueOf(r7.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0a2e, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0a2f, code lost:
    
        r6.zzc("Invalid property filter ID. appId, id", r8, java.lang.String.valueOf(r7));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x091a A[PHI: r0 r8
      0x091a: PHI (r0v143 java.util.Map) = (r0v145 java.util.Map), (r0v152 java.util.Map) binds: [B:361:0x0918, B:347:0x08f2] A[DONT_GENERATE, DONT_INLINE]
      0x091a: PHI (r8v38 android.database.Cursor) = (r8v39 android.database.Cursor), (r8v42 android.database.Cursor) binds: [B:361:0x0918, B:347:0x08f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b8 A[Catch: SQLiteException -> 0x0223, all -> 0x0af5, TRY_LEAVE, TryCatch #12 {all -> 0x0af5, blocks: (B:60:0x01b2, B:62:0x01b8, B:66:0x01c6, B:67:0x01cb, B:68:0x01d5, B:69:0x01e5, B:74:0x020d, B:71:0x01f2, B:73:0x0206, B:88:0x022f), top: B:444:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c6 A[Catch: SQLiteException -> 0x0223, all -> 0x0af5, TRY_ENTER, TryCatch #12 {all -> 0x0af5, blocks: (B:60:0x01b2, B:62:0x01b8, B:66:0x01c6, B:67:0x01cb, B:68:0x01d5, B:69:0x01e5, B:74:0x020d, B:71:0x01f2, B:73:0x0206, B:88:0x022f), top: B:444:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0258  */
    /* JADX WARN: Type inference failed for: r0v195, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r4v32, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v54, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v58, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.List zza(java.lang.String r65, java.util.List r66, java.util.List r67, java.lang.Long r68, java.lang.Long r69) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzaa.zza(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.zzkt
    protected final boolean zzb() {
        return false;
    }
}
