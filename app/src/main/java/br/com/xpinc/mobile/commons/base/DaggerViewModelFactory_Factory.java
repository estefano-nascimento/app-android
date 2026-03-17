package br.com.xpinc.mobile.commons.base;

import androidx.view.ViewModel;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DaggerViewModelFactory_Factory implements Factory<DaggerViewModelFactory> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Map<Class<? extends ViewModel>, Provider<ViewModel>>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private DaggerViewModelFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DaggerViewModelFactory daggerViewModelFactory = new DaggerViewModelFactory(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return daggerViewModelFactory;
    }
}
