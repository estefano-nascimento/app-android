package com.xpinc.soma.alerts;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.xpinc.soma.alerts.databinding.SomaAlertLoadingBinding;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR*\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u0014\u0010$\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Lcom/xpinc/soma/alerts/SomaLoadingAlertView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "value", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "", "indeterminate", "Z", "getIndeterminate", "()Z", "setIndeterminate", "(Z)V", "progress", "getProgress", "setProgress", "Lcom/xpinc/soma/alerts/databinding/SomaAlertLoadingBinding;", "ColorUtils", "Lcom/xpinc/soma/alerts/databinding/SomaAlertLoadingBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaLoadingAlertView extends LinearLayout {
    private final SomaAlertLoadingBinding ColorUtils;
    private int icon;
    private boolean indeterminate;
    private String message;
    private int progress;

    public /* synthetic */ SomaLoadingAlertView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ToggleMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaLoadingAlertView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.message = "";
        this.indeterminate = true;
        SomaAlertLoadingBinding somaAlertLoadingBindingColorUtils = SomaAlertLoadingBinding.ColorUtils(LayoutInflater.from(context), this);
        this.ColorUtils = somaAlertLoadingBindingColorUtils;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSession, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaAlertLoadingBindingColorUtils.ColorUtils.setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallback, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0);
        somaAlertLoadingBindingColorUtils.IsEnabledMessage.getProgressDrawable().setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        somaAlertLoadingBindingColorUtils.IsEnabledMessage.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0);
        Drawable progressDrawable = somaAlertLoadingBindingColorUtils.IsEnabledMessage.getProgressDrawable();
        Intrinsics.checkNotNull(progressDrawable, "");
        ((LayerDrawable) progressDrawable).findDrawableByLayerId(android.R.id.background).setColorFilter(new PorterDuffColorFilter(color2, PorterDuff.Mode.SRC_IN));
        AppCompatImageView appCompatImageView = somaAlertLoadingBindingColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        somaAlertLoadingBindingColorUtils.ColorUtilsCompanion.setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSessionStub, 0));
        somaAlertLoadingBindingColorUtils.IsEnabledMessageCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
        this.ColorUtils.IsEnabledMessageCompanion.setText(this.message);
    }

    public final void setIcon(int i) {
        this.icon = i;
        this.ColorUtils.ColorUtilsCompanion.setImageResource(this.icon);
    }

    public final void setIndeterminate(boolean z) {
        this.indeterminate = z;
        this.ColorUtils.IsEnabledMessage.setIndeterminate(this.indeterminate);
    }

    public final void setProgress(int i) {
        this.progress = i;
        this.ColorUtils.IsEnabledMessage.setProgress(i);
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getIndeterminate() {
        return this.indeterminate;
    }

    public final int getIcon() {
        return this.icon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaLoadingAlertView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaLoadingAlertView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaLoadingAlertView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
