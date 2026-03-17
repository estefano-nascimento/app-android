package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DeleteContactUseCaseImpl_Factory implements Factory<DeleteContactUseCaseImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<IBankContactDetailRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        DeleteContactUseCaseImpl deleteContactUseCaseImplIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return deleteContactUseCaseImplIsEnabledMessage;
        }
        throw null;
    }

    private DeleteContactUseCaseImpl_Factory(Provider<IBankContactDetailRepository> provider) {
        this.ColorUtils = provider;
    }

    private DeleteContactUseCaseImpl IsEnabledMessage() {
        int i = 2 % 2;
        DeleteContactUseCaseImpl deleteContactUseCaseImpl = new DeleteContactUseCaseImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return deleteContactUseCaseImpl;
    }

    public static DeleteContactUseCaseImpl_Factory IsEnabledMessageCompanion(Provider<IBankContactDetailRepository> provider) {
        int i = 2 % 2;
        DeleteContactUseCaseImpl_Factory deleteContactUseCaseImpl_Factory = new DeleteContactUseCaseImpl_Factory(provider);
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return deleteContactUseCaseImpl_Factory;
    }
}
