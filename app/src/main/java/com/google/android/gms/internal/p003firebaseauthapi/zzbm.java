package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
class zzbm implements zzbk {
    private final zzkh zza;
    private final Class zzb;

    public zzbm(zzkh zzkhVar, Class cls) {
        if (!zzkhVar.zzm().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", zzkhVar.toString(), cls.getName()));
        }
        this.zza = zzkhVar;
        this.zzb = cls;
    }

    private final zzbl zzf() {
        return new zzbl(this.zza.zza());
    }

    private final Object zzg(zzahp zzahpVar) throws GeneralSecurityException {
        if (Void.class.equals(this.zzb)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.zza.zze(zzahpVar);
        return this.zza.zzl(zzahpVar, this.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbk
    public final zzsn zza(zzaff zzaffVar) throws GeneralSecurityException {
        try {
            zzahp zzahpVarZza = zzf().zza(zzaffVar);
            zzsk zzskVarZza = zzsn.zza();
            zzskVarZza.zzb(this.zza.zzd());
            zzskVarZza.zzc(zzahpVarZza.zzo());
            zzskVarZza.zza(this.zza.zzb());
            return (zzsn) zzskVarZza.zzi();
        } catch (zzags e) {
            throw new GeneralSecurityException("Unexpected proto", e);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbk
    public final zzahp zzb(zzaff zzaffVar) throws GeneralSecurityException {
        try {
            return zzf().zza(zzaffVar);
        } catch (zzags e) {
            throw new GeneralSecurityException("Failures parsing proto of type ".concat(String.valueOf(this.zza.zza().zzg().getName())), e);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbk
    public final Object zzc(zzaff zzaffVar) throws GeneralSecurityException {
        try {
            return zzg(this.zza.zzc(zzaffVar));
        } catch (zzags e) {
            throw new GeneralSecurityException("Failures parsing proto of type ".concat(String.valueOf(this.zza.zzk().getName())), e);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbk
    public final Object zzd(zzahp zzahpVar) throws GeneralSecurityException {
        String strValueOf = String.valueOf(this.zza.zzk().getName());
        if (this.zza.zzk().isInstance(zzahpVar)) {
            return zzg(zzahpVar);
        }
        throw new GeneralSecurityException("Expected proto of type ".concat(strValueOf));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbk
    public final String zze() {
        return this.zza.zzd();
    }
}
