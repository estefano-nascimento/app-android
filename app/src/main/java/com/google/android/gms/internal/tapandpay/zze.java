package com.google.android.gms.internal.tapandpay;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tapandpay.firstparty.RetrieveInAppPaymentCredentialResponse;
import com.google.android.gms.tapandpay.globalactions.GetGlobalActionCardsResponse;
import com.google.android.gms.tapandpay.issuer.TokenInfo;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tapandpay.quickaccesswallet.QuickAccessWalletConfig;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zze extends zzb implements zzf {
    public zze() {
        super("com.google.android.gms.tapandpay.internal.ITapAndPayServiceCallbacks");
    }

    @Override // com.google.android.gms.internal.tapandpay.zzb
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 2:
                zzd((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 3:
                zze((Status) zzc.zzb(parcel, Status.CREATOR), (Bundle) zzc.zzb(parcel, Bundle.CREATOR));
                return true;
            case 4:
                zzf((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzp) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzp.CREATOR));
                return true;
            case 5:
                zzg((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 6:
                zzh((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 7:
            case 16:
            case 32:
            case 33:
            case 34:
            default:
                return false;
            case 8:
                zzi((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzj) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzj.CREATOR));
                return true;
            case 9:
                zzb((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 10:
                zzc();
                return true;
            case 11:
                zzj((Status) zzc.zzb(parcel, Status.CREATOR), zzc.zza(parcel));
                return true;
            case 12:
                zzk((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 13:
                zzl((Status) zzc.zzb(parcel, Status.CREATOR), zzc.zza(parcel));
                return true;
            case 14:
                zzm((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 15:
                zzn((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzl) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzl.CREATOR));
                return true;
            case 17:
                zzo((Status) zzc.zzb(parcel, Status.CREATOR), (RetrieveInAppPaymentCredentialResponse) zzc.zzb(parcel, RetrieveInAppPaymentCredentialResponse.CREATOR));
                return true;
            case 18:
                zzp((Status) zzc.zzb(parcel, Status.CREATOR), parcel.readString());
                return true;
            case 19:
                zzq((Status) zzc.zzb(parcel, Status.CREATOR), parcel.readString());
                return true;
            case 20:
                zzr((Status) zzc.zzb(parcel, Status.CREATOR), (TokenStatus) zzc.zzb(parcel, TokenStatus.CREATOR));
                return true;
            case 21:
                zzs((Status) zzc.zzb(parcel, Status.CREATOR), zzc.zza(parcel));
                return true;
            case 22:
                zzt((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 23:
                zzu((Status) zzc.zzb(parcel, Status.CREATOR), parcel.readString());
                return true;
            case 24:
                zzv((Status) zzc.zzb(parcel, Status.CREATOR), parcel.readString());
                return true;
            case 25:
                zzw((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 26:
                zzx((Status) zzc.zzb(parcel, Status.CREATOR), zzc.zza(parcel));
                return true;
            case 27:
                zzy((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzad) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzad.CREATOR));
                return true;
            case 28:
                zzz((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzz) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzz.CREATOR));
                return true;
            case 29:
                zzA((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 30:
                zzB((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzr) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzr.CREATOR));
                return true;
            case 31:
                zzC((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzn) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzn.CREATOR));
                return true;
            case 35:
                zzD((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzab) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzab.CREATOR));
                return true;
            case 36:
                zzE((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzar) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzar.CREATOR));
                return true;
            case 37:
                zzF((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 38:
                zzG((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 39:
                zzH((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzv) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzv.CREATOR));
                return true;
            case 40:
                zzI((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 41:
                zzJ((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzap) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzap.CREATOR));
                return true;
            case 42:
                zzK((Status) zzc.zzb(parcel, Status.CREATOR), (GetGlobalActionCardsResponse) zzc.zzb(parcel, GetGlobalActionCardsResponse.CREATOR));
                return true;
            case 43:
                zzL((Status) zzc.zzb(parcel, Status.CREATOR), parcel.readString());
                return true;
            case 44:
                zzM((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 45:
                zzN((Status) zzc.zzb(parcel, Status.CREATOR));
                return true;
            case 46:
                zzO((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzx) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzx.CREATOR));
                return true;
            case 47:
                zzP((Status) zzc.zzb(parcel, Status.CREATOR), (QuickAccessWalletConfig) zzc.zzb(parcel, QuickAccessWalletConfig.CREATOR));
                return true;
            case 48:
                zzQ((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzt) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzt.CREATOR));
                return true;
            case 49:
                zzR((Status) zzc.zzb(parcel, Status.CREATOR), zzc.zza(parcel));
                return true;
            case 50:
                zzS((Status) zzc.zzb(parcel, Status.CREATOR), (TokenInfo[]) parcel.createTypedArray(TokenInfo.CREATOR));
                return true;
            case 51:
                zzT((Status) zzc.zzb(parcel, Status.CREATOR), (com.google.android.gms.tapandpay.firstparty.zzg) zzc.zzb(parcel, com.google.android.gms.tapandpay.firstparty.zzg.CREATOR));
                return true;
        }
    }
}
