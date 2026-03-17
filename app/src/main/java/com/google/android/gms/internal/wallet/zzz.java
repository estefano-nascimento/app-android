package com.google.android.gms.internal.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.Wallet;

/* JADX INFO: loaded from: classes9.dex */
final class zzz extends Wallet.zzb {
    private final /* synthetic */ int val$requestCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzz(zzy zzyVar, GoogleApiClient googleApiClient, int i) {
        super(googleApiClient);
        this.val$requestCode = i;
    }

    @Override // com.google.android.gms.wallet.Wallet.zza
    /* JADX INFO: renamed from: zza */
    public final void doExecute(zzaf zzafVar) {
        zzafVar.zzb(this.val$requestCode);
        setResult(Status.RESULT_SUCCESS);
    }

    @Override // com.google.android.gms.wallet.Wallet.zza, com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzaf) anyClient);
    }
}
