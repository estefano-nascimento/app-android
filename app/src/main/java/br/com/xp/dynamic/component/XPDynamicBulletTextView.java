package br.com.xp.dynamic.component;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicBulletTextViewBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.extensions.SpringAnimationType;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u000eR$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\fR\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicBulletTextView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "simpleVO", "", "setSimpleVO", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "setWrongInformation", "()V", "setRightInformation", "reset", "startCallAttentionAnimation", "vo", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "getVo", "()Lbr/com/xp/dynamic/data/model/SimpleVO;", "setVo", "Lbr/com/xp/dynamic/databinding/ViewDynamicBulletTextViewBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicBulletTextViewBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicBulletTextViewBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicBulletTextViewBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicBulletTextView extends LinearLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private ViewDynamicBulletTextViewBinding binding;
    private SimpleVO vo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicBulletTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicBulletTextViewBinding viewDynamicBulletTextViewBindingColorUtils = ViewDynamicBulletTextViewBinding.ColorUtils(LayoutInflater.from(context));
        this.binding = viewDynamicBulletTextViewBindingColorUtils;
        addView(viewDynamicBulletTextViewBindingColorUtils.IsEnabledMessage());
    }

    public final void setSimpleVO(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        this.vo = simpleVO;
        this.binding.ColorUtilsCompanion.setText(simpleVO.getTitle());
        TextView textView = this.binding.FlutterError;
        Object value = simpleVO.getValue();
        Intrinsics.checkNotNull(value, "");
        textView.setText((String) value);
        int i4 = FlutterError + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    public final void setWrongInformation() {
        String title;
        int i = 2 % 2;
        TextView textView = this.binding.FlutterError;
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        Integer numValueOf = Integer.valueOf(this.binding.FlutterError.getCurrentTextColor());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ObjectAnimator.ofObject(textView, "textColor", argbEvaluator, numValueOf, Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.WakelockPlusApi)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue())).setDuration(1200L).start();
        TextView textView2 = this.binding.ColorUtilsCompanion;
        ArgbEvaluator argbEvaluator2 = new ArgbEvaluator();
        Integer numValueOf2 = Integer.valueOf(this.binding.ColorUtilsCompanion.getCurrentTextColor());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        ObjectAnimator.ofObject(textView2, "textColor", argbEvaluator2, numValueOf2, Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.WakelockPlusApi)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue())).setDuration(1200L).start();
        TextView textView3 = this.binding.ColorUtilsCompanion;
        SimpleVO simpleVO = this.vo;
        if (simpleVO != null) {
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                title = simpleVO.getTitle();
                int i3 = 34 / 0;
            } else {
                title = simpleVO.getTitle();
            }
            int i4 = IsEnabledMessageCompanion + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = IsEnabledMessageCompanion + 13;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            title = null;
        }
        textView3.setText(title);
        startCallAttentionAnimation();
    }

    public final void setRightInformation() {
        int i = 2 % 2;
        TextView textView = this.binding.FlutterError;
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        Integer numValueOf = Integer.valueOf(this.binding.FlutterError.getCurrentTextColor());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ObjectAnimator.ofObject(textView, "textColor", argbEvaluator, numValueOf, Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue())).setDuration(1200L).start();
        TextView textView2 = this.binding.ColorUtilsCompanion;
        ArgbEvaluator argbEvaluator2 = new ArgbEvaluator();
        Integer numValueOf2 = Integer.valueOf(this.binding.ColorUtilsCompanion.getCurrentTextColor());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        ObjectAnimator.ofObject(textView2, "textColor", argbEvaluator2, numValueOf2, Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue())).setDuration(1200L).start();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(600L);
        alphaAnimation.setRepeatCount(1);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: br.com.xp.dynamic.component.XPDynamicBulletTextView.setRightInformation.1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPDynamicBulletTextView.this.getBinding().ColorUtilsCompanion.setText("√");
                int i5 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 96 / 0;
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 97 / 0;
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.binding.ColorUtilsCompanion.startAnimation(alphaAnimation);
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
    }

    public final void reset() {
        String title;
        int i = 2 % 2;
        TextView textView = this.binding.FlutterError;
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ObjectAnimator.ofObject(textView, "textColor", argbEvaluator, Integer.valueOf(this.binding.FlutterError.getCurrentTextColor()), Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.FlutterError)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue())).setDuration(1200L).start();
        TextView textView2 = this.binding.ColorUtilsCompanion;
        ArgbEvaluator argbEvaluator2 = new ArgbEvaluator();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        ObjectAnimator.ofObject(textView2, "textColor", argbEvaluator2, Integer.valueOf(this.binding.ColorUtilsCompanion.getCurrentTextColor()), Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.FlutterError)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue())).setDuration(1200L).start();
        TextView textView3 = this.binding.ColorUtilsCompanion;
        SimpleVO simpleVO = this.vo;
        Object obj = null;
        if (simpleVO != null) {
            int i2 = IsEnabledMessageCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            title = simpleVO.getTitle();
            int i4 = FlutterError + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            title = null;
        }
        textView3.setText(title);
        int i6 = IsEnabledMessageCompanion + 61;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void startCallAttentionAnimation() {
        int i = 2 % 2;
        KotlinExtensionsKt.runWithDelay$default(this, 600L, null, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicBulletTextView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$8zgCqBMF49Ax95YrtO_oWgSh3Gc = XPDynamicBulletTextView.$r8$lambda$8zgCqBMF49Ax95YrtO_oWgSh3Gc(this.f$0);
                if (i4 == 0) {
                    int i5 = 90 / 0;
                }
                return unit$r8$lambda$8zgCqBMF49Ax95YrtO_oWgSh3Gc;
            }
        }, 2, null);
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit startCallAttentionAnimation$lambda$0(XPDynamicBulletTextView xPDynamicBulletTextView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicBulletTextView, "");
        TextView textView = xPDynamicBulletTextView.binding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        ViewExtensionsKt.IsEnabledMessage(textView, 1.0f, SpringAnimationType.IsEnabledMessageCompanion);
        TextView textView2 = xPDynamicBulletTextView.binding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        ViewExtensionsKt.IsEnabledMessage(textView2, 1.0f, SpringAnimationType.ToggleMessageCompanion);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setVo(SimpleVO simpleVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.vo = simpleVO;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setBinding(ViewDynamicBulletTextViewBinding viewDynamicBulletTextViewBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicBulletTextViewBinding, "");
        this.binding = viewDynamicBulletTextViewBinding;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final SimpleVO getVo() {
        SimpleVO simpleVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            simpleVO = this.vo;
            int i4 = 13 / 0;
        } else {
            simpleVO = this.vo;
        }
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return simpleVO;
    }

    public final ViewDynamicBulletTextViewBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ViewDynamicBulletTextViewBinding viewDynamicBulletTextViewBinding = this.binding;
        int i4 = i2 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicBulletTextViewBinding;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$8zgCqBMF49Ax95YrtO_oWgSh3Gc(XPDynamicBulletTextView xPDynamicBulletTextView) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return startCallAttentionAnimation$lambda$0(xPDynamicBulletTextView);
        }
        startCallAttentionAnimation$lambda$0(xPDynamicBulletTextView);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
