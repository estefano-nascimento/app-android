package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import retrofit2.CallAdapter;
import x.e3$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes5.dex */
class Platform {
    private static final Platform ColorUtilsCompanion;

    @Nullable
    private final Constructor<MethodHandles.Lookup> FlutterError;
    final boolean IsEnabledMessageCompanion;

    @Nullable
    Executor IsEnabledMessage() {
        return null;
    }

    Platform(boolean z) {
        this.IsEnabledMessageCompanion = z;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z) {
            try {
                declaredConstructor = e3$$ExternalSyntheticApiModelOutline0.Messages_gKt().getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.FlutterError = declaredConstructor;
    }

    final List<? extends CallAdapter.Factory> FlutterError(@Nullable Executor executor) {
        DefaultCallAdapterFactory defaultCallAdapterFactory = new DefaultCallAdapterFactory(executor);
        return this.IsEnabledMessageCompanion ? Arrays.asList(CompletableFutureCallAdapterFactory.ColorUtils, defaultCallAdapterFactory) : Collections.singletonList(defaultCallAdapterFactory);
    }

    @Nullable
    Object ColorUtilsCompanion(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.FlutterError;
        return (constructor != null ? e3$$ExternalSyntheticApiModelOutline0.qy_(constructor.newInstance(cls, -1)) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    static final class Android extends Platform {
        Android() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // retrofit2.Platform
        public final Executor IsEnabledMessage() {
            return new MainThreadExecutor();
        }

        @Override // retrofit2.Platform
        @Nullable
        final Object ColorUtilsCompanion(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT < 26) {
                throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
            }
            return super.ColorUtilsCompanion(method, cls, obj, objArr);
        }

        static final class MainThreadExecutor implements Executor {
            private final Handler FlutterError = new Handler(Looper.getMainLooper());

            MainThreadExecutor() {
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.FlutterError.post(runnable);
            }
        }
    }

    static {
        ColorUtilsCompanion = "Dalvik".equals(System.getProperty("java.vm.name")) ? new Android() : new Platform(true);
    }

    static Platform ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
