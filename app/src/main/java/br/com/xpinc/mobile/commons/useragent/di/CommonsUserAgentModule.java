package br.com.xpinc.mobile.commons.useragent.di;

import android.content.Context;
import android.os.Build;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.commons.useragent.data.UserAgentRepository;
import br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl;
import com.dynatrace.android.agent.AdkSettings;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/useragent/di/CommonsUserAgentModule;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "ColorUtilsCompanion", "(Landroid/content/Context;)Ljava/lang/String;", "FlutterError", "p1", "p2", "Lbr/com/xpinc/mobile/commons/useragent/data/UserAgentRepository;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Lbr/com/xpinc/mobile/commons/useragent/data/UserAgentRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/useragent/data/UserAgentRepository;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsUserAgentModule {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Provides
    @Singleton
    public final String ColorUtilsCompanion(Context p0) {
        String strValueOf;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                int i4 = FlutterError + 35;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                strValueOf = String.valueOf(ContextExtKt.ColorUtils(p0).getLongVersionCode());
            } else {
                strValueOf = String.valueOf(ContextExtKt.ColorUtils(p0).versionCode);
                int i6 = FlutterError + 81;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        } catch (Exception unused) {
            strValueOf = AdkSettings.PLATFORM_TYPE_MOBILE;
        }
        int i8 = ColorUtilsCompanion + 63;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return strValueOf;
    }

    @Provides
    @Singleton
    public final String FlutterError(Context p0) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            str = ContextExtKt.ColorUtils(p0).versionName;
        } catch (Exception unused) {
        }
        if (str != null) {
            return str;
        }
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return "0.0.0";
    }

    @Provides
    public final UserAgentRepository IsEnabledMessage(String p0, String p1, Context p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        UserAgentRepositoryImpl userAgentRepositoryImpl = new UserAgentRepositoryImpl(p0, p1, p2);
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 97 / 0;
        }
        return userAgentRepositoryImpl;
    }

    @Provides
    @Singleton
    public final String IsEnabledMessageCompanion(UserAgentRepository p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return p0.IsEnabledMessage();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
