package br.com.xpinc.financecomponenents.feedback.di;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.ViewModel;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivity;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel;
import br.com.xpinc.financecomponenents.feedback.FeedbackUIModel;
import br.com.xpinc.financecomponenents.feedback.FeedbackUIModelImpl;
import br.com.xpinc.financecomponenents.feedback.IFeedbackActivityAnalytics;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/di/FeedbackActivityModule;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;", "p0", "Landroidx/appcompat/app/AppCompatActivity;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;)Landroidx/appcompat/app/AppCompatActivity;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModelImpl;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModel;", "(Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModelImpl;)Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModel;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityAnalytics;", "Lbr/com/xpinc/financecomponenents/feedback/IFeedbackActivityAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityAnalytics;)Lbr/com/xpinc/financecomponenents/feedback/IFeedbackActivityAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FeedbackActivityModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract AppCompatActivity ColorUtilsCompanion(FeedbackActivity p0);

    @Binds
    public abstract FeedbackUIModel ColorUtilsCompanion(FeedbackUIModelImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(FeedbackActivityViewModel p0);

    @Binds
    public abstract IFeedbackActivityAnalytics IsEnabledMessageCompanion(FeedbackActivityAnalytics p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/di/FeedbackActivityModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;", "p0", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FeedbackAnalyticsDataVO IsEnabledMessageCompanion(FeedbackActivity p0) {
            FeedbackAnalyticsDataVO analyticsInfo;
            FeedbackVO feedbackVO;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle extras = p0.getIntent().getExtras();
            Object obj = null;
            if (extras == null || (feedbackVO = (FeedbackVO) extras.getParcelable("feedback")) == null) {
                int i4 = ColorUtils + 55;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                analyticsInfo = null;
            } else {
                int i6 = ColorUtils + 5;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    feedbackVO.getAnalyticsInfo();
                    obj.hashCode();
                    throw null;
                }
                analyticsInfo = feedbackVO.getAnalyticsInfo();
            }
            int i7 = ColorUtils + 41;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                return analyticsInfo;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final FeedbackAnalyticsDataVO IsEnabledMessageCompanion(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion(feedbackActivity);
        }
        companion.IsEnabledMessageCompanion(feedbackActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 13;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
