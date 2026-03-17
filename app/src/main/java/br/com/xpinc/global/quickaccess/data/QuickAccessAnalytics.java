package br.com.xpinc.global.quickaccess.data;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;", "", "sendErrorEvent", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "send", "userInteraction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "value", "", "quickaccess_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuickAccessAnalytics {
    void ColorUtils(AnalyticsUserInteraction analyticsUserInteraction, String str);

    void ColorUtilsCompanion(Throwable th);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ void FlutterError(QuickAccessAnalytics quickAccessAnalytics, AnalyticsUserInteraction analyticsUserInteraction) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            quickAccessAnalytics.ColorUtils(analyticsUserInteraction, null);
            int i4 = IsEnabledMessageCompanion + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
