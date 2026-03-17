package br.com.xpinc.mobile.commons.rasp.presentation;

import br.com.xpinc.mobile.commons.rasp.domain.RaspBlockInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RaspBlockViewModel_Factory implements Factory<RaspBlockViewModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RaspBlockInteractor> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RaspBlockViewModel raspBlockViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return raspBlockViewModelIsEnabledMessage;
    }

    private RaspBlockViewModel_Factory(Provider<RaspBlockInteractor> provider) {
        this.FlutterError = provider;
    }

    private RaspBlockViewModel IsEnabledMessage() {
        int i = 2 % 2;
        RaspBlockViewModel raspBlockViewModel = new RaspBlockViewModel(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return raspBlockViewModel;
    }

    public static RaspBlockViewModel_Factory FlutterError(Provider<RaspBlockInteractor> provider) {
        int i = 2 % 2;
        RaspBlockViewModel_Factory raspBlockViewModel_Factory = new RaspBlockViewModel_Factory(provider);
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return raspBlockViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
