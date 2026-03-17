package com.google.android.gms.internal.p003firebaseauthapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.internal.zzak;
import com.google.firebase.auth.internal.zzaq;

/* JADX INFO: loaded from: classes5.dex */
final class zzabg implements zzaag {
    final /* synthetic */ zzabj zza;

    private final void zzr(zzabh zzabhVar) {
        this.zza.zzm.execute(new zzabf(this, zzabhVar));
    }

    private final void zzs(Status status, AuthCredential authCredential, String str, String str2) {
        zzabj.zzk(this.zza, status);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzt = authCredential;
        zzabjVar.zzu = str;
        zzabjVar.zzv = str2;
        zzaq zzaqVar = zzabjVar.zzj;
        if (zzaqVar != null) {
            zzaqVar.zzb(status);
        }
        this.zza.zzl(status);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zza(String str) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 8, "Unexpected response type " + i);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzs = str;
        zzabjVar.zza = true;
        zzr(new zzabd(this, str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzb(String str) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 8, "Unexpected response type " + i);
        this.zza.zzs = str;
        zzr(new zzabb(this, str));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzc(zzacl zzaclVar) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 3, "Unexpected response type " + i);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzp = zzaclVar;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzd() throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 5, "Unexpected response type " + i);
        zzabj.zzj(this.zza);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zze(zzwp zzwpVar) {
        zzs(zzwpVar.zza(), zzwpVar.zzb(), zzwpVar.zzc(), zzwpVar.zzd());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzf(zzwq zzwqVar) {
        zzabj zzabjVar = this.zza;
        zzabjVar.zzw = zzwqVar;
        zzabjVar.zzl(zzak.zza("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzg(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 2, "Unexpected response type " + i);
        zzs(status, phoneAuthCredential, null, null);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzh(Status status) throws RemoteException {
        String statusMessage = status.getStatusMessage();
        if (statusMessage != null) {
            if (statusMessage.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081);
            } else if (statusMessage.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082);
            } else if (statusMessage.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083);
            } else if (statusMessage.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084);
            } else if (statusMessage.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085);
            } else if (statusMessage.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086);
            } else if (statusMessage.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087);
            } else if (statusMessage.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088);
            } else if (statusMessage.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089);
            } else if (statusMessage.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090);
            }
        }
        zzabj zzabjVar = this.zza;
        if (zzabjVar.zze == 8) {
            zzabjVar.zza = true;
            zzr(new zzabe(this, status));
        } else {
            zzabj.zzk(zzabjVar, status);
            this.zza.zzl(status);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzi(zzadc zzadcVar) throws RemoteException {
        zzabj zzabjVar = this.zza;
        zzabjVar.zzy = zzadcVar;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzj(zzadf zzadfVar) throws RemoteException {
        zzabj zzabjVar = this.zza;
        zzabjVar.zzx = zzadfVar;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzk(zzadg zzadgVar, zzacx zzacxVar) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 2, "Unexpected response type: " + i);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzn = zzadgVar;
        zzabjVar.zzo = zzacxVar;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzl(zzado zzadoVar) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 4, "Unexpected response type " + i);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzq = zzadoVar;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzm() throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 6, "Unexpected response type " + i);
        zzabj.zzj(this.zza);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzn(String str) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 7, "Unexpected response type " + i);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzr = str;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzo() throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 9, "Unexpected response type " + i);
        zzabj.zzj(this.zza);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzp(zzadg zzadgVar) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 1, "Unexpected response type: " + i);
        zzabj zzabjVar = this.zza;
        zzabjVar.zzn = zzadgVar;
        zzabj.zzj(zzabjVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaag
    public final void zzq(PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        int i = this.zza.zze;
        Preconditions.checkState(i == 8, "Unexpected response type " + i);
        this.zza.zza = true;
        zzr(new zzabc(this, phoneAuthCredential));
    }

    zzabg(zzabj zzabjVar) {
        this.zza = zzabjVar;
    }
}
