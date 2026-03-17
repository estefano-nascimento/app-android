package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzta extends zzagk implements zzahq {
    private static final zzta zzb;
    private int zzd;
    private zzagp zze = zzA();

    static {
        zzta zztaVar = new zzta();
        zzb = zztaVar;
        zzagk.zzH(zzta.class, zztaVar);
    }

    private zzta() {
    }

    public static zzsx zzc() {
        return (zzsx) zzb.zzt();
    }

    public static zzta zzf(InputStream inputStream, zzafx zzafxVar) throws IOException {
        return (zzta) zzagk.zzy(zzb, inputStream, zzafxVar);
    }

    public static zzta zzg(byte[] bArr, zzafx zzafxVar) throws zzags {
        return (zzta) zzagk.zzz(zzb, bArr, zzafxVar);
    }

    static /* synthetic */ void zzk(zzta zztaVar, zzsz zzszVar) {
        zzszVar.getClass();
        zzagp zzagpVar = zztaVar.zze;
        if (!zzagpVar.zzc()) {
            zztaVar.zze = zzagk.zzB(zzagpVar);
        }
        zztaVar.zze.add(zzszVar);
    }

    public final int zza() {
        return this.zze.size();
    }

    public final zzsz zzd(int i) {
        return (zzsz) this.zze.get(i);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", zzsz.class});
        }
        if (i2 == 3) {
            return new zzta();
        }
        zzsw zzswVar = null;
        if (i2 == 4) {
            return new zzsx(zzswVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final List zzh() {
        return this.zze;
    }

    public final int zzb() {
        return this.zzd;
    }
}
