package br.com.xpinc.mobile.commons.activitylifecycle;

import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivityLifecycleCallbacksImpl_Factory implements Factory<ActivityLifecycleCallbacksImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Map<Class<? extends ActivityLifecycleListener>, Provider<ActivityLifecycleListener>>> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        ActivityLifecycleCallbacksImpl activityLifecycleCallbacksImplColorUtils = ColorUtils();
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return activityLifecycleCallbacksImplColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private ActivityLifecycleCallbacksImpl ColorUtils() {
        int i = 2 % 2;
        ActivityLifecycleCallbacksImpl activityLifecycleCallbacksImpl = new ActivityLifecycleCallbacksImpl(this.ColorUtils.get());
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return activityLifecycleCallbacksImpl;
    }
}
