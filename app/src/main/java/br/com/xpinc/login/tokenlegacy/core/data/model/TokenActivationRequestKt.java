package br.com.xpinc.login.tokenlegacy.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "p0", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TokenActivationRequestKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final ApiRequest<TokenActivationRequest> IsEnabledMessage(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ApiRequest<TokenActivationRequest> apiRequest = new ApiRequest<>(new TokenActivationRequest(str, null));
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return apiRequest;
        }
        throw null;
    }
}
