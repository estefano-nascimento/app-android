package com.xpinc.soma.avatar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.avatar.databinding.SomaAvatarSquareErrorBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR*\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010*\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001b\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR.\u0010-\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00103\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R*\u00106\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R*\u00109\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u001b\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR*\u0010<\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010%\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R*\u0010@\u001a\u00020?2\u0006\u0010\u0013\u001a\u00020?8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarSquareError;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareErrorBinding;", "binding", "Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareErrorBinding;", "getBinding", "()Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareErrorBinding;", "setBinding", "(Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareErrorBinding;)V", "", "value", "somaAvatarSquareErrorText", "Ljava/lang/String;", "getSomaAvatarSquareErrorText", "()Ljava/lang/String;", "setSomaAvatarSquareErrorText", "(Ljava/lang/String;)V", "somaAvatarSquareErrorTextColor", "I", "getSomaAvatarSquareErrorTextColor", "()I", "setSomaAvatarSquareErrorTextColor", "(I)V", "somaAvatarSquareErrorTextStyle", "getSomaAvatarSquareErrorTextStyle", "setSomaAvatarSquareErrorTextStyle", "", "somaAvatarSquareErrorTextMargin", CoreConstants.Wrapper.Type.FLUTTER, "getSomaAvatarSquareErrorTextMargin", "()F", "setSomaAvatarSquareErrorTextMargin", "(F)V", "somaAvatarSquareErrorIcon", "getSomaAvatarSquareErrorIcon", "setSomaAvatarSquareErrorIcon", "somaAvatarSquareErrorIconColor", "Ljava/lang/Integer;", "getSomaAvatarSquareErrorIconColor", "()Ljava/lang/Integer;", "setSomaAvatarSquareErrorIconColor", "(Ljava/lang/Integer;)V", "somaAvatarSquareErrorWidth", "getSomaAvatarSquareErrorWidth", "setSomaAvatarSquareErrorWidth", "somaAvatarSquareErrorHeight", "getSomaAvatarSquareErrorHeight", "setSomaAvatarSquareErrorHeight", "somaAvatarSquareErrorBackground", "getSomaAvatarSquareErrorBackground", "setSomaAvatarSquareErrorBackground", "somaAvatarSquareErrorCornerRadius", "getSomaAvatarSquareErrorCornerRadius", "setSomaAvatarSquareErrorCornerRadius", "", "somaAvatarSquareErrorShowText", "Z", "getSomaAvatarSquareErrorShowText", "()Z", "setSomaAvatarSquareErrorShowText", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareError extends LinearLayout {
    private SomaAvatarSquareErrorBinding binding;
    private int somaAvatarSquareErrorBackground;
    private float somaAvatarSquareErrorCornerRadius;
    private float somaAvatarSquareErrorHeight;
    private int somaAvatarSquareErrorIcon;
    private Integer somaAvatarSquareErrorIconColor;
    private boolean somaAvatarSquareErrorShowText;
    private String somaAvatarSquareErrorText;
    private int somaAvatarSquareErrorTextColor;
    private float somaAvatarSquareErrorTextMargin;
    private int somaAvatarSquareErrorTextStyle;
    private float somaAvatarSquareErrorWidth;

    public /* synthetic */ SomaAvatarSquareError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAvatarSquareErrorBinding somaAvatarSquareErrorBindingIsEnabledMessage = SomaAvatarSquareErrorBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAvatarSquareErrorBindingIsEnabledMessage, "");
        this.binding = somaAvatarSquareErrorBindingIsEnabledMessage;
        this.somaAvatarSquareErrorText = "";
        this.somaAvatarSquareErrorIconColor = 0;
        this.somaAvatarSquareErrorShowText = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setSomaAvatarSquareErrorIconColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0)));
        setSomaAvatarSquareErrorIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSession, 0));
        setSomaAvatarSquareErrorText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback));
        setSomaAvatarSquareErrorTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        setSomaAvatarSquareErrorTextMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession_Parcel, 0.0f));
        setSomaAvatarSquareErrorBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        setSomaAvatarSquareErrorTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        setSomaAvatarSquareErrorShowText(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompat, true));
        setSomaAvatarSquareErrorWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f));
        setSomaAvatarSquareErrorHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0.0f));
        setSomaAvatarSquareErrorCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionDefault, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSomaAvatarSquareErrorText(String str) {
        this.somaAvatarSquareErrorText = str;
        SomaTextView somaTextView = this.binding.IsEnabledMessage;
        if (str == null) {
            str = "";
        }
        somaTextView.setText(str);
    }

    public final void setSomaAvatarSquareErrorTextColor(int i) {
        this.somaAvatarSquareErrorTextColor = i;
        this.binding.IsEnabledMessage.setTextColor(i);
    }

    public final void setSomaAvatarSquareErrorTextStyle(int i) {
        this.somaAvatarSquareErrorTextStyle = i;
        this.binding.IsEnabledMessage.setTextAppearance(new ContextThemeWrapper(getContext(), i), 0);
    }

    public final void setSomaAvatarSquareErrorTextMargin(float f) {
        this.somaAvatarSquareErrorTextMargin = f;
        IsEnabledMessage(this, 0.0f, 0.0f, f, 3);
    }

    public final void setSomaAvatarSquareErrorIcon(int i) {
        this.somaAvatarSquareErrorIcon = i;
        this.binding.ColorUtilsCompanion.setImageResource(i);
    }

    public final void setSomaAvatarSquareErrorIconColor(Integer num) {
        this.somaAvatarSquareErrorIconColor = num;
        if (num != null) {
            AppCompatImageView appCompatImageView = this.binding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, num.intValue());
        }
    }

    public final void setSomaAvatarSquareErrorWidth(float f) {
        this.somaAvatarSquareErrorWidth = f;
        IsEnabledMessage(this, f, 0.0f, 0.0f, 6);
    }

    public final void setSomaAvatarSquareErrorHeight(float f) {
        this.somaAvatarSquareErrorHeight = f;
        IsEnabledMessage(this, 0.0f, f, 0.0f, 5);
    }

    public final void setSomaAvatarSquareErrorBackground(int i) {
        this.somaAvatarSquareErrorBackground = i;
        this.binding.FlutterError.setCardBackgroundColor(i);
    }

    public final void setSomaAvatarSquareErrorCornerRadius(float f) {
        this.somaAvatarSquareErrorCornerRadius = f;
        this.binding.FlutterError.setRadius(f);
    }

    public final void setSomaAvatarSquareErrorShowText(boolean z) {
        this.somaAvatarSquareErrorShowText = z;
        this.binding.IsEnabledMessage.setVisibility(z ? 0 : 8);
    }

    private static /* synthetic */ void IsEnabledMessage(SomaAvatarSquareError somaAvatarSquareError, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = somaAvatarSquareError.somaAvatarSquareErrorWidth;
        }
        if ((i & 2) != 0) {
            f2 = somaAvatarSquareError.somaAvatarSquareErrorHeight;
        }
        if ((i & 4) != 0) {
            f3 = somaAvatarSquareError.somaAvatarSquareErrorTextMargin;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = (int) f3;
        layoutParams.topMargin = i2;
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i2;
        somaAvatarSquareError.binding.IsEnabledMessage.setLayoutParams(layoutParams);
        somaAvatarSquareError.binding.FlutterError.setLayoutParams(new LinearLayout.LayoutParams((int) f, (int) f2));
    }

    public final void setBinding(SomaAvatarSquareErrorBinding somaAvatarSquareErrorBinding) {
        Intrinsics.checkNotNullParameter(somaAvatarSquareErrorBinding, "");
        this.binding = somaAvatarSquareErrorBinding;
    }

    public final float getSomaAvatarSquareErrorWidth() {
        return this.somaAvatarSquareErrorWidth;
    }

    public final int getSomaAvatarSquareErrorTextStyle() {
        return this.somaAvatarSquareErrorTextStyle;
    }

    public final float getSomaAvatarSquareErrorTextMargin() {
        return this.somaAvatarSquareErrorTextMargin;
    }

    public final int getSomaAvatarSquareErrorTextColor() {
        return this.somaAvatarSquareErrorTextColor;
    }

    public final String getSomaAvatarSquareErrorText() {
        return this.somaAvatarSquareErrorText;
    }

    public final boolean getSomaAvatarSquareErrorShowText() {
        return this.somaAvatarSquareErrorShowText;
    }

    public final Integer getSomaAvatarSquareErrorIconColor() {
        return this.somaAvatarSquareErrorIconColor;
    }

    public final int getSomaAvatarSquareErrorIcon() {
        return this.somaAvatarSquareErrorIcon;
    }

    public final float getSomaAvatarSquareErrorHeight() {
        return this.somaAvatarSquareErrorHeight;
    }

    public final float getSomaAvatarSquareErrorCornerRadius() {
        return this.somaAvatarSquareErrorCornerRadius;
    }

    public final int getSomaAvatarSquareErrorBackground() {
        return this.somaAvatarSquareErrorBackground;
    }

    public final SomaAvatarSquareErrorBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
