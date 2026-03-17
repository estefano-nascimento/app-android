package com.xpinc.soma.toggles;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.xpinc.soma.drawableutils.DrawableView;
import com.xpinc.soma.drawableutils.DrawableViewKt;
import com.xpinc.soma.drawableutils.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b?\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R.\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R*\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010+\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0015\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R*\u0010.\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0015\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R*\u00101\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0015\u001a\u0004\b2\u0010\u001e\"\u0004\b3\u0010 R*\u00104\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0015\u001a\u0004\b5\u0010\u001e\"\u0004\b6\u0010 R*\u00107\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0015\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R*\u0010:\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010&\u001a\u0004\b;\u0010(\"\u0004\b<\u0010*R*\u0010=\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0015\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u0010 R*\u0010@\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0015\u001a\u0004\bA\u0010\u001e\"\u0004\bB\u0010 R*\u0010C\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0015\u001a\u0004\bD\u0010\u001e\"\u0004\bE\u0010 R*\u0010F\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0015\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010 R*\u0010I\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0015\u001a\u0004\bJ\u0010\u001e\"\u0004\bK\u0010 R*\u0010L\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0015\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u0010 R*\u0010O\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0015\u001a\u0004\bP\u0010\u001e\"\u0004\bQ\u0010 R*\u0010R\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0015\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010 R*\u0010U\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u0015\u001a\u0004\bV\u0010\u001e\"\u0004\bW\u0010 R*\u0010X\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010\u0015\u001a\u0004\bY\u0010\u001e\"\u0004\bZ\u0010 R*\u0010[\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010&\u001a\u0004\b\\\u0010(\"\u0004\b]\u0010*R*\u0010^\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010&\u001a\u0004\b_\u0010(\"\u0004\b`\u0010*R*\u0010a\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010&\u001a\u0004\bb\u0010(\"\u0004\bc\u0010*"}, d2 = {"Lcom/xpinc/soma/toggles/SomaCheckBox;", "Lcom/google/android/material/checkbox/MaterialCheckBox;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "ToggleMessage", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "I", "value", "checkIcon", "getCheckIcon", "()Landroid/graphics/drawable/Drawable;", "setCheckIcon", "(Landroid/graphics/drawable/Drawable;)V", "checkIconColor", "getCheckIconColor", "()I", "setCheckIconColor", "(I)V", "checkIconColorDisabled", "getCheckIconColorDisabled", "setCheckIconColorDisabled", "", "boxRadius", CoreConstants.Wrapper.Type.FLUTTER, "getBoxRadius", "()F", "setBoxRadius", "(F)V", "boxCheckedColor", "getBoxCheckedColor", "setBoxCheckedColor", "boxCheckedColorDisabled", "getBoxCheckedColorDisabled", "setBoxCheckedColorDisabled", "boxPressedColor", "getBoxPressedColor", "setBoxPressedColor", "boxUncheckedColor", "getBoxUncheckedColor", "setBoxUncheckedColor", "boxUncheckedColorDisabled", "getBoxUncheckedColorDisabled", "setBoxUncheckedColorDisabled", "boxBorderSize", "getBoxBorderSize", "setBoxBorderSize", "boxCheckedBorderColor", "getBoxCheckedBorderColor", "setBoxCheckedBorderColor", "boxCheckedBorderColorDisabled", "getBoxCheckedBorderColorDisabled", "setBoxCheckedBorderColorDisabled", "boxPressedBorderColor", "getBoxPressedBorderColor", "setBoxPressedBorderColor", "boxUncheckedBorderColor", "getBoxUncheckedBorderColor", "setBoxUncheckedBorderColor", "boxUncheckedBorderColorDisabled", "getBoxUncheckedBorderColorDisabled", "setBoxUncheckedBorderColorDisabled", "textColorChecked", "getTextColorChecked", "setTextColorChecked", "textColorCheckedDisabled", "getTextColorCheckedDisabled", "setTextColorCheckedDisabled", "textColorPressed", "getTextColorPressed", "setTextColorPressed", "textColorUnchecked", "getTextColorUnchecked", "setTextColorUnchecked", "textColorUncheckedDisabled", "getTextColorUncheckedDisabled", "setTextColorUncheckedDisabled", "boxWidth", "getBoxWidth", "setBoxWidth", "boxHeight", "getBoxHeight", "setBoxHeight", "boxPadding", "getBoxPadding", "setBoxPadding"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCheckBox extends MaterialCheckBox {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Drawable FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Drawable IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Drawable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Drawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;
    private float boxBorderSize;
    private int boxCheckedBorderColor;
    private int boxCheckedBorderColorDisabled;
    private int boxCheckedColor;
    private int boxCheckedColorDisabled;
    private float boxHeight;
    private float boxPadding;
    private int boxPressedBorderColor;
    private int boxPressedColor;
    private float boxRadius;
    private int boxUncheckedBorderColor;
    private int boxUncheckedBorderColorDisabled;
    private int boxUncheckedColor;
    private int boxUncheckedColorDisabled;
    private float boxWidth;
    private Drawable checkIcon;
    private int checkIconColor;
    private int checkIconColorDisabled;
    private int textColorChecked;
    private int textColorCheckedDisabled;
    private int textColorPressed;
    private int textColorUnchecked;
    private int textColorUncheckedDisabled;

    public /* synthetic */ SomaCheckBox(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCheckBox(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = getPaddingLeft();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCheckIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaControllerCallbackStub));
        setCheckIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        setCheckIconColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0));
        setBoxWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.RatingCompatStyle, 0.0f));
        setBoxHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackStubProxy, 0.0f));
        setBoxRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f));
        setBoxCheckedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionDefault, 0));
        setBoxCheckedColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        setBoxPressedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        setBoxUncheckedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatPlaybackInfo, 0));
        setBoxUncheckedColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0));
        setBoxCheckedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0));
        setBoxCheckedBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        setBoxPressedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0));
        setBoxUncheckedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0));
        setBoxUncheckedBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, 0));
        setTextColorChecked(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0));
        setTextColorCheckedDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        setTextColorUnchecked(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0));
        setTextColorUncheckedDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        setTextColorPressed(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0));
        setBoxBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackDefault, 0.0f));
        setBoxPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession_Parcel, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCheckIcon(Drawable drawable) {
        this.checkIcon = drawable;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setCheckIconColor(int i) {
        this.checkIconColor = i;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setCheckIconColorDisabled(int i) {
        this.checkIconColorDisabled = i;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setBoxRadius(float f) {
        this.boxRadius = f;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxCheckedColor(int i) {
        this.boxCheckedColor = i;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setBoxCheckedColorDisabled(int i) {
        this.boxCheckedColorDisabled = i;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setBoxPressedColor(int i) {
        this.boxPressedColor = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxUncheckedColor(int i) {
        this.boxUncheckedColor = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxUncheckedColorDisabled(int i) {
        this.boxUncheckedColorDisabled = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxBorderSize(float f) {
        this.boxBorderSize = f;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxCheckedBorderColor(int i) {
        this.boxCheckedBorderColor = i;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setBoxCheckedBorderColorDisabled(int i) {
        this.boxCheckedBorderColorDisabled = i;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setBoxPressedBorderColor(int i) {
        this.boxPressedBorderColor = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxUncheckedBorderColor(int i) {
        this.boxUncheckedBorderColor = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxUncheckedBorderColorDisabled(int i) {
        this.boxUncheckedBorderColorDisabled = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setTextColorChecked(int i) {
        this.textColorChecked = i;
        ToggleMessage();
    }

    public final void setTextColorCheckedDisabled(int i) {
        this.textColorCheckedDisabled = i;
        ToggleMessage();
    }

    public final void setTextColorPressed(int i) {
        this.textColorPressed = i;
        ToggleMessage();
    }

    public final void setTextColorUnchecked(int i) {
        this.textColorUnchecked = i;
        ToggleMessage();
    }

    public final void setTextColorUncheckedDisabled(int i) {
        this.textColorUncheckedDisabled = i;
        ToggleMessage();
    }

    public final void setBoxWidth(float f) {
        this.boxWidth = f;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxHeight(float f) {
        this.boxHeight = f;
        FlutterError();
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setBoxPadding(float f) {
        this.boxPadding = f;
        setPadding(this.ColorUtils + ((int) f), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    private final void IsEnabledMessage() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, this.ColorUtilsCompanion);
        stateListDrawable.addState(new int[]{-16842912}, this.IsEnabledMessageCompanion);
        setUseMaterialThemeColors(false);
        setButtonDrawable(stateListDrawable);
    }

    private final void IsEnabledMessageCompanion() {
        int i = (int) this.boxWidth;
        int i2 = (int) this.boxHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i), Integer.valueOf(i2), this.boxRadius, this.boxPressedColor, Integer.valueOf((int) this.boxBorderSize), Integer.valueOf(this.boxPressedBorderColor));
        int i3 = (int) this.boxWidth;
        int i4 = (int) this.boxHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion2 = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i3), Integer.valueOf(i4), this.boxRadius, this.boxUncheckedColor, Integer.valueOf((int) this.boxBorderSize), Integer.valueOf(this.boxUncheckedBorderColor));
        int i5 = (int) this.boxWidth;
        int i6 = (int) this.boxHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion3 = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i5), Integer.valueOf(i6), this.boxRadius, this.boxUncheckedColorDisabled, Integer.valueOf((int) this.boxBorderSize), Integer.valueOf(this.boxUncheckedBorderColorDisabled));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, -16842912, android.R.attr.state_pressed}, gradientDrawableIsEnabledMessageCompanion);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, -16842912}, gradientDrawableIsEnabledMessageCompanion2);
        stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawableIsEnabledMessageCompanion3);
        this.IsEnabledMessageCompanion = stateListDrawable;
    }

    private final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion = new LayerDrawable(new Drawable[]{this.IsEnabledMessage, this.FlutterError});
    }

    private final void FlutterError() {
        int i = (int) this.boxWidth;
        int i2 = (int) this.boxHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i), Integer.valueOf(i2), this.boxRadius, this.boxCheckedColor, Integer.valueOf((int) this.boxBorderSize), Integer.valueOf(this.boxCheckedBorderColor));
        int i3 = (int) this.boxWidth;
        int i4 = (int) this.boxHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion2 = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i3), Integer.valueOf(i4), this.boxRadius, this.boxCheckedColorDisabled, Integer.valueOf((int) this.boxBorderSize), Integer.valueOf(this.boxCheckedBorderColorDisabled));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, gradientDrawableIsEnabledMessageCompanion);
        stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, gradientDrawableIsEnabledMessageCompanion2);
        this.IsEnabledMessage = stateListDrawable;
    }

    private final void ColorUtils() {
        Drawable drawable = this.checkIcon;
        if (drawable != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            DrawableView drawableView = new DrawableView(context);
            drawableView.setDrawable(drawable);
            drawableView.setDrawableWidth((int) this.boxWidth);
            drawableView.setDrawableHeight((int) this.boxHeight);
            drawableView.setColor(this.checkIconColor);
            Drawable drawableIsEnabledMessage = DrawableViewKt.IsEnabledMessage(drawableView);
            drawableView.setColor(this.checkIconColorDisabled);
            Drawable drawableIsEnabledMessage2 = DrawableViewKt.IsEnabledMessage(drawableView);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, drawableIsEnabledMessage);
            stateListDrawable.addState(new int[]{-16842910}, drawableIsEnabledMessage2);
            this.FlutterError = stateListDrawable;
        }
    }

    private final void ToggleMessage() {
        setTextColor(new ColorStateList(new int[][]{new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}, new int[]{android.R.attr.state_enabled, android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}}, new int[]{this.textColorCheckedDisabled, this.textColorUncheckedDisabled, this.textColorPressed, this.textColorChecked, this.textColorUnchecked}));
    }

    public final int getTextColorUncheckedDisabled() {
        return this.textColorUncheckedDisabled;
    }

    public final int getTextColorUnchecked() {
        return this.textColorUnchecked;
    }

    public final int getTextColorPressed() {
        return this.textColorPressed;
    }

    public final int getTextColorCheckedDisabled() {
        return this.textColorCheckedDisabled;
    }

    public final int getTextColorChecked() {
        return this.textColorChecked;
    }

    public final int getCheckIconColorDisabled() {
        return this.checkIconColorDisabled;
    }

    public final int getCheckIconColor() {
        return this.checkIconColor;
    }

    public final Drawable getCheckIcon() {
        return this.checkIcon;
    }

    public final float getBoxWidth() {
        return this.boxWidth;
    }

    public final int getBoxUncheckedColorDisabled() {
        return this.boxUncheckedColorDisabled;
    }

    public final int getBoxUncheckedColor() {
        return this.boxUncheckedColor;
    }

    public final int getBoxUncheckedBorderColorDisabled() {
        return this.boxUncheckedBorderColorDisabled;
    }

    public final int getBoxUncheckedBorderColor() {
        return this.boxUncheckedBorderColor;
    }

    public final float getBoxRadius() {
        return this.boxRadius;
    }

    public final int getBoxPressedColor() {
        return this.boxPressedColor;
    }

    public final int getBoxPressedBorderColor() {
        return this.boxPressedBorderColor;
    }

    public final float getBoxPadding() {
        return this.boxPadding;
    }

    public final float getBoxHeight() {
        return this.boxHeight;
    }

    public final int getBoxCheckedColorDisabled() {
        return this.boxCheckedColorDisabled;
    }

    public final int getBoxCheckedColor() {
        return this.boxCheckedColor;
    }

    public final int getBoxCheckedBorderColorDisabled() {
        return this.boxCheckedBorderColorDisabled;
    }

    public final int getBoxCheckedBorderColor() {
        return this.boxCheckedBorderColor;
    }

    public final float getBoxBorderSize() {
        return this.boxBorderSize;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCheckBox(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCheckBox(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
