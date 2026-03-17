package br.com.xpinc.stock.home.quickaccess.domain;

import br.com.xpinc.stock.home.quickaccess.data.QuickAccessRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessInteractorImpl_Factory implements Factory<QuickAccessInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<QuickAccessRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        QuickAccessInteractorImpl quickAccessInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return quickAccessInteractorImplIsEnabledMessageCompanion;
    }

    private QuickAccessInteractorImpl_Factory(Provider<QuickAccessRepository> provider) {
        this.IsEnabledMessage = provider;
    }

    private QuickAccessInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        QuickAccessInteractorImpl quickAccessInteractorImpl = new QuickAccessInteractorImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessInteractorImpl;
    }

    public static QuickAccessInteractorImpl_Factory ColorUtilsCompanion(Provider<QuickAccessRepository> provider) {
        int i = 2 % 2;
        QuickAccessInteractorImpl_Factory quickAccessInteractorImpl_Factory = new QuickAccessInteractorImpl_Factory(provider);
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessInteractorImpl_Factory;
    }
}
