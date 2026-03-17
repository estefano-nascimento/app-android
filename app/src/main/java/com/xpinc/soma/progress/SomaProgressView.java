package com.xpinc.soma.progress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 22\u00020\u0001:\u00012B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001fR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\"\u0010!\u001a\u00020\u001b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010,\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R*\u0010/\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068G@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0018\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+"}, d2 = {"Lcom/xpinc/soma/progress/SomaProgressView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "percent", "setProgressScaleX", "(F)V", "FlutterError", "IsEnabledMessage", "onMeasure", "(II)V", "ColorUtilsCompanion", "I", "Landroid/view/View;", "Landroid/view/View;", "", "ColorUtils", "Z", "Landroid/animation/AnimatorSet;", "()Landroid/animation/AnimatorSet;", "IsEnabledMessageCompanion", "autoStart", "getAutoStart", "()Z", "setAutoStart", "(Z)V", "value", "lineColor", "getLineColor", "()I", "setLineColor", "(I)V", "lineHeight", "getLineHeight", "setLineHeight", "lineWidth", "getLineWidth", "setLineWidth", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaProgressView extends LinearLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final View ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;
    private boolean autoStart;
    private int lineColor;
    private int lineHeight;
    private int lineWidth;

    public /* synthetic */ SomaProgressView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaProgressView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        View view = new View(context);
        this.ColorUtilsCompanion = view;
        this.autoStart = true;
        this.lineWidth = this.FlutterError;
        view.setScaleX(0.0f);
        addView(view);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RatingCompatStyle, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback, this.lineColor));
        this.autoStart = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaControllerCallbackStubProxy, this.autoStart);
        setLineHeight((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallback_Parcel, this.lineHeight));
        setLineWidth((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionStubProxy, getFlutterError()));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setGravity(17);
    }

    private final AnimatorSet ColorUtilsCompanion() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ColorUtilsCompanion, "scaleX", 0.7f, 1.0f);
        objectAnimatorOfFloat.setDuration(700L);
        final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ColorUtilsCompanion, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat2.setDuration(700L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.5f));
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimator = objectAnimatorOfFloat2;
        objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.xpinc.soma.progress.SomaProgressView$setupRotationAnimatorSet$lambda$7$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                if (this.FlutterError.IsEnabledMessage) {
                    this.FlutterError.IsEnabledMessage = false;
                    this.FlutterError.ColorUtils = false;
                } else {
                    objectAnimatorOfFloat2.setStartDelay(500L);
                    objectAnimatorOfFloat2.start();
                }
            }
        });
        objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.xpinc.soma.progress.SomaProgressView$setupRotationAnimatorSet$lambda$7$$inlined$doOnCancel$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                this.IsEnabledMessageCompanion.IsEnabledMessage = true;
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
        return animatorSet;
    }

    public final void setLineColor(int i) {
        this.lineColor = i;
        this.ColorUtilsCompanion.setBackground(new ColorDrawable(i));
    }

    public final void setLineHeight(int i) {
        this.lineHeight = i;
        this.ColorUtilsCompanion.getLayoutParams().height = this.lineHeight;
    }

    public final void setLineWidth(int i) {
        this.lineWidth = i;
        this.FlutterError = i;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.autoStart) {
            IsEnabledMessage();
        }
    }

    public final void setProgressScaleX(float percent) {
        this.ColorUtilsCompanion.setScaleX(percent);
    }

    public final void FlutterError() {
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        this.IsEnabledMessage = false;
        if (this.ColorUtilsCompanion.getScaleX() < 1.0f) {
            IsEnabledMessage();
        } else {
            ColorUtilsCompanion().start();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        int mode2 = View.MeasureSpec.getMode(p1);
        int size2 = View.MeasureSpec.getSize(p1);
        if (mode == Integer.MIN_VALUE) {
            size = RangesKt.coerceAtMost(size, getFlutterError());
        } else if (mode != 1073741824) {
            size = getFlutterError();
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = RangesKt.coerceAtMost(size2, getFlutterError());
        } else if (mode2 != 1073741824) {
            size2 = getFlutterError();
        }
        setMeasuredDimension(size, size2);
        this.FlutterError = getMeasuredWidth();
    }

    private final void IsEnabledMessage() {
        View view = this.ColorUtilsCompanion;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", view.getScaleX(), 1.0f);
        objectAnimatorOfFloat.setDuration(700L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.xpinc.soma.progress.SomaProgressView$setupScaleAnimator$lambda$3$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                this.ColorUtilsCompanion.ColorUtilsCompanion().start();
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
        objectAnimatorOfFloat.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        this.IsEnabledMessage = true;
        super.onDetachedFromWindow();
    }

    public final void setAutoStart(boolean z) {
        this.autoStart = z;
    }

    /* JADX INFO: renamed from: getLineWidth, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }

    public final int getLineColor() {
        return this.lineColor;
    }

    public final boolean getAutoStart() {
        return this.autoStart;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaProgressView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaProgressView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
