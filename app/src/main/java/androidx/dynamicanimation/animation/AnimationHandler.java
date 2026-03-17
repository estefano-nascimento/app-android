package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class AnimationHandler {
    public static final ThreadLocal<AnimationHandler> ColorUtils = new ThreadLocal<>();
    AnimationFrameCallbackProvider WakelockPlusApiCompanion;
    final SimpleArrayMap<AnimationFrameCallback, Long> IsEnabledMessageCompanion = new SimpleArrayMap<>();
    final ArrayList<AnimationFrameCallback> IsEnabledMessage = new ArrayList<>();
    final AnimationCallbackDispatcher FlutterError = new AnimationCallbackDispatcher();
    long ColorUtilsCompanion = 0;
    boolean WakelockPlusApi = false;

    interface AnimationFrameCallback {
        boolean ColorUtils(long j);
    }

    AnimationHandler() {
    }

    class AnimationCallbackDispatcher {
        AnimationCallbackDispatcher() {
        }

        final void FlutterError() {
            AnimationHandler.this.ColorUtilsCompanion = SystemClock.uptimeMillis();
            AnimationHandler animationHandler = AnimationHandler.this;
            long j = animationHandler.ColorUtilsCompanion;
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (int i = 0; i < animationHandler.IsEnabledMessage.size(); i++) {
                AnimationFrameCallback animationFrameCallback = animationHandler.IsEnabledMessage.get(i);
                if (animationFrameCallback != null) {
                    Long l = animationHandler.IsEnabledMessageCompanion.get(animationFrameCallback);
                    if (l == null) {
                        animationFrameCallback.ColorUtils(j);
                    } else if (l.longValue() < jUptimeMillis) {
                        animationHandler.IsEnabledMessageCompanion.remove(animationFrameCallback);
                        animationFrameCallback.ColorUtils(j);
                    }
                }
            }
            if (animationHandler.WakelockPlusApi) {
                for (int size = animationHandler.IsEnabledMessage.size() - 1; size >= 0; size--) {
                    if (animationHandler.IsEnabledMessage.get(size) == null) {
                        animationHandler.IsEnabledMessage.remove(size);
                    }
                }
                animationHandler.WakelockPlusApi = false;
            }
            if (AnimationHandler.this.IsEnabledMessage.size() > 0) {
                AnimationHandler animationHandler2 = AnimationHandler.this;
                if (animationHandler2.WakelockPlusApiCompanion == null) {
                    animationHandler2.WakelockPlusApiCompanion = new FrameCallbackProvider16(animationHandler2.FlutterError);
                }
                animationHandler2.WakelockPlusApiCompanion.FlutterError();
            }
        }
    }

    public static AnimationHandler IsEnabledMessageCompanion() {
        ThreadLocal<AnimationHandler> threadLocal = ColorUtils;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler());
        }
        return threadLocal.get();
    }

    static class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {
        private final Choreographer ColorUtils;
        private final Choreographer.FrameCallback IsEnabledMessage;

        FrameCallbackProvider16(AnimationCallbackDispatcher animationCallbackDispatcher) {
            super(animationCallbackDispatcher);
            this.ColorUtils = Choreographer.getInstance();
            this.IsEnabledMessage = new Choreographer.FrameCallback() { // from class: androidx.dynamicanimation.animation.AnimationHandler.FrameCallbackProvider16.1
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j) {
                    FrameCallbackProvider16.this.IsEnabledMessageCompanion.FlutterError();
                }
            };
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        final void FlutterError() {
            this.ColorUtils.postFrameCallback(this.IsEnabledMessage);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class FrameCallbackProvider14 extends AnimationFrameCallbackProvider {
        private final Handler ColorUtilsCompanion;
        private final Runnable FlutterError;
        long IsEnabledMessage;

        /* JADX INFO: renamed from: androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ FrameCallbackProvider14 FlutterError;

            @Override // java.lang.Runnable
            public void run() {
                this.FlutterError.IsEnabledMessage = SystemClock.uptimeMillis();
                this.FlutterError.IsEnabledMessageCompanion.FlutterError();
            }
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        final void FlutterError() {
            this.ColorUtilsCompanion.postDelayed(this.FlutterError, Math.max(10 - (SystemClock.uptimeMillis() - this.IsEnabledMessage), 0L));
        }
    }

    static abstract class AnimationFrameCallbackProvider {
        final AnimationCallbackDispatcher IsEnabledMessageCompanion;

        abstract void FlutterError();

        AnimationFrameCallbackProvider(AnimationCallbackDispatcher animationCallbackDispatcher) {
            this.IsEnabledMessageCompanion = animationCallbackDispatcher;
        }
    }
}
