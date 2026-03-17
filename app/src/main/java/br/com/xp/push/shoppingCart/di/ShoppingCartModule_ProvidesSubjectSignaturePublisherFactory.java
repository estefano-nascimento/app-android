package br.com.xp.push.shoppingCart.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartModule_ProvidesSubjectSignaturePublisherFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final ShoppingCartModule_ProvidesSubjectSignaturePublisherFactory IsEnabledMessageCompanion = new ShoppingCartModule_ProvidesSubjectSignaturePublisherFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 21;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessage;
    }

    private static PublishSubject<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(ShoppingCartModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }

    public static ShoppingCartModule_ProvidesSubjectSignaturePublisherFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ShoppingCartModule_ProvidesSubjectSignaturePublisherFactory shoppingCartModule_ProvidesSubjectSignaturePublisherFactory = IsEnabledMessageCompanion;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return shoppingCartModule_ProvidesSubjectSignaturePublisherFactory;
    }
}
