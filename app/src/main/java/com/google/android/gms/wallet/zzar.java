package com.google.android.gms.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes9.dex */
final class zzar extends TaskApiCall<com.google.android.gms.internal.wallet.zzaf, AutoResolvableVoidResult> {
    private final /* synthetic */ CreateWalletObjectsRequest zzev;

    zzar(WalletObjectsClient walletObjectsClient, CreateWalletObjectsRequest createWalletObjectsRequest) {
        this.zzev = createWalletObjectsRequest;
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient, TaskCompletionSource<AutoResolvableVoidResult> taskCompletionSource) throws RemoteException {
        ((com.google.android.gms.internal.wallet.zzaf) anyClient).zza(this.zzev, taskCompletionSource);
    }
}
