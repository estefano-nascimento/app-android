package com.google.android.gms.internal.tapandpay;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tapandpay.issuer.CreatePushTokenizeSessionRequest;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;

/* JADX INFO: loaded from: classes9.dex */
public final class zzd extends zza implements IInterface {
    zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tapandpay.internal.ITapAndPayService");
    }

    public final void zzc(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzfVar);
        zzb(10, parcelZza);
    }

    public final void zzd(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzfVar);
        zzb(21, parcelZza);
    }

    public final void zze(int i, String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzc.zzd(parcelZza, zzfVar);
        zzb(22, parcelZza);
    }

    public final void zzf(int i, String str, String str2, int i2, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeInt(i2);
        zzc.zzd(parcelZza, zzfVar);
        zzb(23, parcelZza);
    }

    public final void zzg(int i, String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzc.zzd(parcelZza, zzfVar);
        zzb(24, parcelZza);
    }

    public final void zzh(int i, String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzc.zzd(parcelZza, zzfVar);
        zzb(25, parcelZza);
    }

    public final void zzi(PushTokenizeRequest pushTokenizeRequest, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzc(parcelZza, pushTokenizeRequest);
        zzc.zzd(parcelZza, zzfVar);
        zzb(28, parcelZza);
    }

    public final void zzj(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzfVar);
        zzb(29, parcelZza);
    }

    public final void zzk(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzfVar);
        zzb(30, parcelZza);
    }

    public final void zzl(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzfVar);
        zzb(31, parcelZza);
    }

    public final void zzm(String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzc.zzd(parcelZza, zzfVar);
        zzb(61, parcelZza);
    }

    public final void zzn(CreatePushTokenizeSessionRequest createPushTokenizeSessionRequest, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzc(parcelZza, createPushTokenizeSessionRequest);
        zzc.zzd(parcelZza, zzfVar);
        zzb(67, parcelZza);
    }

    public final void zzo(String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzc.zzd(parcelZza, zzfVar);
        zzb(68, parcelZza);
    }

    public final void zzp(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, zzfVar);
        zzb(74, parcelZza);
    }
}
