package br.com.xpinc.login.tokenlegacy.core.di;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;", "ColorUtils", "()Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;", "FlutterError", "Landroid/content/Context;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProvideSharedPreferences {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    public ProvideSharedPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = context;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/di/ProvideSharedPreferences$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final ObscuredSharedPreferences ColorUtils() {
        int i = 2 % 2;
        Context context = this.IsEnabledMessage;
        SharedPreferences sharedPreferences = context.getSharedPreferences("xp_token_preferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        ObscuredSharedPreferences obscuredSharedPreferences = new ObscuredSharedPreferences(context, sharedPreferences);
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return obscuredSharedPreferences;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 63;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
