package com.xpinc.soma.avatar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.avatar.databinding.SomaAvatarSquareSkeletonBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR*\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR*\u0010#\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR*\u0010&\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010,\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001c"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarSquareSkeleton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareSkeletonBinding;", "binding", "Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareSkeletonBinding;", "getBinding", "()Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareSkeletonBinding;", "setBinding", "(Lcom/xpinc/soma/avatar/databinding/SomaAvatarSquareSkeletonBinding;)V", "", "value", "somaAvatarSquareSkeletonWidth", CoreConstants.Wrapper.Type.FLUTTER, "getSomaAvatarSquareSkeletonWidth", "()F", "setSomaAvatarSquareSkeletonWidth", "(F)V", "somaAvatarSquareSkeletonHeight", "getSomaAvatarSquareSkeletonHeight", "setSomaAvatarSquareSkeletonHeight", "somaAvatarSquareSkeletonTextHeight", "getSomaAvatarSquareSkeletonTextHeight", "setSomaAvatarSquareSkeletonTextHeight", "somaAvatarSquareSkeletonTextMargin", "getSomaAvatarSquareSkeletonTextMargin", "setSomaAvatarSquareSkeletonTextMargin", "somaAvatarSquareSkeletonBackground", "I", "getSomaAvatarSquareSkeletonBackground", "()I", "setSomaAvatarSquareSkeletonBackground", "(I)V", "somaAvatarSquareSkeletonCornerRadius", "getSomaAvatarSquareSkeletonCornerRadius", "setSomaAvatarSquareSkeletonCornerRadius"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareSkeleton extends LinearLayout {
    private SomaAvatarSquareSkeletonBinding binding;
    private int somaAvatarSquareSkeletonBackground;
    private float somaAvatarSquareSkeletonCornerRadius;
    private float somaAvatarSquareSkeletonHeight;
    private float somaAvatarSquareSkeletonTextHeight;
    private float somaAvatarSquareSkeletonTextMargin;
    private float somaAvatarSquareSkeletonWidth;

    public /* synthetic */ SomaAvatarSquareSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAvatarSquareSkeletonBinding somaAvatarSquareSkeletonBindingIsEnabledMessage = SomaAvatarSquareSkeletonBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAvatarSquareSkeletonBindingIsEnabledMessage, "");
        this.binding = somaAvatarSquareSkeletonBindingIsEnabledMessage;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatCallbackCallbackHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setSomaAvatarSquareSkeletonWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi181, 0.0f));
        setSomaAvatarSquareSkeletonHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompat1, 0.0f));
        setSomaAvatarSquareSkeletonTextHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi19, 0.0f));
        setSomaAvatarSquareSkeletonBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0));
        setSomaAvatarSquareSkeletonTextMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImpl, 0.0f));
        setSomaAvatarSquareSkeletonCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallback, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSomaAvatarSquareSkeletonWidth(float f) {
        this.somaAvatarSquareSkeletonWidth = f;
        IsEnabledMessageCompanion();
    }

    public final void setSomaAvatarSquareSkeletonHeight(float f) {
        this.somaAvatarSquareSkeletonHeight = f;
        IsEnabledMessageCompanion();
    }

    public final void setSomaAvatarSquareSkeletonTextHeight(float f) {
        this.somaAvatarSquareSkeletonTextHeight = f;
        IsEnabledMessageCompanion();
    }

    public final void setSomaAvatarSquareSkeletonTextMargin(float f) {
        this.somaAvatarSquareSkeletonTextMargin = f;
        IsEnabledMessageCompanion();
    }

    public final void setSomaAvatarSquareSkeletonBackground(int i) {
        this.somaAvatarSquareSkeletonBackground = i;
        this.binding.IsEnabledMessage.setCardBackgroundColor(i);
        this.binding.ColorUtils.setCardBackgroundColor(i);
    }

    public final void setSomaAvatarSquareSkeletonCornerRadius(float f) {
        this.somaAvatarSquareSkeletonCornerRadius = f;
        this.binding.IsEnabledMessage.setRadius(f);
    }

    private final void IsEnabledMessageCompanion() {
        ViewGroup.LayoutParams layoutParams = this.binding.FlutterError.getLayoutParams();
        layoutParams.width = (int) this.somaAvatarSquareSkeletonWidth;
        layoutParams.height = (int) this.somaAvatarSquareSkeletonHeight;
        setLayoutParams(layoutParams);
        this.binding.FlutterError.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) this.somaAvatarSquareSkeletonWidth, (int) this.somaAvatarSquareSkeletonTextHeight);
        layoutParams2.topMargin = (int) this.somaAvatarSquareSkeletonTextMargin;
        this.binding.ColorUtils.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.binding.IsEnabledMessage.getLayoutParams();
        layoutParams3.width = (int) this.somaAvatarSquareSkeletonWidth;
        layoutParams3.height = (int) this.somaAvatarSquareSkeletonWidth;
        this.binding.IsEnabledMessage.setLayoutParams(layoutParams3);
    }

    public final void setBinding(SomaAvatarSquareSkeletonBinding somaAvatarSquareSkeletonBinding) {
        Intrinsics.checkNotNullParameter(somaAvatarSquareSkeletonBinding, "");
        this.binding = somaAvatarSquareSkeletonBinding;
    }

    public final float getSomaAvatarSquareSkeletonWidth() {
        return this.somaAvatarSquareSkeletonWidth;
    }

    public final float getSomaAvatarSquareSkeletonTextMargin() {
        return this.somaAvatarSquareSkeletonTextMargin;
    }

    public final float getSomaAvatarSquareSkeletonTextHeight() {
        return this.somaAvatarSquareSkeletonTextHeight;
    }

    public final float getSomaAvatarSquareSkeletonHeight() {
        return this.somaAvatarSquareSkeletonHeight;
    }

    public final float getSomaAvatarSquareSkeletonCornerRadius() {
        return this.somaAvatarSquareSkeletonCornerRadius;
    }

    public final int getSomaAvatarSquareSkeletonBackground() {
        return this.somaAvatarSquareSkeletonBackground;
    }

    public final SomaAvatarSquareSkeletonBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
