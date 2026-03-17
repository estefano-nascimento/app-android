package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.TokenEnabledResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/TokenEnabledResponse;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/TokenEnabledStatus;", "IsEnabledMessage", "(Lretrofit2/Response;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/TokenEnabledStatus;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TokenEnabledStatusKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final TokenEnabledStatus IsEnabledMessage(Response<TokenEnabledResponse> response) {
        boolean apiEnabled;
        boolean autoActivationEnabled;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        TokenEnabledResponse tokenEnabledResponse = response.body;
        boolean migrationEnabled = false;
        if (tokenEnabledResponse != null) {
            apiEnabled = tokenEnabledResponse.getApiEnabled();
            int i4 = ColorUtils + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 2;
            }
        } else {
            apiEnabled = false;
        }
        TokenEnabledResponse tokenEnabledResponse2 = response.body;
        if (tokenEnabledResponse2 != null) {
            int i6 = ColorUtils + 81;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            autoActivationEnabled = tokenEnabledResponse2.getAutoActivationEnabled();
        } else {
            int i8 = ColorUtilsCompanion + 81;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            autoActivationEnabled = false;
        }
        TokenEnabledResponse tokenEnabledResponse3 = response.body;
        if (tokenEnabledResponse3 != null) {
            int i10 = ColorUtils + 121;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            migrationEnabled = tokenEnabledResponse3.getMigrationEnabled();
        }
        return new TokenEnabledStatus(apiEnabled, autoActivationEnabled, migrationEnabled);
    }
}
