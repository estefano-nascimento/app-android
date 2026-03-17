package br.com.xp.signature.screen.domain;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "", "FlutterError", "(Lretrofit2/Response;)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignatureInteractorKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ int access$toResponseCode(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = FlutterError(response);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iFlutterError;
        }
        throw null;
    }

    private static final int FlutterError(Response<ResponseBody> response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        okhttp3.Response response2 = response.rawResponse;
        if (i3 != 0) {
            response2.code();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        return response2.code();
    }
}
