package br.com.xpinc.financecomponenents.feedback;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityAnalytics;", "Lbr/com/xpinc/financecomponenents/feedback/IFeedbackActivityAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;", "p1", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;)V", "", "FlutterError", "()V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivity;", "ColorUtils", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackActivityAnalytics implements IFeedbackActivityAnalytics {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FeedbackAnalyticsDataVO IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FeedbackActivity ColorUtils;
    private final IAnalytics IsEnabledMessageCompanion;

    @Inject
    public FeedbackActivityAnalytics(IAnalytics iAnalytics, FeedbackActivity feedbackActivity, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.ColorUtils = feedbackActivity;
        this.IsEnabledMessage = feedbackAnalyticsDataVO;
    }

    @Override // br.com.xpinc.financecomponenents.feedback.IFeedbackActivityAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.IsEnabledMessage;
        if (feedbackAnalyticsDataVO != null) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils, feedbackAnalyticsDataVO.getScreenViewName());
        }
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO) = 
      (r1v4 br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO)
      (r1v9 br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.financecomponenents.feedback.IFeedbackActivityAnalytics
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics.IsEnabledMessage
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO r1 = r4.IsEnabledMessage
            r2 = 36
            int r2 = r2 / 0
            if (r1 == 0) goto L25
            goto L1b
        L17:
            br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO r1 = r4.IsEnabledMessage
            if (r1 == 0) goto L25
        L1b:
            br.com.xpinc.mobile.commons.analytics.IAnalytics r2 = r4.IsEnabledMessageCompanion
            br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics$$ExternalSyntheticLambda0
            r3.<init>()
            br.com.xpinc.mobile.commons.analytics.IAnalytics.DefaultImpls.IsEnabledMessage(r2, r3)
        L25:
            int r1 = br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics.IsEnabledMessage
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L31
            return
        L31:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.feedback.FeedbackActivityAnalytics.ColorUtilsCompanion():void");
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(feedbackAnalyticsDataVO, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(feedbackAnalyticsDataVO.getButtonCategory());
            analyticsParams.FlutterError(feedbackAnalyticsDataVO.getButtonAction());
            return analyticsParams.IsEnabledMessage(feedbackAnalyticsDataVO.getButtonLabel());
        }
        Intrinsics.checkNotNullParameter(feedbackAnalyticsDataVO, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(feedbackAnalyticsDataVO.getButtonCategory());
        analyticsParams.FlutterError(feedbackAnalyticsDataVO.getButtonAction());
        analyticsParams.IsEnabledMessage(feedbackAnalyticsDataVO.getButtonLabel());
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(feedbackAnalyticsDataVO, analyticsParams);
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return analyticsParamsColorUtilsCompanion;
    }
}
