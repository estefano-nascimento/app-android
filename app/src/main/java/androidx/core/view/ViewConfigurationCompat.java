package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import androidx.core.util.Supplier;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewConfigurationCompat {
    private static Method FlutterError;

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                FlutterError = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", new Class[0]);
            } catch (Exception unused) {
            }
        }
    }

    @Deprecated
    public static int IsEnabledMessageCompanion(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledPagingTouchSlop();
    }

    public static float IsEnabledMessageCompanion(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.IsEnabledMessage(viewConfiguration);
        }
        return ColorUtilsCompanion(viewConfiguration, context);
    }

    public static float ColorUtils(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.IsEnabledMessageCompanion(viewConfiguration);
        }
        return ColorUtilsCompanion(viewConfiguration, context);
    }

    private static float ColorUtilsCompanion(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = FlutterError) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, new Object[0])).intValue();
            } catch (Exception unused) {
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public static int FlutterError(ViewConfiguration viewConfiguration) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.ColorUtils(viewConfiguration);
        }
        return viewConfiguration.getScaledTouchSlop() / 2;
    }

    public static boolean FlutterError(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.FlutterError(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iColorUtilsCompanion = ColorUtilsCompanion(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iColorUtilsCompanion != 0 && resources.getBoolean(iColorUtilsCompanion);
    }

    public static int FlutterError(Context context, final ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.IsEnabledMessageCompanion(viewConfiguration, i, i2, i3);
        }
        if (!IsEnabledMessage(i, i2, i3)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iColorUtils = ColorUtils(resources, i3, i2);
        Objects.requireNonNull(viewConfiguration);
        return FlutterError(resources, iColorUtils, new Supplier() { // from class: androidx.core.view.ViewConfigurationCompat$$ExternalSyntheticLambda0
            @Override // androidx.core.util.Supplier
            public final Object ColorUtilsCompanion() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    public static int IsEnabledMessageCompanion(Context context, final ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.ColorUtils(viewConfiguration, i, i2, i3);
        }
        if (!IsEnabledMessage(i, i2, i3)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iIsEnabledMessage = IsEnabledMessage(resources, i3, i2);
        Objects.requireNonNull(viewConfiguration);
        return FlutterError(resources, iIsEnabledMessage, new Supplier() { // from class: androidx.core.view.ViewConfigurationCompat$$ExternalSyntheticLambda1
            @Override // androidx.core.util.Supplier
            public final Object ColorUtilsCompanion() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    private ViewConfigurationCompat() {
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static float IsEnabledMessage(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        static float IsEnabledMessageCompanion(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static int ColorUtils(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        static boolean FlutterError(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        static int ColorUtils(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
        }

        static int IsEnabledMessageCompanion(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
        }
    }

    private static int IsEnabledMessage(Resources resources, int i, int i2) {
        if (i == 4194304 && i2 == 26) {
            return ColorUtilsCompanion(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    private static int ColorUtils(Resources resources, int i, int i2) {
        if (i == 4194304 && i2 == 26) {
            return ColorUtilsCompanion(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    private static int ColorUtilsCompanion(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, EventMetricsAggregator.TECHNOLOGY_TYPE);
    }

    private static boolean IsEnabledMessage(int i, int i2, int i3) {
        InputDevice device = InputDevice.getDevice(i);
        return (device == null || device.getMotionRange(i2, i3) == null) ? false : true;
    }

    private static int FlutterError(Resources resources, int i, Supplier<Integer> supplier, int i2) {
        int dimensionPixelSize;
        if (i != -1) {
            return (i == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i)) < 0) ? i2 : dimensionPixelSize;
        }
        return supplier.ColorUtilsCompanion().intValue();
    }
}
