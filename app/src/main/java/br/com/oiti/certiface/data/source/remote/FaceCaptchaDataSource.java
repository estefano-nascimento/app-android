package br.com.oiti.certiface.data.source.remote;

import android.util.Base64;
import br.com.oiti.certiface.data.source.remote.api.FaceCaptchaApi;
import br.com.oiti.certiface.data.util.CryptoData;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\t\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/oiti/certiface/data/source/remote/FaceCaptchaDataSource;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "IsEnabledMessage", "(Ljava/util/Map;)Ljava/lang/String;", "Lbr/com/oiti/certiface/data/source/remote/api/FaceCaptchaApi;", "Lbr/com/oiti/certiface/data/source/remote/api/FaceCaptchaApi;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/oiti/certiface/data/util/CryptoData;", "ColorUtils", "Lbr/com/oiti/certiface/data/util/CryptoData;", "Lcom/google/gson/Gson;", "IsEnabledMessageCompanion", "Lcom/google/gson/Gson;"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaDataSource {
    public CryptoData ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final String ColorUtilsCompanion;
    public FaceCaptchaApi IsEnabledMessage;
    public Gson IsEnabledMessageCompanion;

    public FaceCaptchaDataSource(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessageCompanion = new Gson();
        if (!StringsKt.isBlank(str2)) {
            this.ColorUtils = new CryptoData(str2);
        }
        OkHttpClient.Builder builderRetryOnConnectionFailure = new OkHttpClient.Builder().connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).retryOnConnectionFailure(true);
        Retrofit.Builder builder = new Retrofit.Builder();
        Objects.requireNonNull(str, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(str));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(GsonConverterFactory.ColorUtilsCompanion(), "factory == null"));
        builderIsEnabledMessage.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(builderRetryOnConnectionFailure.build(), "client == null"), "factory == null");
        this.IsEnabledMessage = (FaceCaptchaApi) builderIsEnabledMessage.ColorUtilsCompanion().IsEnabledMessage(FaceCaptchaApi.class);
    }

    public static String IsEnabledMessage(Map<byte[], String> p0) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<byte[], String> entry : p0.entrySet()) {
            byte[] key = entry.getKey();
            String value = entry.getValue();
            String strEncodeToString = Base64.encodeToString(key, 2);
            StringBuilder sb = new StringBuilder("data:image/jpeg;base64,type:");
            sb.append(value);
            sb.append(',');
            sb.append(strEncodeToString);
            arrayList.add(sb.toString());
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
