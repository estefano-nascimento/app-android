package com.qualtrics.digital;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Locale;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
class w {
    private static w g;
    private InterfaceC0383r a;
    private double b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    private String c;
    private String d;
    private String e;
    private String f;

    class a implements Callback {
        a() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Error recording latency: ");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            B.b("Latency recorded");
        }
    }

    private w() {
    }

    static w a() {
        if (g == null) {
            g = new w();
        }
        return g;
    }

    void a(String str, String str2, String str3, String str4) {
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        if (B.a == QualtricsLogLevel.INFO) {
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        }
        Retrofit.Builder builderIsEnabledMessage = new Retrofit.Builder().IsEnabledMessage(HttpUrl.get("https://survey.qualtrics.com"));
        builderIsEnabledMessage.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(new OkHttpClient.Builder().addInterceptor(new ServiceInterceptor(this.c)).addInterceptor(httpLoggingInterceptor).addInterceptor(new RequestInterceptor()).build(), "client == null"), "factory == null");
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(GsonConverterFactory.ColorUtilsCompanion(), "factory == null"));
        this.a = (InterfaceC0383r) builderIsEnabledMessage.ColorUtilsCompanion().IsEnabledMessage(InterfaceC0383r.class);
    }

    void a(String str, String str2, long j) {
        if (this.a == null) {
            B.a("Service not initialized, report latency network request cannot be performed");
        } else if (SamplingUtil.checkSampling(Double.valueOf(this.b))) {
            this.a.a(new LatencyReportBody(String.format(Locale.US, "si.androidSDK.%s.%s.%s.%s.%s.%s", BuildConfig.VERSION_NAME, this.c, this.d, this.e, this.f, str), str2, j)).ColorUtils(new a());
        }
    }

    void a(double d) {
        this.b = d;
    }
}
