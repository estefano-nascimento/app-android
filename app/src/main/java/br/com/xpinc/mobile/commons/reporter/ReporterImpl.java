package br.com.xpinc.mobile.commons.reporter;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/reporter/ReporterImpl;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "p0", "<init>", "(Lcom/google/firebase/crashlytics/FirebaseCrashlytics;)V", "", "p1", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReporterImpl implements IReporter {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final FirebaseCrashlytics ColorUtilsCompanion;

    @Inject
    public ReporterImpl(FirebaseCrashlytics firebaseCrashlytics) {
        Intrinsics.checkNotNullParameter(firebaseCrashlytics, "");
        this.ColorUtilsCompanion = firebaseCrashlytics;
    }

    @Override // br.com.xpinc.mobile.commons.reporter.IReporter
    public final void FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.ColorUtilsCompanion.setCustomKey(p0, p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.ColorUtilsCompanion.setCustomKey(p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.reporter.IReporter
    public final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.recordException(new RuntimeException(new Throwable(HeaderStringExtKt.IsEnabledMessage(p0.getMessage()), p0.getCause())));
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
