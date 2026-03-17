package com.google.android.gms.internal.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.FullWalletRequest;
import com.google.android.gms.wallet.Wallet;

/* JADX INFO: loaded from: classes9.dex */
final class zzab extends Wallet.zzb {
    private final /* synthetic */ int val$requestCode;
    private final /* synthetic */ FullWalletRequest zzgg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzab(zzy zzyVar, GoogleApiClient googleApiClient, FullWalletRequest fullWalletRequest, int i) {
        super(googleApiClient);
        this.zzgg = fullWalletRequest;
        this.val$requestCode = i;
    }

    @Override // com.google.android.gms.wallet.Wallet.zza
    /* JADX INFO: renamed from: zza */
    public final void doExecute(zzaf zzafVar) {
        zzafVar.zza(this.zzgg, this.val$requestCode);
        setResult(Status.RESULT_SUCCESS);
    }

    @Override // com.google.android.gms.wallet.Wallet.zza, com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzaf) anyClient);
    }
}
