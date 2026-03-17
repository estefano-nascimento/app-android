package br.com.xp.dynamic.component;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.dynamicanimation.animation.DynamicAnimation;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBinding;
import br.com.xp.shared.extensions.AnimationExtensionsKt;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.SpringAnimationType;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\nR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicOptionPreviewWithButtonView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "showLoading", "()V", "removeLoading", "", "value", "initRotationAnimation", "(F)V", "initCloseAnimation", "onDetachedFromWindow", "", "needStop", "Z", "isLoading", "Lbr/com/xp/dynamic/databinding/ViewDynamicOptionPreviewWithButtonBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicOptionPreviewWithButtonBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicOptionPreviewWithButtonBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicOptionPreviewWithButtonBinding;)V", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "arrowDrawable", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "lineDrawable", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicOptionPreviewWithButtonView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private AnimatedVectorDrawable arrowDrawable;
    private ViewDynamicOptionPreviewWithButtonBinding binding;
    private final CompositeDisposable compositeDisposable;
    private boolean isLoading;
    private AnimatedVectorDrawable lineDrawable;
    private boolean needStop;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicOptionPreviewWithButtonView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 39;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 46 / 0;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicOptionPreviewWithButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.compositeDisposable = new CompositeDisposable();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.binding = (ViewDynamicOptionPreviewWithButtonBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.ITrustedWebActivityCallbackDefault, this, true);
        Drawable drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.FlutterError);
        Intrinsics.checkNotNull(drawableIsEnabledMessageCompanion, "");
        this.arrowDrawable = (AnimatedVectorDrawable) drawableIsEnabledMessageCompanion;
        Drawable drawableIsEnabledMessageCompanion2 = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.IsEnabledMessage);
        Intrinsics.checkNotNull(drawableIsEnabledMessageCompanion2, "");
        this.lineDrawable = (AnimatedVectorDrawable) drawableIsEnabledMessageCompanion2;
        this.binding.ColorUtils.setImageDrawable(this.arrowDrawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[PHI: r1
      0x0036: PHI (r1v8 android.graphics.drawable.AnimatedVectorDrawable) = (r1v7 android.graphics.drawable.AnimatedVectorDrawable), (r1v17 android.graphics.drawable.AnimatedVectorDrawable) binds: [B:10:0x0034, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showLoading() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r8.isLoading
            if (r1 != 0) goto L71
            int r1 = br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.ColorUtils
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L25
            r8.isLoading = r2
            br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBinding r1 = r8.binding
            android.widget.ImageView r1 = r1.ColorUtils
            android.graphics.drawable.AnimatedVectorDrawable r2 = r8.arrowDrawable
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            r1.setImageDrawable(r2)
            android.graphics.drawable.AnimatedVectorDrawable r1 = r8.arrowDrawable
            if (r1 == 0) goto L39
            goto L36
        L25:
            r8.isLoading = r2
            br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBinding r1 = r8.binding
            android.widget.ImageView r1 = r1.ColorUtils
            android.graphics.drawable.AnimatedVectorDrawable r2 = r8.arrowDrawable
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            r1.setImageDrawable(r2)
            android.graphics.drawable.AnimatedVectorDrawable r1 = r8.arrowDrawable
            if (r1 == 0) goto L39
        L36:
            r1.start()
        L39:
            android.graphics.drawable.AnimatedVectorDrawable r1 = r8.lineDrawable
            if (r1 == 0) goto L5a
            int r2 = br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.ColorUtils
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L55
            r1.reset()
            int r1 = br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.ColorUtilsCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.ColorUtils = r2
            int r1 = r1 % r0
            goto L5a
        L55:
            r1.reset()
            r0 = 0
            throw r0
        L5a:
            r0 = 0
            r8.needStop = r0
            io.reactivex.disposables.CompositeDisposable r0 = r8.compositeDisposable
            r2 = 200(0xc8, double:9.9E-322)
            r4 = 0
            br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView$$ExternalSyntheticLambda1 r5 = new br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView$$ExternalSyntheticLambda1
            r5.<init>()
            r6 = 2
            r7 = 0
            r1 = r8
            io.reactivex.disposables.Disposable r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.runWithDelay$default(r1, r2, r4, r5, r6, r7)
            r0.ColorUtilsCompanion(r1)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView.showLoading():void");
    }

    private static final Unit showLoading$lambda$0(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicOptionPreviewWithButtonView, "");
        initRotationAnimation$default(xPDynamicOptionPreviewWithButtonView, 0.0f, 1, null);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    static /* synthetic */ void initRotationAnimation$default(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView, float f, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 113;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            f = 0.0f;
        }
        xPDynamicOptionPreviewWithButtonView.initRotationAnimation(f);
    }

    private final void initRotationAnimation(float value) {
        int i = 2 % 2;
        ImageView imageView = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        AnimationExtensionsKt.IsEnabledMessage(imageView, value + 360.0f, SpringAnimationType.FlutterError, new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPDynamicOptionPreviewWithButtonView.$r8$lambda$DyPYQKFPGp1x4vJuotRWB_g0pKI(this.f$0, dynamicAnimation, z, f, f2);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void initRotationAnimation$lambda$1(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView, DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicOptionPreviewWithButtonView, "");
        if (!(!xPDynamicOptionPreviewWithButtonView.needStop)) {
            xPDynamicOptionPreviewWithButtonView.initCloseAnimation();
            return;
        }
        xPDynamicOptionPreviewWithButtonView.initRotationAnimation(f);
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void initCloseAnimation() {
        int i = 2 % 2;
        if (this.isLoading) {
            this.isLoading = false;
            AnimatedVectorDrawable animatedVectorDrawable = this.lineDrawable;
            if (animatedVectorDrawable != null) {
                animatedVectorDrawable.reset();
                int i2 = ColorUtils + 97;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            this.binding.ColorUtils.setImageDrawable(this.lineDrawable);
            AnimatedVectorDrawable animatedVectorDrawable2 = this.lineDrawable;
            if (animatedVectorDrawable2 != null) {
                animatedVectorDrawable2.start();
            }
            AnimatedVectorDrawable animatedVectorDrawable3 = this.arrowDrawable;
            if (animatedVectorDrawable3 != null) {
                int i4 = ColorUtils + 37;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                animatedVectorDrawable3.reset();
                if (i5 == 0) {
                    int i6 = 70 / 0;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDetachedFromWindow();
        this.compositeDisposable.ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBinding(ViewDynamicOptionPreviewWithButtonBinding viewDynamicOptionPreviewWithButtonBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicOptionPreviewWithButtonBinding, "");
        this.binding = viewDynamicOptionPreviewWithButtonBinding;
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
    }

    public final void removeLoading() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        this.needStop = i2 % 2 == 0;
        int i4 = i3 + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final ViewDynamicOptionPreviewWithButtonBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ViewDynamicOptionPreviewWithButtonBinding viewDynamicOptionPreviewWithButtonBinding = this.binding;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicOptionPreviewWithButtonBinding;
    }

    /* JADX INFO: renamed from: $r8$lambda$le4eZl9nM5REb4lRiVSVd4kG-UE, reason: not valid java name */
    public static /* synthetic */ Unit m155$r8$lambda$le4eZl9nM5REb4lRiVSVd4kGUE(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitShowLoading$lambda$0 = showLoading$lambda$0(xPDynamicOptionPreviewWithButtonView);
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitShowLoading$lambda$0;
    }

    public static /* synthetic */ void $r8$lambda$DyPYQKFPGp1x4vJuotRWB_g0pKI(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView, DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        initRotationAnimation$lambda$1(xPDynamicOptionPreviewWithButtonView, dynamicAnimation, z, f, f2);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
