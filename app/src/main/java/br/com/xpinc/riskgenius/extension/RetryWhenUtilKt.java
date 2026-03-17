package br.com.xpinc.riskgenius.extension;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.CompletableTransformer;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aD\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n\u001a2\u0010\u0000\u001a\u00020\u000b*\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n\u001a@\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u0011"}, d2 = {"composeRetryDelayed", "Lio/reactivex/Single;", "T", "intervalBase", "", "maxRetries", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "scheduler", "Lio/reactivex/Scheduler;", "Lio/reactivex/Completable;", "handleRetryWhen", "Lio/reactivex/Flowable;", "", "retries", "Ljava/util/concurrent/atomic/AtomicInteger;", "extension_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RetryWhenUtilKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i | i2 | i6);
        int i13 = i11 | i12;
        int i14 = i10 | i2;
        int i15 = i2 + i6 + i3 + (112060874 * i4) + ((-1891258303) * i5);
        int i16 = i15 * i15;
        int i17 = (i2 * 1286644997) + 1783103488 + (1286644997 * i6) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i3) + ((-1427111936) * i4) + (1712848896 * i5) + (159514624 * i16);
        int i18 = ((i2 * (-1669307009)) - 1771304782) + (i6 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i3 * (-1669306445)) + (i4 * (-1582645698)) + (i5 * (-198941581)) + (i16 * (-203030528));
        int i19 = i17 + (i18 * i18 * (-2008154112));
        if (i19 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i19 != 4) {
            return ColorUtils(objArr);
        }
        Flowable flowable = (Flowable) objArr[0];
        final long jLongValue = ((Number) objArr[1]).longValue();
        final AtomicInteger atomicInteger = (AtomicInteger) objArr[2];
        final int iIntValue = ((Number) objArr[3]).intValue();
        final TimeUnit timeUnit = (TimeUnit) objArr[4];
        final Scheduler scheduler = (Scheduler) objArr[5];
        int i20 = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                int i21 = 2 % 2;
                int i22 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i22 % 128;
                int i23 = i22 % 2;
                AtomicInteger atomicInteger2 = atomicInteger;
                if (i23 != 0) {
                    return RetryWhenUtilKt.ColorUtilsCompanion(atomicInteger2, iIntValue, (Throwable) obj);
                }
                RetryWhenUtilKt.ColorUtilsCompanion(atomicInteger2, iIntValue, (Throwable) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable map = flowable.map(new Function() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 89;
                FlutterError = i22 % 128;
                int i23 = i22 % 2;
                Throwable thIsEnabledMessage = RetryWhenUtilKt.IsEnabledMessage(function1, obj);
                int i24 = FlutterError + 17;
                IsEnabledMessageCompanion = i24 % 128;
                if (i24 % 2 != 0) {
                    return thIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda3
            private static int IsEnabledMessageCompanion = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 109;
                WakelockPlusApiCompanion = i22 % 128;
                int i23 = i22 % 2;
                Object obj2 = null;
                long j = jLongValue;
                AtomicInteger atomicInteger2 = atomicInteger;
                TimeUnit timeUnit2 = timeUnit;
                Scheduler scheduler2 = scheduler;
                Throwable th = (Throwable) obj;
                if (i23 == 0) {
                    RetryWhenUtilKt.IsEnabledMessage(j, atomicInteger2, timeUnit2, scheduler2, th);
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisherIsEnabledMessage = RetryWhenUtilKt.IsEnabledMessage(j, atomicInteger2, timeUnit2, scheduler2, th);
                int i24 = WakelockPlusApiCompanion + 59;
                IsEnabledMessageCompanion = i24 % 128;
                if (i24 % 2 == 0) {
                    return publisherIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableDelay = map.delay(new Function() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i21 = 2 % 2;
                int i22 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i22 % 128;
                Object obj2 = null;
                if (i22 % 2 == 0) {
                    RetryWhenUtilKt.ColorUtilsCompanion(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisherColorUtilsCompanion = RetryWhenUtilKt.ColorUtilsCompanion(function12, obj);
                int i23 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i23 % 128;
                if (i23 % 2 != 0) {
                    return publisherColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableDelay, "");
        int i21 = ColorUtilsCompanion + 39;
        ColorUtils = i21 % 128;
        int i22 = i21 % 2;
        return flowableDelay;
    }

    public static /* synthetic */ Single IsEnabledMessage(Single single, Scheduler scheduler) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single singleFlutterError = FlutterError(single, 1L, 3, TimeUnit.SECONDS, scheduler);
        int i4 = ColorUtils + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleFlutterError;
        }
        throw null;
    }

    private static final Publisher ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static final SingleSource IsEnabledMessage(final long j, final AtomicInteger atomicInteger, final int i, final TimeUnit timeUnit, final Scheduler scheduler, Single single) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(atomicInteger, "");
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda8
            private static int WakelockPlusApi = 1;
            private static int WakelockPlusApiCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = WakelockPlusApi + 83;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                Publisher publisherIsEnabledMessageCompanion = RetryWhenUtilKt.IsEnabledMessageCompanion(j, atomicInteger, i, timeUnit, scheduler, (Flowable) obj);
                int i6 = WakelockPlusApi + 3;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                return publisherIsEnabledMessageCompanion;
            }
        };
        Single singleRetryWhen = single.retryWhen(new Function() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Publisher publisher = (Publisher) RetryWhenUtilKt.ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1887473352, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1887473349);
                int i6 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return publisher;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i3 = ColorUtils + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 9 / 0;
        }
        return singleRetryWhen;
    }

    private static final Publisher FlutterError(long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler, Flowable flowable) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(atomicInteger, "");
            Intrinsics.checkNotNullParameter(timeUnit, "");
            Intrinsics.checkNotNullParameter(scheduler, "");
            Intrinsics.checkNotNullParameter(flowable, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(atomicInteger, "");
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        Flowable flowable2 = (Flowable) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1601210836, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{flowable, Long.valueOf(j), atomicInteger, Integer.valueOf(i), timeUnit, scheduler}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1601210840);
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return flowable2;
    }

    private static <T> Single<T> FlutterError(Single<T> single, long j, int i, final TimeUnit timeUnit, final Scheduler scheduler) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        final AtomicInteger atomicInteger = new AtomicInteger();
        final long j2 = 1;
        final int i3 = 3;
        Single<T> single2 = (Single<T>) single.compose(new SingleTransformer() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda7
            private static int ToggleMessage = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single3) {
                int i4 = 2 % 2;
                int i5 = ToggleMessageCompanion + 115;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                SingleSource singleSourceColorUtils = RetryWhenUtilKt.ColorUtils(j2, atomicInteger, i3, timeUnit, scheduler, single3);
                int i7 = ToggleMessageCompanion + 47;
                ToggleMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 48 / 0;
                }
                return singleSourceColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(single2, "");
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return single2;
    }

    public static /* synthetic */ Completable ColorUtils(Completable completable, Scheduler scheduler) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableFlutterError = FlutterError(completable, 1L, 3, TimeUnit.SECONDS, scheduler);
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return completableFlutterError;
    }

    private static final CompletableSource ColorUtils(final long j, final AtomicInteger atomicInteger, final int i, final TimeUnit timeUnit, final Scheduler scheduler, Completable completable) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(atomicInteger, "");
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(completable, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda5
            private static int ToggleMessageCompanion = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ToggleMessageCompanion + 43;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                Publisher publisherIsEnabledMessage = RetryWhenUtilKt.IsEnabledMessage(j, atomicInteger, i, timeUnit, scheduler, (Flowable) obj);
                if (i5 == 0) {
                    int i6 = 0 / 0;
                }
                int i7 = ToggleMessageCompanion + 25;
                WakelockPlusApi = i7 % 128;
                if (i7 % 2 != 0) {
                    return publisherIsEnabledMessage;
                }
                throw null;
            }
        };
        Completable completableRetryWhen = completable.retryWhen(new Function() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Publisher publisherFlutterError;
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 29;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    publisherFlutterError = RetryWhenUtilKt.FlutterError(function1, obj);
                    int i5 = 81 / 0;
                } else {
                    publisherFlutterError = RetryWhenUtilKt.FlutterError(function1, obj);
                }
                int i6 = IsEnabledMessageCompanion + 111;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return publisherFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i3 = ColorUtilsCompanion + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return completableRetryWhen;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        long jLongValue = ((Number) objArr[0]).longValue();
        AtomicInteger atomicInteger = (AtomicInteger) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        TimeUnit timeUnit = (TimeUnit) objArr[3];
        Scheduler scheduler = (Scheduler) objArr[4];
        Flowable flowable = (Flowable) objArr[5];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(atomicInteger, "");
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        Flowable flowable2 = (Flowable) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1601210836, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{flowable, Long.valueOf(jLongValue), atomicInteger, Integer.valueOf(iIntValue), timeUnit, scheduler}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1601210840);
        int i4 = ColorUtils + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return flowable2;
    }

    private static Completable FlutterError(Completable completable, long j, int i, final TimeUnit timeUnit, final Scheduler scheduler) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(completable, "");
        Intrinsics.checkNotNullParameter(timeUnit, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        final AtomicInteger atomicInteger = new AtomicInteger();
        final long j2 = 1;
        final int i3 = 3;
        Completable completableCompose = completable.compose(new CompletableTransformer() { // from class: br.com.xpinc.riskgenius.extension.RetryWhenUtilKt$$ExternalSyntheticLambda0
            private static int Messages_gKt = 0;
            private static int WakelockPlusApi = 1;

            @Override // io.reactivex.CompletableTransformer
            public final CompletableSource apply(Completable completable2) {
                int i4 = 2 % 2;
                int i5 = WakelockPlusApi + 41;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                long j3 = j2;
                if (i6 != 0) {
                    int i7 = 24 / 0;
                    return (CompletableSource) RetryWhenUtilKt.ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1562997547, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{Long.valueOf(j3), atomicInteger, Integer.valueOf(i3), timeUnit, scheduler, completable2}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1562997548);
                }
                AtomicInteger atomicInteger2 = atomicInteger;
                int i8 = i3;
                return (CompletableSource) RetryWhenUtilKt.ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1562997547, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{Long.valueOf(j3), atomicInteger2, Integer.valueOf(i8), timeUnit, scheduler, completable2}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1562997548);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCompose, "");
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableCompose;
    }

    private static final Throwable ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Throwable th = (Throwable) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return th;
    }

    private static final Throwable IsEnabledMessage(AtomicInteger atomicInteger, int i, Throwable th) throws Throwable {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(atomicInteger, "");
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof RiskGeniusNotAuthorizedRequestException) {
            throw th;
        }
        int i5 = ColorUtils + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            if (atomicInteger.getAndIncrement() < i) {
                return th;
            }
            throw th;
        }
        atomicInteger.getAndIncrement();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static final Publisher IsEnabledMessageCompanion(long j, AtomicInteger atomicInteger, TimeUnit timeUnit, Scheduler scheduler, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(atomicInteger, "");
            Intrinsics.checkNotNullParameter(timeUnit, "");
            Intrinsics.checkNotNullParameter(scheduler, "");
            Intrinsics.checkNotNullParameter(th, "");
        } else {
            Intrinsics.checkNotNullParameter(atomicInteger, "");
            Intrinsics.checkNotNullParameter(timeUnit, "");
            Intrinsics.checkNotNullParameter(scheduler, "");
            Intrinsics.checkNotNullParameter(th, "");
        }
        return Flowable.timer(j * ((long) atomicInteger.get()), timeUnit, scheduler);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        long jLongValue = ((Number) objArr[0]).longValue();
        AtomicInteger atomicInteger = (AtomicInteger) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        TimeUnit timeUnit = (TimeUnit) objArr[3];
        Scheduler scheduler = (Scheduler) objArr[4];
        Completable completable = (Completable) objArr[5];
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(jLongValue, atomicInteger, iIntValue, timeUnit, scheduler, completable);
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceColorUtils;
        }
        throw null;
    }

    private static final Flowable<Throwable> FlutterError(Flowable<Throwable> flowable, long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler) {
        return (Flowable) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1601210836, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{flowable, Long.valueOf(j), atomicInteger, Integer.valueOf(i), timeUnit, scheduler}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1601210840);
    }

    private static final Publisher WakelockPlusApiCompanion(Function1 function1, Object obj) {
        return (Publisher) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1621906999, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1621907001);
    }

    private static final Publisher ColorUtils(long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler, Flowable flowable) {
        return (Publisher) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1421836182, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{Long.valueOf(j), atomicInteger, Integer.valueOf(i), timeUnit, scheduler, flowable}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1421836182);
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ColorUtils + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publisherWakelockPlusApi;
    }

    public static /* synthetic */ Publisher FlutterError(Function1 function1, Object obj) {
        Publisher publisher;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            publisher = (Publisher) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1621906999, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1621907001);
            int i3 = 91 / 0;
        } else {
            publisher = (Publisher) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1621906999, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1621907001);
        }
        int i4 = ColorUtilsCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(long j, AtomicInteger atomicInteger, TimeUnit timeUnit, Scheduler scheduler, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessageCompanion = IsEnabledMessageCompanion(j, atomicInteger, timeUnit, scheduler, th);
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (Publisher) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1887473352, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1887473349);
    }

    public static /* synthetic */ Throwable IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Throwable thToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return thToggleMessageCompanion;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler, Flowable flowable) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Publisher publisher = (Publisher) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1421836182, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{Long.valueOf(j), atomicInteger, Integer.valueOf(i), timeUnit, scheduler, flowable}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1421836182);
        int i5 = ColorUtils + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return publisher;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler, Flowable flowable) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Publisher publisherFlutterError = FlutterError(j, atomicInteger, i, timeUnit, scheduler, flowable);
        if (i4 == 0) {
            int i5 = 68 / 0;
        }
        int i6 = ColorUtilsCompanion + 49;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return publisherFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtils(long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler, Single single) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 85;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            IsEnabledMessage(j, atomicInteger, i, timeUnit, scheduler, single);
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(j, atomicInteger, i, timeUnit, scheduler, single);
        int i4 = ColorUtilsCompanion + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Throwable ColorUtilsCompanion(AtomicInteger atomicInteger, int i, Throwable th) throws Throwable {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Throwable thIsEnabledMessage = IsEnabledMessage(atomicInteger, i, th);
        if (i4 == 0) {
            int i5 = 88 / 0;
        }
        int i6 = ColorUtilsCompanion + 81;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return thIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(long j, AtomicInteger atomicInteger, int i, TimeUnit timeUnit, Scheduler scheduler, Completable completable) {
        return (CompletableSource) ColorUtils(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1562997547, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{Long.valueOf(j), atomicInteger, Integer.valueOf(i), timeUnit, scheduler, completable}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1562997548);
    }
}
