package br.com.xpinc.login.tokenlegacy.core.library.reactivex;

import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.CompletableTransformer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;", "p0", "Lio/reactivex/SingleTransformer;", "ColorUtilsCompanion", "(Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;)Lio/reactivex/SingleTransformer;", "Lio/reactivex/CompletableTransformer;", "IsEnabledMessage", "(Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;)Lio/reactivex/CompletableTransformer;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ApplySchedulersKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i3) | i7);
        int i9 = (~i4) | (~(i7 | i3));
        int i10 = i3 | i4 | i7;
        int i11 = i4 + i + i6 + (1635157569 * i2) + ((-1141649966) * i5);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i4) - 711983104) + (488484398 * i) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i6) + (1462763520 * i2) + (1566572544 * i5) + (1631846400 * i12);
        int i14 = (i4 * 1521345644) + 2088555610 + (i * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i6 * 1521345871) + (i2 * (-1382509809)) + (i5 * 37969358) + (i12 * (-671350784));
        int i15 = i13 + (i14 * i14 * (-1069809664));
        return i15 != 1 ? i15 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    public static final <T> SingleTransformer<T, T> ColorUtilsCompanion(final SchedulerProvider schedulerProvider) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        SingleTransformer<T, T> singleTransformer = new SingleTransformer() { // from class: br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = ApplySchedulersKt.IsEnabledMessage(schedulerProvider, single);
                int i5 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 81 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        };
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleTransformer;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessage(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(obj, "");
            return Single.just(obj);
        }
        Intrinsics.checkNotNullParameter(obj, "");
        Single.just(obj);
        throw null;
    }

    private static final SingleSource ColorUtils(SchedulerProvider schedulerProvider, Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    ApplySchedulersKt.IsEnabledMessageCompanion(obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessageCompanion = ApplySchedulersKt.IsEnabledMessageCompanion(obj);
                int i4 = IsEnabledMessage + 19;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single singleObserveOn = single.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = ApplySchedulersKt.ColorUtils(function1, obj);
                int i5 = ColorUtils + 79;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtils;
                }
                throw null;
            }
        }).subscribeOn(schedulerProvider.ColorUtilsCompanion()).observeOn(schedulerProvider.IsEnabledMessageCompanion());
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleObserveOn;
    }

    private static final ObservableSource ColorUtils(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Observable observableJust = Observable.just(obj);
        int i4 = ColorUtils + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return observableJust;
    }

    private static final ObservableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SchedulerProvider schedulerProvider = (SchedulerProvider) objArr[0];
        Observable observable = (Observable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        Intrinsics.checkNotNullParameter(observable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceFlutterError = ApplySchedulersKt.FlutterError(obj);
                if (i4 == 0) {
                    int i5 = 34 / 0;
                }
                return observableSourceFlutterError;
            }
        };
        Observable observableObserveOn = observable.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceIsEnabledMessage = ApplySchedulersKt.IsEnabledMessage(function1, obj);
                if (i4 == 0) {
                    int i5 = 90 / 0;
                }
                return observableSourceIsEnabledMessage;
            }
        }).subscribeOn(schedulerProvider.ColorUtilsCompanion()).observeOn(schedulerProvider.IsEnabledMessageCompanion());
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return observableObserveOn;
    }

    public static final CompletableTransformer IsEnabledMessage(final SchedulerProvider schedulerProvider) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        CompletableTransformer completableTransformer = new CompletableTransformer() { // from class: br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.CompletableTransformer
            public final CompletableSource apply(Completable completable) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSource = (CompletableSource) ApplySchedulersKt.IsEnabledMessageCompanion(370910039, DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{schedulerProvider, completable}, -370910038, DecodedChar.FlutterError(), DecodedChar.FlutterError());
                int i5 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return completableSource;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableTransformer;
    }

    private static final CompletableSource IsEnabledMessageCompanion(SchedulerProvider schedulerProvider, Completable completable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        Intrinsics.checkNotNullParameter(completable, "");
        Completable completableObserveOn = completable.subscribeOn(schedulerProvider.ColorUtilsCompanion()).observeOn(schedulerProvider.IsEnabledMessageCompanion());
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return completableObserveOn;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SchedulerProvider schedulerProvider = (SchedulerProvider) objArr[0];
        Completable completable = (Completable) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(schedulerProvider, completable);
        }
        IsEnabledMessageCompanion(schedulerProvider, completable);
        throw null;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(-825915249, DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{function1, obj}, 825915251, DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    private static final ObservableSource FlutterError(SchedulerProvider schedulerProvider, Observable observable) {
        return (ObservableSource) IsEnabledMessageCompanion(-627163890, DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{schedulerProvider, observable}, 627163890, DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public static /* synthetic */ ObservableSource FlutterError(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtils = ColorUtils(obj);
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return observableSourceColorUtils;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(SchedulerProvider schedulerProvider, Single single) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(schedulerProvider, single);
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(schedulerProvider, single);
        int i3 = ColorUtils + 7;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(SchedulerProvider schedulerProvider, Completable completable) {
        return (CompletableSource) IsEnabledMessageCompanion(370910039, DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{schedulerProvider, completable}, -370910038, DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(obj);
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        int i5 = ColorUtils + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(SchedulerProvider schedulerProvider, Observable observable) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (ObservableSource) IsEnabledMessageCompanion(-627163890, DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{schedulerProvider, observable}, 627163890, DecodedChar.FlutterError(), DecodedChar.FlutterError());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return observableSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) IsEnabledMessageCompanion(-825915249, DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{function1, obj}, 825915251, DecodedChar.FlutterError(), DecodedChar.FlutterError());
        }
        Object[] objArr = {function1, obj};
        int i3 = 44 / 0;
        return (SingleSource) IsEnabledMessageCompanion(-825915249, DecodedChar.FlutterError(), DecodedChar.FlutterError(), objArr, 825915251, DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }
}
