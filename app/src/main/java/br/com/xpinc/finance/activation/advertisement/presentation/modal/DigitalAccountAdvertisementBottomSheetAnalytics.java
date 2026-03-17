package br.com.xpinc.finance.activation.advertisement.presentation.modal;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetAnalytics;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/IDigitalAccountAdvertisementBottomSheetAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Landroidx/appcompat/app/AppCompatActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Landroidx/appcompat/app/AppCompatActivity;)V", "", "ColorUtils", "()V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "FlutterError", "Landroidx/appcompat/app/AppCompatActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementBottomSheetAnalytics implements IDigitalAccountAdvertisementBottomSheetAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AppCompatActivity IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    @Inject
    public DigitalAccountAdvertisementBottomSheetAnalytics(IAnalytics iAnalytics, AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        this.FlutterError = iAnalytics;
        this.IsEnabledMessage = appCompatActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.modal.IDigitalAccountAdvertisementBottomSheetAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.IsEnabledMessage(this.IsEnabledMessage, "ContaDigital_Ativacao_Modal");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.FlutterError.IsEnabledMessage(this.IsEnabledMessage, "ContaDigital_Ativacao_Modal");
        int i3 = ToggleMessageCompanion + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    static {
        int i = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
