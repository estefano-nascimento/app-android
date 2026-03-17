package br.com.xpinc.mobile.commons.reporter.di;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.reporter.ReporterImpl;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/reporter/di/CommonsReporterModule;", "", "<init>", "()V", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "ColorUtils", "()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "Lbr/com/xpinc/mobile/commons/reporter/ReporterImpl;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/reporter/ReporterImpl;)Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsReporterModule {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @Singleton
    public final FirebaseCrashlytics ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseCrashlytics, "");
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return firebaseCrashlytics;
    }

    @Provides
    @Singleton
    public final IReporter FlutterError(ReporterImpl p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return p0;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 51 / 0;
        return p0;
    }
}
