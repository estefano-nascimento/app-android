package br.com.xp.carteira.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.disposables.CompositeDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class BaseAppModule_ProvideCompositeDisposableFactory implements Factory<CompositeDisposable> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final BaseAppModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposableIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return compositeDisposableIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BaseAppModule_ProvideCompositeDisposableFactory(BaseAppModule baseAppModule) {
        this.ColorUtils = baseAppModule;
    }

    private CompositeDisposable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposableIsEnabledMessage = IsEnabledMessage(this.ColorUtils);
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return compositeDisposableIsEnabledMessage;
    }

    public static BaseAppModule_ProvideCompositeDisposableFactory ColorUtilsCompanion(BaseAppModule baseAppModule) {
        int i = 2 % 2;
        BaseAppModule_ProvideCompositeDisposableFactory baseAppModule_ProvideCompositeDisposableFactory = new BaseAppModule_ProvideCompositeDisposableFactory(baseAppModule);
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return baseAppModule_ProvideCompositeDisposableFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CompositeDisposable IsEnabledMessage(BaseAppModule baseAppModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = (CompositeDisposable) Preconditions.IsEnabledMessage(baseAppModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return compositeDisposable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
