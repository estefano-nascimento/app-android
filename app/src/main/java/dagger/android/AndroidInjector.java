package dagger.android;

import dagger.BindsInstance;

/* JADX INFO: loaded from: classes.dex */
public interface AndroidInjector<T> {

    @Deprecated
    public static abstract class Builder<T> implements Factory<T> {
        @BindsInstance
        public abstract void ColorUtils(T t);
    }

    public interface Factory<T> {
        AndroidInjector<T> ColorUtilsCompanion(@BindsInstance T t);
    }

    void inject(T t);
}
