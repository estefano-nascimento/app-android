package com.google.android.gms.internal.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.Wallet;

/* JADX INFO: loaded from: classes9.dex */
final class zzac extends Wallet.zzb {
    private final /* synthetic */ int val$requestCode;
    private final /* synthetic */ String zzgh;
    private final /* synthetic */ String zzgi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzac(zzy zzyVar, GoogleApiClient googleApiClient, String str, String str2, int i) {
        super(googleApiClient);
        this.zzgh = str;
        this.zzgi = str2;
        this.val$requestCode = i;
    }

    @Override // com.google.android.gms.wallet.Wallet.zza
    /* JADX INFO: renamed from: zza */
    public final void doExecute(zzaf zzafVar) {
        zzafVar.zza(this.zzgh, this.zzgi, this.val$requestCode);
        setResult(Status.RESULT_SUCCESS);
    }

    @Override // com.google.android.gms.wallet.Wallet.zza, com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzaf) anyClient);
    }
}
