package dagger.internal;

import dagger.Lazy;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DoubleCheck<T> implements Provider<T>, Lazy<T> {
    private static final Object ColorUtils = new Object();
    private volatile Provider<T> IsEnabledMessage;
    private volatile Object IsEnabledMessageCompanion = ColorUtils;

    private DoubleCheck(Provider<T> provider) {
        this.IsEnabledMessage = provider;
    }

    @Override // javax.inject.Provider
    public final T get() {
        T t = (T) this.IsEnabledMessageCompanion;
        Object obj = ColorUtils;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.IsEnabledMessageCompanion;
                if (t == obj) {
                    t = this.IsEnabledMessage.get();
                    Object obj2 = this.IsEnabledMessageCompanion;
                    if (obj2 != obj && !(obj2 instanceof MemoizedSentinel) && obj2 != t) {
                        StringBuilder sb = new StringBuilder("Scoped provider was invoked recursively returning different results: ");
                        sb.append(obj2);
                        sb.append(" & ");
                        sb.append(t);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.IsEnabledMessageCompanion = t;
                    this.IsEnabledMessage = null;
                }
            }
        }
        return t;
    }

    public static <P extends Provider<T>, T> Provider<T> IsEnabledMessage(P p) {
        Preconditions.FlutterError(p);
        return p instanceof DoubleCheck ? p : new DoubleCheck(p);
    }

    public static <P extends Provider<T>, T> Lazy<T> ColorUtilsCompanion(P p) {
        if (p instanceof Lazy) {
            return (Lazy) p;
        }
        return new DoubleCheck((Provider) Preconditions.FlutterError(p));
    }
}
