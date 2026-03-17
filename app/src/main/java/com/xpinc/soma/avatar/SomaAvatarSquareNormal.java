package com.xpinc.soma.avatar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.avatar.databinding.SomaAvatarSquareNormalBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u0000 V2\u00020\u0001:\u0001VB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R*\u0010&\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR*\u0010*\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00100\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001b\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\u001fR.\u00104\u001a\u0004\u0018\u0001032\b\u0010\u0013\u001a\u0004\u0018\u0001038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010;\u001a\u0004\u0018\u00010:2\b\u0010\u0013\u001a\u0004\u0018\u00010:8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010A\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001b\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR.\u0010D\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010J\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010+\u001a\u0004\bK\u0010-\"\u0004\bL\u0010/R*\u0010M\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u001b\u001a\u0004\bN\u0010\u001d\"\u0004\bO\u0010\u001fR*\u0010P\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010+\u001a\u0004\bQ\u0010-\"\u0004\bR\u0010/R*\u0010S\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010\u0015\u001a\u0004\bT\u0010\u0017\"\u0004\bU\u0010\u0019"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarSquareNormal;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareNormalBinding;", "binding", "Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareNormalBinding;", "getBinding", "()Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareNormalBinding;", "setBinding", "(Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareNormalBinding;)V", "", "value", "somaAvatarSquareText", "Ljava/lang/String;", "getSomaAvatarSquareText", "()Ljava/lang/String;", "setSomaAvatarSquareText", "(Ljava/lang/String;)V", "somaAvatarSquareTextColor", "I", "getSomaAvatarSquareTextColor", "()I", "setSomaAvatarSquareTextColor", "(I)V", "", "isSingleLine", "Z", "()Z", "setSingleLine", "(Z)V", "somaAvatarSquareTextStyle", "getSomaAvatarSquareTextStyle", "setSomaAvatarSquareTextStyle", "", "somaAvatarSquareTextMargin", CoreConstants.Wrapper.Type.FLUTTER, "getSomaAvatarSquareTextMargin", "()F", "setSomaAvatarSquareTextMargin", "(F)V", "somaAvatarSquareIcon", "getSomaAvatarSquareIcon", "setSomaAvatarSquareIcon", "Landroid/graphics/drawable/Drawable;", "somaAvatarSquareImageDrawable", "Landroid/graphics/drawable/Drawable;", "getSomaAvatarSquareImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setSomaAvatarSquareImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "somaAvatarSquareImageBitmap", "Landroid/graphics/Bitmap;", "getSomaAvatarSquareImageBitmap", "()Landroid/graphics/Bitmap;", "setSomaAvatarSquareImageBitmap", "(Landroid/graphics/Bitmap;)V", "somaAvatarSquareImage", "getSomaAvatarSquareImage", "setSomaAvatarSquareImage", "somaAvatarSquareIconColor", "Ljava/lang/Integer;", "getSomaAvatarSquareIconColor", "()Ljava/lang/Integer;", "setSomaAvatarSquareIconColor", "(Ljava/lang/Integer;)V", "somaAvatarSquareCornerRadius", "getSomaAvatarSquareCornerRadius", "setSomaAvatarSquareCornerRadius", "somaAvatarSquareBackground", "getSomaAvatarSquareBackground", "setSomaAvatarSquareBackground", "somaAvatarSquareWidth", "getSomaAvatarSquareWidth", "setSomaAvatarSquareWidth", "scaleType", "getScaleType", "setScaleType", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareNormal extends LinearLayout {
    private SomaAvatarSquareNormalBinding binding;
    private boolean isSingleLine;
    private String scaleType;
    private int somaAvatarSquareBackground;
    private float somaAvatarSquareCornerRadius;
    private int somaAvatarSquareIcon;
    private Integer somaAvatarSquareIconColor;
    private int somaAvatarSquareImage;
    private Bitmap somaAvatarSquareImageBitmap;
    private Drawable somaAvatarSquareImageDrawable;
    private String somaAvatarSquareText;
    private int somaAvatarSquareTextColor;
    private float somaAvatarSquareTextMargin;
    private int somaAvatarSquareTextStyle;
    private float somaAvatarSquareWidth;

    public /* synthetic */ SomaAvatarSquareNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAvatarSquareNormalBinding somaAvatarSquareNormalBindingColorUtilsCompanion = SomaAvatarSquareNormalBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAvatarSquareNormalBindingColorUtilsCompanion, "");
        this.binding = somaAvatarSquareNormalBindingColorUtilsCompanion;
        this.somaAvatarSquareText = "";
        this.isSingleLine = true;
        this.somaAvatarSquareIcon = -1;
        this.somaAvatarSquareImage = -1;
        this.somaAvatarSquareIconColor = 0;
        this.scaleType = "";
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatMediaControllerImplApi21, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setSomaAvatarSquareText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat));
        setSomaAvatarSquareIconColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0)));
        setSomaAvatarSquareIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatPlaybackInfo, -1));
        setSomaAvatarSquareImage(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControls, -1));
        setSomaAvatarSquareTextMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi21, 0.0f));
        setSomaAvatarSquareBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, 0));
        setSomaAvatarSquareTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControlsApi29, 0));
        setSomaAvatarSquareTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsBase, 0));
        setSomaAvatarSquareWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi24, 0.0f));
        setSomaAvatarSquareCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplBase, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi23);
        setScaleType(string != null ? string : "");
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSomaAvatarSquareText(String str) {
        this.somaAvatarSquareText = str;
        SomaTextView somaTextView = this.binding.IsEnabledMessage;
        if (str == null) {
            str = "";
        }
        somaTextView.setText(str);
    }

    public final void setSomaAvatarSquareTextColor(int i) {
        this.somaAvatarSquareTextColor = i;
        this.binding.IsEnabledMessage.setTextColor(i);
    }

    public final void setSingleLine(boolean z) {
        this.isSingleLine = z;
        this.binding.IsEnabledMessage.setSingleLine(z);
    }

    public final void setSomaAvatarSquareTextStyle(int i) {
        this.somaAvatarSquareTextStyle = i;
        this.binding.IsEnabledMessage.setTextAppearance(new ContextThemeWrapper(getContext(), i), 0);
    }

    public final void setSomaAvatarSquareTextMargin(float f) {
        this.somaAvatarSquareTextMargin = f;
        ViewGroup.LayoutParams layoutParams = this.binding.IsEnabledMessage.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
        layoutParams2.topMargin = (int) f;
        this.binding.IsEnabledMessage.setLayoutParams(layoutParams2);
    }

    public final void setSomaAvatarSquareIcon(int i) {
        this.somaAvatarSquareIcon = i;
        if (i != -1) {
            this.binding.ColorUtilsCompanion.setImageResource(i);
            setSomaAvatarSquareIconColor(this.somaAvatarSquareIconColor);
        }
    }

    public final void setSomaAvatarSquareImageDrawable(Drawable drawable) {
        this.somaAvatarSquareImageDrawable = drawable;
        if (drawable != null) {
            this.binding.ColorUtils.setImageDrawable(drawable);
            this.binding.IsEnabledMessageCompanion.setCardElevation(0.0f);
        }
    }

    public final void setSomaAvatarSquareImageBitmap(Bitmap bitmap) {
        this.somaAvatarSquareImageBitmap = bitmap;
        if (bitmap != null) {
            this.binding.ColorUtils.setImageBitmap(bitmap);
            this.binding.IsEnabledMessageCompanion.setCardElevation(0.0f);
        }
    }

    public final void setSomaAvatarSquareImage(int i) {
        this.somaAvatarSquareImage = i;
        if (i != -1) {
            this.binding.ColorUtils.setImageResource(i);
        }
    }

    public final void setSomaAvatarSquareIconColor(Integer num) {
        this.somaAvatarSquareIconColor = num;
        if (num == null || num.intValue() == -1) {
            return;
        }
        AppCompatImageView appCompatImageView = this.binding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, num.intValue());
    }

    public final void setSomaAvatarSquareCornerRadius(float f) {
        this.somaAvatarSquareCornerRadius = f;
        this.binding.IsEnabledMessageCompanion.setRadius(f);
    }

    public final void setSomaAvatarSquareBackground(int i) {
        this.somaAvatarSquareBackground = i;
        if (i != -1) {
            this.binding.IsEnabledMessageCompanion.setCardBackgroundColor(i);
        }
    }

    public final void setScaleType(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.scaleType = str;
        if (str.length() > 0) {
            AppCompatImageView appCompatImageView = this.binding.ColorUtils;
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            appCompatImageView.setScaleType(ImageView.ScaleType.valueOf(upperCase));
        }
    }

    public final void setSomaAvatarSquareWidth(float f) {
        this.somaAvatarSquareWidth = f;
        int i = (int) f;
        this.binding.IsEnabledMessageCompanion.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        this.binding.FlutterError.setLayoutParams(new LinearLayout.LayoutParams(i, -2));
    }

    public final void setBinding(SomaAvatarSquareNormalBinding somaAvatarSquareNormalBinding) {
        Intrinsics.checkNotNullParameter(somaAvatarSquareNormalBinding, "");
        this.binding = somaAvatarSquareNormalBinding;
    }

    /* JADX INFO: renamed from: isSingleLine, reason: from getter */
    public final boolean getIsSingleLine() {
        return this.isSingleLine;
    }

    public final float getSomaAvatarSquareWidth() {
        return this.somaAvatarSquareWidth;
    }

    public final int getSomaAvatarSquareTextStyle() {
        return this.somaAvatarSquareTextStyle;
    }

    public final float getSomaAvatarSquareTextMargin() {
        return this.somaAvatarSquareTextMargin;
    }

    public final int getSomaAvatarSquareTextColor() {
        return this.somaAvatarSquareTextColor;
    }

    public final String getSomaAvatarSquareText() {
        return this.somaAvatarSquareText;
    }

    public final Drawable getSomaAvatarSquareImageDrawable() {
        return this.somaAvatarSquareImageDrawable;
    }

    public final Bitmap getSomaAvatarSquareImageBitmap() {
        return this.somaAvatarSquareImageBitmap;
    }

    public final int getSomaAvatarSquareImage() {
        return this.somaAvatarSquareImage;
    }

    public final Integer getSomaAvatarSquareIconColor() {
        return this.somaAvatarSquareIconColor;
    }

    public final int getSomaAvatarSquareIcon() {
        return this.somaAvatarSquareIcon;
    }

    public final float getSomaAvatarSquareCornerRadius() {
        return this.somaAvatarSquareCornerRadius;
    }

    public final int getSomaAvatarSquareBackground() {
        return this.somaAvatarSquareBackground;
    }

    public final String getScaleType() {
        return this.scaleType;
    }

    public final SomaAvatarSquareNormalBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
