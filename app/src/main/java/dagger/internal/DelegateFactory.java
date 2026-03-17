package dagger.internal;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class DelegateFactory<T> implements Factory<T> {
    private Provider<T> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final T get() {
        Provider<T> provider = this.IsEnabledMessage;
        if (provider == null) {
            throw new IllegalStateException();
        }
        return provider.get();
    }
}
