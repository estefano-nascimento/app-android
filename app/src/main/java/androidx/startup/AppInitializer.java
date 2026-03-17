package androidx.startup;

import android.content.Context;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class AppInitializer {
    private static volatile AppInitializer ColorUtils;
    private static final Object FlutterError = new Object();
    final Context IsEnabledMessage;
    public final Set<Class<? extends Initializer<?>>> ColorUtilsCompanion = new HashSet();
    final Map<Class<?>, Object> IsEnabledMessageCompanion = new HashMap();

    private AppInitializer(Context context) {
        this.IsEnabledMessage = context.getApplicationContext();
    }

    public static AppInitializer ColorUtils(Context context) {
        if (ColorUtils == null) {
            synchronized (FlutterError) {
                if (ColorUtils == null) {
                    ColorUtils = new AppInitializer(context);
                }
            }
        }
        return ColorUtils;
    }

    public final <T> T IsEnabledMessage(Class<? extends Initializer<?>> cls) {
        T t;
        synchronized (FlutterError) {
            t = (T) this.IsEnabledMessageCompanion.get(cls);
            if (t == null) {
                t = (T) IsEnabledMessage(cls, new HashSet());
            }
        }
        return t;
    }

    final <T> T IsEnabledMessage(Class<? extends Initializer<?>> cls, Set<Class<?>> set) {
        T t;
        if (Trace.IsEnabledMessage()) {
            try {
                Trace.ColorUtils(cls.getSimpleName());
            } finally {
                Trace.FlutterError();
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (!this.IsEnabledMessageCompanion.containsKey(cls)) {
            set.add(cls);
            try {
                Initializer<?> initializerNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends Initializer<?>>> listDependencies = initializerNewInstance.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends Initializer<?>> cls2 : listDependencies) {
                        if (!this.IsEnabledMessageCompanion.containsKey(cls2)) {
                            IsEnabledMessage(cls2, set);
                        }
                    }
                }
                t = (T) initializerNewInstance.create(this.IsEnabledMessage);
                set.remove(cls);
                this.IsEnabledMessageCompanion.put(cls, t);
            } catch (Throwable th) {
                throw new StartupException(th);
            }
        } else {
            t = (T) this.IsEnabledMessageCompanion.get(cls);
        }
        return t;
    }
}
