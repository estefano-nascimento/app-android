package com.xpinc.soma.toggles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageView;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R*\u0010'\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00138\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b-\u0010."}, d2 = {"Lcom/xpinc/soma/toggles/SomaEyeToggle;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/widget/Checkable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/toggles/EyeToggleListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnEyeToggleChangeListener", "(Lcom/xpinc/soma/toggles/EyeToggleListener;)V", "IsEnabledMessage", "()V", "", "isChecked", "()Z", "toggle", "checked", "setChecked", "(Z)V", "FlutterError", "Lcom/xpinc/soma/toggles/EyeToggleListener;", "Landroid/graphics/drawable/Drawable;", "value", "showIconDrawable", "Landroid/graphics/drawable/Drawable;", "getShowIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setShowIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "hideIconDrawable", "getHideIconDrawable", "setHideIconDrawable", "iconColor", "I", "getIconColor", "()I", "setIconColor", "(I)V", "ColorUtils", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaEyeToggle extends AppCompatImageView implements Checkable {
    private boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private EyeToggleListener IsEnabledMessage;
    private Drawable hideIconDrawable;
    private int iconColor;
    private Drawable showIconDrawable;

    public /* synthetic */ SomaEyeToggle(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaEyeToggle(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatTransportControls, i, i2);
        setShowIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatTransportControlsApi23));
        setHideIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatTransportControlsApi24));
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi29, 0));
        this.ColorUtils = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompat, true);
        IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        int dimension = (int) getResources().getDimension(R.dimen.ColorUtilsCompanion);
        setPadding(dimension, dimension, dimension, dimension);
        setLayoutParams(layoutParams);
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.toggles.SomaEyeToggle$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaEyeToggle.FlutterError(this.FlutterError, view);
            }
        });
    }

    public final void setShowIconDrawable(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        }
        this.showIconDrawable = drawable;
    }

    public final void setHideIconDrawable(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        }
        this.hideIconDrawable = drawable;
    }

    public final void setIconColor(int i) {
        this.iconColor = i;
        Drawable drawable = this.showIconDrawable;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        }
        Drawable drawable2 = this.hideIconDrawable;
        if (drawable2 != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        }
    }

    private final void IsEnabledMessage() {
        if (this.ColorUtils) {
            setImageDrawable(this.showIconDrawable);
        } else {
            setImageDrawable(this.hideIconDrawable);
        }
        EyeToggleListener eyeToggleListener = this.IsEnabledMessage;
        if (eyeToggleListener != null) {
            eyeToggleListener.IsEnabledMessageCompanion(this.ColorUtils);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        this.ColorUtils = !this.ColorUtils;
        IsEnabledMessage();
        performHapticFeedback(1, 2);
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean checked) {
        this.ColorUtils = checked;
        IsEnabledMessage();
    }

    public static /* synthetic */ void FlutterError(SomaEyeToggle somaEyeToggle, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaEyeToggle, "");
            somaEyeToggle.toggle();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setOnEyeToggleChangeListener(EyeToggleListener eyeToggleListener) {
        Intrinsics.checkNotNullParameter(eyeToggleListener, "");
        this.IsEnabledMessage = eyeToggleListener;
    }

    @Override // android.widget.Checkable
    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    public final Drawable getShowIconDrawable() {
        return this.showIconDrawable;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    public final Drawable getHideIconDrawable() {
        return this.hideIconDrawable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaEyeToggle(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaEyeToggle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaEyeToggle(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
