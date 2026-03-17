package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.internal.p003firebaseauthapi.zzagg;
import com.google.android.gms.internal.p003firebaseauthapi.zzagk;

/* JADX INFO: loaded from: classes9.dex */
public class zzagg<MessageType extends zzagk<MessageType, BuilderType>, BuilderType extends zzagg<MessageType, BuilderType>> extends zzaeo<MessageType, BuilderType> {
    protected zzagk zza;
    private final zzagk zzb;

    protected zzagg(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzL()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzw();
    }

    private static void zza(Object obj, Object obj2) {
        zzahx.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeo
    /* JADX INFO: renamed from: zzg */
    public final zzagg clone() {
        zzagg zzaggVar = (zzagg) this.zzb.zzj(5, null, null);
        zzaggVar.zza = zzk();
        return zzaggVar;
    }

    public final zzagg zzh(zzagk zzagkVar) {
        if (!this.zzb.equals(zzagkVar)) {
            if (!this.zza.zzL()) {
                zzn();
            }
            zza(this.zza, zzagkVar);
        }
        return this;
    }

    public final MessageType zzi() {
        MessageType messagetype = (MessageType) zzk();
        if (messagetype.zzK()) {
            return messagetype;
        }
        throw new zzair(messagetype);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaho
    /* JADX INFO: renamed from: zzj */
    public MessageType zzk() {
        if (!this.zza.zzL()) {
            return (MessageType) this.zza;
        }
        this.zza.zzF();
        return (MessageType) this.zza;
    }

    protected final void zzm() {
        if (this.zza.zzL()) {
            return;
        }
        zzn();
    }

    protected void zzn() {
        zzagk zzagkVarZzw = this.zzb.zzw();
        zza(zzagkVarZzw, this.zza);
        this.zza = zzagkVarZzw;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahq
    public final /* synthetic */ zzahp zzM() {
        throw null;
    }
}
