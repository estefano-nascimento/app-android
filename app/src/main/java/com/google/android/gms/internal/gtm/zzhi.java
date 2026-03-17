package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzhi extends zzat implements zzhj {
    public zzhi() {
        super("com.google.android.gms.tagmanager.internal.ITagManagerService");
    }

    public static zzhj zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tagmanager.internal.ITagManagerService");
        return iInterfaceQueryLocalInterface instanceof zzhj ? (zzhj) iInterfaceQueryLocalInterface : new zzhh(iBinder);
    }

    @Override // com.google.android.gms.internal.gtm.zzat
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzhg zzheVar;
        if (i == 1) {
            zzg(parcel.readString(), parcel.readString(), parcel.readString());
        } else if (i == 2) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzheVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.tagmanager.internal.ITagManagerLoadContainerCallback");
                zzheVar = iInterfaceQueryLocalInterface instanceof zzhg ? (zzhg) iInterfaceQueryLocalInterface : new zzhe(strongBinder);
            }
            zzh(string, string2, string3, zzheVar);
        } else if (i == 3) {
            zzi();
        } else if (i == 101) {
            zzf(parcel.readString(), (Bundle) zzau.zza(parcel, Bundle.CREATOR), parcel.readString(), parcel.readLong(), zzau.zzf(parcel));
        } else {
            if (i != 102) {
                return false;
            }
            zze();
        }
        parcel2.writeNoException();
        return true;
    }
}
