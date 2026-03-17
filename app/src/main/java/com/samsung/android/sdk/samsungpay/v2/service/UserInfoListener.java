package com.samsung.android.sdk.samsungpay.v2.service;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface UserInfoListener {
    void onFail(int i, Bundle bundle);

    void onSuccess(UserInfoCollection userInfoCollection);
}
