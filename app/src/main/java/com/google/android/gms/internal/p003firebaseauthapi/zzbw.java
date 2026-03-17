package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbw {
    private final zzta zza;
    private final List zzb;
    private final zznx zzc = zznx.zza;

    private zzbw(zzta zztaVar, List list) {
        this.zza = zztaVar;
        this.zzb = list;
    }

    static final zzbw zza(zzta zztaVar) throws GeneralSecurityException {
        zzl(zztaVar);
        return new zzbw(zztaVar, zzk(zztaVar));
    }

    public static final zzbw zzh(zzbc zzbcVar, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        zzrj zzrjVarZza = zzbcVar.zza();
        if (zzrjVarZza == null || zzrjVarZza.zzd().zzd() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            zzta zztaVarZzg = zzta.zzg(zzbbVar.zza(zzrjVarZza.zzd().zzq(), bArr), zzafx.zza());
            zzl(zztaVarZzg);
            return zza(zztaVarZzg);
        } catch (zzags unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static zzll zzi(zzsz zzszVar) {
        try {
            return zzll.zza(zzszVar.zzb().zzf(), zzszVar.zzb().zze(), zzszVar.zzb().zzb(), zzszVar.zze(), zzszVar.zze() == zztt.RAW ? null : Integer.valueOf(zzszVar.zza()));
        } catch (GeneralSecurityException e) {
            throw new zzlv("Creating a protokey serialization failed", e);
        }
    }

    @Nullable
    private static Object zzj(zzsz zzszVar, Class cls) throws GeneralSecurityException {
        try {
            zzsn zzsnVarZzb = zzszVar.zzb();
            int i = zzco.zza;
            return zzco.zze(zzsnVarZzb.zzf(), zzsnVarZzb.zze(), cls);
        } catch (GeneralSecurityException e) {
            if (e.getMessage().contains("No key manager found for key type ") || e.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e;
        }
    }

    private static List zzk(zzta zztaVar) {
        zzbj zzbjVarZza;
        int iZzk;
        zzbr zzbrVar;
        ArrayList arrayList = new ArrayList(zztaVar.zza());
        for (zzsz zzszVar : zztaVar.zzh()) {
            int iZza = zzszVar.zza();
            try {
                zzbjVarZza = zzkr.zzb().zza(zzi(zzszVar), zzcp.zza());
                iZzk = zzszVar.zzk() - 2;
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
            if (iZzk == 1) {
                zzbrVar = zzbr.zza;
            } else if (iZzk == 2) {
                zzbrVar = zzbr.zzb;
            } else {
                if (iZzk != 3) {
                    throw new GeneralSecurityException("Unknown key status");
                }
                zzbrVar = zzbr.zzc;
            }
            arrayList.add(new zzbv(zzbjVarZza, zzbrVar, iZza, iZza == zztaVar.zzb(), null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static void zzl(zzta zztaVar) throws GeneralSecurityException {
        if (zztaVar == null || zztaVar.zza() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    @Nullable
    private static final Object zzm(zzbj zzbjVar, Class cls) throws GeneralSecurityException {
        try {
            int i = zzco.zza;
            return zzkq.zza().zzc(zzbjVar, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public final String toString() {
        return zzcq.zza(this.zza).toString();
    }

    public final zztf zzd() {
        return zzcq.zza(this.zza);
    }

    public final Object zze(Class cls) throws GeneralSecurityException {
        Class clsZzd = zzco.zzd(cls);
        if (clsZzd == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(String.valueOf(cls.getName())));
        }
        zzta zztaVar = this.zza;
        Charset charset = zzcq.zza;
        int iZzb = zztaVar.zzb();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (zzsz zzszVar : zztaVar.zzh()) {
            if (zzszVar.zzk() == 3) {
                if (!zzszVar.zzi()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzszVar.zza())));
                }
                if (zzszVar.zze() == zztt.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzszVar.zza())));
                }
                if (zzszVar.zzk() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzszVar.zza())));
                }
                if (zzszVar.zza() == iZzb) {
                    if (z) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                z2 &= zzszVar.zzb().zzb() == zzsm.ASYMMETRIC_PUBLIC;
                i++;
            }
        }
        if (i == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzce zzceVar = new zzce(clsZzd, null);
        zzceVar.zzc(this.zzc);
        for (int i2 = 0; i2 < this.zza.zza(); i2++) {
            zzsz zzszVarZzd = this.zza.zzd(i2);
            if (zzszVarZzd.zzk() == 3) {
                Object objZzj = zzj(zzszVarZzd, clsZzd);
                Object objZzm = this.zzb.get(i2) != null ? zzm(((zzbv) this.zzb.get(i2)).zza(), clsZzd) : null;
                if (objZzm == null && objZzj == null) {
                    throw new GeneralSecurityException("Unable to get primitive " + clsZzd.toString() + " for key of type " + zzszVarZzd.zzb().zzf());
                }
                if (zzszVarZzd.zza() == this.zza.zzb()) {
                    zzceVar.zzb(objZzm, objZzj, zzszVarZzd);
                } else {
                    zzceVar.zza(objZzm, objZzj, zzszVarZzd);
                }
            }
        }
        return zzkq.zza().zzd(zzceVar.zzd(), cls);
    }

    public final void zzf(zzby zzbyVar, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        zzta zztaVar = this.zza;
        byte[] bArrZzb = zzbbVar.zzb(zztaVar.zzq(), bArr);
        try {
            if (!zzta.zzg(zzbbVar.zza(bArrZzb, bArr), zzafx.zza()).equals(zztaVar)) {
                throw new GeneralSecurityException("cannot encrypt keyset");
            }
            int length = bArrZzb.length;
            zzri zzriVarZza = zzrj.zza();
            zzriVarZza.zza(zzaff.zzn(bArrZzb, 0, length));
            zzriVarZza.zzb(zzcq.zza(zztaVar));
            zzbyVar.zzb((zzrj) zzriVarZza.zzi());
        } catch (zzags unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public final void zzg(zzby zzbyVar) throws GeneralSecurityException, IOException {
        for (zzsz zzszVar : this.zza.zzh()) {
            if (zzszVar.zzb().zzb() == zzsm.UNKNOWN_KEYMATERIAL || zzszVar.zzb().zzb() == zzsm.SYMMETRIC || zzszVar.zzb().zzb() == zzsm.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", zzszVar.zzb().zzb().name(), zzszVar.zzb().zzf()));
            }
        }
        zzbyVar.zzc(this.zza);
    }

    public final zzbw zzb() throws GeneralSecurityException {
        if (this.zza == null) {
            throw new GeneralSecurityException("cleartext keyset is not available");
        }
        zzsx zzsxVarZzc = zzta.zzc();
        for (zzsz zzszVar : this.zza.zzh()) {
            zzsn zzsnVarZzb = zzszVar.zzb();
            if (zzsnVarZzb.zzb() != zzsm.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException("The keyset contains a non-private key");
            }
            String strZzf = zzsnVarZzb.zzf();
            zzaff zzaffVarZze = zzsnVarZzb.zze();
            zzbk zzbkVarZza = zzco.zza(strZzf);
            if (!(zzbkVarZza instanceof zzcl)) {
                throw new GeneralSecurityException("manager for key type " + strZzf + " is not a PrivateKeyManager");
            }
            zzsn zzsnVarZzf = ((zzcl) zzbkVarZza).zzf(zzaffVarZze);
            zzco.zza(zzsnVarZzf.zzf()).zzc(zzsnVarZzf.zze());
            zzsy zzsyVar = (zzsy) zzszVar.zzu();
            zzsyVar.zza(zzsnVarZzf);
            zzsxVarZzc.zzb((zzsz) zzsyVar.zzi());
        }
        zzsxVarZzc.zzc(this.zza.zzb());
        return zza((zzta) zzsxVarZzc.zzi());
    }

    final zzta zzc() {
        return this.zza;
    }
}
