package br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation;

import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import dagger.internal.Factory;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushSignViewModel_Factory implements Factory<PushSignViewModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PublishSubject<Boolean>> FlutterError;
    private final Provider<XPPushSignContent> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        PushSignViewModel pushSignViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 57 / 0;
        }
        return pushSignViewModelColorUtilsCompanion;
    }

    private PushSignViewModel_Factory(Provider<XPPushSignContent> provider, Provider<PublishSubject<Boolean>> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private PushSignViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        PushSignViewModel pushSignViewModel = new PushSignViewModel(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pushSignViewModel;
    }

    public static PushSignViewModel_Factory ColorUtilsCompanion(Provider<XPPushSignContent> provider, Provider<PublishSubject<Boolean>> provider2) {
        int i = 2 % 2;
        PushSignViewModel_Factory pushSignViewModel_Factory = new PushSignViewModel_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pushSignViewModel_Factory;
        }
        throw null;
    }
}
