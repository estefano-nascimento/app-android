package com.samsung.android.sdk.samsungpay.v2.payment;

import android.os.Bundle;

/* JADX INFO: loaded from: classes10.dex */
public interface EncryptionKeyListener {
    void onFail(int i, Bundle bundle);

    void onSuccess(SpayPublicKey spayPublicKey);
}
