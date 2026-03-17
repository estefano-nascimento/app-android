package br.com.xpinc.stock.widget.xpviewcomponents;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.AnimationExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.extensions.SpringAnimationType;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.LoadingViewBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u000bH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0014J\b\u0010$\u001a\u00020\u001dH\u0002J\u0006\u0010%\u001a\u00020\u001dJ\u0006\u0010&\u001a\u00020\u001dJ\u0016\u0010'\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bJ\u0006\u0010)\u001a\u00020\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPProgressView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lbr/com/xpinc/stock/widget/databinding/LoadingViewBinding;", "loadingWidth", "", "autoStart", "", "needStop", "yPos", "width", "showOverlay", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "xpLoadingListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPProgressView$XPLoadingListener;", "getXpLoadingListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/XPProgressView$XPLoadingListener;", "setXpLoadingListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPProgressView$XPLoadingListener;)V", "springAnimation", "Landroidx/dynamicanimation/animation/SpringAnimation;", "startProgress", "", "initStartAnimation", "initRotationAnimation", "value", "startDismissAnimation", "startDismissToPositionAnimation", "onDetachedFromWindow", "initCloseAnimation", "dismiss", "dismissNow", "dismissToPosition", "xPos", "detachView", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "Companion", "XPLoadingListener", "widget_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPProgressView extends FrameLayout {
    private static int ArtificialStackFrames = 0;
    public static final Companion ColorUtilsCompanion = new Companion(null);
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final boolean ColorUtils;
    private LoadingViewBinding FlutterError;
    private final DynamicAnimation.OnAnimationEndListener IsEnabledMessage;
    private final CompositeDisposable IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private SpringAnimation ToggleMessage;
    private float ToggleMessageCompanion;
    private float WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;
    private float WakelockPlusApiCompanioncodec2;
    private XPLoadingListener xpLoadingListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPProgressView$XPLoadingListener;", "", "", "ColorUtils", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface XPLoadingListener {
        void ColorUtils();
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i6) | i7 | i3);
        int i9 = (~i3) | i7;
        int i10 = i8 | (~(i9 | i6)) | (~(i4 | i6 | i3));
        int i11 = ~i9;
        int i12 = (~(i3 | i4)) | i6 | i11;
        int i13 = (~(i7 | i6)) | i11;
        int i14 = i4 + i6 + i5 + (933655473 * i) + ((-1037598838) * i2);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i4) - 925892608) + (470833381 * i6) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i5) + ((-1691877376) * i) + ((-393216000) * i2) + ((-1633878016) * i15);
        int i17 = ((i4 * (-727610197)) - 1081761860) + (i6 * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i5 * (-727609241)) + (i * 1532828727) + (i2 * (-747900794)) + (i15 * 556466176);
        int i18 = i16 + (i17 * i17 * (-1911357440));
        return i18 != 1 ? i18 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        LoadingViewBinding loadingViewBindingColorUtilsCompanion = LoadingViewBinding.ColorUtilsCompanion((LayoutInflater) systemService, this);
        Intrinsics.checkNotNullExpressionValue(loadingViewBindingColorUtilsCompanion, "");
        this.FlutterError = loadingViewBindingColorUtilsCompanion;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.getFlagsValues, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getDimension(R.styleable.IntentSenderRequestCompanion, 64.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.getFlagsMask, true);
        this.ColorUtils = z;
        typedArrayObtainStyledAttributes.recycle();
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) this);
        if (z) {
            ColorUtils();
            int i = ArtificialStackFrames + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        } else {
            this.Messages_gKt = true;
        }
        this.IsEnabledMessage = new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z2, float f, float f2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                XPProgressView.IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -716954928, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this.IsEnabledMessage, Float.valueOf(f)}, 716954930);
                int i6 = FlutterError + 41;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPProgressView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        KotlinExtensionsKt.ColorUtilsCompanion(this);
        this.Messages_gKt = false;
        WakelockPlusApiCompanion();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Completable completableTimer = Completable.timer(700L, TimeUnit.MILLISECONDS, AndroidSchedulers.ColorUtilsCompanion());
        Action action = new Action() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPProgressView.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return XPProgressView.IsEnabledMessageCompanion();
                }
                XPProgressView.IsEnabledMessageCompanion();
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableTimer.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XPProgressView.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 45;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPProgressView, "");
            ColorUtils(xPProgressView);
        } else {
            Intrinsics.checkNotNullParameter(xPProgressView, "");
            ColorUtils(xPProgressView);
            throw null;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApi() {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            unit = Unit.INSTANCE;
            int i3 = 58 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i4 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            View view = this.FlutterError.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ViewExtensionsKt.ColorUtilsCompanion(view, this.ToggleMessageCompanion, SpringAnimationType.IsEnabledMessage);
            obj.hashCode();
            throw null;
        }
        View view2 = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view2, "");
        ViewExtensionsKt.ColorUtilsCompanion(view2, this.ToggleMessageCompanion, SpringAnimationType.IsEnabledMessage);
        int i3 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtils(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        ArtificialStackFrames = i2 % 128;
        xPProgressView.IsEnabledMessageCompanion(i2 % 2 != 0 ? 2.0f : 0.0f);
        int i3 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 78 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(float f) {
        View view;
        float f2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            view = this.FlutterError.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            f2 = f * 360.0f;
        } else {
            view = this.FlutterError.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            f2 = f + 360.0f;
        }
        this.ToggleMessage = AnimationExtensionsKt.FlutterError(view, f2, SpringAnimationType.FlutterError, this.IsEnabledMessage);
    }

    private final void ToggleMessage() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            viewPropertyAnimatorAnimate = this.FlutterError.ColorUtilsCompanion.animate();
            int i3 = 78 / 0;
            if (viewPropertyAnimatorAnimate == null) {
                return;
            }
        } else {
            viewPropertyAnimatorAnimate = this.FlutterError.ColorUtilsCompanion.animate();
            if (viewPropertyAnimatorAnimate == null) {
                return;
            }
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f);
        if (viewPropertyAnimatorScaleX == null || (listener = viewPropertyAnimatorScaleX.setListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView$startDismissAnimation$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 93;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    XPProgressView.IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -385306689, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this.FlutterError}, 385306689);
                    int i6 = 92 / 0;
                } else {
                    Intrinsics.checkNotNullParameter(p0, "");
                    XPProgressView.IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -385306689, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this.FlutterError}, 385306689);
                }
                int i7 = IsEnabledMessageCompanion + 123;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i7 = IsEnabledMessageCompanion + 5;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 73 / 0;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 95;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i7 = ColorUtils + 79;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 37;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i6 != 0) {
                    throw null;
                }
            }
        })) == null) {
            return;
        }
        int i4 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            listener.start();
        } else {
            listener.start();
            int i5 = 50 / 0;
        }
    }

    private final void Messages_gKt() {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        View view = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view, "");
        float f = this.WakelockPlusApiCompanioncodec2;
        View view2 = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view2, "");
        ViewExtensionsKt.ColorUtilsCompanion(view, f - ((RectF) KotlinExtensionsKt.ColorUtils(1233743112, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1233743108, new Object[]{view2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).top, SpringAnimationType.ToggleMessageCompanion);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.FlutterError.ColorUtilsCompanion.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(this.WakelockPlusApi)) == null || (duration = viewPropertyAnimatorScaleX.setDuration(750L)) == null || (listener = duration.setListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView$startDismissToPositionAnimation$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                XPProgressView.IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -385306689, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, 385306689);
                int i7 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i6 == 0) {
                    int i7 = 18 / 0;
                }
                int i8 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i7 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i7 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        })) == null) {
            return;
        }
        listener.start();
        int i4 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPProgressView xPProgressView = (XPProgressView) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            SpringAnimation springAnimation = xPProgressView.ToggleMessage;
            obj.hashCode();
            throw null;
        }
        SpringAnimation springAnimation2 = xPProgressView.ToggleMessage;
        if (springAnimation2 != null) {
            int i4 = i3 + 49;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                springAnimation2.WakelockPlusApiCompanionExternalSyntheticLambda1.indexOf(xPProgressView.IsEnabledMessage);
                obj.hashCode();
                throw null;
            }
            DynamicAnimation.OnAnimationEndListener onAnimationEndListener = xPProgressView.IsEnabledMessage;
            ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = springAnimation2.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iIndexOf = arrayList.indexOf(onAnimationEndListener);
            if (iIndexOf >= 0) {
                arrayList.set(iIndexOf, null);
            }
        }
        super.onDetachedFromWindow();
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        if (this.WakelockPlusApiCompanioncodec2 <= 0.0f || this.WakelockPlusApi <= 0.0f) {
            ToggleMessage();
            return;
        }
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Messages_gKt();
            throw null;
        }
        Messages_gKt();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPProgressView xPProgressView = (XPProgressView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            xPProgressView.IsEnabledMessageCompanion.ColorUtilsCompanion();
            XPLoadingListener xPLoadingListener = xPProgressView.xpLoadingListener;
            obj.hashCode();
            throw null;
        }
        xPProgressView.IsEnabledMessageCompanion.ColorUtilsCompanion();
        XPLoadingListener xPLoadingListener2 = xPProgressView.xpLoadingListener;
        if (xPLoadingListener2 != null) {
            xPLoadingListener2.ColorUtils();
        }
        SpringAnimation springAnimation = xPProgressView.ToggleMessage;
        if (springAnimation != null) {
            DynamicAnimation.OnAnimationEndListener onAnimationEndListener = xPProgressView.IsEnabledMessage;
            ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iIndexOf = arrayList.indexOf(onAnimationEndListener);
            if (iIndexOf >= 0) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
                ArtificialStackFrames = i3 % 128;
                int i4 = i3 % 2;
                arrayList.set(iIndexOf, null);
                int i5 = ArtificialStackFrames + 41;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        xPProgressView.Messages_gKt = true;
        xPProgressView.ToggleMessageCompanion();
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApi = 0.0f;
            this.WakelockPlusApiCompanioncodec2 = 1.0f;
            this.WakelockPlusApiCompanion = true;
        } else {
            this.WakelockPlusApi = 0.0f;
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.WakelockPlusApiCompanion = true;
        }
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r3.IsEnabledMessageCompanion(r4);
        r3 = br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.ArtificialStackFrames = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if ((r3 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r3.Messages_gKt != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r3.Messages_gKt != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.ArtificialStackFrames + 101;
        br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4 % 128;
        r4 = r4 % 2;
        r3.FlutterError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView r3, float r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.ArtificialStackFrames = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3.Messages_gKt
            r2 = 75
            int r2 = r2 / 0
            if (r1 == 0) goto L30
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3.Messages_gKt
            if (r1 == 0) goto L30
        L23:
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.ArtificialStackFrames
            int r4 = r4 + 101
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r4 = r4 % r0
            r3.FlutterError()
            return
        L30:
            r3.IsEnabledMessageCompanion(r4)
            int r3 = br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r3 = r3 + 5
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.ArtificialStackFrames = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L3f
            return
        L3f:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.ColorUtilsCompanion(br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView, float):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPProgressView xPProgressView = (XPProgressView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPProgressView, fFloatValue);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    public final void setXpLoadingListener(XPLoadingListener xPLoadingListener) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.xpLoadingListener = xPLoadingListener;
        int i5 = i2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2098062406, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, 2098062407);
    }

    public final XPLoadingListener getXpLoadingListener() {
        XPLoadingListener xPLoadingListener;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            xPLoadingListener = this.xpLoadingListener;
            int i4 = 64 / 0;
        } else {
            xPLoadingListener = this.xpLoadingListener;
        }
        int i5 = i2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return xPLoadingListener;
    }

    public final void IsEnabledMessage() {
        IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -385306689, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, 385306689);
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 99;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApi = 0.0f;
        this.WakelockPlusApiCompanioncodec2 = 0.0f;
        this.Messages_gKt = true;
        int i5 = i2 + 9;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPProgressView);
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
    }
}
