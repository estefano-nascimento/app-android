package com.xpinc.soma.toggles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.xpinc.soma.drawableutils.UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b3\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014R*\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR*\u0010\"\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR*\u0010%\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR*\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R*\u00102\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0017\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR*\u00105\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0017\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR*\u00108\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0017\u001a\u0004\b9\u0010\u0019\"\u0004\b:\u0010\u001bR*\u0010;\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0017\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR*\u0010>\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0017\u001a\u0004\b?\u0010\u0019\"\u0004\b@\u0010\u001bR*\u0010A\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0017\u001a\u0004\bB\u0010\u0019\"\u0004\bC\u0010\u001bR*\u0010D\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0017\u001a\u0004\bE\u0010\u0019\"\u0004\bF\u0010\u001bR*\u0010G\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0017\u001a\u0004\bH\u0010\u0019\"\u0004\bI\u0010\u001bR*\u0010J\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0017\u001a\u0004\bK\u0010\u0019\"\u0004\bL\u0010\u001bR*\u0010M\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u0017\u001a\u0004\bN\u0010\u0019\"\u0004\bO\u0010\u001bR*\u0010P\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010*\u001a\u0004\bQ\u0010,\"\u0004\bR\u0010.R*\u0010S\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010*\u001a\u0004\bT\u0010,\"\u0004\bU\u0010.R*\u0010V\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010*\u001a\u0004\bW\u0010,\"\u0004\bX\u0010.R*\u0010Y\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010*\u001a\u0004\bZ\u0010,\"\u0004\b[\u0010."}, d2 = {"Lcom/xpinc/soma/toggles/SomaSwitch;", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "WakelockPlusApi", "ColorUtils", "FlutterError", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "value", "thumbOnColor", "I", "getThumbOnColor", "()I", "setThumbOnColor", "(I)V", "thumbOnColorDisabled", "getThumbOnColorDisabled", "setThumbOnColorDisabled", "thumbOffColor", "getThumbOffColor", "setThumbOffColor", "thumbOffColorDisabled", "getThumbOffColorDisabled", "setThumbOffColorDisabled", "thumbPressedColor", "getThumbPressedColor", "setThumbPressedColor", "", "thumbMarginSize", CoreConstants.Wrapper.Type.FLUTTER, "getThumbMarginSize", "()F", "setThumbMarginSize", "(F)V", "thumbSize", "getThumbSize", "setThumbSize", "trackOnColor", "getTrackOnColor", "setTrackOnColor", "trackOnColorDisabled", "getTrackOnColorDisabled", "setTrackOnColorDisabled", "trackOffColor", "getTrackOffColor", "setTrackOffColor", "trackOffColorDisabled", "getTrackOffColorDisabled", "setTrackOffColorDisabled", "trackPressedColor", "getTrackPressedColor", "setTrackPressedColor", "trackOnBorderColor", "getTrackOnBorderColor", "setTrackOnBorderColor", "trackOnBorderColorDisabled", "getTrackOnBorderColorDisabled", "setTrackOnBorderColorDisabled", "trackOffBorderColor", "getTrackOffBorderColor", "setTrackOffBorderColor", "trackOffBorderColorDisabled", "getTrackOffBorderColorDisabled", "setTrackOffBorderColorDisabled", "trackPressedBorderColor", "getTrackPressedBorderColor", "setTrackPressedBorderColor", "trackWidth", "getTrackWidth", "setTrackWidth", "trackHeight", "getTrackHeight", "setTrackHeight", "trackBorderSize", "getTrackBorderSize", "setTrackBorderSize", "trackRadius", "getTrackRadius", "setTrackRadius"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaSwitch extends SwitchMaterial {
    private Drawable ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Drawable IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Drawable ColorUtilsCompanion;
    private Drawable IsEnabledMessageCompanion;
    private float thumbMarginSize;
    private int thumbOffColor;
    private int thumbOffColorDisabled;
    private int thumbOnColor;
    private int thumbOnColorDisabled;
    private int thumbPressedColor;
    private float thumbSize;
    private float trackBorderSize;
    private float trackHeight;
    private int trackOffBorderColor;
    private int trackOffBorderColorDisabled;
    private int trackOffColor;
    private int trackOffColorDisabled;
    private int trackOnBorderColor;
    private int trackOnBorderColorDisabled;
    private int trackOnColor;
    private int trackOnColorDisabled;
    private int trackPressedBorderColor;
    private int trackPressedColor;
    private float trackRadius;
    private float trackWidth;

    public /* synthetic */ SomaSwitch(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.appcompat.R.attr.MediaBrowserCompatMediaBrowserImplApi212 : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaSwitch(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatRegistrationCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setThumbSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.IResultReceiver2Default, 0.0f));
        setThumbMarginSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.IResultReceiverDefault, 0.0f));
        setThumbOnColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver, 0));
        setThumbOnColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2Stub, 0));
        setThumbOffColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiverStub, 0));
        setThumbOffColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2_Parcel, 0));
        setThumbPressedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2StubProxy, 0));
        setTrackOnColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2, 0));
        setTrackOnColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels4, 0));
        setTrackOffColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKt, 0));
        setTrackOffColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels2, 0));
        setTrackPressedColor(typedArrayObtainStyledAttributes.getColor(R.styleable.Api34Impl, 0));
        setTrackOnBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels3, 0));
        setTrackOnBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1, 0));
        setTrackOffBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels1, 0));
        setTrackOffBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiverMyRunnable, 0));
        setTrackPressedBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.BackEventCompat, 0));
        setTrackWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.BackEventCompatCompanion, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.ResultReceiverMyResultReceiver, 0.0f));
        setTrackBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.ResultReceiver1, 0.0f));
        setTrackRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.Api26Impl, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setThumbOnColor(int i) {
        this.thumbOnColor = i;
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setThumbOnColorDisabled(int i) {
        this.thumbOnColorDisabled = i;
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setThumbOffColor(int i) {
        this.thumbOffColor = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setThumbOffColorDisabled(int i) {
        this.thumbOffColorDisabled = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setThumbPressedColor(int i) {
        this.thumbPressedColor = i;
        IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    public final void setThumbMarginSize(float f) {
        this.thumbMarginSize = f;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setThumbSize(float f) {
        this.thumbSize = f;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    public final void setTrackOnColor(int i) {
        this.trackOnColor = i;
        ColorUtils();
        WakelockPlusApi();
    }

    public final void setTrackOnColorDisabled(int i) {
        this.trackOnColorDisabled = i;
        ColorUtils();
        WakelockPlusApi();
    }

    public final void setTrackOffColor(int i) {
        this.trackOffColor = i;
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackOffColorDisabled(int i) {
        this.trackOffColorDisabled = i;
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackPressedColor(int i) {
        this.trackPressedColor = i;
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackOnBorderColor(int i) {
        this.trackOnBorderColor = i;
        ColorUtils();
        WakelockPlusApi();
    }

    public final void setTrackOnBorderColorDisabled(int i) {
        this.trackOnBorderColorDisabled = i;
        ColorUtils();
        WakelockPlusApi();
    }

    public final void setTrackOffBorderColor(int i) {
        this.trackOffBorderColor = i;
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackOffBorderColorDisabled(int i) {
        this.trackOffBorderColorDisabled = i;
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackPressedBorderColor(int i) {
        this.trackPressedBorderColor = i;
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackWidth(float f) {
        this.trackWidth = f;
        ColorUtils();
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackHeight(float f) {
        this.trackHeight = f;
        ColorUtils();
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackBorderSize(float f) {
        this.trackBorderSize = f;
        ColorUtils();
        FlutterError();
        WakelockPlusApi();
    }

    public final void setTrackRadius(float f) {
        this.trackRadius = f;
        ColorUtils();
        FlutterError();
        WakelockPlusApi();
    }

    private final void IsEnabledMessage() {
        setUseMaterialThemeColors(false);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, this.IsEnabledMessage);
        stateListDrawable.addState(new int[]{-16842912}, this.IsEnabledMessageCompanion);
        setThumbDrawable(stateListDrawable);
    }

    private final void ColorUtilsCompanion() {
        GradientDrawable gradientDrawableIsEnabledMessage = UtilsKt.IsEnabledMessage((int) this.thumbSize, (int) this.thumbMarginSize, this.thumbOnColor);
        GradientDrawable gradientDrawableIsEnabledMessage2 = UtilsKt.IsEnabledMessage((int) this.thumbSize, (int) this.thumbMarginSize, this.thumbOnColorDisabled);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableIsEnabledMessage);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableIsEnabledMessage2);
        this.IsEnabledMessage = stateListDrawable;
    }

    private final void IsEnabledMessageCompanion() {
        GradientDrawable gradientDrawableIsEnabledMessage = UtilsKt.IsEnabledMessage((int) this.thumbSize, (int) this.thumbMarginSize, this.thumbOffColor);
        GradientDrawable gradientDrawableIsEnabledMessage2 = UtilsKt.IsEnabledMessage((int) this.thumbSize, (int) this.thumbMarginSize, this.thumbOffColorDisabled);
        GradientDrawable gradientDrawableIsEnabledMessage3 = UtilsKt.IsEnabledMessage((int) this.thumbSize, (int) this.thumbMarginSize, this.thumbPressedColor);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_pressed}, gradientDrawableIsEnabledMessage3);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableIsEnabledMessage);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableIsEnabledMessage2);
        this.IsEnabledMessageCompanion = stateListDrawable;
    }

    private final void WakelockPlusApi() {
        setUseMaterialThemeColors(false);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, this.ColorUtils);
        stateListDrawable.addState(new int[]{-16842912}, this.ColorUtilsCompanion);
        setTrackDrawable(stateListDrawable);
    }

    private final void ColorUtils() {
        int i = (int) this.trackWidth;
        int i2 = (int) this.trackHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i), Integer.valueOf(i2), this.trackRadius, this.trackOnColor, Integer.valueOf((int) this.trackBorderSize), Integer.valueOf(this.trackOnBorderColor));
        int i3 = (int) this.trackWidth;
        int i4 = (int) this.trackHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion2 = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i3), Integer.valueOf(i4), this.trackRadius, this.trackOnColorDisabled, Integer.valueOf((int) this.trackBorderSize), Integer.valueOf(this.trackOnBorderColorDisabled));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableIsEnabledMessageCompanion);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableIsEnabledMessageCompanion2);
        this.ColorUtils = stateListDrawable;
    }

    private final void FlutterError() {
        int i = (int) this.trackWidth;
        int i2 = (int) this.trackHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i), Integer.valueOf(i2), this.trackRadius, this.trackOffColor, Integer.valueOf((int) this.trackBorderSize), Integer.valueOf(this.trackOffBorderColor));
        int i3 = (int) this.trackWidth;
        int i4 = (int) this.trackHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion2 = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i3), Integer.valueOf(i4), this.trackRadius, this.trackOffColorDisabled, Integer.valueOf((int) this.trackBorderSize), Integer.valueOf(this.trackOffBorderColorDisabled));
        int i5 = (int) this.trackWidth;
        int i6 = (int) this.trackHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion3 = UtilsKt.IsEnabledMessageCompanion(Integer.valueOf(i5), Integer.valueOf(i6), this.trackRadius, this.trackPressedColor, Integer.valueOf((int) this.trackBorderSize), Integer.valueOf(this.trackPressedBorderColor));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_pressed}, gradientDrawableIsEnabledMessageCompanion3);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableIsEnabledMessageCompanion);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableIsEnabledMessageCompanion2);
        this.ColorUtilsCompanion = stateListDrawable;
    }

    public final float getTrackWidth() {
        return this.trackWidth;
    }

    public final float getTrackRadius() {
        return this.trackRadius;
    }

    public final int getTrackPressedColor() {
        return this.trackPressedColor;
    }

    public final int getTrackPressedBorderColor() {
        return this.trackPressedBorderColor;
    }

    public final int getTrackOnColorDisabled() {
        return this.trackOnColorDisabled;
    }

    public final int getTrackOnColor() {
        return this.trackOnColor;
    }

    public final int getTrackOnBorderColorDisabled() {
        return this.trackOnBorderColorDisabled;
    }

    public final int getTrackOnBorderColor() {
        return this.trackOnBorderColor;
    }

    public final int getTrackOffColorDisabled() {
        return this.trackOffColorDisabled;
    }

    public final int getTrackOffColor() {
        return this.trackOffColor;
    }

    public final int getTrackOffBorderColorDisabled() {
        return this.trackOffBorderColorDisabled;
    }

    public final int getTrackOffBorderColor() {
        return this.trackOffBorderColor;
    }

    public final float getTrackHeight() {
        return this.trackHeight;
    }

    public final float getTrackBorderSize() {
        return this.trackBorderSize;
    }

    public final float getThumbSize() {
        return this.thumbSize;
    }

    public final int getThumbPressedColor() {
        return this.thumbPressedColor;
    }

    public final int getThumbOnColorDisabled() {
        return this.thumbOnColorDisabled;
    }

    public final int getThumbOnColor() {
        return this.thumbOnColor;
    }

    public final int getThumbOffColorDisabled() {
        return this.thumbOffColorDisabled;
    }

    public final int getThumbOffColor() {
        return this.thumbOffColor;
    }

    public final float getThumbMarginSize() {
        return this.thumbMarginSize;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSwitch(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSwitch(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
