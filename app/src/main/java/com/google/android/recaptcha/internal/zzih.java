package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzih implements zzjd {
    private static final zzin zza = new zzif();
    private final zzin zzb;

    public zzih() {
        zzin zzinVar;
        zzin[] zzinVarArr = new zzin[2];
        zzinVarArr[0] = zzgy.zza();
        try {
            zzinVar = (zzin) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzinVar = zza;
        }
        zzinVarArr[1] = zzinVar;
        this.zzb = new zzig(zzinVarArr);
    }

    private static boolean zzb(zzim zzimVar) {
        return zzimVar.zzc() - 1 != 1;
    }

    @Override // com.google.android.recaptcha.internal.zzjd
    public final zzjc zza(Class cls) {
        zzje.zzE(cls);
        zzim zzimVarZzb = this.zzb.zzb(cls);
        return zzimVarZzb.zzb() ? zzhf.class.isAssignableFrom(cls) ? zzit.zzc(zzje.zzz(), zzgt.zzb(), zzimVarZzb.zza()) : zzit.zzc(zzje.zzy(), zzgt.zza(), zzimVarZzb.zza()) : zzhf.class.isAssignableFrom(cls) ? zzb(zzimVarZzb) ? zzis.zzm(cls, zzimVarZzb, zziw.zzb(), zzid.zze(), zzje.zzz(), zzgt.zzb(), zzil.zzb()) : zzis.zzm(cls, zzimVarZzb, zziw.zzb(), zzid.zze(), zzje.zzz(), null, zzil.zzb()) : zzb(zzimVarZzb) ? zzis.zzm(cls, zzimVarZzb, zziw.zza(), zzid.zzd(), zzje.zzy(), zzgt.zza(), zzil.zza()) : zzis.zzm(cls, zzimVarZzb, zziw.zza(), zzid.zzd(), zzje.zzy(), null, zzil.zza());
    }
}
