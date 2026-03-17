package br.com.xp.push.shoppingCart.di;

import br.com.xp.push.shoppingCart.di.ShoppingCartModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes6.dex */
public final class ShoppingCartModule_Companion_ProvidesSubjectSignaturePublisherFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ShoppingCartModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtils = ColorUtils();
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectColorUtils;
    }

    private PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectFlutterError = FlutterError(this.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectFlutterError;
    }

    private static PublishSubject<Boolean> FlutterError(ShoppingCartModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }
}
