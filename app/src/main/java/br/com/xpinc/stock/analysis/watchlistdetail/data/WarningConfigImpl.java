package br.com.xpinc.stock.analysis.watchlistdetail.data;

import android.content.SharedPreferences;
import io.reactivex.Completable;
import io.reactivex.functions.Action;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfigImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfig;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "Landroid/content/SharedPreferences;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarningConfigImpl implements WarningConfig {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    @Inject
    public WarningConfigImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessage = sharedPreferences;
    }

    private static final Integer ColorUtils(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        Integer numValueOf = Integer.valueOf(warningConfigImpl.IsEnabledMessage.getInt("key_sharing_warning_acknowledgment_pref", 0));
        int i4 = ColorUtilsCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WarningConfig
    public final Completable FlutterError() {
        int i = 2 % 2;
        Completable completableFromAction = Completable.fromAction(new Action() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.data.WarningConfigImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WarningConfigImpl.IsEnabledMessageCompanion(this.FlutterError);
                int i5 = ColorUtils + 69;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromAction, "");
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return completableFromAction;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        warningConfigImpl.IsEnabledMessage.edit().putInt("key_sharing_warning_acknowledgment_pref", warningConfigImpl.IsEnabledMessage.getInt("key_sharing_warning_acknowledgment_pref", 0) + 1).apply();
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfigImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 1;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Integer IsEnabledMessage(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numColorUtils = ColorUtils(warningConfigImpl);
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return numColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(warningConfigImpl);
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
