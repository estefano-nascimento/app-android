package br.com.xpinc.acquisition.analytics.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionSendErrorEventVO;", "ColorUtils", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionSendErrorEventVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IAcquisitionAnalytics {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(AcquisitionSendErrorEventVO p0);

    void IsEnabledMessage(AcquisitionAnalyticsEventVO p0);
}
