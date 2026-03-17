package dagger.android;

import dagger.android.AndroidInjector;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DispatchingAndroidInjector_Factory<T> implements Factory<DispatchingAndroidInjector<T>> {
    private final Provider<Map<String, Provider<AndroidInjector.Factory<?>>>> ColorUtils;
    private final Provider<Map<Class<?>, Provider<AndroidInjector.Factory<?>>>> ColorUtilsCompanion;

    public static <T> DispatchingAndroidInjector<T> ColorUtilsCompanion(Map<Class<?>, Provider<AndroidInjector.Factory<?>>> map, Map<String, Provider<AndroidInjector.Factory<?>>> map2) {
        return new DispatchingAndroidInjector<>(map, map2);
    }

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        return new DispatchingAndroidInjector(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
    }
}
