package br.com.xpinc.mobile.commons.flutter.facade.antifraud;

import android.app.Activity;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AntiFraudValidationChannelImpl_Factory implements Factory<AntiFraudValidationChannelImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Activity> activityProvider;
    private final Provider<Scheduler> ioSchedulerProvider;
    private final Provider<Scheduler> mainSchedulerProvider;
    private final Provider<IReporter> reporterProvider;
    private final Provider<AntifraudSDK> sdkProvider;
    private final Provider<PublishSubject<String>> subjectProvider;
    private final Provider<UserSessionManager> userSessionManagerProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return get();
        }
        get();
        throw null;
    }

    public AntiFraudValidationChannelImpl_Factory(Provider<UserSessionManager> provider, Provider<Activity> provider2, Provider<IReporter> provider3, Provider<AntifraudSDK> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<String>> provider7) {
        this.userSessionManagerProvider = provider;
        this.activityProvider = provider2;
        this.reporterProvider = provider3;
        this.sdkProvider = provider4;
        this.ioSchedulerProvider = provider5;
        this.mainSchedulerProvider = provider6;
        this.subjectProvider = provider7;
    }

    @Override // javax.inject.Provider
    public final AntiFraudValidationChannelImpl get() {
        int i = 2 % 2;
        AntiFraudValidationChannelImpl antiFraudValidationChannelImpl = new AntiFraudValidationChannelImpl(this.userSessionManagerProvider.get(), this.activityProvider.get(), this.reporterProvider.get(), this.sdkProvider.get(), this.ioSchedulerProvider.get(), this.mainSchedulerProvider.get(), this.subjectProvider.get());
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudValidationChannelImpl;
    }

    public static AntiFraudValidationChannelImpl_Factory create(Provider<UserSessionManager> provider, Provider<Activity> provider2, Provider<IReporter> provider3, Provider<AntifraudSDK> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<String>> provider7) {
        int i = 2 % 2;
        AntiFraudValidationChannelImpl_Factory antiFraudValidationChannelImpl_Factory = new AntiFraudValidationChannelImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudValidationChannelImpl_Factory;
    }

    public static AntiFraudValidationChannelImpl newInstance(UserSessionManager userSessionManager, Activity activity, IReporter iReporter, AntifraudSDK antifraudSDK, Scheduler scheduler, Scheduler scheduler2, PublishSubject<String> publishSubject) {
        int i = 2 % 2;
        AntiFraudValidationChannelImpl antiFraudValidationChannelImpl = new AntiFraudValidationChannelImpl(userSessionManager, activity, iReporter, antifraudSDK, scheduler, scheduler2, publishSubject);
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudValidationChannelImpl;
    }
}
