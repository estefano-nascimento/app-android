package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.commons.extensions.SpringAnimationType;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.UnlockViewBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u0016\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "", "text", "setTextUnlock", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XpUnlockAction;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setUnlockListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XpUnlockAction;)V", "onDetachedFromWindow", "Lbr/com/xpinc/stock/widget/databinding/UnlockViewBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/widget/databinding/UnlockViewBinding;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XpUnlockAction;", "ColorUtils", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion", "XPUnlockState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPUnlock extends FrameLayout {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private XpUnlockAction ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private UnlockViewBinding IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8 | i5);
        int i10 = ~i5;
        int i11 = i9 | (~(i7 | i10 | i));
        int i12 = (~(i5 | i8)) | i7 | (~(i10 | i));
        int i13 = i4 + i + i6 + (1112421973 * i3) + ((-1897213938) * i2);
        int i14 = i13 * i13;
        int i15 = ((1216318437 * i4) - 781189120) + ((-1395624931) * i) + (i11 * (-1305971684)) + ((-1305971684) * i8) + (1305971684 * i12) + ((-89653248) * i6) + ((-1446510592) * i3) + (892338176 * i2) + ((-1657864192) * i14);
        int i16 = (i4 * 2010092721) + 1217064380 + (i * 2010090761) + (i11 * (-980)) + (i8 * (-980)) + (i12 * 980) + (i6 * 2010091741) + (i3 * (-1378896031)) + (i2 * 856652822) + (i14 * 563281920);
        int i17 = i15 + (i16 * i16 * (-1077346304));
        if (i17 != 1) {
            return i17 != 2 ? i17 != 3 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
        }
        Throwable th = (Throwable) objArr[0];
        int i18 = 2 % 2;
        int i19 = ColorUtils + 17;
        FlutterError = i19 % 128;
        int i20 = i19 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(th);
        int i21 = ColorUtils + 9;
        FlutterError = i21 % 128;
        int i22 = i21 % 2;
        return unitColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPUnlock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new CompositeDisposable();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsTakePicture, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsStartIntentSenderForResultCompanion);
        typedArrayObtainStyledAttributes.recycle();
        UnlockViewBinding unlockViewBindingFlutterError = UnlockViewBinding.FlutterError(LayoutInflater.from(context), this);
        this.IsEnabledMessage = unlockViewBindingFlutterError;
        unlockViewBindingFlutterError.ColorUtils.setHapticFeedbackEnabled(true);
        setTextUnlock(string);
        IsEnabledMessage(new Object[]{this}, 1938560602, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1938560602, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        ViewCompat.ColorUtils((View) this.IsEnabledMessage.ColorUtils, 1.0f);
        ViewCompat.ColorUtils((View) this.IsEnabledMessage.FlutterError, 1.0f);
        ViewCompat.ColorUtils((View) this.IsEnabledMessage.IsEnabledMessageCompanion, 1.0f);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final XPUnlock xPUnlock = (XPUnlock) objArr[0];
        int i = 2 % 2;
        xPUnlock.IsEnabledMessage.ColorUtils.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPUnlock xPUnlock2 = this.ColorUtils;
                if (i4 == 0) {
                    return XPUnlock.ColorUtilsCompanion(xPUnlock2, view, motionEvent);
                }
                XPUnlock.ColorUtilsCompanion(xPUnlock2, view, motionEvent);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return null;
    }

    private static final boolean FlutterError(XPUnlock xPUnlock, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPUnlock, "");
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action == 1) {
                int i2 = FlutterError + 93;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                xPUnlock.IsEnabledMessage.IsEnabledMessageCompanion.setProgress(0);
                xPUnlock.IsEnabledMessageCompanion.ColorUtilsCompanion();
                ImageView imageView = xPUnlock.IsEnabledMessage.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                ViewExtensionsKt.ColorUtilsCompanion(imageView, 1.0f, SpringAnimationType.WakelockPlusApiCompanion);
                ImageView imageView2 = xPUnlock.IsEnabledMessage.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(imageView2, "");
                ViewExtensionsKt.ColorUtilsCompanion(imageView2, 1.0f, SpringAnimationType.ColorUtilsCompanion);
                view.performClick();
            }
            z = false;
        } else {
            xPUnlock.IsEnabledMessage.IsEnabledMessageCompanion.setProgress(0);
            ImageView imageView3 = xPUnlock.IsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(imageView3, "");
            ViewExtensionsKt.ColorUtilsCompanion(imageView3, 1.05f, SpringAnimationType.WakelockPlusApiCompanion);
            ImageView imageView4 = xPUnlock.IsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(imageView4, "");
            ViewExtensionsKt.ColorUtilsCompanion(imageView4, 1.05f, SpringAnimationType.ColorUtilsCompanion);
            xPUnlock.IsEnabledMessage();
            int i4 = FlutterError + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 3;
            }
        }
        int i6 = FlutterError + 97;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Observable<Long> observableInterval = Observable.interval(400L, 15L, TimeUnit.MILLISECONDS);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = XPUnlock.IsEnabledMessageCompanion(this.IsEnabledMessage);
                if (i4 == 0) {
                    int i5 = 72 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        Observable<Long> observableTake = observableInterval.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPUnlock.ColorUtilsCompanion(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).take(101L);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XPUnlock.XPUnlockState xPUnlockStateIsEnabledMessage = XPUnlock.IsEnabledMessage((Long) obj);
                int i5 = ColorUtils + 1;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 92 / 0;
                }
                return xPUnlockStateIsEnabledMessage;
            }
        };
        Observable observableObserveOn = observableTake.map(new Function() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPUnlock.XPUnlockState xPUnlockStateColorUtils = XPUnlock.ColorUtils(function12, obj);
                int i5 = ColorUtilsCompanion + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 56 / 0;
                }
                return xPUnlockStateColorUtils;
            }
        }).concatWith(Observable.just(XPUnlockState.PlayAnimation.INSTANCE)).concatWith(Observable.just(XPUnlockState.Haptic.INSTANCE)).concatWith(Observable.just(XPUnlockState.WaveAnimation.INSTANCE)).observeOn(AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = XPUnlock.IsEnabledMessage(this.ColorUtils, (XPUnlock.XPUnlockState) obj);
                int i5 = IsEnabledMessage + 55;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPUnlock.FlutterError(function13, obj);
                if (i4 == 0) {
                    int i5 = 52 / 0;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) XPUnlock.IsEnabledMessage(new Object[]{(Throwable) obj}, -1929979539, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1929979540, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
                int i5 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    XPUnlock.IsEnabledMessage(new Object[]{function14, obj}, 1492961300, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1492961298, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                XPUnlock.IsEnabledMessage(new Object[]{function14, obj}, 1492961300, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1492961298, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
                int i4 = FlutterError + 37;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }, new Action() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    XPUnlock.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    throw null;
                }
                XPUnlock.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                int i4 = FlutterError + 87;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(XPUnlock xPUnlock) {
        ImageView imageView;
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPUnlock, "");
            imageView = xPUnlock.IsEnabledMessage.ColorUtils;
        } else {
            Intrinsics.checkNotNullParameter(xPUnlock, "");
            imageView = xPUnlock.IsEnabledMessage.ColorUtils;
        }
        imageView.performHapticFeedback(0);
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ColorUtils + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final XPUnlockState FlutterError(Long l) {
        XPUnlockState.ProgressIncrease progressIncrease;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(l, "");
            progressIncrease = XPUnlockState.ProgressIncrease.INSTANCE;
            int i3 = 71 / 0;
        } else {
            Intrinsics.checkNotNullParameter(l, "");
            progressIncrease = XPUnlockState.ProgressIncrease.INSTANCE;
        }
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return progressIncrease;
    }

    private static final XPUnlockState Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPUnlockState xPUnlockState = (XPUnlockState) function1.invoke(obj);
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return xPUnlockState;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(XPUnlock xPUnlock, XPUnlockState xPUnlockState) {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(xPUnlock, "");
        if (!(!(xPUnlockState instanceof XPUnlockState.ProgressIncrease))) {
            xPUnlock.IsEnabledMessage.IsEnabledMessageCompanion.incrementProgressBy(1);
        } else if (xPUnlockState instanceof XPUnlockState.PlayAnimation) {
            LottieAnimationView lottieAnimationView = xPUnlock.IsEnabledMessage.FlutterError;
            if (lottieAnimationView.isShown()) {
                int i5 = FlutterError + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                lottieAnimationView.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                lottieAnimationView.ColorUtilsCompanion();
                i = ColorUtils + 125;
                FlutterError = i % 128;
                int i7 = i % 2;
            } else {
                lottieAnimationView.IsEnabledMessage = true;
            }
        } else if (xPUnlockState instanceof XPUnlockState.Haptic) {
            xPUnlock.IsEnabledMessage.IsEnabledMessageCompanion.performHapticFeedback(0);
        } else {
            if (!(xPUnlockState instanceof XPUnlockState.WaveAnimation)) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = FlutterError + 9;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            xPUnlock.IsEnabledMessage.ToggleMessage.FlutterError();
            i = ColorUtils + 29;
            FlutterError = i % 128;
            int i72 = i % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i10 = FlutterError + 85;
        ColorUtils = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 92 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return null;
    }

    private static final Unit ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        th.printStackTrace();
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessage(XPUnlock xPUnlock) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPUnlock, "");
        XpUnlockAction xpUnlockAction = xPUnlock.ColorUtils;
        if (xpUnlockAction != null) {
            xpUnlockAction.FlutterError();
        }
        int i4 = FlutterError + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTextUnlock(String text) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessage.setText(text);
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        super.onDetachedFromWindow();
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState;", "", "<init>", "()V", "ProgressIncrease", "Haptic", "PlayAnimation", "WaveAnimation", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$Haptic;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$PlayAnimation;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$ProgressIncrease;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$WaveAnimation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static abstract class XPUnlockState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$ProgressIncrease;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class ProgressIncrease extends XPUnlockState {
            private static int FlutterError = 0;
            public static final ProgressIncrease INSTANCE = new ProgressIncrease();
            private static int IsEnabledMessage = 1;

            private ProgressIncrease() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 31;
                FlutterError = i % 128;
                int i2 = i % 2;
            }
        }

        private XPUnlockState() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$Haptic;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Haptic extends XPUnlockState {
            public static final Haptic INSTANCE = new Haptic();
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private Haptic() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 19 / 0;
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$PlayAnimation;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class PlayAnimation extends XPUnlockState {
            private static int ColorUtilsCompanion = 1;
            public static final PlayAnimation INSTANCE = new PlayAnimation();
            private static int IsEnabledMessageCompanion;

            private PlayAnimation() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState$WaveAnimation;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$XPUnlockState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class WaveAnimation extends XPUnlockState {
            private static int ColorUtils = 1;
            public static final WaveAnimation INSTANCE = new WaveAnimation();
            private static int IsEnabledMessage;

            private WaveAnimation() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 31;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ XPUnlockState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XpUnlockAction;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPUnlock;Lbr/com/xpinc/stock/widget/xpviewcomponents/XpUnlockAction;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @BindingAdapter({"textUnlock"})
        @JvmStatic
        public static void ColorUtils(XPUnlock p0, String p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.setTextUnlock(p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setTextUnlock(p1);
            int i3 = FlutterError + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }

        @BindingAdapter({"unlockListener"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(XPUnlock p0, XpUnlockAction p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setUnlockListener(p1);
            int i4 = FlutterError + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(new Object[]{function1, obj}, -1574883798, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1574883801, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void setUnlockListener(XpUnlockAction listener) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = listener;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"unlockListener"})
    @JvmStatic
    public static final void setUnlockListener(XPUnlock xPUnlock, XpUnlockAction xpUnlockAction) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(xPUnlock, xpUnlockAction);
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @BindingAdapter({"textUnlock"})
    @JvmStatic
    public static final void setTextUnlock(XPUnlock xPUnlock, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(xPUnlock, str);
        int i4 = FlutterError + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        IsEnabledMessage(new Object[]{this}, 1938560602, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1938560602, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        IsEnabledMessage(new Object[]{function1, obj}, -1574883798, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1574883801, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    static {
        int i = WakelockPlusApi + 105;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPUnlock xPUnlock) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPUnlock);
        int i4 = FlutterError + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        int i5 = ColorUtils + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
    }

    public static /* synthetic */ XPUnlockState ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPUnlockState xPUnlockStateMessages_gKt = Messages_gKt(function1, obj);
        int i4 = ColorUtils + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return xPUnlockStateMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(XPUnlock xPUnlock) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(xPUnlock);
        int i4 = ColorUtils + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(XPUnlock xPUnlock, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(xPUnlock, view, motionEvent);
        }
        FlutterError(xPUnlock, view, motionEvent);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ XPUnlockState IsEnabledMessage(Long l) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPUnlockState xPUnlockStateFlutterError = FlutterError(l);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return xPUnlockStateFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(XPUnlock xPUnlock, XPUnlockState xPUnlockState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(xPUnlock, xPUnlockState);
        }
        ColorUtilsCompanion(xPUnlock, xPUnlockState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(Throwable th) {
        return (Unit) IsEnabledMessage(new Object[]{th}, -1929979539, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1929979540, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }
}
