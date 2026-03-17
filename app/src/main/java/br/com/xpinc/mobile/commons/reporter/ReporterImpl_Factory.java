package br.com.xpinc.mobile.commons.reporter;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ReporterImpl_Factory implements Factory<ReporterImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FirebaseCrashlytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ReporterImpl reporterImplIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            reporterImplIsEnabledMessage = IsEnabledMessage();
            int i3 = 55 / 0;
        } else {
            reporterImplIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return reporterImplIsEnabledMessage;
    }

    private ReporterImpl_Factory(Provider<FirebaseCrashlytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private ReporterImpl IsEnabledMessage() {
        int i = 2 % 2;
        ReporterImpl reporterImpl = new ReporterImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return reporterImpl;
        }
        throw null;
    }

    public static ReporterImpl_Factory ColorUtils(Provider<FirebaseCrashlytics> provider) {
        int i = 2 % 2;
        ReporterImpl_Factory reporterImpl_Factory = new ReporterImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return reporterImpl_Factory;
    }
}
