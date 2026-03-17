package br.com.xpinc.stock.widget.xpviewcomponents;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ItemStatusConnectionBinding;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0018\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPStatusView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "textColor", "", "setTextColor", "(I)V", "", "statusText", "setStatusText", "(Ljava/lang/String;)V", "onDetachedFromWindow", "()V", "", "p0", "ColorUtils", "(J)V", "Lbr/com/xpinc/stock/widget/databinding/ItemStatusConnectionBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/widget/databinding/ItemStatusConnectionBinding;", "", "IsEnabledMessage", "Z", "Lio/reactivex/disposables/CompositeDisposable;", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPStatusView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final CompositeDisposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ItemStatusConnectionBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = new CompositeDisposable();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsCaptureVideo, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContract, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessageCompanion));
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractSynchronousResult, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0));
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.PickVisualMediaRequestKt);
        if (text == null) {
            int i = FlutterError + 25;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtils = ItemStatusConnectionBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        setLayoutTransition(new LayoutTransition());
        setBackgroundColor(color);
        setTextColor(color2);
        setStatusText(text.toString());
        int i3 = FlutterError + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTextColor(int textColor) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.FlutterError.setTextColor(textColor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.FlutterError.setTextColor(textColor);
        int i3 = FlutterError + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setStatusText(String statusText) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(statusText, "");
        this.ColorUtils.FlutterError.setText(statusText);
        getRootView();
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            super.onDetachedFromWindow();
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            super.onDetachedFromWindow();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void ColorUtils(long p0) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion = false;
        setPivotY(0.0f);
        this.ColorUtilsCompanion.ColorUtilsCompanion(KotlinExtensionsKt.FlutterError(this, p0, new Function0() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = XPStatusView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 59;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
    }

    private static final Unit IsEnabledMessage(final XPStatusView xPStatusView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPStatusView, "");
        if (!xPStatusView.IsEnabledMessageCompanion) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = xPStatusView.animate();
            viewPropertyAnimatorAnimate.setListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView$hide$1$1
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 69;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    this.IsEnabledMessage.setVisibility(8);
                    int i5 = ColorUtilsCompanion + 123;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 81;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    int i5 = FlutterError + 59;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 27;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (i4 != 0) {
                        throw null;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 65;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (i4 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            viewPropertyAnimatorAnimate.scaleY(0.0f).setInterpolator(new FastOutSlowInInterpolator()).start();
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion = true;
        KotlinExtensionsKt.ColorUtilsCompanion(this);
        setPivotY(0.0f);
        setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView$showStatusView$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                XPStatusView xPStatusView;
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    xPStatusView = this.IsEnabledMessage;
                } else {
                    Intrinsics.checkNotNullParameter(p0, "");
                    xPStatusView = this.IsEnabledMessage;
                }
                xPStatusView.setVisibility(0);
                int i4 = IsEnabledMessageCompanion + 23;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 61 / 0;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 != 0) {
                    throw null;
                }
                int i5 = IsEnabledMessageCompanion + 97;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 87 / 0;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object obj = null;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i5 = IsEnabledMessageCompanion + 97;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 == 0) {
                    throw null;
                }
                int i5 = IsEnabledMessageCompanion + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        viewPropertyAnimatorAnimate.scaleY(1.0f).setInterpolator(new FastOutSlowInInterpolator()).start();
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(XPStatusView xPStatusView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(xPStatusView);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
