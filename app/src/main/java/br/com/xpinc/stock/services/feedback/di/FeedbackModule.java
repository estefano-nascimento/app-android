package br.com.xpinc.stock.services.feedback.di;

import android.content.Intent;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.feedback.domain.FeedbackAnalytics;
import br.com.xpinc.stock.services.feedback.domain.FeedbackAnalyticsImpl;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import br.com.xpinc.stock.services.feedback.presentation.viewmodel.FeedbackViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/di/FeedbackModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalyticsImpl;", "Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalyticsImpl;)Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FeedbackModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract FeedbackAnalytics ColorUtilsCompanion(FeedbackAnalyticsImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(FeedbackViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/di/FeedbackModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity;", "p0", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity;)Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(ServicesFeedbackActivity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String stringExtra = p0.getIntent().getStringExtra("service_analytics_service_name_key");
            int i4 = IsEnabledMessageCompanion + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return stringExtra;
        }

        @Provides
        @JvmStatic
        public final Feedback ColorUtilsCompanion(ServicesFeedbackActivity p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "");
            Parcelable parcelableExtra = intent.getParcelableExtra("service_feedback_key");
            Intrinsics.checkNotNull(parcelableExtra);
            Feedback feedback = (Feedback) parcelableExtra;
            int i4 = FlutterError + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return feedback;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final Feedback ColorUtils(ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtilsCompanion(servicesFeedbackActivity);
            obj.hashCode();
            throw null;
        }
        Feedback feedbackColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(servicesFeedbackActivity);
        int i3 = FlutterError + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return feedbackColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessageCompanion(ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion(servicesFeedbackActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(servicesFeedbackActivity);
        int i3 = IsEnabledMessage + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtils + 115;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
