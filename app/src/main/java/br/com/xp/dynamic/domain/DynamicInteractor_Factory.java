package br.com.xp.dynamic.domain;

import br.com.xp.dynamic.domain.DynamicContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DynamicInteractor_Factory implements Factory<DynamicInteractor> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DynamicContract.IRepository> dynamicRepositoryProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DynamicInteractor dynamicInteractor = get();
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return dynamicInteractor;
    }

    public DynamicInteractor_Factory(Provider<DynamicContract.IRepository> provider) {
        this.dynamicRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public final DynamicInteractor get() {
        int i = 2 % 2;
        DynamicInteractor dynamicInteractor = new DynamicInteractor(this.dynamicRepositoryProvider.get());
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return dynamicInteractor;
    }

    public static DynamicInteractor_Factory create(Provider<DynamicContract.IRepository> provider) {
        int i = 2 % 2;
        DynamicInteractor_Factory dynamicInteractor_Factory = new DynamicInteractor_Factory(provider);
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return dynamicInteractor_Factory;
    }

    public static DynamicInteractor newInstance(DynamicContract.IRepository iRepository) {
        int i = 2 % 2;
        DynamicInteractor dynamicInteractor = new DynamicInteractor(iRepository);
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return dynamicInteractor;
        }
        throw null;
    }
}
