package br.com.xpinc.credit.network.ext;

import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Lio/reactivex/Single;)Lio/reactivex/Single;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RxExtKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final <T> Single<T> ColorUtilsCompanion(Single<T> single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.network.ext.RxExtKt$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = RxExtKt.FlutterError((Throwable) obj);
                int i5 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<T> singleOnErrorResumeNext = single.onErrorResumeNext(new Function() { // from class: br.com.xpinc.credit.network.ext.RxExtKt$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorResumeNext;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Single singleError = Single.error(ThrowableExtKt.FlutterError(th));
        int i4 = ColorUtils + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(th);
        }
        IsEnabledMessage(th);
        throw null;
    }
}
