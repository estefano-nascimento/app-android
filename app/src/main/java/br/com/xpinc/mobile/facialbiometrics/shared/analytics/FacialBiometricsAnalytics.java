package br.com.xpinc.mobile.facialbiometrics.shared.analytics;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH&J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "", "sendScreenView", "", "screenClass", "", "screenName", "screenCustoms", "", "sendError", "errorMessage", "errorType", "sendSelectContentButton", "buttonId", "buttonLabel", "facialbiometrics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacialBiometricsAnalytics {
    void ColorUtils(String str, String str2, Map<String, String> map);

    void FlutterError(String str, String str2);

    void IsEnabledMessageCompanion(String str, String str2);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        public static /* synthetic */ void ColorUtilsCompanion(FacialBiometricsAnalytics facialBiometricsAnalytics, String str, String str2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            facialBiometricsAnalytics.ColorUtils(str, str2, MapsKt.emptyMap());
            int i4 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public static /* synthetic */ void IsEnabledMessage(FacialBiometricsAnalytics facialBiometricsAnalytics, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            facialBiometricsAnalytics.IsEnabledMessageCompanion(str, "api");
            int i4 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
