package br.com.xpinc.stock.commons.extensions;

import io.reactivex.Flowable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lio/reactivex/Flowable;", "Lkotlin/Function1;", "", "p0", "IsEnabledMessage", "(Lio/reactivex/Flowable;Lkotlin/jvm/functions/Function1;)Lio/reactivex/Flowable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RXExtensionsKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtils + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static final <T> Flowable<T> IsEnabledMessage(Flowable<T> flowable, final Function1<? super T, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(flowable, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Flowable<T> flowableTake = flowable.take(1L);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commons.extensions.RXExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RXExtensionsKt.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Flowable<T> flowableConcatWith = flowableTake.doAfterNext(new Consumer() { // from class: br.com.xpinc.stock.commons.extensions.RXExtensionsKt$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RXExtensionsKt.FlutterError(function12, obj);
                int i5 = IsEnabledMessage + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 87 / 0;
                }
            }
        }).concatWith(flowable.skip(1L));
        Intrinsics.checkNotNullExpressionValue(flowableConcatWith, "");
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableConcatWith;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = FlutterError + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtils + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
