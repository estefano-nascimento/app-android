package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzgz;
import com.google.android.recaptcha.internal.zzhf;

/* JADX INFO: loaded from: classes5.dex */
public class zzgz<MessageType extends zzhf<MessageType, BuilderType>, BuilderType extends zzgz<MessageType, BuilderType>> extends zzeq<MessageType, BuilderType> {
    protected zzhf zza;
    private final zzhf zzb;

    protected zzgz(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzF()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzs();
    }

    private static void zzd(Object obj, Object obj2) {
        zziy.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    @Override // com.google.android.recaptcha.internal.zzeq
    protected final /* synthetic */ zzeq zzb(zzer zzerVar) {
        zzg((zzhf) zzerVar);
        return this;
    }

    @Override // com.google.android.recaptcha.internal.zzeq
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzgz zza() {
        zzgz zzgzVar = (zzgz) this.zzb.zzh(5, null, null);
        zzgzVar.zza = zzk();
        return zzgzVar;
    }

    public final zzgz zzg(zzhf zzhfVar) {
        if (!this.zzb.equals(zzhfVar)) {
            if (!this.zza.zzF()) {
                zzn();
            }
            zzd(this.zza, zzhfVar);
        }
        return this;
    }

    @Override // com.google.android.recaptcha.internal.zzio
    /* JADX INFO: renamed from: zzh */
    public final MessageType zzj() {
        MessageType messagetype = (MessageType) zzk();
        if (messagetype.zzo()) {
            return messagetype;
        }
        throw new zzjv(messagetype);
    }

    @Override // com.google.android.recaptcha.internal.zzio
    /* JADX INFO: renamed from: zzi */
    public MessageType zzk() {
        if (!this.zza.zzF()) {
            return (MessageType) this.zza;
        }
        this.zza.zzA();
        return (MessageType) this.zza;
    }

    protected final void zzm() {
        if (this.zza.zzF()) {
            return;
        }
        zzn();
    }

    protected void zzn() {
        zzhf zzhfVarZzs = this.zzb.zzs();
        zzd(zzhfVarZzs, this.zza);
        this.zza = zzhfVarZzs;
    }

    @Override // com.google.android.recaptcha.internal.zziq
    public final boolean zzo() {
        return zzhf.zzE(this.zza, false);
    }

    @Override // com.google.android.recaptcha.internal.zziq
    public final /* synthetic */ zzip zzX() {
        return this.zzb;
    }
}
