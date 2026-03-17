package br.com.xpinc.stock.commons.extensions;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.microsoft.appcenter.utils.HandlerUtils;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0003\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\r"}, d2 = {"Landroid/app/Activity;", "", "p0", "IsEnabledMessageCompanion", "(Landroid/app/Activity;Ljava/lang/String;)Ljava/lang/String;", "", "Lkotlin/Function0;", "", "p1", "Lio/reactivex/disposables/Disposable;", "ColorUtilsCompanion", "(Landroid/app/Activity;JLkotlin/jvm/functions/Function0;)Lio/reactivex/disposables/Disposable;", "FlutterError", "(Landroid/app/Activity;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ActivityExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        View decorView;
        int i7;
        int i8 = ~i6;
        int i9 = ~i;
        int i10 = ~(i8 | i9);
        int i11 = i2 | i10;
        int i12 = ~i2;
        int i13 = i10 | (~(i12 | i6));
        int i14 = (~(i | i8 | i2)) | (~(i9 | i12 | i8));
        int i15 = i6 + i2 + i3 + ((-619979367) * i4) + (68302741 * i5);
        int i16 = i15 * i15;
        int i17 = (i6 * 561304900) + 382271488 + (561304900 * i2) + ((-1585293958) * i11) + (792646979 * i13) + ((-792646979) * i14) + ((-231342080) * i3) + (1615200256 * i4) + ((-1821507584) * i5) + (428933120 * i16);
        int i18 = ((i6 * (-96142684)) - 56799437) + (i2 * (-96142684)) + (i11 * 1642) + (i13 * (-821)) + (i14 * 821) + (i3 * (-96141863)) + (i4 * (-1380774991)) + (i5 * (-1175232947)) + (i16 * (-118947840));
        int i19 = i17 + (i18 * i18 * (-1369505792));
        if (i19 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        Activity activity = (Activity) objArr[0];
        int i20 = 2 % 2;
        int i21 = IsEnabledMessageCompanion + 109;
        ColorUtils = i21 % 128;
        if (i21 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            decorView = activity.getWindow().getDecorView();
            i7 = 9916;
        } else {
            Intrinsics.checkNotNullParameter(activity, "");
            decorView = activity.getWindow().getDecorView();
            i7 = 8192;
        }
        decorView.setSystemUiVisibility(i7);
        int i22 = ColorUtils + 81;
        IsEnabledMessageCompanion = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    public static final String IsEnabledMessageCompanion(Activity activity, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "");
            IntentExtentionsKt.FlutterError(intent, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intent intent2 = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "");
        String strFlutterError = IntentExtentionsKt.FlutterError(intent2, str);
        int i3 = IsEnabledMessageCompanion + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Activity activity = (Activity) objArr[0];
        final Function0 function0 = (Function0) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(function0, "");
        activity.runOnUiThread(new Runnable() { // from class: br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ActivityExtensionsKt.IsEnabledMessage(function0);
                int i5 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final void ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final Disposable ColorUtilsCompanion(final Activity activity, long j, final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Completable completableDoOnComplete = Completable.complete().observeOn(AndroidSchedulers.ColorUtilsCompanion()).subscribeOn(AndroidSchedulers.ColorUtilsCompanion()).delay(j, TimeUnit.MILLISECONDS).doOnComplete(new Action() { // from class: br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ActivityExtensionsKt.FlutterError(activity, function0);
                int i5 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ActivityExtensionsKt.FlutterError();
                if (i4 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = FlutterError + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return ActivityExtensionsKt.ColorUtilsCompanion();
                }
                ActivityExtensionsKt.ColorUtilsCompanion();
                throw null;
            }
        };
        Disposable disposableSubscribe = completableDoOnComplete.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    ActivityExtensionsKt.FlutterError(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                ActivityExtensionsKt.FlutterError(function1, obj);
                int i4 = FlutterError + 71;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return disposableSubscribe;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtils + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 92 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
    }

    private static final void ColorUtils(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ActivityExtensionsKt.FlutterError(function0);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            return null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static final void FlutterError(Activity activity) {
        Window window;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            window = activity.getWindow();
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.getDecorView().setSystemUiVisibility(21091);
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(activity, "");
            window = activity.getWindow();
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.getDecorView().setSystemUiVisibility(1024);
            i = 0;
        }
        window.setStatusBarColor(i);
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final void IsEnabledMessageCompanion(Activity activity) {
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{activity}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
    }

    private static final void Messages_gKt(Function0 function0) {
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1118829272, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1118829269);
    }

    private static final Unit IsEnabledMessageCompanion() {
        return (Unit) IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -412526109, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[0], BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 412526111);
    }

    private static final void IsEnabledMessageCompanion(Activity activity, Function0 function0) {
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1366753643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{activity, function0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1366753644);
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function0);
        int i4 = ColorUtils + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        int i5 = ColorUtils + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -412526109, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[0], BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 412526111);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(Activity activity, Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1366753643, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{activity, function0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1366753644);
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1118829272, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1118829269);
            throw null;
        }
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1118829272, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1118829269);
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0);
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
