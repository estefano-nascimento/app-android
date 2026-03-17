package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqp extends zzagk implements zzahq {
    private static final zzqp zzb;
    private zzss zzd;

    static {
        zzqp zzqpVar = new zzqp();
        zzb = zzqpVar;
        zzagk.zzH(zzqp.class, zzqpVar);
    }

    private zzqp() {
    }

    public static zzqo zza() {
        return (zzqo) zzb.zzt();
    }

    static /* synthetic */ void zze(zzqp zzqpVar, zzss zzssVar) {
        zzssVar.getClass();
        zzqpVar.zzd = zzssVar;
    }

    public final zzss zzd() {
        zzss zzssVar = this.zzd;
        return zzssVar == null ? zzss.zzc() : zzssVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagk
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzqp();
        }
        zzqn zzqnVar = null;
        if (i2 == 4) {
            return new zzqo(zzqnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public static zzqp zzc() {
        return zzb;
    }
}
