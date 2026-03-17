package br.com.xpinc.finance.activation.feedback.presentation.di;

import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackViewModel;
import br.com.xpinc.finance.activation.feedback.presentation.analytics.DigitalAccountActivationFeedbackAnalytics;
import br.com.xpinc.finance.activation.feedback.presentation.analytics.IDigitalAccountActivationFeedbackAnalytics;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/di/DigitalAccountActivationFeedbackModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/DigitalAccountActivationFeedbackAnalytics;", "Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/IDigitalAccountActivationFeedbackAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/DigitalAccountActivationFeedbackAnalytics;)Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/IDigitalAccountActivationFeedbackAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountActivationFeedbackModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(DigitalAccountActivationFeedbackViewModel p0);

    @Binds
    public abstract IDigitalAccountActivationFeedbackAnalytics IsEnabledMessageCompanion(DigitalAccountActivationFeedbackAnalytics p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/di/DigitalAccountActivationFeedbackModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;", "p0", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;)Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final DigitalAccountActivationFeedbackVO ColorUtils(DigitalAccountActivationFeedbackActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Parcelable parcelableExtra = p0.getIntent().getParcelableExtra("FEEDBACK_VO_EXTRA");
            Intrinsics.checkNotNull(parcelableExtra);
            DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = (DigitalAccountActivationFeedbackVO) parcelableExtra;
            int i4 = ColorUtilsCompanion + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 26 / 0;
            }
            return digitalAccountActivationFeedbackVO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final DigitalAccountActivationFeedbackVO ColorUtils(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVOColorUtils = INSTANCE.ColorUtils(digitalAccountActivationFeedbackActivity);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return digitalAccountActivationFeedbackVOColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 87;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 39 / 0;
        }
    }
}
