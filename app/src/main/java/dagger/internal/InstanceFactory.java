package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {
    private static final InstanceFactory<Object> ColorUtilsCompanion = new InstanceFactory<>(null);
    private final T IsEnabledMessageCompanion;

    public static <T> Factory<T> ColorUtils(T t) {
        return new InstanceFactory(Preconditions.IsEnabledMessage(t, "instance cannot be null"));
    }

    private InstanceFactory(T t) {
        this.IsEnabledMessageCompanion = t;
    }

    @Override // javax.inject.Provider
    public final T get() {
        return this.IsEnabledMessageCompanion;
    }
}
