package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzahh implements zzaic {
    private static final zzahn zza = new zzahf();
    private final zzahn zzb;

    public zzahh() {
        zzahn zzahnVar;
        zzahn[] zzahnVarArr = new zzahn[2];
        zzahnVarArr[0] = zzagf.zza();
        try {
            zzahnVar = (zzahn) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzahnVar = zza;
        }
        zzahnVarArr[1] = zzahnVar;
        zzahg zzahgVar = new zzahg(zzahnVarArr);
        byte[] bArr = zzagq.zzd;
        this.zzb = zzahgVar;
    }

    private static boolean zzb(zzahm zzahmVar) {
        return zzahmVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaic
    public final zzaib zza(Class cls) {
        zzaid.zzE(cls);
        zzahm zzahmVarZzb = this.zzb.zzb(cls);
        return zzahmVarZzb.zzb() ? zzagk.class.isAssignableFrom(cls) ? zzaht.zzc(zzaid.zzA(), zzaga.zzb(), zzahmVarZzb.zza()) : zzaht.zzc(zzaid.zzy(), zzaga.zza(), zzahmVarZzb.zza()) : zzagk.class.isAssignableFrom(cls) ? zzb(zzahmVarZzb) ? zzahs.zzl(cls, zzahmVarZzb, zzahv.zzb(), zzahd.zze(), zzaid.zzA(), zzaga.zzb(), zzahl.zzb()) : zzahs.zzl(cls, zzahmVarZzb, zzahv.zzb(), zzahd.zze(), zzaid.zzA(), null, zzahl.zzb()) : zzb(zzahmVarZzb) ? zzahs.zzl(cls, zzahmVarZzb, zzahv.zza(), zzahd.zzd(), zzaid.zzy(), zzaga.zza(), zzahl.zza()) : zzahs.zzl(cls, zzahmVarZzb, zzahv.zza(), zzahd.zzd(), zzaid.zzz(), null, zzahl.zza());
    }
}
