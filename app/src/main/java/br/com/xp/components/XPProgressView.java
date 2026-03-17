package br.com.xp.components;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import br.com.xp.shared.extensions.AnimationExtensionsKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.extensions.SpringAnimationType;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.internal.measurement.zzbd;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\tH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0014J\b\u0010$\u001a\u00020\u001dH\u0002J\u0006\u0010%\u001a\u00020\u001dJ\u0006\u0010&\u001a\u00020\u001dJ\u0016\u0010'\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tJ\u0006\u0010)\u001a\u00020\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lbr/com/xp/components/XPProgressView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "loadingWidth", "", "autoStart", "", "needStop", "yPos", "width", "showOverlay", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "xpLoadingListener", "Lbr/com/xp/components/XPProgressView$XPLoadingListener;", "getXpLoadingListener", "()Lbr/com/xp/components/XPProgressView$XPLoadingListener;", "setXpLoadingListener", "(Lbr/com/xp/components/XPProgressView$XPLoadingListener;)V", "springAnimation", "Landroidx/dynamicanimation/animation/SpringAnimation;", "viewToAnimate", "Landroid/view/View;", "startProgress", "", "initStartAnimation", "initRotationAnimation", "value", "startDismissAnimation", "startDismissToPositionAnimation", "onDetachedFromWindow", "initCloseAnimation", "dismiss", "dismissNow", "dismissToPosition", "xPos", "detachView", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "Companion", "XPLoadingListener", "xpviewcomponents_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPProgressView extends FrameLayout {
    private static int ArtificialStackFrames = 1;
    public static final Companion FlutterError = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private float ColorUtils;
    private final boolean ColorUtilsCompanion;
    private final DynamicAnimation.OnAnimationEndListener IsEnabledMessage;
    private final CompositeDisposable IsEnabledMessageCompanion;
    private final View Messages_gKt;
    private SpringAnimation ToggleMessage;
    private boolean ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private float WakelockPlusApiCompanion;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;
    private XPLoadingListener xpLoadingListener;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/components/XPProgressView$XPLoadingListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface XPLoadingListener {
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i5) | i2)) | (~(i2 | i3));
        int i8 = (~i2) | (~i3);
        int i9 = i7 | (~(i8 | i5));
        int i10 = (~i8) | i5;
        int i11 = ~(i3 | i5);
        int i12 = i5 + i2 + i + ((-417414852) * i6) + (1247522396 * i4);
        int i13 = i12 * i12;
        int i14 = (i5 * (-1219797419)) + 1526988800 + ((-1219797419) * i2) + (825712212 * i9) + ((-1651424424) * i10) + ((-825712212) * i11) + ((-2045509632) * i) + ((-2135949312) * i6) + ((-953155584) * i4) + ((-430374912) * i13);
        int i15 = ((i5 * 184508743) - 476012450) + (i2 * 184508743) + (i9 * (-996)) + (i10 * 1992) + (i11 * 996) + (i * 184509739) + (i6 * (-953474796)) + (i4 * (-288057996)) + (i13 * (-839712768));
        int i16 = i14 + (i15 * i15 * 1709113344);
        return i16 != 1 ? i16 != 2 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPProgressView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = WakelockPlusApiCompanioncodec2 + 57;
            int i3 = i2 % 128;
            WakelockPlusApiCodec = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = i3 + 7;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new CompositeDisposable();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ReportDrawnKtReportDrawnWhenfullyDrawnReporter1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.Messages_gKt = findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi214);
        this.ColorUtils = typedArrayObtainStyledAttributes.getDimension(R.styleable.ActivityResult, 64.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ReportDrawnKtReportDrawnWhen2, true);
        this.ColorUtilsCompanion = z;
        typedArrayObtainStyledAttributes.recycle();
        KotlinExtensionsKt.ColorUtils(this);
        if (z) {
            IsEnabledMessageCompanion();
        } else {
            this.ToggleMessageCompanion = true;
            int i = WakelockPlusApiCompanioncodec2 + 49;
            WakelockPlusApiCodec = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        this.IsEnabledMessage = new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xp.components.XPProgressView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z2, float f, float f2) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                XPProgressView.$r8$lambda$orJcDtSDTRJ61l6WFSkwUHMiSW4(this.IsEnabledMessage, dynamicAnimation, z2, f, f2);
                int i7 = ColorUtilsCompanion + 47;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 50 / 0;
                }
            }
        };
        int i4 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPProgressView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        KotlinExtensionsKt.ToggleMessageCompanion(this);
        this.ToggleMessageCompanion = false;
        FlutterError();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Completable completableTimer = Completable.timer(700L, TimeUnit.MILLISECONDS, AndroidSchedulers.ColorUtilsCompanion());
        Action action = new Action() { // from class: br.com.xp.components.XPProgressView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPProgressView.$r8$lambda$5_w8P0iOqQCEPBVIZZd2k0g4xLQ(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xp.components.XPProgressView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$_5TTVAu7WswkDXCyye8OUXVQ2Lo = XPProgressView.$r8$lambda$_5TTVAu7WswkDXCyye8OUXVQ2Lo((Throwable) obj);
                int i5 = ColorUtils + 47;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$_5TTVAu7WswkDXCyye8OUXVQ2Lo;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableTimer.subscribe(action, new Consumer() { // from class: br.com.xp.components.XPProgressView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    XPProgressView.$r8$lambda$Jb7rgNlk8V6eP9OtEyUV0gU_I1M(function1, obj);
                    int i4 = 16 / 0;
                } else {
                    XPProgressView.$r8$lambda$Jb7rgNlk8V6eP9OtEyUV0gU_I1M(function1, obj);
                }
                int i5 = FlutterError + 27;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressView, "");
        ColorUtilsCompanion(xPProgressView);
        int i4 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
    }

    private static final Unit WakelockPlusApi() {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            unit = Unit.INSTANCE;
            int i3 = 70 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
        return unit;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        View view = this.Messages_gKt;
        if (view != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 11;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            ViewExtensionsKt.IsEnabledMessage(view, this.ColorUtils, SpringAnimationType.IsEnabledMessageCompanion);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        xPProgressView.ColorUtils(0.0f);
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
    }

    private final void ColorUtils(float f) {
        SpringAnimation springAnimationIsEnabledMessage;
        int i = 2 % 2;
        View view = this.Messages_gKt;
        if (view != null) {
            int i2 = WakelockPlusApiCodec + 23;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            springAnimationIsEnabledMessage = AnimationExtensionsKt.IsEnabledMessage(view, f + 360.0f, i2 % 2 == 0 ? SpringAnimationType.FlutterError : SpringAnimationType.FlutterError, this.IsEnabledMessage);
        } else {
            springAnimationIsEnabledMessage = null;
        }
        this.ToggleMessage = springAnimationIsEnabledMessage;
        int i3 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
    }

    private final void ToggleMessage() {
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        View view = this.Messages_gKt;
        if (view != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 121;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            if (viewPropertyAnimatorAnimate != null) {
                int i4 = WakelockPlusApiCodec + 63;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f);
                if (viewPropertyAnimatorScaleX == null || (listener = viewPropertyAnimatorScaleX.setListener(new Animator.AnimatorListener() { // from class: br.com.xp.components.XPProgressView$startDismissAnimation$1
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator p0) {
                        int i6 = 2 % 2;
                        int i7 = ColorUtilsCompanion + 77;
                        FlutterError = i7 % 128;
                        if (i7 % 2 == 0) {
                            Intrinsics.checkNotNullParameter(p0, "");
                            KotlinExtensionsKt.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
                        } else {
                            Intrinsics.checkNotNullParameter(p0, "");
                            KotlinExtensionsKt.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
                            throw null;
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p0) {
                        int i6 = 2 % 2;
                        int i7 = FlutterError + 89;
                        ColorUtilsCompanion = i7 % 128;
                        if (i7 % 2 != 0) {
                            Intrinsics.checkNotNullParameter(p0, "");
                            this.IsEnabledMessageCompanion.IsEnabledMessage();
                            KotlinExtensionsKt.ColorUtils(this.IsEnabledMessageCompanion);
                        } else {
                            Intrinsics.checkNotNullParameter(p0, "");
                            this.IsEnabledMessageCompanion.IsEnabledMessage();
                            KotlinExtensionsKt.ColorUtils(this.IsEnabledMessageCompanion);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator p0) {
                        int i6 = 2 % 2;
                        int i7 = FlutterError + 3;
                        ColorUtilsCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        int i9 = ColorUtilsCompanion + 47;
                        FlutterError = i9 % 128;
                        if (i9 % 2 == 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator p0) {
                        int i6 = 2 % 2;
                        int i7 = ColorUtilsCompanion + 101;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        int i9 = FlutterError + 13;
                        ColorUtilsCompanion = i9 % 128;
                        if (i9 % 2 != 0) {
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
                int i6 = WakelockPlusApiCompanioncodec2 + 1;
                WakelockPlusApiCodec = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    private final void WakelockPlusApiCompanion() {
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        View view = this.Messages_gKt;
        if (view != null) {
            ViewExtensionsKt.IsEnabledMessage(view, this.WakelockPlusApiCompanionExternalSyntheticLambda1 - KotlinExtensionsKt.IsEnabledMessageCompanion(view).top, SpringAnimationType.WakelockPlusApiCompanion);
            int i4 = WakelockPlusApiCodec + 63;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        View view2 = this.Messages_gKt;
        if (view2 != null) {
            int i6 = WakelockPlusApiCodec + 99;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            if (viewPropertyAnimatorAnimate != null) {
                int i8 = WakelockPlusApiCodec + 11;
                WakelockPlusApiCompanioncodec2 = i8 % 128;
                int i9 = i8 % 2;
                ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(this.WakelockPlusApiCompanion);
                if (viewPropertyAnimatorScaleX != null) {
                    int i10 = WakelockPlusApiCodec + 61;
                    WakelockPlusApiCompanioncodec2 = i10 % 128;
                    if (i10 % 2 == 0) {
                        viewPropertyAnimatorScaleX.setDuration(750L);
                        throw null;
                    }
                    ViewPropertyAnimator duration = viewPropertyAnimatorScaleX.setDuration(750L);
                    if (duration == null || (listener = duration.setListener(new Animator.AnimatorListener() { // from class: br.com.xp.components.XPProgressView$startDismissToPositionAnimation$1
                        private static int ColorUtilsCompanion = 0;
                        private static int IsEnabledMessageCompanion = 1;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator p0) {
                            int i11 = 2 % 2;
                            int i12 = IsEnabledMessageCompanion + 79;
                            ColorUtilsCompanion = i12 % 128;
                            Object obj = null;
                            if (i12 % 2 != 0) {
                                Intrinsics.checkNotNullParameter(p0, "");
                                KotlinExtensionsKt.ToggleMessageCompanion(this.ColorUtils);
                                obj.hashCode();
                                throw null;
                            }
                            Intrinsics.checkNotNullParameter(p0, "");
                            KotlinExtensionsKt.ToggleMessageCompanion(this.ColorUtils);
                            int i13 = ColorUtilsCompanion + 17;
                            IsEnabledMessageCompanion = i13 % 128;
                            if (i13 % 2 == 0) {
                                throw null;
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator p0) {
                            int i11 = 2 % 2;
                            int i12 = IsEnabledMessageCompanion + 19;
                            ColorUtilsCompanion = i12 % 128;
                            int i13 = i12 % 2;
                            Intrinsics.checkNotNullParameter(p0, "");
                            this.ColorUtils.IsEnabledMessage();
                            KotlinExtensionsKt.ColorUtils(this.ColorUtils);
                            int i14 = ColorUtilsCompanion + 31;
                            IsEnabledMessageCompanion = i14 % 128;
                            int i15 = i14 % 2;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator p0) {
                            int i11 = 2 % 2;
                            int i12 = IsEnabledMessageCompanion + 75;
                            ColorUtilsCompanion = i12 % 128;
                            int i13 = i12 % 2;
                            Intrinsics.checkNotNullParameter(p0, "");
                            if (i13 != 0) {
                                throw null;
                            }
                            int i14 = ColorUtilsCompanion + 69;
                            IsEnabledMessageCompanion = i14 % 128;
                            int i15 = i14 % 2;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator p0) {
                            int i11 = 2 % 2;
                            int i12 = IsEnabledMessageCompanion + 57;
                            ColorUtilsCompanion = i12 % 128;
                            int i13 = i12 % 2;
                            Intrinsics.checkNotNullParameter(p0, "");
                            if (i13 != 0) {
                                int i14 = 94 / 0;
                            }
                        }
                    })) == null) {
                        return;
                    }
                    int i11 = WakelockPlusApiCompanioncodec2 + 5;
                    WakelockPlusApiCodec = i11 % 128;
                    int i12 = i11 % 2;
                    listener.start();
                    if (i12 != 0) {
                        int i13 = 29 / 0;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SpringAnimation springAnimation = this.ToggleMessage;
        if (springAnimation != null) {
            DynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.IsEnabledMessage;
            ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iIndexOf = arrayList.indexOf(onAnimationEndListener);
            if (iIndexOf >= 0) {
                arrayList.set(iIndexOf, null);
                int i3 = WakelockPlusApiCompanioncodec2 + 119;
                WakelockPlusApiCodec = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        super.onDetachedFromWindow();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPProgressView xPProgressView = (XPProgressView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 107;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        if (i2 % 2 != 0 ? xPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda1 > 0.0f : xPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda1 > 2.0f) {
            int i4 = i3 + 49;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0 ? xPProgressView.WakelockPlusApiCompanion > 0.0f : xPProgressView.WakelockPlusApiCompanion > 2.0f) {
                xPProgressView.WakelockPlusApiCompanion();
                return null;
            }
        }
        xPProgressView.ToggleMessage();
        return null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        SpringAnimation springAnimation = this.ToggleMessage;
        if (springAnimation != null) {
            DynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.IsEnabledMessage;
            ArrayList<DynamicAnimation.OnAnimationEndListener> arrayList = springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iIndexOf = arrayList.indexOf(onAnimationEndListener);
            if (iIndexOf >= 0) {
                int i3 = WakelockPlusApiCompanioncodec2 + 57;
                WakelockPlusApiCodec = i3 % 128;
                if (i3 % 2 != 0) {
                    arrayList.set(iIndexOf, null);
                    throw null;
                }
                arrayList.set(iIndexOf, null);
                int i4 = WakelockPlusApiCodec + 75;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 3 / 5;
                }
            }
        }
        this.ToggleMessageCompanion = true;
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), new Object[]{this}, -1197393293, iIsEnabledMessageCompanion, zzbd.IsEnabledMessageCompanion(), 1197393294, zzbd.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPProgressView xPProgressView = (XPProgressView) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressView, "");
        if (!xPProgressView.ToggleMessageCompanion) {
            xPProgressView.ColorUtils(fFloatValue);
            int i2 = WakelockPlusApiCompanioncodec2 + 79;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 11 / 0;
            }
            return null;
        }
        int i4 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), new Object[]{xPProgressView}, -1414457178, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1414457178, zzbd.IsEnabledMessageCompanion());
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPProgressView xPProgressView = (XPProgressView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        xPProgressView.WakelockPlusApiCompanion = 0.0f;
        xPProgressView.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        xPProgressView.WakelockPlusApi = true;
        int i5 = i3 + 95;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
        return null;
    }

    public final void setXpLoadingListener(XPLoadingListener xPLoadingListener) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.xpLoadingListener = xPLoadingListener;
        if (i3 == 0) {
            throw null;
        }
    }

    public final XPLoadingListener getXpLoadingListener() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 49;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        XPLoadingListener xPLoadingListener = this.xpLoadingListener;
        int i5 = i2 + 11;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return xPLoadingListener;
    }

    public final void ColorUtilsCompanion() {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion = 2.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
            z = false;
        } else {
            this.WakelockPlusApiCompanion = 0.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
            z = true;
        }
        this.ToggleMessageCompanion = z;
        int i4 = i3 + 15;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ToggleMessageCompanion() {
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), new Object[]{this}, -1197393293, iIsEnabledMessageCompanion, zzbd.IsEnabledMessageCompanion(), 1197393294, zzbd.IsEnabledMessageCompanion());
    }

    private static final void ColorUtilsCompanion(XPProgressView xPProgressView, float f) {
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), new Object[]{xPProgressView, Float.valueOf(f)}, -1567747551, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1567747553, zzbd.IsEnabledMessageCompanion());
    }

    private final void ColorUtils() {
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), new Object[]{this}, -1414457178, iIsEnabledMessageCompanion, zzbd.IsEnabledMessageCompanion(), 1414457178, zzbd.IsEnabledMessageCompanion());
    }

    static {
        int i = ArtificialStackFrames + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            int i2 = 24 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$orJcDtSDTRJ61l6WFSkwUHMiSW4(XPProgressView xPProgressView, DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), new Object[]{xPProgressView, Float.valueOf(f)}, -1567747551, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1567747553, zzbd.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$_5TTVAu7WswkDXCyye8OUXVQ2Lo(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi();
        int i4 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$Jb7rgNlk8V6eP9OtEyUV0gU_I1M(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$5_w8P0iOqQCEPBVIZZd2k0g4xLQ(XPProgressView xPProgressView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPProgressView);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
