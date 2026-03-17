package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzgv {
    private static final zzgv zzb = new zzgv(true);
    final zzjp zza = new zzjf(16);
    private boolean zzc;
    private boolean zzd;

    private zzgv() {
    }

    public static int zza(zzgu zzguVar, Object obj) {
        int iZzz;
        int iZzd;
        int iZzy;
        zzkm zzkmVarZzd = zzguVar.zzd();
        int iZza = zzguVar.zza();
        zzguVar.zzg();
        int iZzy2 = zzft.zzy(iZza << 3);
        if (zzkmVarZzd == zzkm.GROUP) {
            zzip zzipVar = (zzip) obj;
            if (zzipVar instanceof zzes) {
                throw null;
            }
            iZzy2 += iZzy2;
        }
        switch (zzkmVarZzd) {
            case DOUBLE:
                iZzz = 8;
                return iZzy2 + iZzz;
            case FLOAT:
                iZzz = 4;
                return iZzy2 + iZzz;
            case INT64:
                iZzz = zzft.zzz(((Long) obj).longValue());
                return iZzy2 + iZzz;
            case UINT64:
                iZzz = zzft.zzz(((Long) obj).longValue());
                return iZzy2 + iZzz;
            case INT32:
                iZzz = zzft.zzu(((Integer) obj).intValue());
                return iZzy2 + iZzz;
            case FIXED64:
                iZzz = 8;
                return iZzy2 + iZzz;
            case FIXED32:
                iZzz = 4;
                return iZzy2 + iZzz;
            case BOOL:
                iZzz = 1;
                return iZzy2 + iZzz;
            case STRING:
                if (!(obj instanceof zzfi)) {
                    iZzz = zzft.zzx((String) obj);
                    return iZzy2 + iZzz;
                }
                iZzd = ((zzfi) obj).zzd();
                iZzy = zzft.zzy(iZzd);
                iZzz = iZzd + iZzy;
                return iZzy2 + iZzz;
            case GROUP:
                iZzz = ((zzip) obj).zzn();
                return iZzy2 + iZzz;
            case MESSAGE:
                if (!(obj instanceof zzhu)) {
                    iZzz = zzft.zzv((zzip) obj);
                    return iZzy2 + iZzz;
                }
                iZzd = ((zzhu) obj).zza();
                iZzy = zzft.zzy(iZzd);
                iZzz = iZzd + iZzy;
                return iZzy2 + iZzz;
            case BYTES:
                if (obj instanceof zzfi) {
                    iZzd = ((zzfi) obj).zzd();
                    iZzy = zzft.zzy(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iZzy = zzft.zzy(iZzd);
                }
                iZzz = iZzd + iZzy;
                return iZzy2 + iZzz;
            case UINT32:
                iZzz = zzft.zzy(((Integer) obj).intValue());
                return iZzy2 + iZzz;
            case ENUM:
                iZzz = obj instanceof zzhh ? zzft.zzu(((zzhh) obj).zza()) : zzft.zzu(((Integer) obj).intValue());
                return iZzy2 + iZzz;
            case SFIXED32:
                iZzz = 4;
                return iZzy2 + iZzz;
            case SFIXED64:
                iZzz = 8;
                return iZzy2 + iZzz;
            case SINT32:
                int iIntValue = ((Integer) obj).intValue();
                iZzz = zzft.zzy((iIntValue + iIntValue) ^ (iIntValue >> 31));
                return iZzy2 + iZzz;
            case SINT64:
                long jLongValue = ((Long) obj).longValue();
                iZzz = zzft.zzz((jLongValue + jLongValue) ^ (jLongValue >> 63));
                return iZzy2 + iZzz;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zziu) {
            return ((zziu) obj).zzd();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzm(Map.Entry entry) {
        zzip zzipVarZzj;
        zzgu zzguVar = (zzgu) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzhu) {
            throw null;
        }
        zzguVar.zzg();
        if (zzguVar.zze() != zzkn.MESSAGE) {
            this.zza.put(zzguVar, zzl(value));
            return;
        }
        Object objZze = zze(zzguVar);
        if (objZze == null) {
            this.zza.put(zzguVar, zzl(value));
            return;
        }
        if (objZze instanceof zziu) {
            zzipVarZzj = zzguVar.zzc((zziu) objZze, (zziu) value);
        } else {
            zzio zzioVarZzW = ((zzip) objZze).zzW();
            zzguVar.zzb(zzioVarZzW, (zzip) value);
            zzipVarZzj = zzioVarZzW.zzj();
        }
        this.zza.put(zzguVar, zzipVarZzj);
    }

    private static boolean zzn(Map.Entry entry) {
        zzgu zzguVar = (zzgu) entry.getKey();
        if (zzguVar.zze() != zzkn.MESSAGE) {
            return true;
        }
        zzguVar.zzg();
        Object value = entry.getValue();
        if (value instanceof zziq) {
            return ((zziq) value).zzo();
        }
        if (value instanceof zzhu) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzo(Map.Entry entry) {
        zzgu zzguVar = (zzgu) entry.getKey();
        Object value = entry.getValue();
        if (zzguVar.zze() != zzkn.MESSAGE) {
            return zza(zzguVar, value);
        }
        zzguVar.zzg();
        zzguVar.zzf();
        if (!(value instanceof zzhu)) {
            int iZzy = zzft.zzy(((zzgu) entry.getKey()).zza());
            int iZzv = zzft.zzv((zzip) value);
            int iZzy2 = zzft.zzy(24);
            int iZzy3 = zzft.zzy(16);
            int iZzy4 = zzft.zzy(8);
            return iZzy4 + iZzy4 + iZzy3 + iZzy + iZzy2 + iZzv;
        }
        int iZzy5 = zzft.zzy(((zzgu) entry.getKey()).zza());
        int iZza = ((zzhu) value).zza();
        int iZzy6 = zzft.zzy(iZza);
        int iZzy7 = zzft.zzy(24);
        int iZzy8 = zzft.zzy(16);
        int iZzy9 = zzft.zzy(8);
        return iZzy9 + iZzy9 + iZzy8 + iZzy5 + iZzy7 + iZzy6 + iZza;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzgv) {
            return this.zza.equals(((zzgv) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int iZzo = 0;
        for (int i = 0; i < this.zza.zzb(); i++) {
            iZzo += zzo(this.zza.zzg(i));
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            iZzo += zzo((Map.Entry) it.next());
        }
        return iZzo;
    }

    /* JADX INFO: renamed from: zzc */
    public final zzgv clone() {
        zzgv zzgvVar = new zzgv();
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            zzgvVar.zzi((zzgu) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzgvVar.zzi((zzgu) entry.getKey(), entry.getValue());
        }
        zzgvVar.zzd = this.zzd;
        return zzgvVar;
    }

    public final Object zze(zzgu zzguVar) {
        Object obj = this.zza.get(zzguVar);
        if (!(obj instanceof zzhu)) {
            return obj;
        }
        throw null;
    }

    public final Iterator zzf() {
        return this.zzd ? new zzht(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            if (entryZzg.getValue() instanceof zzhf) {
                ((zzhf) entryZzg.getValue()).zzA();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzgv zzgvVar) {
        for (int i = 0; i < zzgvVar.zza.zzb(); i++) {
            zzm(zzgvVar.zza.zzg(i));
        }
        Iterator it = zzgvVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzm((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x001a, code lost:
    
        if ((r6 instanceof com.google.android.recaptcha.internal.zzhu) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0023, code lost:
    
        if ((r6 instanceof com.google.android.recaptcha.internal.zzhh) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x002c, code lost:
    
        if ((r6 instanceof byte[]) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0040, code lost:
    
        if (r0 == false) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(com.google.android.recaptcha.internal.zzgu r5, java.lang.Object r6) {
        /*
            r4 = this;
            r5.zzg()
            com.google.android.recaptcha.internal.zzkm r0 = r5.zzd()
            com.google.android.recaptcha.internal.zzkn r0 = r0.zza()
            int r0 = r0.ordinal()
            r1 = 1
            switch(r0) {
                case 0: goto L3e;
                case 1: goto L3b;
                case 2: goto L38;
                case 3: goto L35;
                case 4: goto L32;
                case 5: goto L2f;
                case 6: goto L26;
                case 7: goto L1d;
                case 8: goto L14;
                default: goto L13;
            }
        L13:
            goto L4e
        L14:
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.zzip
            if (r0 != 0) goto L42
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.zzhu
            if (r0 == 0) goto L4e
            goto L42
        L1d:
            boolean r0 = r6 instanceof java.lang.Integer
            if (r0 != 0) goto L42
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.zzhh
            if (r0 == 0) goto L4e
            goto L42
        L26:
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.zzfi
            if (r0 != 0) goto L42
            boolean r0 = r6 instanceof byte[]
            if (r0 == 0) goto L4e
            goto L42
        L2f:
            boolean r0 = r6 instanceof java.lang.String
            goto L40
        L32:
            boolean r0 = r6 instanceof java.lang.Boolean
            goto L40
        L35:
            boolean r0 = r6 instanceof java.lang.Double
            goto L40
        L38:
            boolean r0 = r6 instanceof java.lang.Float
            goto L40
        L3b:
            boolean r0 = r6 instanceof java.lang.Long
            goto L40
        L3e:
            boolean r0 = r6 instanceof java.lang.Integer
        L40:
            if (r0 == 0) goto L4e
        L42:
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.zzhu
            if (r0 == 0) goto L48
            r4.zzd = r1
        L48:
            com.google.android.recaptcha.internal.zzjp r0 = r4.zza
            r0.put(r5, r6)
            return
        L4e:
            int r0 = r5.zza()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.google.android.recaptcha.internal.zzkm r5 = r5.zzd()
            com.google.android.recaptcha.internal.zzkn r5 = r5.zza()
            java.lang.Class r6 = r6.getClass()
            java.lang.String r6 = r6.getName()
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r0
            r2[r1] = r5
            r5 = 2
            r2[r5] = r6
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r6 = java.lang.String.format(r6, r2)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzgv.zzi(com.google.android.recaptcha.internal.zzgu, java.lang.Object):void");
    }

    public final boolean zzk() {
        for (int i = 0; i < this.zza.zzb(); i++) {
            if (!zzn(this.zza.zzg(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzn((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzgv(boolean z) {
        zzg();
        zzg();
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public static zzgv zzd() {
        return zzb;
    }
}
