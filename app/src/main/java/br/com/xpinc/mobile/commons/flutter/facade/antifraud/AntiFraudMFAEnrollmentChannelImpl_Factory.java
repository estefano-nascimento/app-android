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
public final class AntiFraudMFAEnrollmentChannelImpl_Factory implements Factory<AntiFraudMFAEnrollmentChannelImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Activity> activityProvider;
    private final Provider<Scheduler> ioSchedulerProvider;
    private final Provider<Scheduler> mainSchedulerProvider;
    private final Provider<IReporter> reporterProvider;
    private final Provider<AntifraudSDK> sdkProvider;
    private final Provider<PublishSubject<String>> subjectProvider;
    private final Provider<UserSessionManager> userSessionManagerProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            antiFraudMFAEnrollmentChannelImpl = get();
            int i3 = 29 / 0;
        } else {
            antiFraudMFAEnrollmentChannelImpl = get();
        }
        int i4 = FlutterError + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return antiFraudMFAEnrollmentChannelImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public AntiFraudMFAEnrollmentChannelImpl_Factory(Provider<UserSessionManager> provider, Provider<Activity> provider2, Provider<IReporter> provider3, Provider<AntifraudSDK> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<String>> provider7) {
        this.userSessionManagerProvider = provider;
        this.activityProvider = provider2;
        this.reporterProvider = provider3;
        this.sdkProvider = provider4;
        this.ioSchedulerProvider = provider5;
        this.mainSchedulerProvider = provider6;
        this.subjectProvider = provider7;
    }

    @Override // javax.inject.Provider
    public final AntiFraudMFAEnrollmentChannelImpl get() {
        int i = 2 % 2;
        AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl = new AntiFraudMFAEnrollmentChannelImpl(this.userSessionManagerProvider.get(), this.activityProvider.get(), this.reporterProvider.get(), this.sdkProvider.get(), this.ioSchedulerProvider.get(), this.mainSchedulerProvider.get(), this.subjectProvider.get());
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudMFAEnrollmentChannelImpl;
    }

    public static AntiFraudMFAEnrollmentChannelImpl_Factory create(Provider<UserSessionManager> provider, Provider<Activity> provider2, Provider<IReporter> provider3, Provider<AntifraudSDK> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<String>> provider7) {
        int i = 2 % 2;
        AntiFraudMFAEnrollmentChannelImpl_Factory antiFraudMFAEnrollmentChannelImpl_Factory = new AntiFraudMFAEnrollmentChannelImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudMFAEnrollmentChannelImpl_Factory;
    }

    public static AntiFraudMFAEnrollmentChannelImpl newInstance(UserSessionManager userSessionManager, Activity activity, IReporter iReporter, AntifraudSDK antifraudSDK, Scheduler scheduler, Scheduler scheduler2, PublishSubject<String> publishSubject) {
        int i = 2 % 2;
        AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl = new AntiFraudMFAEnrollmentChannelImpl(userSessionManager, activity, iReporter, antifraudSDK, scheduler, scheduler2, publishSubject);
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return antiFraudMFAEnrollmentChannelImpl;
        }
        throw null;
    }
}
