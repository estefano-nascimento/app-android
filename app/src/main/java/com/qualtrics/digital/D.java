package com.qualtrics.digital;

import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import com.dynatrace.android.agent.Global;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
class D {
    private static String g = "MobileAndroid";
    private static String h = "Q_ZN(.*)";
    private static String i = "zone";
    private static String j = "intercept";
    private static D k;
    private t a;
    private String b;
    private String c;
    protected String d;
    private Double e = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    private File f;

    class a implements Callback {
        a() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Post error log onFailure: ");
            sb.append(th.getMessage());
            B.a(sb.toString(), th);
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            StringBuilder sb = new StringBuilder("Post error log onResponse: ");
            sb.append(response.rawResponse.code());
            B.b(sb.toString());
        }
    }

    class b implements Callback {
        b() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Error recording page view: ");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            B.b("Zone page view recorded");
        }
    }

    class c implements Callback {
        c() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Error recording page view: ");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            B.b("Intercept page view recorded");
        }
    }

    class d implements Callback {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Error recording impression for ");
            sb.append(this.a);
            sb.append(": ");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            StringBuilder sb = new StringBuilder("Impression recorded for ");
            sb.append(this.a);
            B.b(sb.toString());
        }
    }

    class e implements Callback {
        e() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Error recording click: ");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            B.b("Click recorded");
        }
    }

    class f implements Callback {
        f() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Qualtrics: Error recording response:");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            B.b("Qualtrics: Response saved");
        }
    }

    class g implements Callback {
        g() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            StringBuilder sb = new StringBuilder("Qualtrics: Error recording survey response:");
            sb.append(th.getMessage());
            B.a(sb.toString());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            B.b("Qualtrics: Survey Response saved");
        }
    }

    D() {
    }

    private String b(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    void c(String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (this.a == null) {
            a("record impression");
            return;
        }
        ClientSideInterceptUtils clientSideInterceptUtilsF = ClientSideInterceptUtils.f();
        String strEncode = null;
        if (clientSideInterceptUtilsF.l.containsKey(str)) {
            K k2 = (K) clientSideInterceptUtilsF.l.get(str);
            XMDUtils xMDUtils = XMDUtils.getInstance();
            String str10 = xMDUtils.c;
            String str11 = xMDUtils.b;
            String str12 = k2.d;
            String str13 = k2.a;
            String str14 = k2.b;
            String str15 = k2.c;
            try {
                strEncode = URLEncoder.encode(str10, StandardCharsets.UTF_8.toString());
            } catch (UnsupportedEncodingException e2) {
                StringBuilder sb = new StringBuilder("Error encoding extRefId for record impression request: ");
                sb.append(e2.getMessage());
                B.a(sb.toString());
            }
            str5 = str11;
            str6 = strEncode;
            str9 = str12;
            str4 = str13;
            str7 = str14;
            str8 = str15;
        } else {
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
        }
        B.b("Recording impression...");
        t tVar = this.a;
        String str16 = this.b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis() / 1000);
        String string = sb2.toString();
        String str17 = g;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(Build.VERSION.RELEASE);
        sb3.append(Global.UNDERSCORE);
        sb3.append(Build.VERSION.SDK_INT);
        String string2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(Build.MANUFACTURER);
        sb4.append(Global.UNDERSCORE);
        sb4.append(Build.MODEL);
        tVar.a(1, str, str2, str3, str16, string, str17, BuildConfig.VERSION_NAME, string2, sb4.toString(), str5, str6, str4, str7, str8, str9, this.d, this.c).ColorUtils(new d(str));
    }

    void d(String str, String str2, String str3) {
        if (this.a == null) {
            a("record page view");
            return;
        }
        String str4 = str.matches(h) ? i : j;
        B.b("Recording page view...");
        if (str4.equals("zone")) {
            t tVar = this.a;
            String str5 = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis() / 1000);
            String string = sb.toString();
            String str6 = g;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.VERSION.RELEASE);
            sb2.append(Global.UNDERSCORE);
            sb2.append(Build.VERSION.SDK_INT);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Build.MANUFACTURER);
            sb3.append(Global.UNDERSCORE);
            sb3.append(Build.MODEL);
            tVar.a(1, str, str5, string, str6, BuildConfig.VERSION_NAME, string2, sb3.toString(), this.c, this.d).ColorUtils(new b());
            return;
        }
        t tVar2 = this.a;
        String str7 = this.b;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(System.currentTimeMillis() / 1000);
        String string3 = sb4.toString();
        String str8 = g;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(Build.VERSION.RELEASE);
        sb5.append(Global.UNDERSCORE);
        sb5.append(Build.VERSION.SDK_INT);
        String string4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Build.MANUFACTURER);
        sb6.append(Global.UNDERSCORE);
        sb6.append(Build.MODEL);
        tVar2.a(1, str, str2, str3, str7, string3, str8, BuildConfig.VERSION_NAME, string4, sb6.toString(), this.c, this.d).ColorUtils(new c());
    }

    void a(String str, String str2, String str3) {
        this.b = str3;
        this.c = str;
        this.d = str2;
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        if (B.a == QualtricsLogLevel.INFO) {
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Logic.class, new x());
        Gson gsonCreate = gsonBuilder.create();
        Cache cacheA = a(this.f);
        String strB = b(str2);
        Retrofit.Builder builder = new Retrofit.Builder();
        String str4 = String.format(Locale.US, "https://%s-%s.%s", strB, str, BuildConfig.SI_ENDPOINT_URL);
        Objects.requireNonNull(str4, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(str4));
        builderIsEnabledMessage.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(new OkHttpClient.Builder().addInterceptor(new ServiceInterceptor(this.b)).addInterceptor(httpLoggingInterceptor).addInterceptor(new RequestInterceptor()).cache(cacheA).build(), "client == null"), "factory == null");
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(GsonConverterFactory.ColorUtils(gsonCreate), "factory == null"));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(ScalarsConverterFactory.ColorUtilsCompanion(), "factory == null"));
        Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
        String string = Qualtrics.instance().properties.getString("Qualtrics_IS_REACT_NATIVE");
        String string2 = Qualtrics.instance().properties.getString("Qualtrics_IS_FLUTTER");
        if (string != null && string.equals("true")) {
            g = "MobileAndroidReactNative";
        } else if (string2 != null && string2.equals("true")) {
            g = "MobileAndroidFlutter";
        }
        this.a = (t) retrofitColorUtilsCompanion.IsEnabledMessage(t.class);
    }

    void b(String str, String str2, String str3) {
        if (this.a == null) {
            a("record click");
            return;
        }
        B.b("Recording click...");
        t tVar = this.a;
        String str4 = this.b;
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis() / 1000);
        String string = sb.toString();
        String str5 = g;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(Global.UNDERSCORE);
        sb2.append(Build.VERSION.SDK_INT);
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(Build.MANUFACTURER);
        sb3.append(Global.UNDERSCORE);
        sb3.append(Build.MODEL);
        tVar.b(1, str, str2, str3, str4, string, str5, BuildConfig.VERSION_NAME, string2, sb3.toString(), this.d, this.c).ColorUtils(new e());
    }

    String b(String str) {
        return str.replace(Global.UNDERSCORE, "").toLowerCase();
    }

    static D a() {
        if (k == null) {
            k = new D();
        }
        return k;
    }

    private Cache a(File file) {
        if (file == null) {
            return null;
        }
        return new Cache(new File(file, "http-cache"), PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
    }

    private void a(String str) {
        B.a(String.format(Locale.US, "%s %s %s", "Service not initialized, ", str, " cannot be performed"));
    }

    void a(Throwable th) {
        a((String) null, false, th);
    }

    void a(String str, boolean z, Throwable th) {
        StringBuilder sb = new StringBuilder("QualtricsAndroidSDKError\\n");
        if (str != null) {
            sb.append(str);
            sb.append("\\n");
        }
        if (th != null) {
            sb.append(th.getMessage() != null ? th.getMessage() : "");
            sb.append("\\n");
            sb.append(b(th));
        }
        B.a(sb.toString());
        if (this.a == null) {
            a("post error");
            return;
        }
        if (z || SamplingUtil.checkSampling(this.e)) {
            t tVar = this.a;
            String string = sb.toString();
            String str2 = g;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.VERSION.RELEASE);
            sb2.append(Global.UNDERSCORE);
            sb2.append(Build.VERSION.SDK_INT);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Build.MANUFACTURER);
            sb3.append(Global.UNDERSCORE);
            sb3.append(Build.MODEL);
            tVar.a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, string, "ClientLog", str2, BuildConfig.VERSION_NAME, string2, sb3.toString()).ColorUtils(new a());
        }
    }

    void a(String str, String str2, Callback callback) {
        if (this.a == null) {
            a("get mobile targeting");
            return;
        }
        String strHashSHA256 = "";
        String str3 = str2 == null ? "" : str2;
        try {
            strHashSHA256 = HashingUtils.hashSHA256(str3);
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb = new StringBuilder("Error hashing extRefId for mobile targeting request: ");
            sb.append(e2.getMessage());
            B.a(sb.toString());
        }
        String str4 = strHashSHA256;
        t tVar = this.a;
        String str5 = g;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(Global.UNDERSCORE);
        sb2.append(Build.VERSION.SDK_INT);
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(Build.MANUFACTURER);
        sb3.append(Global.UNDERSCORE);
        sb3.append(Build.MODEL);
        tVar.b(str, str3, str4, str5, BuildConfig.VERSION_NAME, string, sb3.toString()).ColorUtils(callback);
    }

    void a(String str, Callback callback) {
        t tVar = this.a;
        if (tVar == null) {
            a("get asset versions");
            return;
        }
        String str2 = g;
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.RELEASE);
        sb.append(Global.UNDERSCORE);
        sb.append(Build.VERSION.SDK_INT);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MANUFACTURER);
        sb2.append(Global.UNDERSCORE);
        sb2.append(Build.MODEL);
        tVar.b(str, str2, BuildConfig.VERSION_NAME, string, sb2.toString()).ColorUtils(callback);
    }

    void a(String str, String str2, Map map, Callback callback) {
        if (this.a == null) {
            a("get XMD contact frequency results");
            return;
        }
        StringBuilder sb = new StringBuilder("{");
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            String str4 = (String) map.get(str3);
            StringBuilder sb2 = new StringBuilder("\"");
            sb2.append(str3);
            sb2.append("\":\"");
            sb2.append(str4);
            sb2.append("\"");
            sb.append(sb2.toString());
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        sb.append("}");
        String string = sb.toString();
        t tVar = this.a;
        String str5 = g;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(Build.VERSION.RELEASE);
        sb3.append(Global.UNDERSCORE);
        sb3.append(Build.VERSION.SDK_INT);
        String string2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(Build.MANUFACTURER);
        sb4.append(Global.UNDERSCORE);
        sb4.append(Build.MODEL);
        tVar.c(str, str2, string, str5, BuildConfig.VERSION_NAME, string2, sb4.toString()).ColorUtils(callback);
    }

    void a(String str, int i2, Callback callback) {
        t tVar = this.a;
        if (tVar == null) {
            a("get intercept definition");
            return;
        }
        String str2 = g;
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.RELEASE);
        sb.append(Global.UNDERSCORE);
        sb.append(Build.VERSION.SDK_INT);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MANUFACTURER);
        sb2.append(Global.UNDERSCORE);
        sb2.append(Build.MODEL);
        tVar.a(str, i2, true, str2, BuildConfig.VERSION_NAME, string, sb2.toString()).ColorUtils(callback);
    }

    void a(String str, int i2, String str2, Callback callback) {
        t tVar = this.a;
        if (tVar == null) {
            a("get creative definition");
            return;
        }
        String str3 = g;
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.RELEASE);
        sb.append(Global.UNDERSCORE);
        sb.append(Build.VERSION.SDK_INT);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MANUFACTURER);
        sb2.append(Global.UNDERSCORE);
        sb2.append(Build.MODEL);
        tVar.a(str, i2, str2, str3, BuildConfig.VERSION_NAME, string, sb2.toString()).ColorUtils(callback);
    }

    void a(String str, String str2, String str3, String str4, String str5) {
        this.a.a(str, str3, str2, str4, str5).ColorUtils(new f());
    }

    void a(String str, Map map, Callback callback) {
        this.a.b(str, (JsonObject) new Gson().fromJson(new JSONObject(map).toString(), JsonObject.class)).ColorUtils(callback);
    }

    void a(String str, Map map) {
        this.a.a(str, (JsonObject) new Gson().fromJson(new JSONObject(map).toString(), JsonObject.class)).ColorUtils(new g());
    }

    void b(File file) {
        this.f = file;
    }

    void a(Double d2) {
        this.e = d2;
    }
}
