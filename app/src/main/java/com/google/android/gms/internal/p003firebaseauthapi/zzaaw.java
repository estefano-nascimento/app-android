package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes9.dex */
final class zzaaw extends zzabp implements zzacg {
    zzaax zza;
    private zzaaq zzb;
    private zzaar zzc;
    private zzabu zzd;
    private final zzaav zze;
    private final FirebaseApp zzf;
    private final String zzg;

    zzaaw(FirebaseApp firebaseApp, zzaav zzaavVar, zzabu zzabuVar, zzaaq zzaaqVar, zzaar zzaarVar) {
        this.zzf = firebaseApp;
        String apiKey = firebaseApp.getOptions().getApiKey();
        this.zzg = apiKey;
        this.zze = (zzaav) Preconditions.checkNotNull(zzaavVar);
        zzy(null, null, null);
        zzach.zze(apiKey, this);
    }

    private final zzaax zzx() {
        if (this.zza == null) {
            FirebaseApp firebaseApp = this.zzf;
            this.zza = new zzaax(firebaseApp.getApplicationContext(), firebaseApp, this.zze.zzb());
        }
        return this.zza;
    }

    private final void zzy(zzabu zzabuVar, zzaaq zzaaqVar, zzaar zzaarVar) {
        this.zzd = null;
        this.zzb = null;
        this.zzc = null;
        String strZza = zzace.zza("firebear.secureToken");
        if (TextUtils.isEmpty(strZza)) {
            strZza = zzach.zzd(this.zzg);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for secureToken URL: ".concat(String.valueOf(strZza)));
        }
        if (this.zzd == null) {
            this.zzd = new zzabu(strZza, zzx());
        }
        String strZza2 = zzace.zza("firebear.identityToolkit");
        if (TextUtils.isEmpty(strZza2)) {
            strZza2 = zzach.zzb(this.zzg);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkit URL: ".concat(String.valueOf(strZza2)));
        }
        if (this.zzb == null) {
            this.zzb = new zzaaq(strZza2, zzx());
        }
        String strZza3 = zzace.zza("firebear.identityToolkitV2");
        if (TextUtils.isEmpty(strZza3)) {
            strZza3 = zzach.zzc(this.zzg);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkitV2 URL: ".concat(String.valueOf(strZza3)));
        }
        if (this.zzc == null) {
            this.zzc = new zzaar(strZza3, zzx());
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zza(zzack zzackVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzackVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/createAuthUri", this.zzg), zzackVar, zzaboVar, zzacl.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzb(zzacm zzacmVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzacmVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/deleteAccount", this.zzg), zzacmVar, zzaboVar, Void.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzc(zzacn zzacnVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzacnVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/emailLinkSignin", this.zzg), zzacnVar, zzaboVar, zzaco.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzd(zzacp zzacpVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzacpVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaar zzaarVar = this.zzc;
        zzabr.zzb(zzaarVar.zza("/accounts/mfaEnrollment:finalize", this.zzg), zzacpVar, zzaboVar, zzacq.class, zzaarVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zze(zzacu zzacuVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzacuVar);
        Preconditions.checkNotNull(zzaboVar);
        zzabu zzabuVar = this.zzd;
        zzabr.zzb(zzabuVar.zza("/token", this.zzg), zzacuVar, zzaboVar, zzadg.class, zzabuVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzf(zzacv zzacvVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzacvVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/getAccountInfo", this.zzg), zzacvVar, zzaboVar, zzacw.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzg(zzacz zzaczVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzaczVar);
        Preconditions.checkNotNull(zzaboVar);
        if (zzaczVar.zzb() != null) {
            zzx().zzc(zzaczVar.zzb().zze());
        }
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/getOobConfirmationCode", this.zzg), zzaczVar, zzaboVar, zzada.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzh(zzadb zzadbVar, zzabo zzaboVar) {
        Preconditions.checkNotNull(zzadbVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zza(zzaaqVar.zza("/getRecaptchaParam", this.zzg), zzaboVar, zzadc.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzi(zzade zzadeVar, zzabo zzaboVar) {
        Preconditions.checkNotNull(zzadeVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaar zzaarVar = this.zzc;
        zzabr.zza(zzaarVar.zza("/recaptchaConfig", this.zzg) + "&clientType=" + zzadeVar.zzc() + "&version=" + zzadeVar.zzd(), zzaboVar, zzadf.class, zzaarVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzacg
    public final void zzj() {
        zzy(null, null, null);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzk(zzadn zzadnVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzadnVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/resetPassword", this.zzg), zzadnVar, zzaboVar, zzado.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzl(zzadp zzadpVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzadpVar);
        Preconditions.checkNotNull(zzaboVar);
        if (!TextUtils.isEmpty(zzadpVar.zzc())) {
            zzx().zzc(zzadpVar.zzc());
        }
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/sendVerificationCode", this.zzg), zzadpVar, zzaboVar, zzadq.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzm(zzadr zzadrVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzadrVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/setAccountInfo", this.zzg), zzadrVar, zzaboVar, zzads.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzn(String str, zzabo zzaboVar) {
        Preconditions.checkNotNull(zzaboVar);
        zzx().zzb(str);
        ((zzyb) zzaboVar).zza.zzo();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzo(zzadt zzadtVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzadtVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/signupNewUser", this.zzg), zzadtVar, zzaboVar, zzadu.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzp(zzadv zzadvVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzadvVar);
        Preconditions.checkNotNull(zzaboVar);
        if (!TextUtils.isEmpty(zzadvVar.zzc())) {
            zzx().zzc(zzadvVar.zzc());
        }
        zzaar zzaarVar = this.zzc;
        zzabr.zzb(zzaarVar.zza("/accounts/mfaEnrollment:start", this.zzg), zzadvVar, zzaboVar, zzadw.class, zzaarVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzq(zzadx zzadxVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzadxVar);
        Preconditions.checkNotNull(zzaboVar);
        if (!TextUtils.isEmpty(zzadxVar.zzc())) {
            zzx().zzc(zzadxVar.zzc());
        }
        zzaar zzaarVar = this.zzc;
        zzabr.zzb(zzaarVar.zza("/accounts/mfaSignIn:start", this.zzg), zzadxVar, zzaboVar, zzady.class, zzaarVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzr(zzaec zzaecVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzaecVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/verifyAssertion", this.zzg), zzaecVar, zzaboVar, zzaee.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzs(zzaef zzaefVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzaefVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/verifyCustomToken", this.zzg), zzaefVar, zzaboVar, zzaeg.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzt(zzaeh zzaehVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzaehVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/verifyPassword", this.zzg), zzaehVar, zzaboVar, zzaei.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzu(zzaej zzaejVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzaejVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaaq zzaaqVar = this.zzb;
        zzabr.zzb(zzaaqVar.zza("/verifyPhoneNumber", this.zzg), zzaejVar, zzaboVar, zzaek.class, zzaaqVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzv(zzael zzaelVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzaelVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaar zzaarVar = this.zzc;
        zzabr.zzb(zzaarVar.zza("/accounts/mfaEnrollment:withdraw", this.zzg), zzaelVar, zzaboVar, zzaem.class, zzaarVar.zzb);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzabp
    public final void zzw(zzacs zzacsVar, zzabo zzaboVar) throws IllegalAccessException, InvocationTargetException {
        Preconditions.checkNotNull(zzacsVar);
        Preconditions.checkNotNull(zzaboVar);
        zzaar zzaarVar = this.zzc;
        zzabr.zzb(zzaarVar.zza("/accounts/mfaSignIn:finalize", this.zzg), zzacsVar, zzaboVar, zzacr.class, zzaarVar.zzb);
    }
}
