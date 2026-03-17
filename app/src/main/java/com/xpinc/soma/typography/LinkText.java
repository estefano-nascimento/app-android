package com.xpinc.soma.typography;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.typography.databinding.SomaLinkTextBinding;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010'\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR*\u0010*\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001b\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR.\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\u0013\u001a\u0004\u0018\u00010-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103"}, d2 = {"Lcom/xpinc/soma/typography/LinkText;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "Lcom/xpinc/soma/typography/databinding/SomaLinkTextBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/typography/databinding/SomaLinkTextBinding;", "FlutterError", "", "value", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textColor", "I", "getTextColor", "()I", "setTextColor", "(I)V", "", "textMarginEnd", CoreConstants.Wrapper.Type.FLUTTER, "getTextMarginEnd", "()F", "setTextMarginEnd", "(F)V", "iconColor", "getIconColor", "setIconColor", "iconResource", "getIconResource", "setIconResource", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinkText extends LinearLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaLinkTextBinding FlutterError;
    private int iconColor;
    private Drawable iconDrawable;
    private int iconResource;
    private String text;
    private int textColor;
    private float textMarginEnd;

    public /* synthetic */ LinkText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LinkText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaLinkTextBinding somaLinkTextBindingColorUtilsCompanion = SomaLinkTextBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaLinkTextBindingColorUtilsCompanion, "");
        this.FlutterError = somaLinkTextBindingColorUtilsCompanion;
        this.text = "";
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatApi21Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21));
        setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 0));
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatCustomActionResultReceiver, 0));
        setIconResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaBrowserCompatItemCallback, 0));
        setTextMarginEnd(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaBrowserCompatCustomActionCallback, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessage();
    }

    public final void setText(String str) {
        this.text = str;
        this.FlutterError.IsEnabledMessage.setText(str);
        IsEnabledMessage();
    }

    public final void setTextColor(int i) {
        this.textColor = i;
        this.FlutterError.IsEnabledMessage.setTextColor(this.textColor);
    }

    public final void setTextMarginEnd(float f) {
        this.textMarginEnd = f;
        SomaTextView somaTextView = this.FlutterError.IsEnabledMessage;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd((int) f);
        somaTextView.setLayoutParams(layoutParams);
    }

    public final void setIconColor(int i) {
        this.iconColor = i;
        this.FlutterError.ColorUtilsCompanion.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
    }

    public final void setIconResource(int i) {
        this.iconResource = i;
        this.FlutterError.ColorUtilsCompanion.setImageResource(i);
    }

    public final void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
        this.FlutterError.ColorUtilsCompanion.setImageDrawable(drawable);
    }

    private final void IsEnabledMessage() {
        this.FlutterError.IsEnabledMessage.setImportantForAccessibility(2);
        this.FlutterError.ColorUtilsCompanion.setImportantForAccessibility(2);
        setImportantForAccessibility(1);
        CharSequence contentDescription = getContentDescription();
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(this, false, true, (contentDescription == null || contentDescription.length() == 0) ? this.text : getContentDescription().toString(), 1);
    }

    public final float getTextMarginEnd() {
        return this.textMarginEnd;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final String getText() {
        return this.text;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkText(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
