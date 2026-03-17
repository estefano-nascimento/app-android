package br.com.xpinc.mobile.commons.reporter;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH&¨\u0006\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "", "logErrorEvent", "", "throwable", "", "setCustomerInfo", "accountId", "", "logErrorInfo", Constants.KEY, "value", "reporter_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IReporter {
    void FlutterError(String str, String str2);

    void FlutterError(Throwable th);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        public static /* synthetic */ void IsEnabledMessage(IReporter iReporter) {
            int i = 2 % 2;
            iReporter.FlutterError(new Throwable());
            int i2 = ColorUtils + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }
    }
}
