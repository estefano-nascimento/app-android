package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ThemeUtils {
    private static final ThreadLocal<TypedValue> WakelockPlusApiCompanion = new ThreadLocal<>();
    static final int[] IsEnabledMessage = {-16842910};
    static final int[] FlutterError = {R.attr.state_focused};
    static final int[] ColorUtilsCompanion = {R.attr.state_activated};
    static final int[] Messages_gKt = {R.attr.state_pressed};
    static final int[] ColorUtils = {R.attr.state_checked};
    static final int[] ToggleMessage = {R.attr.state_selected};
    static final int[] ToggleMessageCompanion = {-16842919, -16842908};
    static final int[] IsEnabledMessageCompanion = new int[0];
    private static final int[] WakelockPlusApi = new int[1];

    public static int ColorUtils(Context context, int i) {
        int[] iArr = WakelockPlusApi;
        iArr[0] = i;
        TintTypedArray tintTypedArrayIsEnabledMessage = TintTypedArray.IsEnabledMessage(context, (AttributeSet) null, iArr);
        try {
            return tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.getColor(0, 0);
        } finally {
            tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.recycle();
        }
    }

    public static ColorStateList IsEnabledMessageCompanion(Context context, int i) {
        int[] iArr = WakelockPlusApi;
        iArr[0] = i;
        TintTypedArray tintTypedArrayIsEnabledMessage = TintTypedArray.IsEnabledMessage(context, (AttributeSet) null, iArr);
        try {
            return tintTypedArrayIsEnabledMessage.ColorUtils(0);
        } finally {
            tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.recycle();
        }
    }

    public static int FlutterError(Context context, int i) {
        ColorStateList colorStateListIsEnabledMessageCompanion = IsEnabledMessageCompanion(context, i);
        if (colorStateListIsEnabledMessageCompanion != null && colorStateListIsEnabledMessageCompanion.isStateful()) {
            return colorStateListIsEnabledMessageCompanion.getColorForState(IsEnabledMessage, colorStateListIsEnabledMessageCompanion.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = WakelockPlusApiCompanion;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        return ColorUtils.IsEnabledMessageCompanion(ColorUtils(context, i), Math.round(Color.alpha(r4) * f));
    }

    public static void ColorUtilsCompanion(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi216);
        try {
            typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi23);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private ThemeUtils() {
    }
}
