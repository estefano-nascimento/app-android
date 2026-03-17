package com.google.android.gms.tapandpay;

import android.app.Activity;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.issuer.CreatePushTokenizeSessionRequest;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;
import com.google.android.gms.tapandpay.issuer.TokenInfo;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tasks.Task;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface TapAndPayClient extends HasApiKey<Api.ApiOptions.NotRequiredOptions> {
    public static final String DATA_CHANGED_LISTENER_KEY = "tapAndPayDataChangedListener";

    void createWallet(Activity activity, int i);

    Task<String> getActiveWalletId();

    Task<String> getEnvironment();

    Task<String> getLinkingToken(String str);

    Task<String> getStableHardwareId();

    Task<TokenStatus> getTokenStatus(int i, String str);

    Task<List<TokenInfo>> listTokens();

    void pushTokenize(Activity activity, PushTokenizeRequest pushTokenizeRequest, int i);

    Task<Void> registerDataChangedListener(TapAndPay.DataChangedListener dataChangedListener);

    Task<Void> removeDataChangedListener(TapAndPay.DataChangedListener dataChangedListener);

    void requestDeleteToken(Activity activity, String str, int i, int i2);

    void requestSelectToken(Activity activity, String str, int i, int i2);

    void tokenize(Activity activity, String str, int i, String str2, int i2, int i3);

    Task<PendingIntent> zza(CreatePushTokenizeSessionRequest createPushTokenizeSessionRequest);

    Task<PendingIntent> zzb(String str);
}
