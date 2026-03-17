package br.com.xpinc.mobile.commons.cache.deeplink;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001f\u0010\u0012\u001a\u0006*\u00020\u000f0\u000f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\r\u0010\u0011R$\u0010\t\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00138W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Landroid/content/Context;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Landroid/content/Context;)V", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtils", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "Lkotlin/Lazy;", "()Landroid/content/SharedPreferences;", "FlutterError", "", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkCache implements IDeeplinkCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache ColorUtils;
    private final Context IsEnabledMessageCompanion;

    @Inject
    public DeeplinkCache(ICache iCache, Context context) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = iCache;
        this.IsEnabledMessageCompanion = context;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.commons.cache.deeplink.DeeplinkCache$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 85;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    DeeplinkCache.IsEnabledMessage(this.FlutterError);
                    throw null;
                }
                SharedPreferences sharedPreferencesIsEnabledMessage = DeeplinkCache.IsEnabledMessage(this.FlutterError);
                int i3 = ColorUtils + 35;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 47 / 0;
                }
                return sharedPreferencesIsEnabledMessage;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final SharedPreferences IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferences = (SharedPreferences) this.FlutterError.getValue();
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferences;
    }

    private static final SharedPreferences ColorUtils(DeeplinkCache deeplinkCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(deeplinkCache, "");
        } else {
            Intrinsics.checkNotNullParameter(deeplinkCache, "");
        }
        SharedPreferences sharedPreferences = deeplinkCache.IsEnabledMessageCompanion.getSharedPreferences("DEFAULT_SHARED_PREFS", 0);
        int i3 = IsEnabledMessage + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return sharedPreferences;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = (String) this.ColorUtils.ColorUtils("deeplink_cache");
        if (str == null) {
            int i3 = FlutterError + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = "";
        }
        ColorUtilsCompanion();
        return str;
    }

    @Override // br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache
    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils.ColorUtils("deeplink_cache", str);
            IsEnabledMessageCompanion().edit().putString("deeplink_cache_n1", str).apply();
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils.ColorUtils("deeplink_cache", str);
            IsEnabledMessageCompanion().edit().putString("deeplink_cache_n1", str).apply();
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessageCompanion("deeplink_cache");
            IsEnabledMessageCompanion().edit().remove("deeplink_cache_n1").apply();
        } else {
            this.ColorUtils.IsEnabledMessageCompanion("deeplink_cache");
            IsEnabledMessageCompanion().edit().remove("deeplink_cache_n1").apply();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    static {
        int i = WakelockPlusApi + 73;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SharedPreferences IsEnabledMessage(DeeplinkCache deeplinkCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(deeplinkCache);
        }
        ColorUtils(deeplinkCache);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
