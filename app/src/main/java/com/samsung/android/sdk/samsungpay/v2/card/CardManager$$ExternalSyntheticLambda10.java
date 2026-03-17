package com.samsung.android.sdk.samsungpay.v2.card;

import android.os.Bundle;
import com.samsung.android.sdk.samsungpay.v2.ErrorType;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import com.samsung.android.sdk.samsungpay.v2.StatusListener;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class CardManager$$ExternalSyntheticLambda10 implements PartnerRequest.ErrorCatcher {
    public static int ColorUtils;
    public static int FlutterError;
    public final /* synthetic */ StatusListener f$0;

    public static int FlutterError() {
        int i = FlutterError;
        int i2 = i % 8701078;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt(106017186);
        ColorUtils = iNextInt;
        return iNextInt;
    }

    @Override // com.samsung.android.sdk.samsungpay.v2.PartnerRequest.ErrorCatcher
    public final void onError(ErrorType errorType, int i, Bundle bundle) {
        this.f$0.onFail(i, bundle);
    }

    public /* synthetic */ CardManager$$ExternalSyntheticLambda10(StatusListener statusListener) {
        this.f$0 = statusListener;
    }
}
