package dagger.internal;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleCheck<T> implements Provider<T> {
    private static final Object ColorUtilsCompanion = new Object();
    private volatile Object ColorUtils = ColorUtilsCompanion;
    private volatile Provider<T> IsEnabledMessage;

    private SingleCheck(Provider<T> provider) {
        this.IsEnabledMessage = provider;
    }

    @Override // javax.inject.Provider
    public final T get() {
        T t = (T) this.ColorUtils;
        if (t != ColorUtilsCompanion) {
            return t;
        }
        Provider<T> provider = this.IsEnabledMessage;
        if (provider == null) {
            return (T) this.ColorUtils;
        }
        T t2 = provider.get();
        this.ColorUtils = t2;
        this.IsEnabledMessage = null;
        return t2;
    }

    public static <P extends Provider<T>, T> Provider<T> ColorUtilsCompanion(P p) {
        return new SingleCheck((Provider) Preconditions.FlutterError(p));
    }
}
