package br.com.xpinc.login.tokenlegacy.core.library.retrofit;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lretrofit2/Response;", "", "FlutterError", "(Lretrofit2/Response;)Ljava/lang/String;", "Lokhttp3/Headers;", "ColorUtilsCompanion", "(Lokhttp3/Headers;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ExtractAuthorizationHeaderKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final <T> String FlutterError(Response<T> response) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            Headers headers = response.rawResponse.headers();
            Intrinsics.checkNotNullExpressionValue(headers, "");
            strColorUtilsCompanion = ColorUtilsCompanion(headers);
            int i3 = 16 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            Headers headers2 = response.rawResponse.headers();
            Intrinsics.checkNotNullExpressionValue(headers2, "");
            strColorUtilsCompanion = ColorUtilsCompanion(headers2);
        }
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private static final String ColorUtilsCompanion(Headers headers) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = headers.get("X-Authorization");
        if (str == null) {
            str = "";
        }
        int i4 = FlutterError + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
