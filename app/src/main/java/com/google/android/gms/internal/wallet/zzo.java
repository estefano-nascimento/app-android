package com.google.android.gms.internal.wallet;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzo extends zzb implements zzn {
    public static zzn zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.fragment.internal.IWalletFragmentDelegate");
        if (iInterfaceQueryLocalInterface instanceof zzn) {
            return (zzn) iInterfaceQueryLocalInterface;
        }
        return new zzp(iBinder);
    }
}
