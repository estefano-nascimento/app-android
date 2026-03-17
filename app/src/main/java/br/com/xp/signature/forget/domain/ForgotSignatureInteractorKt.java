package br.com.xp.signature.forget.domain;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "", "ColorUtils", "(Lretrofit2/Response;)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ForgotSignatureInteractorKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final /* synthetic */ int access$toResponseCode(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtils = ColorUtils(response);
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iColorUtils;
    }

    private static final int ColorUtils(Response<ResponseBody> response) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        okhttp3.Response response2 = response.rawResponse;
        if (i3 != 0) {
            int iCode = response2.code();
            int i4 = IsEnabledMessage + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iCode;
        }
        response2.code();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
