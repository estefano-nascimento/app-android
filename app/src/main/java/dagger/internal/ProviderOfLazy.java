package dagger.internal;

import dagger.Lazy;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class ProviderOfLazy<T> implements Provider<Lazy<T>> {
    private final Provider<T> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        return DoubleCheck.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }
}
