package br.com.xpinc.commons.shared.reporter;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "", "sendFailureReport", "", "throwable", "", "sendSocketFailureReport", "serverName", "", "shared_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CrashReporter {
    void ColorUtils(Throwable th, String str);

    void FlutterError(Throwable th);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ void IsEnabledMessageCompanion(CrashReporter crashReporter, Throwable th) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            crashReporter.ColorUtils(th, null);
            int i4 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
