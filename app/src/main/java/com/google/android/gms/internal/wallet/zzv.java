package com.google.android.gms.internal.wallet;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IFragmentWrapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.wallet.fragment.WalletFragmentOptions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzv extends zza implements zzu {
    zzv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.internal.IWalletDynamiteCreator");
    }

    @Override // com.google.android.gms.internal.wallet.zzu
    public final zzn zza(IObjectWrapper iObjectWrapper, IFragmentWrapper iFragmentWrapper, WalletFragmentOptions walletFragmentOptions, zzq zzqVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, iObjectWrapper);
        zzc.zza(parcelObtainAndWriteInterfaceToken, iFragmentWrapper);
        zzc.zza(parcelObtainAndWriteInterfaceToken, walletFragmentOptions);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzqVar);
        Parcel parcelTransactAndReadException = transactAndReadException(1, parcelObtainAndWriteInterfaceToken);
        zzn zznVarZza = zzo.zza(parcelTransactAndReadException.readStrongBinder());
        parcelTransactAndReadException.recycle();
        return zznVarZza;
    }
}
