package x;

import com.dynatrace.android.callback.OkCallback;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
public final class c5 implements b5 {
    public final String ColorUtils;
    public final OkHttpClient FlutterError;
    public final String IsEnabledMessage;

    public static final class a implements Callback {
        @Override // okhttp3.Callback
        public final void onResponse(Call call, Response response) {
            OkCallback.onResponse_enter(call, response);
            try {
                Intrinsics.checkNotNullParameter(call, "");
                Intrinsics.checkNotNullParameter(response, "");
                response.code();
                response.networkResponse();
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    responseBodyBody.string();
                }
            } finally {
                OkCallback.onResponse_exit();
            }
        }

        @Override // okhttp3.Callback
        public final void onFailure(Call call, IOException iOException) {
            OkCallback.onFailure_enter(call, iOException);
            try {
                Intrinsics.checkNotNullParameter(call, "");
                Intrinsics.checkNotNullParameter(iOException, "");
                iOException.getLocalizedMessage();
            } finally {
                OkCallback.onFailure_exit();
            }
        }
    }

    @Override // x.b5
    public final void IsEnabledMessage(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        RequestBody requestBodyCreate = RequestBody.create(MediaType.get("application/json"), str);
        Request.Builder builderHeader = new Request.Builder().url(this.IsEnabledMessage).header("Ocp-Apim-Subscription-Key", this.ColorUtils);
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(str2);
        OkCallback.enqueue(this.FlutterError.newCall(builderHeader.header(HttpHeaders.AUTHORIZATION, sb.toString()).post(requestBodyCreate).build()), new a());
    }

    public c5(String str, String str2, OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(okHttpClient, "");
        this.IsEnabledMessage = str;
        this.ColorUtils = str2;
        this.FlutterError = okHttpClient;
    }
}
