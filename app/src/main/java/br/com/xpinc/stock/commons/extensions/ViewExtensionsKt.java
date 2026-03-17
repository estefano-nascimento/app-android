package br.com.xpinc.stock.commons.extensions;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\n\u001a*\u0010\u000b\u001a\u00020\n*\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0012"}, d2 = {"startSpringAnimation", "", "Landroid/view/View;", "finalPosition", "", "springType", "Lbr/com/xpinc/stock/commons/extensions/SpringAnimationType;", "getTypedValueAttr", "Landroid/util/TypedValue;", "attr", "", "getColorFromAttr", "Landroid/content/Context;", "attrColor", "typedValue", "resolveRefs", "", "showHapticFeedback", "commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static final void ColorUtilsCompanion(View view, float f, SpringAnimationType springAnimationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.ColorUtilsCompanion());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.FlutterError());
        float fColorUtils = springAnimationType.ColorUtils();
        if (fColorUtils < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            springForce.IsEnabledMessage = fColorUtils;
            springForce.ColorUtils = false;
        } else {
            springForce.IsEnabledMessage = fColorUtils;
            springForce.ColorUtils = false;
        }
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
            springAnimation.FlutterError();
            throw null;
        }
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
        springAnimation.FlutterError();
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ int FlutterError(Context context, int i) {
        int i2 = 2 % 2;
        int iIsEnabledMessage = IsEnabledMessage(context, i, new TypedValue(), true);
        int i3 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return iIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int IsEnabledMessage(Context context, int i, TypedValue typedValue, boolean z) {
        Resources.Theme theme;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(typedValue, "");
            theme = context.getTheme();
            z2 = false;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(typedValue, "");
            theme = context.getTheme();
            z2 = true;
        }
        theme.resolveAttribute(i, typedValue, z2);
        int i4 = typedValue.data;
        int i5 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final void ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
        } else {
            Intrinsics.checkNotNullParameter(view, "");
        }
        view.performHapticFeedback(1, 2);
        int i3 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
