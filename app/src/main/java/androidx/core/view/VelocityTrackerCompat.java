package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class VelocityTrackerCompat {
    private static Map<VelocityTracker, VelocityTrackerFallback> IsEnabledMessage = Collections.synchronizedMap(new WeakHashMap());

    @Retention(RetentionPolicy.SOURCE)
    public @interface VelocityTrackableMotionEventAxis {
    }

    @Deprecated
    public static float FlutterError(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getYVelocity(i);
    }

    public static float ColorUtilsCompanion(VelocityTracker velocityTracker, int i) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.IsEnabledMessage(velocityTracker, i);
        }
        if (i == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i == 1) {
            return velocityTracker.getYVelocity();
        }
        VelocityTrackerFallback velocityTrackerFallbackColorUtilsCompanion = ColorUtilsCompanion(velocityTracker);
        if (velocityTrackerFallbackColorUtilsCompanion == null || i != 26) {
            return 0.0f;
        }
        return velocityTrackerFallbackColorUtilsCompanion.IsEnabledMessageCompanion;
    }

    public static void ColorUtils(VelocityTracker velocityTracker, int i, float f) {
        long[] jArr;
        long j;
        velocityTracker.computeCurrentVelocity(i, f);
        VelocityTrackerFallback velocityTrackerFallbackColorUtilsCompanion = ColorUtilsCompanion(velocityTracker);
        if (velocityTrackerFallbackColorUtilsCompanion != null) {
            int i2 = velocityTrackerFallbackColorUtilsCompanion.ColorUtils;
            float fColorUtils = 0.0f;
            if (i2 >= 2) {
                int i3 = velocityTrackerFallbackColorUtilsCompanion.IsEnabledMessage;
                int i4 = ((i3 + 20) - (i2 - 1)) % 20;
                long j2 = velocityTrackerFallbackColorUtilsCompanion.ColorUtilsCompanion[i3];
                while (true) {
                    jArr = velocityTrackerFallbackColorUtilsCompanion.ColorUtilsCompanion;
                    j = jArr[i4];
                    if (j2 - j <= 100) {
                        break;
                    }
                    velocityTrackerFallbackColorUtilsCompanion.ColorUtils--;
                    i4 = (i4 + 1) % 20;
                }
                int i5 = velocityTrackerFallbackColorUtilsCompanion.ColorUtils;
                if (i5 >= 2) {
                    if (i5 == 2) {
                        int i6 = (i4 + 1) % 20;
                        if (j != jArr[i6]) {
                            fColorUtils = velocityTrackerFallbackColorUtilsCompanion.FlutterError[i6] / (r6 - j);
                        }
                    } else {
                        int i7 = 0;
                        for (int i8 = 0; i8 < velocityTrackerFallbackColorUtilsCompanion.ColorUtils - 1; i8++) {
                            int i9 = i8 + i4;
                            long[] jArr2 = velocityTrackerFallbackColorUtilsCompanion.ColorUtilsCompanion;
                            long j3 = jArr2[i9 % 20];
                            int i10 = (i9 + 1) % 20;
                            if (jArr2[i10] != j3) {
                                i7++;
                                float fColorUtils2 = VelocityTrackerFallback.ColorUtils(fColorUtils);
                                float f2 = velocityTrackerFallbackColorUtilsCompanion.FlutterError[i10] / (velocityTrackerFallbackColorUtilsCompanion.ColorUtilsCompanion[i10] - j3);
                                fColorUtils += (f2 - fColorUtils2) * Math.abs(f2);
                                if (i7 == 1) {
                                    fColorUtils *= 0.5f;
                                }
                            }
                        }
                        fColorUtils = VelocityTrackerFallback.ColorUtils(fColorUtils);
                    }
                }
            }
            float f3 = fColorUtils * i;
            velocityTrackerFallbackColorUtilsCompanion.IsEnabledMessageCompanion = f3;
            if (f3 < (-Math.abs(f))) {
                velocityTrackerFallbackColorUtilsCompanion.IsEnabledMessageCompanion = -Math.abs(f);
            } else if (velocityTrackerFallbackColorUtilsCompanion.IsEnabledMessageCompanion > Math.abs(f)) {
                velocityTrackerFallbackColorUtilsCompanion.IsEnabledMessageCompanion = Math.abs(f);
            }
        }
    }

    public static void IsEnabledMessageCompanion(VelocityTracker velocityTracker, int i) {
        ColorUtils(velocityTracker, i, Float.MAX_VALUE);
    }

    public static void FlutterError(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!IsEnabledMessage.containsKey(velocityTracker)) {
                IsEnabledMessage.put(velocityTracker, new VelocityTrackerFallback());
            }
            VelocityTrackerFallback velocityTrackerFallback = IsEnabledMessage.get(velocityTracker);
            long eventTime = motionEvent.getEventTime();
            if (velocityTrackerFallback.ColorUtils != 0 && eventTime - velocityTrackerFallback.ColorUtilsCompanion[velocityTrackerFallback.IsEnabledMessage] > 40) {
                velocityTrackerFallback.ColorUtils = 0;
                velocityTrackerFallback.IsEnabledMessageCompanion = 0.0f;
            }
            int i = (velocityTrackerFallback.IsEnabledMessage + 1) % 20;
            velocityTrackerFallback.IsEnabledMessage = i;
            int i2 = velocityTrackerFallback.ColorUtils;
            if (i2 != 20) {
                velocityTrackerFallback.ColorUtils = i2 + 1;
            }
            velocityTrackerFallback.FlutterError[i] = motionEvent.getAxisValue(26);
            velocityTrackerFallback.ColorUtilsCompanion[velocityTrackerFallback.IsEnabledMessage] = eventTime;
        }
    }

    private static VelocityTrackerFallback ColorUtilsCompanion(VelocityTracker velocityTracker) {
        return IsEnabledMessage.get(velocityTracker);
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        static float IsEnabledMessage(VelocityTracker velocityTracker, int i) {
            return velocityTracker.getAxisVelocity(i);
        }
    }

    private VelocityTrackerCompat() {
    }
}
