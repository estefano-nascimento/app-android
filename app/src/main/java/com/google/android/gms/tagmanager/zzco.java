package com.google.android.gms.tagmanager;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzco extends com.google.android.gms.internal.gtm.zzat implements zzcp {
    public zzco() {
        super("com.google.android.gms.tagmanager.IMeasurementProxy");
    }

    @Override // com.google.android.gms.internal.gtm.zzat
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            zzc(parcel.readString(), parcel.readString(), (Bundle) com.google.android.gms.internal.gtm.zzau.zza(parcel, Bundle.CREATOR), parcel.readLong());
            parcel2.writeNoException();
            return true;
        }
        if (i == 11) {
            Map mapZzb = zzb();
            parcel2.writeNoException();
            parcel2.writeMap(mapZzb);
            return true;
        }
        zzcm zzckVar = null;
        zzcj zzchVar = null;
        if (i == 21) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementInterceptor");
                zzckVar = iInterfaceQueryLocalInterface instanceof zzcm ? (zzcm) iInterfaceQueryLocalInterface : new zzck(strongBinder);
            }
            zze(zzckVar);
            parcel2.writeNoException();
            return true;
        }
        if (i != 22) {
            return false;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementEventListener");
            zzchVar = iInterfaceQueryLocalInterface2 instanceof zzcj ? (zzcj) iInterfaceQueryLocalInterface2 : new zzch(strongBinder2);
        }
        zzd(zzchVar);
        parcel2.writeNoException();
        return true;
    }
}
