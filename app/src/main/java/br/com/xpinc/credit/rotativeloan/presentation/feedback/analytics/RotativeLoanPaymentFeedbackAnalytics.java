package br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics;

import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/analytics/RotativeLoanPaymentFeedbackAnalytics;", "", "", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;", "p1", "", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO$AnalyticsType;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RotativeLoanPaymentFeedbackAnalytics {
    void ColorUtils(String p0, RotativeLoanFeedbackVO.AnalyticsType p1);

    void IsEnabledMessageCompanion(RotativeLoanFeedbackVO.AnalyticsType p0);
}
