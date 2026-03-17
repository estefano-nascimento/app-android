package br.com.xpinc.mobile.commons.network.extension;

import com.squareup.moshi.Moshi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a&\u0010\n\u001a\u00020\t2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a&\u0010\u000e\u001a\u00020\r2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lkotlin/Function1;", "Lcom/squareup/moshi/Moshi$Builder;", "", "Lkotlin/ExtensionFunctionType;", "p0", "Lcom/squareup/moshi/Moshi;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Lcom/squareup/moshi/Moshi;", "Lokhttp3/OkHttpClient$Builder;", "Lokhttp3/OkHttpClient;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lokhttp3/OkHttpClient;", "Lretrofit2/Retrofit$Builder;", "Lretrofit2/Retrofit;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Lretrofit2/Retrofit;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NetworkUtilKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final Moshi IsEnabledMessageCompanion(Function1<? super Moshi.Builder, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Moshi.Builder builder = new Moshi.Builder();
        function1.invoke(builder);
        Moshi moshiBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(moshiBuild, "");
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return moshiBuild;
    }

    public static final OkHttpClient ColorUtilsCompanion(Function1<? super OkHttpClient.Builder, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        function1.invoke(builder);
        OkHttpClient okHttpClientBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return okHttpClientBuild;
    }

    public static final Retrofit IsEnabledMessage(Function1<? super Retrofit.Builder, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Retrofit.Builder builder = new Retrofit.Builder();
        function1.invoke(builder);
        Retrofit retrofitColorUtilsCompanion = builder.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return retrofitColorUtilsCompanion;
    }
}
