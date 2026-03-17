package com.xpinc.soma.bottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.xpinc.soma.bottomnavigation.databinding.SomaBottomDrawerBinding;
import com.xpinc.soma.drawableutils.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b+\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R*\u0010)\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R*\u0010,\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010!\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R*\u00105\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R*\u00108\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010!\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R*\u0010;\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010!\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R*\u0010>\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010!\u001a\u0004\b?\u0010#\"\u0004\b@\u0010%R*\u0010A\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010!\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R.\u0010D\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I"}, d2 = {"Lcom/xpinc/soma/bottomnavigation/SomaBottomSheet;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onMeasure", "(II)V", "IsEnabledMessageCompanion", "()V", "IsEnabledMessage", "ColorUtils", "FlutterError", "Lcom/xpinc/soma/bottomnavigation/databinding/SomaBottomDrawerBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/bottomnavigation/databinding/SomaBottomDrawerBinding;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "bottomDrawerBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getBottomDrawerBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setBottomDrawerBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "", "value", "handlerWidth", CoreConstants.Wrapper.Type.FLUTTER, "getHandlerWidth", "()F", "setHandlerWidth", "(F)V", "handlerHeight", "getHandlerHeight", "setHandlerHeight", "handlerMarginTop", "getHandlerMarginTop", "setHandlerMarginTop", "handlerBackgroundColor", "I", "getHandlerBackgroundColor", "()I", "setHandlerBackgroundColor", "(I)V", "handlerBackgroundRadius", "getHandlerBackgroundRadius", "setHandlerBackgroundRadius", "bottomBackgroundColor", "getBottomBackgroundColor", "setBottomBackgroundColor", "bottomBackgroundRadius", "getBottomBackgroundRadius", "setBottomBackgroundRadius", "containerMarginTop", "getContainerMarginTop", "setContainerMarginTop", "containerMarginBottom", "getContainerMarginBottom", "setContainerMarginBottom", "titleMarginTop", "getTitleMarginTop", "setTitleMarginTop", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SomaBottomSheet extends LinearLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaBottomDrawerBinding ColorUtils;
    private int bottomBackgroundColor;
    private float bottomBackgroundRadius;
    private BottomSheetBehavior<View> bottomDrawerBehavior;
    private float containerMarginBottom;
    private float containerMarginTop;
    private View contentView;
    private int handlerBackgroundColor;
    private float handlerBackgroundRadius;
    private float handlerHeight;
    private float handlerMarginTop;
    private float handlerWidth;
    private float titleMarginTop;

    public /* synthetic */ SomaBottomSheet(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBottomSheet(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaBottomDrawerBinding somaBottomDrawerBindingColorUtils = SomaBottomDrawerBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBottomDrawerBindingColorUtils, "");
        this.ColorUtils = somaBottomDrawerBindingColorUtils;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBottomBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0));
        setHandlerBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0));
        setHandlerWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f));
        setHandlerHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0.0f));
        setHandlerBackgroundRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0.0f));
        setBottomBackgroundRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMessageHandler, 0.0f));
        setHandlerMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackStubCompat, 0.0f));
        setContainerMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompat, 0.0f));
        setContainerMarginBottom(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setHandlerWidth(float f) {
        this.handlerWidth = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtilsCompanion.getLayoutParams();
        layoutParams.width = (int) f;
        this.ColorUtils.ColorUtilsCompanion.setLayoutParams(layoutParams);
    }

    public final void setHandlerHeight(float f) {
        this.handlerHeight = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtilsCompanion.getLayoutParams();
        layoutParams.height = (int) f;
        this.ColorUtils.ColorUtilsCompanion.setLayoutParams(layoutParams);
    }

    public final void setHandlerMarginTop(float f) {
        this.handlerMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtilsCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = (int) f;
        this.ColorUtils.ColorUtilsCompanion.setLayoutParams(layoutParams2);
    }

    public final void setHandlerBackgroundColor(int i) {
        this.handlerBackgroundColor = i;
        ColorUtils();
    }

    public final void setHandlerBackgroundRadius(float f) {
        this.handlerBackgroundRadius = f;
        ColorUtils();
    }

    public final void setBottomBackgroundColor(int i) {
        this.bottomBackgroundColor = i;
        FlutterError();
    }

    public final void setBottomBackgroundRadius(float f) {
        this.bottomBackgroundRadius = f;
        FlutterError();
    }

    public final void setContainerMarginTop(float f) {
        this.containerMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = (int) f;
        this.ColorUtils.FlutterError.setLayoutParams(layoutParams2);
    }

    public final void setContainerMarginBottom(float f) {
        this.containerMarginBottom = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = (int) f;
        this.ColorUtils.FlutterError.setLayoutParams(layoutParams2);
    }

    public final void setTitleMarginTop(float f) {
        this.titleMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = (int) f;
        this.ColorUtils.FlutterError.setLayoutParams(layoutParams2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this);
        this.bottomDrawerBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setState(4);
        }
    }

    public final void setContentView(View view) {
        this.contentView = view;
        this.ColorUtils.FlutterError.removeAllViews();
        this.ColorUtils.FlutterError.addView(view);
    }

    public final void IsEnabledMessageCompanion() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomDrawerBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    public final void IsEnabledMessage() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomDrawerBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    private final void ColorUtils() {
        this.ColorUtils.ColorUtilsCompanion.setBackground(UtilsKt.ColorUtilsCompanion(this.handlerBackgroundRadius, this.handlerBackgroundColor, null, null, 51));
    }

    private final void FlutterError() {
        GradientDrawable gradientDrawableColorUtilsCompanion = UtilsKt.ColorUtilsCompanion(0.0f, this.bottomBackgroundColor, null, null, 55);
        float f = this.bottomBackgroundRadius;
        gradientDrawableColorUtilsCompanion.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        this.ColorUtils.IsEnabledMessage.setBackground(gradientDrawableColorUtilsCompanion);
    }

    public final void setBottomDrawerBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.bottomDrawerBehavior = bottomSheetBehavior;
    }

    public final float getTitleMarginTop() {
        return this.titleMarginTop;
    }

    public final float getHandlerWidth() {
        return this.handlerWidth;
    }

    public final float getHandlerMarginTop() {
        return this.handlerMarginTop;
    }

    public final float getHandlerHeight() {
        return this.handlerHeight;
    }

    public final float getHandlerBackgroundRadius() {
        return this.handlerBackgroundRadius;
    }

    public final int getHandlerBackgroundColor() {
        return this.handlerBackgroundColor;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final float getContainerMarginTop() {
        return this.containerMarginTop;
    }

    public final float getContainerMarginBottom() {
        return this.containerMarginBottom;
    }

    public final BottomSheetBehavior<View> getBottomDrawerBehavior() {
        return this.bottomDrawerBehavior;
    }

    public final float getBottomBackgroundRadius() {
        return this.bottomBackgroundRadius;
    }

    public final int getBottomBackgroundColor() {
        return this.bottomBackgroundColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBottomSheet(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBottomSheet(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBottomSheet(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
