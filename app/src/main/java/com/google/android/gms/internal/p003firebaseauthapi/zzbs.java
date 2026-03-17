package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbs {
    private final zzss zza;

    public static zzbs zze(String str, byte[] bArr, int i) {
        zzsr zzsrVarZza = zzss.zza();
        zzsrVarZza.zzb(str);
        zzaff zzaffVar = zzaff.zzb;
        zzsrVarZza.zzc(zzaff.zzn(bArr, 0, bArr.length));
        int i2 = i - 1;
        zzsrVarZza.zza(i2 != 0 ? i2 != 1 ? i2 != 2 ? zztt.CRUNCHY : zztt.RAW : zztt.LEGACY : zztt.TINK);
        return new zzbs((zzss) zzsrVarZza.zzi());
    }

    public final String zzb() {
        return this.zza.zzf();
    }

    public final byte[] zzc() {
        return this.zza.zze().zzq();
    }

    public final int zzd() {
        zztt zzttVarZzd = this.zza.zzd();
        zztt zzttVar = zztt.UNKNOWN_PREFIX;
        int iOrdinal = zzttVarZzd.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        return 4;
                    }
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
            }
        }
        return i;
    }

    final zzss zza() {
        return this.zza;
    }

    private zzbs(zzss zzssVar) {
        this.zza = zzssVar;
    }
}
