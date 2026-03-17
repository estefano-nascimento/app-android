package dagger.android;

import dagger.android.AndroidInjector;
import dagger.internal.DaggerCollections;
import dagger.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DispatchingAndroidInjector<T> implements AndroidInjector<T> {
    private final Map<String, Provider<AndroidInjector.Factory<?>>> IsEnabledMessage;

    @Inject
    DispatchingAndroidInjector(Map<Class<?>, Provider<AndroidInjector.Factory<?>>> map, Map<String, Provider<AndroidInjector.Factory<?>>> map2) {
        if (!map.isEmpty()) {
            LinkedHashMap linkedHashMapColorUtils = DaggerCollections.ColorUtils(map.size() + map2.size());
            linkedHashMapColorUtils.putAll(map2);
            for (Map.Entry<Class<?>, Provider<AndroidInjector.Factory<?>>> entry : map.entrySet()) {
                linkedHashMapColorUtils.put(entry.getKey().getName(), entry.getValue());
            }
            map2 = Collections.unmodifiableMap(linkedHashMapColorUtils);
        }
        this.IsEnabledMessage = map2;
    }

    private boolean IsEnabledMessage(T t) {
        Provider<AndroidInjector.Factory<?>> provider = this.IsEnabledMessage.get(t.getClass().getName());
        if (provider == null) {
            return false;
        }
        AndroidInjector.Factory<?> factory = provider.get();
        try {
            ((AndroidInjector) Preconditions.IsEnabledMessage(factory.ColorUtilsCompanion(t), "%s.create(I) should not return null.", factory.getClass())).inject(t);
            return true;
        } catch (ClassCastException e) {
            throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", factory.getClass().getCanonicalName(), t.getClass().getCanonicalName()), e);
        }
    }

    @Override // dagger.android.AndroidInjector
    public final void inject(T t) {
        if (!IsEnabledMessage(t)) {
            throw new IllegalArgumentException(ColorUtils(t));
        }
    }

    public static final class InvalidInjectorBindingException extends RuntimeException {
        InvalidInjectorBindingException(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    private String ColorUtils(T t) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = t.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.IsEnabledMessage.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", t.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", t.getClass().getCanonicalName(), arrayList);
    }
}
