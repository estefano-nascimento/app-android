package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;

/* JADX INFO: loaded from: classes2.dex */
public class TintTypedArray {
    public final TypedArray ColorUtilsCompanion;
    final Context FlutterError;
    TypedValue IsEnabledMessage;

    public static TintTypedArray IsEnabledMessage(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static TintTypedArray ColorUtils(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static TintTypedArray IsEnabledMessage(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    private TintTypedArray(Context context, TypedArray typedArray) {
        this.FlutterError = context;
        this.ColorUtilsCompanion = typedArray;
    }

    public final Drawable ColorUtilsCompanion(int i) {
        int resourceId;
        if (this.ColorUtilsCompanion.hasValue(i) && (resourceId = this.ColorUtilsCompanion.getResourceId(i, 0)) != 0) {
            return AppCompatResources.ColorUtilsCompanion(this.FlutterError, resourceId);
        }
        return this.ColorUtilsCompanion.getDrawable(i);
    }

    public final Drawable FlutterError(int i) {
        int resourceId;
        if (!this.ColorUtilsCompanion.hasValue(i) || (resourceId = this.ColorUtilsCompanion.getResourceId(i, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.IsEnabledMessage().FlutterError(this.FlutterError, resourceId, true);
    }

    public final ColorStateList ColorUtils(int i) {
        int resourceId;
        ColorStateList colorStateListIsEnabledMessage;
        return (!this.ColorUtilsCompanion.hasValue(i) || (resourceId = this.ColorUtilsCompanion.getResourceId(i, 0)) == 0 || (colorStateListIsEnabledMessage = AppCompatResources.IsEnabledMessage(this.FlutterError, resourceId)) == null) ? this.ColorUtilsCompanion.getColorStateList(i) : colorStateListIsEnabledMessage;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }
    }
}
