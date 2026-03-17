package br.com.xpinc.mobile.commons.lifecycle;

import androidx.view.LifecycleObserver;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ApplicationLifecycleObserverImpl_Factory implements Factory<ApplicationLifecycleObserverImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Map<Class<? extends LifecycleObserver>, Provider<LifecycleObserver>>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApplicationLifecycleObserverImpl applicationLifecycleObserverImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return applicationLifecycleObserverImplIsEnabledMessageCompanion;
    }

    private ApplicationLifecycleObserverImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ApplicationLifecycleObserverImpl applicationLifecycleObserverImpl = new ApplicationLifecycleObserverImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return applicationLifecycleObserverImpl;
    }
}
