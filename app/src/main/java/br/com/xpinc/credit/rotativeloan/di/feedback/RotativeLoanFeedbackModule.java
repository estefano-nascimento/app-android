package br.com.xpinc.credit.rotativeloan.di.feedback;

import android.content.Intent;
import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics.RotativeLoanPaymentFeedbackAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/feedback/RotativeLoanFeedbackModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanFeedbackModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentFeedbackAnalytics ColorUtils(RotativeLoanPaymentFeedbackAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(RotativeLoanFeedbackViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/feedback/RotativeLoanFeedbackModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackActivity;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackActivity;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @RotativeLoanFeedbackQualifier
        public final RotativeLoanFeedbackVO FlutterError(RotativeLoanFeedbackActivity p0) {
            RotativeLoanFeedbackVO rotativeLoanFeedbackVO;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                rotativeLoanFeedbackVO = (RotativeLoanFeedbackVO) intent.getParcelableExtra("feedbackParam");
                int i2 = IsEnabledMessage + 67;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            } else {
                rotativeLoanFeedbackVO = null;
            }
            if (!(rotativeLoanFeedbackVO instanceof RotativeLoanFeedbackVO)) {
                return null;
            }
            int i4 = FlutterError + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return rotativeLoanFeedbackVO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @RotativeLoanFeedbackQualifier
    public static final RotativeLoanFeedbackVO IsEnabledMessage(RotativeLoanFeedbackActivity rotativeLoanFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.FlutterError(rotativeLoanFeedbackActivity);
        }
        companion.FlutterError(rotativeLoanFeedbackActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 123;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 78 / 0;
        }
    }
}
