package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class ActivityRecreator {
    protected static final Method ColorUtils;
    protected static final Method ColorUtilsCompanion;
    protected static final Class<?> FlutterError;
    protected static final Method IsEnabledMessage;
    protected static final Field IsEnabledMessageCompanion;
    protected static final Field ToggleMessage;
    private static final Handler ToggleMessageCompanion = new Handler(Looper.getMainLooper());

    private ActivityRecreator() {
    }

    static {
        Class<?> clsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        FlutterError = clsIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = ColorUtilsCompanion();
        ToggleMessage = ColorUtils();
        ColorUtils = ColorUtilsCompanion(clsIsEnabledMessageCompanion);
        ColorUtilsCompanion = FlutterError(clsIsEnabledMessageCompanion);
        IsEnabledMessage = IsEnabledMessage(clsIsEnabledMessageCompanion);
    }

    static boolean ColorUtilsCompanion(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if ((Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27) && IsEnabledMessage == null) {
            return false;
        }
        if (ColorUtilsCompanion == null && ColorUtils == null) {
            return false;
        }
        try {
            final Object obj2 = ToggleMessage.get(activity);
            if (obj2 == null || (obj = IsEnabledMessageCompanion.get(activity)) == null) {
                return false;
            }
            final Application application = activity.getApplication();
            final LifecycleCheckCallbacks lifecycleCheckCallbacks = new LifecycleCheckCallbacks(activity);
            application.registerActivityLifecycleCallbacks(lifecycleCheckCallbacks);
            Handler handler = ToggleMessageCompanion;
            handler.post(new Runnable() { // from class: androidx.core.app.ActivityRecreator.1
                @Override // java.lang.Runnable
                public void run() {
                    lifecycleCheckCallbacks.IsEnabledMessageCompanion = obj2;
                }
            });
            try {
                if (Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27) {
                    IsEnabledMessage.invoke(obj, obj2, null, null, 0, Boolean.FALSE, null, null, Boolean.FALSE, Boolean.FALSE);
                } else {
                    activity.recreate();
                }
                handler.post(new Runnable() { // from class: androidx.core.app.ActivityRecreator.2
                    @Override // java.lang.Runnable
                    public void run() {
                        application.unregisterActivityLifecycleCallbacks(lifecycleCheckCallbacks);
                    }
                });
                return true;
            } catch (Throwable th) {
                ToggleMessageCompanion.post(new Runnable() { // from class: androidx.core.app.ActivityRecreator.2
                    @Override // java.lang.Runnable
                    public void run() {
                        application.unregisterActivityLifecycleCallbacks(lifecycleCheckCallbacks);
                    }
                });
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    static final class LifecycleCheckCallbacks implements Application.ActivityLifecycleCallbacks {
        private final int ColorUtils;
        private Activity ColorUtilsCompanion;
        Object IsEnabledMessageCompanion;
        private boolean IsEnabledMessage = false;
        private boolean FlutterError = false;
        private boolean WakelockPlusApi = false;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        LifecycleCheckCallbacks(Activity activity) {
            this.ColorUtilsCompanion = activity;
            this.ColorUtils = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.FlutterError || this.WakelockPlusApi || this.IsEnabledMessage || !ActivityRecreator.FlutterError(this.IsEnabledMessageCompanion, this.ColorUtils, activity)) {
                return;
            }
            this.WakelockPlusApi = true;
            this.IsEnabledMessageCompanion = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.ColorUtilsCompanion == activity) {
                this.IsEnabledMessage = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.ColorUtilsCompanion == activity) {
                this.ColorUtilsCompanion = null;
                this.FlutterError = true;
            }
        }
    }

    protected static boolean FlutterError(Object obj, int i, Activity activity) {
        try {
            final Object obj2 = ToggleMessage.get(activity);
            if (obj2 == obj && activity.hashCode() == i) {
                final Object obj3 = IsEnabledMessageCompanion.get(activity);
                ToggleMessageCompanion.postAtFrontOfQueue(new Runnable() { // from class: androidx.core.app.ActivityRecreator.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (ActivityRecreator.ColorUtils != null) {
                                ActivityRecreator.ColorUtils.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                            } else {
                                ActivityRecreator.ColorUtilsCompanion.invoke(obj3, obj2, Boolean.FALSE);
                            }
                        } catch (RuntimeException e) {
                            if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                                throw e;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static Method ColorUtilsCompanion(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method FlutterError(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field ColorUtilsCompanion() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field ColorUtils() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> IsEnabledMessageCompanion() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method IsEnabledMessage(Class<?> cls) {
        if ((Build.VERSION.SDK_INT != 26 && Build.VERSION.SDK_INT != 27) || cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, Boolean.TYPE, Configuration.class, Configuration.class, Boolean.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }
}
