package br.com.xpinc.mobile.commons.reporter.di;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.reporter.ReporterImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsReporterModule_ProvideCrashlyticsLoggerFactory implements Factory<IReporter> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final CommonsReporterModule IsEnabledMessage;
    private final Provider<ReporterImpl> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporterIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iReporterIsEnabledMessage;
    }

    private CommonsReporterModule_ProvideCrashlyticsLoggerFactory(CommonsReporterModule commonsReporterModule, Provider<ReporterImpl> provider) {
        this.IsEnabledMessage = commonsReporterModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private IReporter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
            throw null;
        }
        IReporter iReporterColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iReporterColorUtilsCompanion;
    }

    public static CommonsReporterModule_ProvideCrashlyticsLoggerFactory ColorUtilsCompanion(CommonsReporterModule commonsReporterModule, Provider<ReporterImpl> provider) {
        int i = 2 % 2;
        CommonsReporterModule_ProvideCrashlyticsLoggerFactory commonsReporterModule_ProvideCrashlyticsLoggerFactory = new CommonsReporterModule_ProvideCrashlyticsLoggerFactory(commonsReporterModule, provider);
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return commonsReporterModule_ProvideCrashlyticsLoggerFactory;
    }

    private static IReporter ColorUtilsCompanion(CommonsReporterModule commonsReporterModule, ReporterImpl reporterImpl) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporter = (IReporter) Preconditions.IsEnabledMessage(commonsReporterModule.FlutterError(reporterImpl), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iReporter;
    }
}
