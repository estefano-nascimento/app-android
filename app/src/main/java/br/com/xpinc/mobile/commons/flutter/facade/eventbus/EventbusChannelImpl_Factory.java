package br.com.xpinc.mobile.commons.flutter.facade.eventbus;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class EventbusChannelImpl_Factory implements Factory<EventbusChannelImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Eventbus> eventbusProvider;
    private final Provider<Scheduler> mainSchedulerProvider;
    private final Provider<IReporter> reporterProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        EventbusChannelImpl eventbusChannelImpl = get();
        int i4 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return eventbusChannelImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public EventbusChannelImpl_Factory(Provider<Eventbus> provider, Provider<IReporter> provider2, Provider<Scheduler> provider3) {
        this.eventbusProvider = provider;
        this.reporterProvider = provider2;
        this.mainSchedulerProvider = provider3;
    }

    @Override // javax.inject.Provider
    public final EventbusChannelImpl get() {
        int i = 2 % 2;
        EventbusChannelImpl eventbusChannelImpl = new EventbusChannelImpl(this.eventbusProvider.get(), this.reporterProvider.get(), this.mainSchedulerProvider.get());
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return eventbusChannelImpl;
    }

    public static EventbusChannelImpl_Factory create(Provider<Eventbus> provider, Provider<IReporter> provider2, Provider<Scheduler> provider3) {
        int i = 2 % 2;
        EventbusChannelImpl_Factory eventbusChannelImpl_Factory = new EventbusChannelImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return eventbusChannelImpl_Factory;
        }
        throw null;
    }

    public static EventbusChannelImpl newInstance(Eventbus eventbus, IReporter iReporter, Scheduler scheduler) {
        int i = 2 % 2;
        EventbusChannelImpl eventbusChannelImpl = new EventbusChannelImpl(eventbus, iReporter, scheduler);
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return eventbusChannelImpl;
    }
}
