package br.com.xpinc.stock.commons.extensions;

import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.exceptions.OutdatedProfileException;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.Global;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u001a\u001c\u0010\u0000\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\u0011\u0010\u000e\u001a\u00020\u000f*\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a\u0012\u0010\u0012\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000f\u001a\n\u0010\u0015\u001a\u00020\u0010*\u00020\u000f\u001a\u0011\u0010\u0016\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0017\u001a\n\u0010\u0018\u001a\u00020\t*\u00020\u0019\u001a\n\u0010\u001a\u001a\u00020\t*\u00020\u0019\u001a\u0012\u0010\u001b\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0010\u001a\f\u0010\u001d\u001a\u00020\u0010*\u0004\u0018\u00010\u001e\u001a\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010 ¢\u0006\u0002\u0010!\u001a\f\u0010\"\u001a\u00020\u001e*\u0004\u0018\u00010\u0002\u001a\u0011\u0010#\u001a\u00020\u001e*\u0004\u0018\u00010 ¢\u0006\u0002\u0010!\u001a\u0011\u0010$\u001a\u00020\u001e*\u0004\u0018\u00010 ¢\u0006\u0002\u0010!\u001a\u0011\u0010%\u001a\u00020\u001e*\u0004\u0018\u00010 ¢\u0006\u0002\u0010!\u001a\u0017\u0010&\u001a\n '*\u0004\u0018\u00010\u001e0\u001e*\u00020 ¢\u0006\u0002\u0010(\u001a\u001e\u0010)\u001a\u00020**\u00020 2\b\b\u0002\u0010+\u001a\u00020\u001e2\b\b\u0002\u0010,\u001a\u00020\u001e\u001a\n\u0010-\u001a\u00020\u001e*\u00020 \u001a\f\u0010.\u001a\u00020\u001e*\u0004\u0018\u00010\u0002\u001a\n\u0010/\u001a\u00020 *\u00020 \u001a\n\u0010#\u001a\u00020\u001e*\u00020\u001e\u001a\n\u00100\u001a\u00020\u001e*\u00020\u001e\u001a\n\u00101\u001a\u00020\u001e*\u00020\u001e\u001a\n\u00102\u001a\u00020\u001e*\u000203\u001a\n\u00104\u001a\u00020\u001e*\u000203\u001a\n\u00105\u001a\u00020\u001e*\u000203\u001a\u0012\u00105\u001a\u00020\u001e*\u0002032\u0006\u00106\u001a\u00020\u001e\u001a\n\u00107\u001a\u000208*\u00020\u0019\u001a\u0012\u00109\u001a\u00020 *\u00020 2\u0006\u0010:\u001a\u00020\u000f\u001a\u0012\u0010;\u001a\u00020 *\u00020 2\u0006\u0010:\u001a\u00020\u000f\u001a\u0012\u0010<\u001a\u00020 *\u00020 2\u0006\u0010=\u001a\u00020\u000f\u001a\u0012\u0010>\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f\u001aQ\u0010?\u001a\u00020\t\"\u0004\b\u0000\u0010@\"\u0004\b\u0001\u0010A\"\u0004\b\u0002\u0010B2\b\u0010C\u001a\u0004\u0018\u0001H@2\b\u0010D\u001a\u0004\u0018\u0001HA2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u0002H@\u0012\u0004\u0012\u0002HA\u0012\u0004\u0012\u0002HB0FH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010G\u001a\n\u0010H\u001a\u00020\u0010*\u00020I\u001a\n\u0010J\u001a\u00020\u0010*\u00020I\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006K"}, d2 = {"runWithDelay", "Lio/reactivex/disposables/Disposable;", "", "delay", "", "scheduler", "Lio/reactivex/Scheduler;", "function", "Lkotlin/Function0;", "", "Lio/reactivex/Completable;", "runOnUiThread", "runnable", "Ljava/lang/Runnable;", "toInt", "", "", "(Ljava/lang/Boolean;)I", "withoutSpaceslengthIsBiggerThan", "", "i", "isSuccessRange", "isNullOrZero", "(Ljava/lang/Integer;)Z", "hide", "Landroid/view/View;", "show", "showIf", "visible", "isNotNullOrEmpty", "", "toPercentageWithSignal", "", "(Ljava/lang/Double;)Ljava/lang/String;", "toPercentageFormat", "toMoneyFormat", "toMoneyFormatPositiveOrNegative", "toMoneyFormatWithoutPrefix", "toNegativeMoneyFormat", "kotlin.jvm.PlatformType", "(D)Ljava/lang/String;", "formatNumberWithLocale", "Ljava/text/NumberFormat;", "positivePrefix", "negativePrefix", "toRoundPercentageFormat", "toValueStringOrEmpty", "roundWith2Places", "dateTimetoDateFormat", "formatTime", "formatDateTime", "Ljava/util/Date;", "getFormattedDateTime", "getFormattedDate", "pattern", "getRectOnScreen", "Landroid/graphics/RectF;", "roundUp", "decimalCase", "roundDown", "truncate", "decimal", "isBiggerOrEqualsThan", "ifNotNull", "A", "B", CoreConstants.Wrapper.Type.REACT_NATIVE, "a", "b", "code", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "isTimeoutException", "", "isOutdatedProfileException", "commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class KotlinExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = i5 | i7 | i8;
        int i10 = (~(i7 | i3)) | (~(i8 | i5));
        int i11 = (~(i3 | i5)) | (~(i7 | (~i5) | i8));
        int i12 = i5 + i + i2 + ((-160716491) * i6) + (1883135422 * i4);
        int i13 = i12 * i12;
        int i14 = (((-1835184368) * i5) - 666828800) + ((-962678542) * i) + ((-1711230735) * i9) + (i10 * 1711230735) + (1711230735 * i11) + (748552192 * i2) + ((-1967783936) * i6) + ((-2092695552) * i4) + ((-870252544) * i13);
        int i15 = (i5 * 1975847376) + 750996803 + (i * 1975845642) + (i9 * (-867)) + (i10 * 867) + (i11 * 867) + (i2 * 1975846509) + (i6 * (-526956143)) + (i4 * 972447206) + (i13 * (-1341325312));
        switch (i14 + (i15 * i15 * 1929838592)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                View view = (View) objArr[0];
                int i16 = 2 % 2;
                Intrinsics.checkNotNullParameter(view, "");
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                float f = iArr[0];
                RectF rectF = new RectF(f, iArr[1], view.getMeasuredWidth() + f, iArr[1] + view.getMeasuredHeight());
                int i17 = FlutterError + 85;
                IsEnabledMessageCompanion = i17 % 128;
                int i18 = i17 % 2;
                return rectF;
            case 5:
                return ColorUtils(objArr);
            case 6:
                return Messages_gKt(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public static /* synthetic */ Disposable FlutterError(Object obj, long j, Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(obj, j, Schedulers.ColorUtilsCompanion(), function0);
        }
        IsEnabledMessageCompanion(obj, j, Schedulers.ColorUtilsCompanion(), function0);
        throw null;
    }

    private static final void FlutterError(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        IsEnabledMessageCompanion(new Runnable() { // from class: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.IsEnabledMessage(function0);
                if (i4 == 0) {
                    int i5 = 98 / 0;
                }
            }
        });
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = IsEnabledMessageCompanion + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public static final Disposable IsEnabledMessageCompanion(Object obj, long j, Scheduler scheduler, final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Completable completableDoOnComplete = Completable.complete().delay(j, TimeUnit.MILLISECONDS, scheduler).doOnComplete(new Action() { // from class: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    KotlinExtensionsKt.ColorUtils(function0);
                    int i4 = 81 / 0;
                } else {
                    KotlinExtensionsKt.ColorUtils(function0);
                }
                int i5 = IsEnabledMessageCompanion + 99;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 60 / 0;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.IsEnabledMessage();
                int i5 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    KotlinExtensionsKt.ColorUtils();
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Unit unitColorUtils = KotlinExtensionsKt.ColorUtils();
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 26 / 0;
                }
                return unitColorUtils;
            }
        };
        Disposable disposableSubscribe = completableDoOnComplete.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.FlutterError(function1, obj2);
                int i5 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return disposableSubscribe;
    }

    private static final void IsEnabledMessageCompanion(Runnable runnable) {
        int i = 2 % 2;
        Handler handler = new Handler(Looper.getMainLooper());
        if (!Intrinsics.areEqual(Thread.currentThread(), handler.getLooper().getThread())) {
            handler.post(runnable);
            return;
        }
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            runnable.run();
        } else {
            runnable.run();
            throw null;
        }
    }

    public static final boolean IsEnabledMessageCompanion(CharSequence charSequence, int i) {
        boolean z;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (StringsKt.replace$default(charSequence.toString(), " ", "", false, 4, (Object) null).length() > i) {
            z = true;
        } else {
            int i3 = IsEnabledMessageCompanion + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        }
        int i5 = FlutterError + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return z;
    }

    public static final boolean ColorUtilsCompanion(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (num == null || num.intValue() == 0) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public static final void IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final void ColorUtilsCompanion(View view) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            i = 0;
        }
        view.setVisibility(i);
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final void IsEnabledMessageCompanion(View view, boolean z) {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        if (z) {
            int i4 = FlutterError + 21;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            java.lang.String r5 = (java.lang.String) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError
            int r3 = r2 + 113
            int r4 = r3 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r4
            int r3 = r3 % r1
            if (r3 != 0) goto L19
            r3 = 12
            int r3 = r3 / r0
            if (r5 == 0) goto L3f
            goto L1b
        L19:
            if (r5 == 0) goto L3f
        L1b:
            int r2 = r2 + 101
            int r3 = r2 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r3
            int r2 = r2 % r1
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r2 == 0) goto L37
            int r5 = r5.length()
            if (r5 <= 0) goto L3f
            int r5 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError
            int r5 = r5 + 83
            int r0 = r5 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r0
            int r5 = r5 % r1
            r0 = 1
            goto L3f
        L37:
            r5.length()
            r5 = 0
            r5.hashCode()
            throw r5
        L3f:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    public static final String IsEnabledMessage(Double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return StringsKt.replace$default(StringsKt.replace$default(IsEnabledMessageCompanion((Object) Double.valueOf(ColorUtilsCompanion(dDoubleValue, 2))), Global.HYPHEN, "– ", false, 4, (Object) null), ".", ",", false, 4, (Object) null);
            }
            String strReplace$default = StringsKt.replace$default(IsEnabledMessageCompanion((Object) Double.valueOf(ColorUtilsCompanion(dDoubleValue, 2))), ".", ",", false, 4, (Object) null);
            StringBuilder sb = new StringBuilder("+ ");
            sb.append(strReplace$default);
            return sb.toString();
        }
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String IsEnabledMessageCompanion(java.lang.Object r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L33
            if (r4 == 0) goto L24
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            java.lang.String r4 = "%"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            if (r4 != 0) goto L26
        L24:
            java.lang.String r4 = "-"
        L26:
            int r1 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError
            int r1 = r1 + 107
            int r3 = r1 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L32
            return r4
        L32:
            throw r2
        L33:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(java.lang.Object):java.lang.String");
    }

    public static final String IsEnabledMessageCompanion(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (d != null) {
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = ((NumberFormat) ColorUtils(438036727, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -438036727, new Object[]{null, null, 3}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).format(d.doubleValue());
            if (str != null) {
                return str;
            }
        }
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return Global.HYPHEN;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String strIsEnabledMessageCompanion;
        NumberFormat numberFormat;
        Double d = (Double) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                int i4 = IsEnabledMessageCompanion + 15;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                    numberFormat = (NumberFormat) ColorUtils(438036727, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -438036727, new Object[]{null, null, 5}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                } else {
                    int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                    numberFormat = (NumberFormat) ColorUtils(438036727, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -438036727, new Object[]{null, null, 3}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                }
                strIsEnabledMessageCompanion = numberFormat.format(d.doubleValue());
            } else {
                strIsEnabledMessageCompanion = IsEnabledMessageCompanion(dDoubleValue);
            }
            if (strIsEnabledMessageCompanion != null) {
                return strIsEnabledMessageCompanion;
            }
        }
        return Global.HYPHEN;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object Messages_gKt(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            java.lang.Double r5 = (java.lang.Double) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError
            int r3 = r2 + 37
            int r4 = r3 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r4
            int r3 = r3 % r1
            if (r3 != 0) goto L19
            r3 = 80
            int r3 = r3 / r0
            if (r5 == 0) goto L34
            goto L1b
        L19:
            if (r5 == 0) goto L34
        L1b:
            int r2 = r2 + 9
            int r0 = r2 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r0
            int r2 = r2 % r1
            java.lang.String r0 = ""
            java.text.NumberFormat r0 = ColorUtilsCompanion(r0, r0)
            if (r0 == 0) goto L34
            double r2 = r5.doubleValue()
            java.lang.String r5 = r0.format(r2)
            if (r5 != 0) goto L3f
        L34:
            java.lang.String r5 = "-"
            int r0 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError
            int r0 = r0 + 11
            int r2 = r0 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r2
            int r0 = r0 % r1
        L3f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.Messages_gKt(java.lang.Object[]):java.lang.Object");
    }

    private static String IsEnabledMessageCompanion(double d) {
        Object objColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            objColorUtils = ColorUtils(438036727, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -438036727, new Object[]{"- R$ ", null, 2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        } else {
            int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            objColorUtils = ColorUtils(438036727, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -438036727, new Object[]{"- R$ ", null, 2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        return ((NumberFormat) objColorUtils).format(d);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0 && (iIntValue & 1) != 0) {
            str = "R$ ";
        }
        if ((iIntValue & 2) != 0) {
            int i4 = i3 + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str2 = "- R$ ";
        }
        return ColorUtilsCompanion(str, str2);
    }

    private static NumberFormat ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        Intrinsics.checkNotNull(currencyInstance, "");
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        decimalFormat.setPositivePrefix(str);
        decimalFormat.setNegativePrefix(str2);
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "");
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 23 / 0;
        }
        return currencyInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String ColorUtils(java.lang.Object r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            if (r3 == 0) goto L14
            int r1 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L16
        L14:
            java.lang.String r3 = "-"
        L16:
            int r1 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L22
            return r3
        L22:
            r3 = 0
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtils(java.lang.Object):java.lang.String");
    }

    public static final double IsEnabledMessage(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtils = ColorUtils(d);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return dColorUtils;
    }

    public static final String IsEnabledMessageCompanion(String str) throws ParseException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String string = new SimpleDateFormat("HH:mm:ss").format(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(str)).toString();
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public static final String ColorUtilsCompanion(Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str;
        Date date = (Date) objArr[0];
        String str2 = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(str2, "");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            str = simpleDateFormat.format(date);
            int i2 = FlutterError + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
            str = Global.HYPHEN;
        }
        int i4 = IsEnabledMessageCompanion + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return str;
    }

    public static final double ColorUtilsCompanion(double d, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double dDoubleValue = BigDecimal.valueOf(d).setScale(i, RoundingMode.UP).doubleValue();
        int i5 = FlutterError + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return dDoubleValue;
    }

    private static double ColorUtils(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        double dDoubleValue = BigDecimal.valueOf(d).setScale(2, RoundingMode.DOWN).doubleValue();
        int i4 = IsEnabledMessageCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return dDoubleValue;
    }

    public static final double FlutterError(double d, int i) {
        int i2 = 2 % 2;
        double dDoubleValue = new BigDecimal(d).setScale(i, RoundingMode.DOWN).doubleValue();
        int i3 = IsEnabledMessageCompanion + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return dDoubleValue;
    }

    public static final boolean ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof TimeoutException) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            if (th instanceof UnknownHostException) {
                return true;
            }
        } else if (th instanceof UnknownHostException) {
            return true;
        }
        if (!Intrinsics.areEqual(th.getCause(), th)) {
            int i5 = FlutterError + 107;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Throwable cause = th.getCause();
            if (cause != null && ColorUtils(cause)) {
                int i7 = FlutterError + 15;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        boolean z = th instanceof OutdatedProfileException;
        int i4 = IsEnabledMessageCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(z);
        }
        int i5 = 71 / 0;
        return Boolean.valueOf(z);
    }

    public static final String ColorUtilsCompanion(Double d) {
        Object[] objArr = {d};
        return (String) ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public static final String ColorUtils(Double d) {
        Object[] objArr = {d};
        return (String) ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public static final boolean ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 71;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            if (32636 <= i) {
            }
            return true;
        }
        if (200 > i) {
            return false;
        }
        if (i >= 300) {
            return false;
        }
        int i5 = i4 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public static final boolean IsEnabledMessageCompanion(Throwable th) {
        Object[] objArr = {th};
        return ((Boolean) ColorUtils(621277575, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -621277572, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue();
    }

    public static final boolean FlutterError(String str) {
        Object[] objArr = {str};
        return ((Boolean) ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue();
    }

    public static final RectF ColorUtils(View view) {
        Object[] objArr = {view};
        return (RectF) ColorUtils(1233743112, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1233743108, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public static final String ColorUtils(Date date, String str) {
        Object[] objArr = {date, str};
        return (String) ColorUtils(399050292, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -399050287, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    private static /* synthetic */ NumberFormat ColorUtils(String str, String str2, int i) {
        Object[] objArr = {str, str2, Integer.valueOf(i)};
        return (NumberFormat) ColorUtils(438036727, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -438036727, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        int i5 = FlutterError + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(function0);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0);
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
