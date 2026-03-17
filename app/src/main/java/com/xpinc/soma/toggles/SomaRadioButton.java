package com.xpinc.soma.toggles;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.drawableutils.UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0007\n\u0002\b\u001e\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR*\u0010!\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR*\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR*\u0010'\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0014\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR*\u0010*\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0014\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR*\u0010-\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001aR*\u00100\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0014\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR*\u00103\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0014\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u0010\u001aR*\u00107\u001a\u0002062\u0006\u0010\u0015\u001a\u0002068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010=\u001a\u0002062\u0006\u0010\u0015\u001a\u0002068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R*\u0010@\u001a\u0002062\u0006\u0010\u0015\u001a\u0002068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00108\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R*\u0010C\u001a\u0002062\u0006\u0010\u0015\u001a\u0002068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u00108\u001a\u0004\bD\u0010:\"\u0004\bE\u0010<R*\u0010F\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0014\u001a\u0004\bG\u0010\u0018\"\u0004\bH\u0010\u001aR*\u0010I\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0014\u001a\u0004\bJ\u0010\u0018\"\u0004\bK\u0010\u001aR*\u0010L\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0014\u001a\u0004\bM\u0010\u0018\"\u0004\bN\u0010\u001aR*\u0010O\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0014\u001a\u0004\bP\u0010\u0018\"\u0004\bQ\u0010\u001aR*\u0010R\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0014\u001a\u0004\bS\u0010\u0018\"\u0004\bT\u0010\u001a"}, d2 = {"Lcom/xpinc/soma/toggles/SomaRadioButton;", "Landroidx/appcompat/widget/AppCompatRadioButton;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "Landroid/graphics/drawable/StateListDrawable;", "Landroid/graphics/drawable/StateListDrawable;", "FlutterError", "I", "value", "circleCheckedColor", "getCircleCheckedColor", "()I", "setCircleCheckedColor", "(I)V", "circleCheckedColorDisabled", "getCircleCheckedColorDisabled", "setCircleCheckedColorDisabled", "circleUncheckedColor", "getCircleUncheckedColor", "setCircleUncheckedColor", "circleUncheckedColorDisabled", "getCircleUncheckedColorDisabled", "setCircleUncheckedColorDisabled", "circlePressedColor", "getCirclePressedColor", "setCirclePressedColor", "circleCheckedBorderColor", "getCircleCheckedBorderColor", "setCircleCheckedBorderColor", "circleCheckedBorderColorDisabled", "getCircleCheckedBorderColorDisabled", "setCircleCheckedBorderColorDisabled", "circleUncheckedBorderColor", "getCircleUncheckedBorderColor", "setCircleUncheckedBorderColor", "circleUncheckedBorderColorDisabled", "getCircleUncheckedBorderColorDisabled", "setCircleUncheckedBorderColorDisabled", "circlePressedBorderColor", "getCirclePressedBorderColor", "setCirclePressedBorderColor", "", "circleSize", CoreConstants.Wrapper.Type.FLUTTER, "getCircleSize", "()F", "setCircleSize", "(F)V", "circleUncheckedBorderSize", "getCircleUncheckedBorderSize", "setCircleUncheckedBorderSize", "circleCheckedBorderSize", "getCircleCheckedBorderSize", "setCircleCheckedBorderSize", "circlePadding", "getCirclePadding", "setCirclePadding", "textColorChecked", "getTextColorChecked", "setTextColorChecked", "textColorCheckedDisabled", "getTextColorCheckedDisabled", "setTextColorCheckedDisabled", "textColorPressed", "getTextColorPressed", "setTextColorPressed", "textColorUnchecked", "getTextColorUnchecked", "setTextColorUnchecked", "textColorUncheckedDisabled", "getTextColorUncheckedDisabled", "setTextColorUncheckedDisabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRadioButton extends AppCompatRadioButton {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private StateListDrawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private StateListDrawable ColorUtilsCompanion;
    private int circleCheckedBorderColor;
    private int circleCheckedBorderColorDisabled;
    private float circleCheckedBorderSize;
    private int circleCheckedColor;
    private int circleCheckedColorDisabled;
    private float circlePadding;
    private int circlePressedBorderColor;
    private int circlePressedColor;
    private float circleSize;
    private int circleUncheckedBorderColor;
    private int circleUncheckedBorderColorDisabled;
    private float circleUncheckedBorderSize;
    private int circleUncheckedColor;
    private int circleUncheckedColorDisabled;
    private int textColorChecked;
    private int textColorCheckedDisabled;
    private int textColorPressed;
    private int textColorUnchecked;
    private int textColorUncheckedDisabled;

    public /* synthetic */ SomaRadioButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaRadioButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = getPaddingLeft();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompat1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCircleCheckedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi181, 0));
        setCircleCheckedColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21, 0));
        setCircleCheckedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0));
        setCircleCheckedBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0));
        setCircleUncheckedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBase1, 0));
        setCircleUncheckedColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, 0));
        setCircleUncheckedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi29, 0));
        setCircleUncheckedBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatOnActiveChangeListener, 0));
        setCirclePressedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBase, 0));
        setCirclePressedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi28, 0));
        setTextColorChecked(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi18, 0));
        setTextColorCheckedDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi19, 0));
        setTextColorUnchecked(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, 0));
        setTextColorUncheckedDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItemApi21Impl, 0));
        setTextColorPressed(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, 0));
        setCircleSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi22, 0.0f));
        setCircleUncheckedBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub, 0.0f));
        setCirclePadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi191, 0.0f));
        setCircleCheckedBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImpl, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCircleCheckedColor(int i) {
        this.circleCheckedColor = i;
        IsEnabledMessage();
        ColorUtilsCompanion();
    }

    public final void setCircleCheckedColorDisabled(int i) {
        this.circleCheckedColorDisabled = i;
        IsEnabledMessage();
        ColorUtilsCompanion();
    }

    public final void setCircleUncheckedColor(int i) {
        this.circleUncheckedColor = i;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCircleUncheckedColorDisabled(int i) {
        this.circleUncheckedColorDisabled = i;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCirclePressedColor(int i) {
        this.circlePressedColor = i;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCircleCheckedBorderColor(int i) {
        this.circleCheckedBorderColor = i;
        IsEnabledMessage();
        ColorUtilsCompanion();
    }

    public final void setCircleCheckedBorderColorDisabled(int i) {
        this.circleCheckedBorderColorDisabled = i;
        IsEnabledMessage();
        ColorUtilsCompanion();
    }

    public final void setCircleUncheckedBorderColor(int i) {
        this.circleUncheckedBorderColor = i;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCircleUncheckedBorderColorDisabled(int i) {
        this.circleUncheckedBorderColorDisabled = i;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCirclePressedBorderColor(int i) {
        this.circlePressedBorderColor = i;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCircleSize(float f) {
        this.circleSize = f;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
        ColorUtilsCompanion();
    }

    public final void setCircleUncheckedBorderSize(float f) {
        this.circleUncheckedBorderSize = f;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final void setCircleCheckedBorderSize(float f) {
        this.circleCheckedBorderSize = f;
        IsEnabledMessage();
        ColorUtilsCompanion();
    }

    public final void setCirclePadding(float f) {
        this.circlePadding = f;
        setPadding(this.ColorUtils + ((int) f), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public final void setTextColorChecked(int i) {
        this.textColorChecked = i;
        ColorUtils();
    }

    public final void setTextColorCheckedDisabled(int i) {
        this.textColorCheckedDisabled = i;
        ColorUtils();
    }

    public final void setTextColorPressed(int i) {
        this.textColorPressed = i;
        ColorUtils();
    }

    public final void setTextColorUnchecked(int i) {
        this.textColorUnchecked = i;
        ColorUtils();
    }

    public final void setTextColorUncheckedDisabled(int i) {
        this.textColorUncheckedDisabled = i;
        ColorUtils();
    }

    private final void ColorUtilsCompanion() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, this.ColorUtilsCompanion);
        stateListDrawable.addState(new int[]{-16842912}, this.IsEnabledMessageCompanion);
        setButtonDrawable(stateListDrawable);
    }

    private final void IsEnabledMessage() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawableColorUtilsCompanion = UtilsKt.ColorUtilsCompanion((int) this.circleSize, this.circleCheckedColor, (int) this.circleCheckedBorderSize, this.circleCheckedBorderColor);
        GradientDrawable gradientDrawableColorUtilsCompanion2 = UtilsKt.ColorUtilsCompanion((int) this.circleSize, this.circleCheckedColorDisabled, (int) this.circleCheckedBorderSize, this.circleCheckedBorderColorDisabled);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableColorUtilsCompanion);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableColorUtilsCompanion2);
        this.ColorUtilsCompanion = stateListDrawable;
    }

    private final void IsEnabledMessageCompanion() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawableColorUtilsCompanion = UtilsKt.ColorUtilsCompanion((int) this.circleSize, this.circleUncheckedColor, (int) this.circleUncheckedBorderSize, this.circleUncheckedBorderColor);
        GradientDrawable gradientDrawableColorUtilsCompanion2 = UtilsKt.ColorUtilsCompanion((int) this.circleSize, this.circleUncheckedColorDisabled, (int) this.circleUncheckedBorderSize, this.circleUncheckedBorderColorDisabled);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_pressed}, UtilsKt.ColorUtilsCompanion((int) this.circleSize, this.circlePressedColor, (int) this.circleUncheckedBorderSize, this.circlePressedBorderColor));
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableColorUtilsCompanion);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableColorUtilsCompanion2);
        this.IsEnabledMessageCompanion = stateListDrawable;
    }

    private final void ColorUtils() {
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

    public final int getCircleUncheckedColorDisabled() {
        return this.circleUncheckedColorDisabled;
    }

    public final int getCircleUncheckedColor() {
        return this.circleUncheckedColor;
    }

    public final float getCircleUncheckedBorderSize() {
        return this.circleUncheckedBorderSize;
    }

    public final int getCircleUncheckedBorderColorDisabled() {
        return this.circleUncheckedBorderColorDisabled;
    }

    public final int getCircleUncheckedBorderColor() {
        return this.circleUncheckedBorderColor;
    }

    public final float getCircleSize() {
        return this.circleSize;
    }

    public final int getCirclePressedColor() {
        return this.circlePressedColor;
    }

    public final int getCirclePressedBorderColor() {
        return this.circlePressedBorderColor;
    }

    public final float getCirclePadding() {
        return this.circlePadding;
    }

    public final int getCircleCheckedColorDisabled() {
        return this.circleCheckedColorDisabled;
    }

    public final int getCircleCheckedColor() {
        return this.circleCheckedColor;
    }

    public final float getCircleCheckedBorderSize() {
        return this.circleCheckedBorderSize;
    }

    public final int getCircleCheckedBorderColorDisabled() {
        return this.circleCheckedBorderColorDisabled;
    }

    public final int getCircleCheckedBorderColor() {
        return this.circleCheckedBorderColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRadioButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaRadioButton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
