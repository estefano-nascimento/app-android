package br.com.xp.notificationcenter.service;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/notificationcenter/service/NetworkEndpoints;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkEndpoints {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final NetworkEndpoints INSTANCE = new NetworkEndpoints();
    private static int IsEnabledMessageCompanion;

    private NetworkEndpoints() {
    }

    @Deprecated(message = "Subscription key need to be a parameter in Environment")
    public static /* synthetic */ void getSUBSCRIPTION_KEY_RELEASE$annotations() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Deprecated(message = "Subscription key need to be a parameter in Environment")
    public static /* synthetic */ void getSUBSCRIPTION_KEY_HOMOL$annotations() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
    }

    @Deprecated(message = "Subscription key need to be a parameter in Environment")
    public static /* synthetic */ void getSUBSCRIPTION_KEY_DEBUG$annotations() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Deprecated(message = "BaseUrl key need to be a parameter in Environment")
    public static /* synthetic */ void getAPI_BASE_URL_RELEASE$annotations() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Deprecated(message = "BaseUrl key need to be a parameter in Environment")
    public static /* synthetic */ void getAPI_BASE_URL_MOCKABLE$annotations() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Deprecated(message = "BaseUrl key need to be a parameter in Environment")
    public static /* synthetic */ void getAPI_BASE_URL_HOMOL$annotations() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated(message = "BaseUrl key need to be a parameter in Environment")
    public static /* synthetic */ void getAPI_BASE_URL_DEBUG$annotations() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    static {
        int i = ColorUtils + 45;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }
}
