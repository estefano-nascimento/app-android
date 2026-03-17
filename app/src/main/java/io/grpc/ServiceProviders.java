package io.grpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes5.dex */
final class ServiceProviders {

    public interface PriorityAccessor<T> {
        boolean ColorUtils(T t);

        int FlutterError(T t);
    }

    private ServiceProviders() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.grpc.ServiceProviders$PriorityAccessor, io.grpc.ServiceProviders$PriorityAccessor<T>] */
    public static <T> List<T> IsEnabledMessageCompanion(Class<T> cls, Iterable<Class<?>> iterable, ClassLoader classLoader, final PriorityAccessor<T> priorityAccessor) {
        ?? Load;
        if (IsEnabledMessageCompanion(classLoader)) {
            Load = new ArrayList();
            Iterator<Class<?>> it = iterable.iterator();
            while (it.hasNext()) {
                Object objFlutterError = FlutterError(cls, it.next());
                if (objFlutterError != null) {
                    Load.add(objFlutterError);
                }
            }
        } else {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, classLoader);
            Load = !serviceLoaderLoad.iterator().hasNext() ? ServiceLoader.load(cls) : serviceLoaderLoad;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : Load) {
            if (priorityAccessor.ColorUtils(obj)) {
                arrayList.add(obj);
            }
        }
        Collections.sort(arrayList, Collections.reverseOrder(new Comparator<T>() { // from class: io.grpc.ServiceProviders.1
            @Override // java.util.Comparator
            public int compare(T t, T t2) {
                int iFlutterError = priorityAccessor.FlutterError(t) - priorityAccessor.FlutterError(t2);
                return iFlutterError != 0 ? iFlutterError : t.getClass().getName().compareTo(t2.getClass().getName());
            }
        }));
        return Collections.unmodifiableList(arrayList);
    }

    static boolean IsEnabledMessageCompanion(ClassLoader classLoader) {
        try {
            Class.forName("android.app.Application", false, classLoader);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static <T> T FlutterError(Class<T> cls, Class<?> cls2) {
        try {
            return (T) cls2.asSubclass(cls).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassCastException unused) {
            return null;
        } catch (Throwable th) {
            throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
        }
    }
}
