package br.com.xpinc.login.sharedpreferenceslegacy.di;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/login/sharedpreferenceslegacy/di/ObscuredSharedPreferencesModule;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/SharedPreferences;", "p1", "FlutterError", "(Landroid/content/Context;Landroid/content/SharedPreferences;)Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class ObscuredSharedPreferencesModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final SharedPreferences FlutterError(Context p0, SharedPreferences p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ObscuredSharedPreferences obscuredSharedPreferences = new ObscuredSharedPreferences(p0, new ObscuredSharedPreferences(p0, p1));
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 12 / 0;
        }
        return obscuredSharedPreferences;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/login/sharedpreferenceslegacy/di/ObscuredSharedPreferencesModule$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/SharedPreferences;", "ColorUtils", "(Landroid/content/Context;)Landroid/content/SharedPreferences;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SharedPreferences ColorUtils(Context p0) {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 69;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                i = 1;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                i = 0;
            }
            SharedPreferences sharedPreferences = p0.getSharedPreferences("xp_token_preferences", i);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
            return sharedPreferences;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SharedPreferences IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesColorUtils = INSTANCE.ColorUtils(context);
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sharedPreferencesColorUtils;
    }

    static {
        int i = IsEnabledMessageCompanion + 45;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
