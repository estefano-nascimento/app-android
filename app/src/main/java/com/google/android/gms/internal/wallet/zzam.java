package com.google.android.gms.internal.wallet;

import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.dynamic.IFragmentWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.wallet.fragment.WalletFragmentOptions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzam extends RemoteCreator<zzu> {
    private static zzam zzgn;

    public static zzn zza(Activity activity, IFragmentWrapper iFragmentWrapper, WalletFragmentOptions walletFragmentOptions, zzq zzqVar) throws GooglePlayServicesNotAvailableException {
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(activity, 12451000);
        if (iIsGooglePlayServicesAvailable != 0) {
            throw new GooglePlayServicesNotAvailableException(iIsGooglePlayServicesAvailable);
        }
        try {
            if (zzgn == null) {
                zzgn = new zzam();
            }
            return zzgn.getRemoteCreatorInstance(activity).zza(ObjectWrapper.wrap(activity), iFragmentWrapper, walletFragmentOptions, zzqVar);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        } catch (RemoteCreator.RemoteCreatorException e2) {
            throw new RuntimeException(e2);
        }
    }

    protected zzam() {
        super("com.google.android.gms.wallet.dynamite.WalletDynamiteCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ zzu getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.internal.IWalletDynamiteCreator");
        if (iInterfaceQueryLocalInterface instanceof zzu) {
            return (zzu) iInterfaceQueryLocalInterface;
        }
        return new zzv(iBinder);
    }
}
