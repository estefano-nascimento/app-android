package br.com.xp.shared.repositories.warnings;

import android.content.SharedPreferences;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/shared/repositories/warnings/WarningConfigImpl;", "Lbr/com/xp/shared/repositories/warnings/WarningConfig;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarningConfigImpl implements WarningConfig {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final SharedPreferences ColorUtilsCompanion;

    @Inject
    public WarningConfigImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.ColorUtilsCompanion = sharedPreferences;
    }

    private static final Integer IsEnabledMessage(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        Integer numValueOf = Integer.valueOf(warningConfigImpl.ColorUtilsCompanion.getInt(br.com.xp.carteira.splash.data.repository.warnings.WarningConfigImpl.KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF, 0));
        int i4 = IsEnabledMessageCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return numValueOf;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/repositories/warnings/WarningConfigImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void ColorUtilsCompanion(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(warningConfigImpl, "");
        int i4 = warningConfigImpl.ColorUtilsCompanion.getInt(br.com.xp.carteira.splash.data.repository.warnings.WarningConfigImpl.KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF, 0);
        SharedPreferences.Editor editorEdit = warningConfigImpl.ColorUtilsCompanion.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        editorEdit.putInt(br.com.xp.carteira.splash.data.repository.warnings.WarningConfigImpl.KEY_SHARING_WARNING_ACKNOWLEDGEMENT_PREF, i4 + 1);
        editorEdit.apply();
        int i5 = FlutterError + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    static {
        int i = ColorUtils + 107;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Integer $r8$lambda$me32uMStdojvh3VPa4RcQFcyljw(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage(warningConfigImpl);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        int i5 = FlutterError + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return numIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$_DD8aG5sduxKgvPFIXa2ucgP9SE(WarningConfigImpl warningConfigImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(warningConfigImpl);
        if (i3 != 0) {
            throw null;
        }
    }
}
