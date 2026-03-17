package br.com.xpinc.xp.local.auth.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/xp/local/auth/service/JsonService;", "", "<init>", "()V", "Lcom/google/gson/Gson;", "ColorUtils", "Lcom/google/gson/Gson;", "IsEnabledMessageCompanion", "()Lcom/google/gson/Gson;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonService {
    private static final Gson ColorUtils;
    private static int ColorUtilsCompanion = 0;
    public static final JsonService INSTANCE = new JsonService();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    private JsonService() {
    }

    static {
        Gson gsonCreate = new GsonBuilder().serializeNulls().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "");
        ColorUtils = gsonCreate;
        int i = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static Gson IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Gson gson = ColorUtils;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return gson;
    }
}
