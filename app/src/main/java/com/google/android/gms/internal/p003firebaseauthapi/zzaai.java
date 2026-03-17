package com.google.android.gms.internal.p003firebaseauthapi;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.MultiFactorAssertion;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneMultiFactorAssertion;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.zzat;

/* JADX INFO: loaded from: classes5.dex */
public final class zzaai {
    private static final Logger zza = new Logger("FirebaseAuth", "FirebaseAuthFallback:");
    private final zzyk zzb;
    private final zzacd zzc;

    zzaai(FirebaseApp firebaseApp) {
        Preconditions.checkNotNull(firebaseApp);
        Context applicationContext = firebaseApp.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.zzb = new zzyk(new zzaaw(firebaseApp, zzaav.zza(), null, null, null));
        this.zzc = new zzacd(applicationContext);
    }

    private static boolean zzI(long j, boolean z) {
        if (j > 0 && z) {
            return true;
        }
        zza.w("App hash will not be appended to the request.", new Object[0]);
        return false;
    }

    public final void zzA(zzwk zzwkVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzaagVar);
        Preconditions.checkNotNull(zzwkVar);
        this.zzb.zzF(zzabt.zza((PhoneAuthCredential) Preconditions.checkNotNull(zzwkVar.zza())), new zzaah(zzaagVar, zza));
    }

    public final void zzB(zzwl zzwlVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwlVar);
        Preconditions.checkNotNull(zzaagVar);
        String strZzd = zzwlVar.zzd();
        zzaah zzaahVar = new zzaah(zzaagVar, zza);
        if (this.zzc.zzk(strZzd)) {
            if (!zzwlVar.zzh()) {
                this.zzc.zzh(zzaahVar, strZzd);
                return;
            }
            this.zzc.zzi(strZzd);
        }
        long jZza = zzwlVar.zza();
        boolean zZzi = zzwlVar.zzi();
        zzadv zzadvVarZzb = zzadv.zzb(zzwlVar.zzb(), zzwlVar.zzd(), zzwlVar.zzc(), zzwlVar.zzf(), zzwlVar.zzg(), zzwlVar.zze());
        if (zzI(jZza, zZzi)) {
            zzadvVarZzb.zzd(new zzaci(this.zzc.zzb()));
        }
        this.zzc.zzj(strZzd, zzaahVar, jZza, zZzi);
        this.zzb.zzG(zzadvVarZzb, new zzaca(this.zzc, zzaahVar, strZzd));
    }

    public final void zzC(zzwm zzwmVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwmVar);
        Preconditions.checkNotNull(zzaagVar);
        String phoneNumber = zzwmVar.zzb().getPhoneNumber();
        zzaah zzaahVar = new zzaah(zzaagVar, zza);
        if (this.zzc.zzk(phoneNumber)) {
            if (!zzwmVar.zzh()) {
                this.zzc.zzh(zzaahVar, phoneNumber);
                return;
            }
            this.zzc.zzi(phoneNumber);
        }
        long jZza = zzwmVar.zza();
        boolean zZzi = zzwmVar.zzi();
        zzadx zzadxVarZzb = zzadx.zzb(zzwmVar.zzd(), zzwmVar.zzb().getUid(), zzwmVar.zzb().getPhoneNumber(), zzwmVar.zzc(), zzwmVar.zzf(), zzwmVar.zzg(), zzwmVar.zze());
        if (zzI(jZza, zZzi)) {
            zzadxVarZzb.zzd(new zzaci(this.zzc.zzb()));
        }
        this.zzc.zzj(phoneNumber, zzaahVar, jZza, zZzi);
        this.zzb.zzH(zzadxVarZzb, new zzaca(this.zzc, zzaahVar, phoneNumber));
    }

    public final void zzD(zzwn zzwnVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwnVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzI(zzwnVar.zza(), zzwnVar.zzb(), new zzaah(zzaagVar, zza));
    }

    public final void zzE(String str, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzJ(str, new zzaah(zzaagVar, zza));
    }

    public final void zzF(String str, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzK(str, str2, new zzaah(zzaagVar, zza));
    }

    public final void zzG(String str, UserProfileChangeRequest userProfileChangeRequest, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(userProfileChangeRequest);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzL(str, userProfileChangeRequest, new zzaah(zzaagVar, zza));
    }

    public final void zzH(zzwo zzwoVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwoVar);
        this.zzb.zzM(zzacz.zzc(zzwoVar.zza(), zzwoVar.zzb(), zzwoVar.zzc()), new zzaah(zzaagVar, zza));
    }

    public final void zza(String str, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzg(str, str2, new zzaah(zzaagVar, zza));
    }

    public final void zzb(String str, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzh(str, str2, new zzaah(zzaagVar, zza));
    }

    public final void zzc(String str, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzi(str, str2, new zzaah(zzaagVar, zza));
    }

    public final void zzd(String str, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzj(str, str2, new zzaah(zzaagVar, zza));
    }

    public final void zze(zzwa zzwaVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwaVar);
        Preconditions.checkNotEmpty(zzwaVar.zza());
        Preconditions.checkNotEmpty(zzwaVar.zzb());
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzk(zzwaVar.zza(), zzwaVar.zzb(), zzwaVar.zzc(), new zzaah(zzaagVar, zza));
    }

    public final void zzf(String str, String str2, String str3, String str4, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzl(str, str2, str3, str4, new zzaah(zzaagVar, zza));
    }

    public final void zzg(String str, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzm(str, new zzaah(zzaagVar, zza));
    }

    public final void zzh(zzwb zzwbVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwbVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzn(zzacp.zzb(zzwbVar.zzb(), (String) Preconditions.checkNotNull(zzwbVar.zza().zzg()), (String) Preconditions.checkNotNull(zzwbVar.zza().getSmsCode()), zzwbVar.zzc()), zzwbVar.zzb(), new zzaah(zzaagVar, zza));
    }

    public final void zzi(String str, MultiFactorAssertion multiFactorAssertion, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(multiFactorAssertion);
        Preconditions.checkNotNull(zzaagVar);
        if (multiFactorAssertion instanceof PhoneMultiFactorAssertion) {
            PhoneAuthCredential phoneAuthCredentialZza = ((PhoneMultiFactorAssertion) multiFactorAssertion).zza();
            this.zzb.zzN(zzacs.zzb(str, (String) Preconditions.checkNotNull(phoneAuthCredentialZza.zzg()), (String) Preconditions.checkNotNull(phoneAuthCredentialZza.getSmsCode()), str2), new zzaah(zzaagVar, zza));
        } else {
            if (!(multiFactorAssertion instanceof zzat)) {
                throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
            }
            throw null;
        }
    }

    public final void zzj(String str, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzo(str, new zzaah(zzaagVar, zza));
    }

    public final void zzk(zzwc zzwcVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwcVar);
        this.zzb.zzp(zzadb.zzb(), new zzaah(zzaagVar, zza));
    }

    public final void zzl(String str, String str2, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        this.zzb.zzq(str, str2, new zzaah(zzaagVar, zza));
    }

    public final void zzm(zzwd zzwdVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwdVar);
        this.zzb.zzr(zzade.zzb(zzwdVar.zzb(), zzwdVar.zza()), new zzaah(zzaagVar, zza));
    }

    public final void zzn(String str, String str2, String str3, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzs(str, str2, str3, new zzaah(zzaagVar, zza));
    }

    public final void zzo(String str, zzaec zzaecVar, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaecVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzt(str, zzaecVar, new zzaah(zzaagVar, zza));
    }

    public final void zzp(zzwe zzweVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzaagVar);
        Preconditions.checkNotNull(zzweVar);
        PhoneAuthCredential phoneAuthCredential = (PhoneAuthCredential) Preconditions.checkNotNull(zzweVar.zza());
        this.zzb.zzu(Preconditions.checkNotEmpty(zzweVar.zzb()), zzabt.zza(phoneAuthCredential), new zzaah(zzaagVar, zza));
    }

    public final void zzq(String str, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzv(str, new zzaah(zzaagVar, zza));
    }

    public final void zzr(zzwf zzwfVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwfVar);
        Preconditions.checkNotEmpty(zzwfVar.zzb());
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzw(zzwfVar.zzb(), zzwfVar.zza(), new zzaah(zzaagVar, zza));
    }

    public final void zzs(zzwg zzwgVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwgVar);
        Preconditions.checkNotEmpty(zzwgVar.zzc());
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzx(zzwgVar.zzc(), zzwgVar.zza(), zzwgVar.zzd(), zzwgVar.zzb(), new zzaah(zzaagVar, zza));
    }

    public final void zzt(zzwh zzwhVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzaagVar);
        Preconditions.checkNotNull(zzwhVar);
        zzadp zzadpVar = (zzadp) Preconditions.checkNotNull(zzwhVar.zza());
        String strZzd = zzadpVar.zzd();
        zzaah zzaahVar = new zzaah(zzaagVar, zza);
        if (this.zzc.zzk(strZzd)) {
            if (!zzadpVar.zzf()) {
                this.zzc.zzh(zzaahVar, strZzd);
                return;
            }
            this.zzc.zzi(strZzd);
        }
        long jZzb = zzadpVar.zzb();
        boolean zZzg = zzadpVar.zzg();
        if (zzI(jZzb, zZzg)) {
            zzadpVar.zze(new zzaci(this.zzc.zzb()));
        }
        this.zzc.zzj(strZzd, zzaahVar, jZzb, zZzg);
        this.zzb.zzy(zzadpVar, new zzaca(this.zzc, zzaahVar, strZzd));
    }

    public final void zzu(zzwi zzwiVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwiVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzz(zzwiVar.zza(), new zzaah(zzaagVar, zza));
    }

    public final void zzv(String str, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzA(str, new zzaah(zzaagVar, zza));
    }

    public final void zzw(zzaec zzaecVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzaecVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzB(zzaecVar, new zzaah(zzaagVar, zza));
    }

    public final void zzx(zzaef zzaefVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzaefVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzC(zzaefVar, new zzaah(zzaagVar, zza));
    }

    public final void zzy(String str, String str2, String str3, String str4, zzaag zzaagVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzaagVar);
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzD(str, str2, str3, str4, new zzaah(zzaagVar, zza));
    }

    public final void zzz(zzwj zzwjVar, zzaag zzaagVar) {
        Preconditions.checkNotNull(zzwjVar);
        Preconditions.checkNotNull(zzwjVar.zza());
        Preconditions.checkNotNull(zzaagVar);
        this.zzb.zzE(zzwjVar.zza(), zzwjVar.zzb(), new zzaah(zzaagVar, zza));
    }
}
