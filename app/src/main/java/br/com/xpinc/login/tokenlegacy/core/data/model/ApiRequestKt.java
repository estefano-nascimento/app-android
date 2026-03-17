package br.com.xpinc.login.tokenlegacy.core.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;", "", "FlutterError", "()Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ApiRequestKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final ApiRequest FlutterError() {
        int i = 2 % 2;
        ApiRequest apiRequest = new ApiRequest(null, 1, null);
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return apiRequest;
    }
}
