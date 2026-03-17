package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.wallet.CreateWalletObjectsRequest;
import com.google.android.gms.wallet.FullWalletRequest;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.MaskedWalletRequest;
import com.google.android.gms.wallet.PaymentDataRequest;

/* JADX INFO: loaded from: classes9.dex */
public final class zzt extends zza implements zzs {
    zzt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wallet.internal.IOwService");
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(MaskedWalletRequest maskedWalletRequest, Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, maskedWalletRequest);
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(1, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(FullWalletRequest fullWalletRequest, Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, fullWalletRequest);
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(2, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(String str, String str2, Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        parcelObtainAndWriteInterfaceToken.writeString(str);
        parcelObtainAndWriteInterfaceToken.writeString(str2);
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(3, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(5, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(CreateWalletObjectsRequest createWalletObjectsRequest, Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, createWalletObjectsRequest);
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(6, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(IsReadyToPayRequest isReadyToPayRequest, Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, isReadyToPayRequest);
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(14, parcelObtainAndWriteInterfaceToken);
    }

    @Override // com.google.android.gms.internal.wallet.zzs
    public final void zza(PaymentDataRequest paymentDataRequest, Bundle bundle, zzw zzwVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, paymentDataRequest);
        zzc.zza(parcelObtainAndWriteInterfaceToken, bundle);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzwVar);
        transactOneway(19, parcelObtainAndWriteInterfaceToken);
    }
}
