package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzak;
import com.google.firebase.auth.zze;

/* JADX INFO: loaded from: classes5.dex */
public final class zzyk {
    private final zzabp zza;

    public zzyk(zzabp zzabpVar) {
        this.zza = (zzabp) Preconditions.checkNotNull(zzabpVar);
    }

    private final void zzO(String str, zzabo zzaboVar) {
        Preconditions.checkNotNull(zzaboVar);
        Preconditions.checkNotEmpty(str);
        zzadg zzadgVarZzd = zzadg.zzd(str);
        if (zzadgVarZzd.zzj()) {
            zzaboVar.zzb(zzadgVarZzd);
        } else {
            this.zza.zze(new zzacu(zzadgVarZzd.zzf()), new zzyj(this, zzaboVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzP(zzacn zzacnVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzacnVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzc(zzacnVar, new zzwu(this, zzaahVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzQ(zzadg zzadgVar, String str, String str2, Boolean bool, zze zzeVar, zzaah zzaahVar, zzabn zzabnVar) {
        Preconditions.checkNotNull(zzadgVar);
        Preconditions.checkNotNull(zzabnVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzf(new zzacv(zzadgVar.zze()), new zzwx(this, zzabnVar, str2, str, bool, zzeVar, zzaahVar, zzadgVar));
    }

    private final void zzR(zzacz zzaczVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzaczVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzg(zzaczVar, new zzyc(this, zzaahVar));
    }

    static /* synthetic */ void zzd(zzyk zzykVar, zzaee zzaeeVar, zzaah zzaahVar, zzabn zzabnVar) {
        if (zzaeeVar.zzp()) {
            zzaahVar.zze(new zzwp(zzaeeVar.zzn() ? new Status(FirebaseError.ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL) : zzak.zza(zzaeeVar.zze()), zzaeeVar.zzc(), zzaeeVar.zzd(), zzaeeVar.zzk()));
            return;
        }
        zzykVar.zzQ(new zzadg(zzaeeVar.zzj(), zzaeeVar.zzf(), Long.valueOf(zzaeeVar.zzb()), "Bearer"), zzaeeVar.zzi(), zzaeeVar.zzh(), Boolean.valueOf(zzaeeVar.zzo()), zzaeeVar.zzc(), zzaahVar, zzabnVar);
    }

    static /* synthetic */ void zze(zzyk zzykVar, zzaah zzaahVar, zzadg zzadgVar, zzadr zzadrVar, zzabn zzabnVar) {
        Preconditions.checkNotNull(zzaahVar);
        Preconditions.checkNotNull(zzadgVar);
        Preconditions.checkNotNull(zzadrVar);
        Preconditions.checkNotNull(zzabnVar);
        zzykVar.zza.zzf(new zzacv(zzadgVar.zze()), new zzwv(zzykVar, zzabnVar, zzaahVar, zzadgVar, zzadrVar));
    }

    static /* synthetic */ void zzf(zzyk zzykVar, zzaah zzaahVar, zzadg zzadgVar, zzacx zzacxVar, zzadr zzadrVar, zzabn zzabnVar) {
        Preconditions.checkNotNull(zzaahVar);
        Preconditions.checkNotNull(zzadgVar);
        Preconditions.checkNotNull(zzacxVar);
        Preconditions.checkNotNull(zzadrVar);
        Preconditions.checkNotNull(zzabnVar);
        zzykVar.zza.zzm(zzadrVar, new zzww(zzykVar, zzadrVar, zzacxVar, zzaahVar, zzadgVar, zzabnVar));
    }

    public final void zzA(String str, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzo(new zzadt(str), new zzye(this, zzaahVar));
    }

    public final void zzB(zzaec zzaecVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzaecVar);
        Preconditions.checkNotNull(zzaahVar);
        zzaecVar.zzd(true);
        this.zza.zzr(zzaecVar, new zzyd(this, zzaahVar));
    }

    public final void zzC(zzaef zzaefVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzaefVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzs(zzaefVar, new zzxq(this, zzaahVar));
    }

    public final void zzD(String str, String str2, String str3, String str4, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzt(new zzaeh(str, str2, str3, str4), new zzws(this, zzaahVar));
    }

    public final void zzE(EmailAuthCredential emailAuthCredential, String str, zzaah zzaahVar) {
        Preconditions.checkNotNull(emailAuthCredential);
        Preconditions.checkNotNull(zzaahVar);
        if (emailAuthCredential.zzh()) {
            zzO(emailAuthCredential.zzc(), new zzwt(this, emailAuthCredential, str, zzaahVar));
        } else {
            zzP(new zzacn(emailAuthCredential, null, str), zzaahVar);
        }
    }

    public final void zzF(zzaej zzaejVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzaejVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzu(zzaejVar, new zzxe(this, zzaahVar));
    }

    public final void zzG(zzadv zzadvVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzadvVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzp(zzadvVar, new zzxp(this, zzaahVar));
    }

    public final void zzH(zzadx zzadxVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzadxVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzq(zzadxVar, new zzxu(this, zzaahVar));
    }

    public final void zzI(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzxo(this, str2, zzaahVar));
    }

    public final void zzJ(String str, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzxk(this, zzaahVar));
    }

    public final void zzK(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str2, new zzxm(this, str, zzaahVar));
    }

    public final void zzL(String str, UserProfileChangeRequest userProfileChangeRequest, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(userProfileChangeRequest);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzyf(this, userProfileChangeRequest, zzaahVar));
    }

    public final void zzM(zzacz zzaczVar, zzaah zzaahVar) {
        zzR(zzaczVar, zzaahVar);
    }

    public final void zzN(zzacs zzacsVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzacsVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzw(zzacsVar, new zzxt(this, zzaahVar));
    }

    public final void zzg(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        zzadr zzadrVar = new zzadr();
        zzadrVar.zzf(str);
        zzadrVar.zzi(str2);
        this.zza.zzm(zzadrVar, new zzyi(this, zzaahVar));
    }

    public final void zzh(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzyg(this, str2, zzaahVar));
    }

    public final void zzi(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzyh(this, str2, zzaahVar));
    }

    public final void zzj(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzk(new zzadn(str, null, str2), new zzxa(this, zzaahVar));
    }

    public final void zzk(String str, String str2, String str3, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzk(new zzadn(str, str2, str3), new zzxc(this, zzaahVar));
    }

    public final void zzl(String str, String str2, String str3, String str4, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzo(new zzadt(str, str2, null, str3, str4), new zzwr(this, zzaahVar));
    }

    public final void zzm(String str, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzya(this, zzaahVar));
    }

    public final void zzn(zzacp zzacpVar, String str, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzacpVar);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzxs(this, zzacpVar, zzaahVar));
    }

    public final void zzo(String str, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zze(new zzacu(str), new zzxb(this, zzaahVar));
    }

    public final void zzp(zzadb zzadbVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzadbVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzh(zzadbVar, new zzxw(this, zzaahVar));
    }

    public final void zzq(String str, String str2, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zza(new zzack(str, str2), new zzwy(this, zzaahVar));
    }

    public final void zzr(zzade zzadeVar, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzadeVar);
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzi(zzadeVar, new zzxv(this, zzaahVar));
    }

    public final void zzs(String str, String str2, String str3, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str3, new zzxf(this, str, str2, zzaahVar));
    }

    public final void zzt(String str, zzaec zzaecVar, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaecVar);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzxj(this, zzaecVar, zzaahVar));
    }

    public final void zzu(String str, zzaej zzaejVar, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaejVar);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzxh(this, zzaejVar, zzaahVar));
    }

    public final void zzv(String str, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        zzO(str, new zzxy(this, zzaahVar));
    }

    public final void zzw(String str, ActionCodeSettings actionCodeSettings, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        zzacz zzaczVar = new zzacz(4);
        zzaczVar.zzh(str);
        if (actionCodeSettings != null) {
            zzaczVar.zzd(actionCodeSettings);
        }
        zzR(zzaczVar, zzaahVar);
    }

    public final void zzx(String str, ActionCodeSettings actionCodeSettings, String str2, String str3, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaahVar);
        zzacz zzaczVar = new zzacz(actionCodeSettings.zza());
        zzaczVar.zzf(str);
        zzaczVar.zzd(actionCodeSettings);
        zzaczVar.zzg(str2);
        zzaczVar.zze(str3);
        this.zza.zzg(zzaczVar, new zzwz(this, zzaahVar));
    }

    public final void zzy(zzadp zzadpVar, zzaah zzaahVar) {
        Preconditions.checkNotEmpty(zzadpVar.zzd());
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzl(zzadpVar, new zzxd(this, zzaahVar));
    }

    public final void zzz(String str, zzaah zzaahVar) {
        Preconditions.checkNotNull(zzaahVar);
        this.zza.zzn(str, new zzyb(this, zzaahVar));
    }
}
