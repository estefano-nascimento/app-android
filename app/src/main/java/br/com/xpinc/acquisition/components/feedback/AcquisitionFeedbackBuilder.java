package br.com.xpinc.acquisition.components.feedback;

import android.content.Context;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.components.feedback.model.AcquisitionFeedbackVO;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\b\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR\"\u0010\u0013\u001a\u00020\u00078\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u000e\u001a\u00020\n8\u0006@\u0007X\u0087.¢\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;)Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackBuilder;", "Landroid/content/Context;", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "()Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFeedbackBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public IAcquisitionAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public AcquisitionFeedbackView ColorUtilsCompanion;

    public AcquisitionFeedbackBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = context;
    }

    private AcquisitionFeedbackView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionFeedbackView acquisitionFeedbackView = this.ColorUtilsCompanion;
        if (acquisitionFeedbackView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 57;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFeedbackView;
    }

    public final AcquisitionFeedbackView IsEnabledMessage(AcquisitionFeedbackVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionFeedbackView acquisitionFeedbackView = new AcquisitionFeedbackView(this.FlutterError, null, p0.getStyles().getTheme(), 2, null);
        ViewExtentionKt.IsEnabledMessageCompanion(acquisitionFeedbackView);
        ColorUtils(acquisitionFeedbackView);
        AcquisitionFeedbackView acquisitionFeedbackViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFeedbackViewIsEnabledMessageCompanion;
    }

    public final AcquisitionFeedbackBuilder IsEnabledMessage(IAcquisitionAnalytics p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            FlutterError(p0);
            int i3 = ToggleMessageCompanion + 63;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        return this;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private void ColorUtils(AcquisitionFeedbackView acquisitionFeedbackView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFeedbackView, "");
        this.ColorUtilsCompanion = acquisitionFeedbackView;
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
    }

    private void FlutterError(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.IsEnabledMessageCompanion = iAcquisitionAnalytics;
        int i4 = WakelockPlusApi + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 123;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
