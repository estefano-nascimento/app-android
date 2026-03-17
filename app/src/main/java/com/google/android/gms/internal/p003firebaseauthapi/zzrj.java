package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrj extends zzagk implements zzahq {
    private static final zzrj zzb;
    private zzaff zzd = zzaff.zzb;
    private zztf zze;

    static {
        zzrj zzrjVar = new zzrj();
        zzb = zzrjVar;
        zzagk.zzH(zzrj.class, zzrjVar);
    }

    private zzrj() {
    }

    public static zzri zza() {
        return (zzri) zzb.zzt();
    }

    public static zzrj zzc(InputStream inputStream, zzafx zzafxVar) throws IOException {
        return (zzrj) zzagk.zzy(zzb, inputStream, zzafxVar);
    }

    static /* synthetic */ void zzf(zzrj zzrjVar, zztf zztfVar) {
        zztfVar.getClass();
        zzrjVar.zze = zztfVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzrj();
        }
        zzrh zzrhVar = null;
        if (i2 == 4) {
            return new zzri(zzrhVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaff zzd() {
        return this.zzd;
    }
}
