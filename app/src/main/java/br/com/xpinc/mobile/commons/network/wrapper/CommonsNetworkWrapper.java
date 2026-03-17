package br.com.xpinc.mobile.commons.network.wrapper;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J(\u0010\u0005\u001a\u00020\f2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH&¢\u0006\u0004\b\u0005\u0010\rJ(\u0010\u000f\u001a\u00020\u00022\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH&¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0006\u001a\u00020\u00022\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH&¢\u0006\u0004\b\u0006\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "", "Lretrofit2/Retrofit;", "ColorUtils", "()Lretrofit2/Retrofit;", "IsEnabledMessageCompanion", "FlutterError", "Lkotlin/Function1;", "Lokhttp3/OkHttpClient$Builder;", "", "Lkotlin/ExtensionFunctionType;", "p0", "Lokhttp3/OkHttpClient;", "(Lkotlin/jvm/functions/Function1;)Lokhttp3/OkHttpClient;", "Lretrofit2/Retrofit$Builder;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Lretrofit2/Retrofit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CommonsNetworkWrapper {
    Retrofit ColorUtils();

    Retrofit FlutterError();

    Retrofit FlutterError(Function1<? super Retrofit.Builder, Unit> p0);

    Retrofit IsEnabledMessage(Function1<? super Retrofit.Builder, Unit> p0);

    OkHttpClient IsEnabledMessageCompanion(Function1<? super OkHttpClient.Builder, Unit> p0);

    Retrofit IsEnabledMessageCompanion();
}
