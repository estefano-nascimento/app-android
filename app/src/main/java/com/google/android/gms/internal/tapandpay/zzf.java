package com.google.android.gms.internal.tapandpay;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tapandpay.firstparty.RetrieveInAppPaymentCredentialResponse;
import com.google.android.gms.tapandpay.globalactions.GetGlobalActionCardsResponse;
import com.google.android.gms.tapandpay.issuer.TokenInfo;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tapandpay.quickaccesswallet.QuickAccessWalletConfig;

/* JADX INFO: loaded from: classes9.dex */
public interface zzf extends IInterface {
    void zzA(Status status) throws RemoteException;

    void zzB(Status status, com.google.android.gms.tapandpay.firstparty.zzr zzrVar) throws RemoteException;

    void zzC(Status status, com.google.android.gms.tapandpay.firstparty.zzn zznVar) throws RemoteException;

    void zzD(Status status, com.google.android.gms.tapandpay.firstparty.zzab zzabVar) throws RemoteException;

    void zzE(Status status, com.google.android.gms.tapandpay.firstparty.zzar zzarVar) throws RemoteException;

    void zzF(Status status) throws RemoteException;

    void zzG(Status status) throws RemoteException;

    void zzH(Status status, com.google.android.gms.tapandpay.firstparty.zzv zzvVar) throws RemoteException;

    void zzI(Status status) throws RemoteException;

    void zzJ(Status status, com.google.android.gms.tapandpay.firstparty.zzap zzapVar) throws RemoteException;

    void zzK(Status status, GetGlobalActionCardsResponse getGlobalActionCardsResponse) throws RemoteException;

    void zzL(Status status, String str) throws RemoteException;

    void zzM(Status status) throws RemoteException;

    void zzN(Status status) throws RemoteException;

    void zzO(Status status, com.google.android.gms.tapandpay.firstparty.zzx zzxVar) throws RemoteException;

    void zzP(Status status, QuickAccessWalletConfig quickAccessWalletConfig) throws RemoteException;

    void zzQ(Status status, com.google.android.gms.tapandpay.firstparty.zzt zztVar) throws RemoteException;

    void zzR(Status status, boolean z) throws RemoteException;

    void zzS(Status status, TokenInfo[] tokenInfoArr) throws RemoteException;

    void zzT(Status status, com.google.android.gms.tapandpay.firstparty.zzg zzgVar) throws RemoteException;

    void zzb(Status status) throws RemoteException;

    void zzc() throws RemoteException;

    void zzd(Status status) throws RemoteException;

    void zze(Status status, Bundle bundle) throws RemoteException;

    void zzf(Status status, com.google.android.gms.tapandpay.firstparty.zzp zzpVar) throws RemoteException;

    void zzg(Status status) throws RemoteException;

    void zzh(Status status) throws RemoteException;

    void zzi(Status status, com.google.android.gms.tapandpay.firstparty.zzj zzjVar) throws RemoteException;

    void zzj(Status status, boolean z) throws RemoteException;

    void zzk(Status status) throws RemoteException;

    void zzl(Status status, boolean z) throws RemoteException;

    void zzm(Status status) throws RemoteException;

    void zzn(Status status, com.google.android.gms.tapandpay.firstparty.zzl zzlVar) throws RemoteException;

    void zzo(Status status, RetrieveInAppPaymentCredentialResponse retrieveInAppPaymentCredentialResponse) throws RemoteException;

    void zzp(Status status, String str) throws RemoteException;

    void zzq(Status status, String str) throws RemoteException;

    void zzr(Status status, TokenStatus tokenStatus) throws RemoteException;

    void zzs(Status status, boolean z) throws RemoteException;

    void zzt(Status status) throws RemoteException;

    void zzu(Status status, String str) throws RemoteException;

    void zzv(Status status, String str) throws RemoteException;

    void zzw(Status status) throws RemoteException;

    void zzx(Status status, boolean z) throws RemoteException;

    void zzy(Status status, com.google.android.gms.tapandpay.firstparty.zzad zzadVar) throws RemoteException;

    void zzz(Status status, com.google.android.gms.tapandpay.firstparty.zzz zzzVar) throws RemoteException;
}
