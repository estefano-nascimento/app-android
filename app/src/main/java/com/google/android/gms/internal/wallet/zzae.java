package com.google.android.gms.internal.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.BooleanResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.Wallet;

/* JADX INFO: loaded from: classes9.dex */
final class zzae extends Wallet.zza<BooleanResult> {
    private final /* synthetic */ IsReadyToPayRequest zzeh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzae(zzy zzyVar, GoogleApiClient googleApiClient, IsReadyToPayRequest isReadyToPayRequest) {
        super(googleApiClient);
        this.zzeh = isReadyToPayRequest;
    }

    @Override // com.google.android.gms.wallet.Wallet.zza
    /* JADX INFO: renamed from: zza */
    public final void doExecute(zzaf zzafVar) {
        zzafVar.zza(this.zzeh, this);
    }

    @Override // com.google.android.gms.wallet.Wallet.zza, com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzaf) anyClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new BooleanResult(status, false);
    }
}
