package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0007\u001a\u00020\t*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0007\u0010\u0010\u001a1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0007\u0010\u0015\u001a'\u0010\n\u001a\u00020\t*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u0010\u001a'\u0010\u0012\u001a\u00020\t*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010"}, d2 = {"T", "Lio/reactivex/Single;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "FlutterError", "(Lio/reactivex/Single;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "ColorUtilsCompanion", "(Lio/reactivex/Flowable;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "ColorUtils", "(Lio/reactivex/Completable;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)Lio/reactivex/Completable;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "", "p1", "(Lio/reactivex/Completable;Landroidx/lifecycle/MutableLiveData;I)Lio/reactivex/Completable;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "IsEnabledMessage", "(Lio/reactivex/Single;Landroidx/lifecycle/MutableLiveData;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Lio/reactivex/Single;Landroidx/lifecycle/MutableLiveData;I)Lio/reactivex/Single;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RXExtKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = (~(i7 | i3)) | i4;
        int i9 = (~(i7 | (~i3))) | (~((~i4) | i7)) | (~(i4 | i5 | i3));
        int i10 = ~(i3 | i4);
        int i11 = i4 + i5 + i2 + ((-813770285) * i) + (135932771 * i6);
        int i12 = i11 * i11;
        int i13 = (526900465 * i4) + 74317824 + ((-1745228167) * i5) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i2) + (1331953664 * i) + ((-366739456) * i6) + ((-1308753920) * i12);
        int i14 = (i4 * 1149714451) + 247108311 + (i5 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i2 * 1149713731) + (i * 1918847289) + (i6 * (-2006650391)) + (i12 * 460980224);
        switch (i13 + (i14 * i14 * (-1418592256))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i15 = 2 % 2;
                int i16 = FlutterError + 23;
                ColorUtilsCompanion = i16 % 128;
                int i17 = i16 % 2;
                ICustomTabsCallbackStub(function1, obj);
                int i18 = ColorUtilsCompanion + 63;
                FlutterError = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 3:
                Function1 function12 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i20 = 2 % 2;
                int i21 = FlutterError + 101;
                ColorUtilsCompanion = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(function12, "");
                function12.invoke(obj2);
                int i23 = FlutterError + 11;
                ColorUtilsCompanion = i23 % 128;
                int i24 = i23 % 2;
                return null;
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return FlutterError(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                Completable completable = (Completable) objArr[0];
                final MutableLiveData mutableLiveData = (MutableLiveData) objArr[1];
                final int iIntValue = ((Number) objArr[2]).intValue();
                int i25 = 2 % 2;
                Intrinsics.checkNotNullParameter(completable, "");
                Intrinsics.checkNotNullParameter(mutableLiveData, "");
                Completable completableDoOnComplete = completable.doOnComplete(new Action() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda39
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessage;

                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        int i26 = 2 % 2;
                        int i27 = IsEnabledMessage + 57;
                        ColorUtilsCompanion = i27 % 128;
                        int i28 = i27 % 2;
                        MutableLiveData mutableLiveData2 = mutableLiveData;
                        if (i28 != 0) {
                            RXExtKt.ToggleMessage(mutableLiveData2, iIntValue);
                            return;
                        }
                        RXExtKt.ToggleMessage(mutableLiveData2, iIntValue);
                        Object obj3 = null;
                        obj3.hashCode();
                        throw null;
                    }
                });
                final Function1 function13 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda40
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i26 = 2 % 2;
                        int i27 = ColorUtils + 9;
                        ColorUtilsCompanion = i27 % 128;
                        int i28 = i27 % 2;
                        Unit unitWakelockPlusApiCompanion = RXExtKt.WakelockPlusApiCompanion(mutableLiveData, iIntValue);
                        int i29 = ColorUtilsCompanion + 31;
                        ColorUtils = i29 % 128;
                        int i30 = i29 % 2;
                        return unitWakelockPlusApiCompanion;
                    }
                };
                Completable completableDoOnError = completableDoOnComplete.doOnError(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda1
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessage;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj3) {
                        int i26 = 2 % 2;
                        int i27 = IsEnabledMessage + 1;
                        ColorUtilsCompanion = i27 % 128;
                        if (i27 % 2 == 0) {
                            Object[] objArr2 = {function13, obj3};
                            RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -940144546, 940144554, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
                            int i28 = 49 / 0;
                        } else {
                            Object[] objArr3 = {function13, obj3};
                            RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -940144546, 940144554, objArr3, QueueFile.ElementInputStream.ColorUtilsCompanion());
                        }
                        int i29 = ColorUtilsCompanion + 79;
                        IsEnabledMessage = i29 % 128;
                        if (i29 % 2 != 0) {
                            int i30 = 91 / 0;
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(completableDoOnError, "");
                int i26 = FlutterError + 33;
                ColorUtilsCompanion = i26 % 128;
                int i27 = i26 % 2;
                return completableDoOnError;
            case 11:
                return ToggleMessageCompanion(objArr);
            case 12:
                return Messages_gKt(objArr);
            case 13:
                return ArtificialStackFrames(objArr);
            case 14:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 15:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 16:
                return WakelockPlusApiCodec(objArr);
            case 17:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public static final <T> Single<T> FlutterError(Single<T> single, SchedulerFacade schedulerFacade) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(single, "");
            Intrinsics.checkNotNullParameter(schedulerFacade, "");
            Intrinsics.checkNotNullExpressionValue(single.subscribeOn(schedulerFacade.ColorUtils()).observeOn(schedulerFacade.IsEnabledMessage()), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(single, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Single<T> singleObserveOn = single.subscribeOn(schedulerFacade.ColorUtils()).observeOn(schedulerFacade.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        int i3 = ColorUtilsCompanion + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleObserveOn;
    }

    public static final <T> Flowable<T> ColorUtilsCompanion(Flowable<T> flowable, SchedulerFacade schedulerFacade) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(flowable, "");
            Intrinsics.checkNotNullParameter(schedulerFacade, "");
            Intrinsics.checkNotNullExpressionValue(flowable.subscribeOn(schedulerFacade.ColorUtils()).observeOn(schedulerFacade.IsEnabledMessage()), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(flowable, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Flowable<T> flowableObserveOn = flowable.subscribeOn(schedulerFacade.ColorUtils()).observeOn(schedulerFacade.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(flowableObserveOn, "");
        int i3 = ColorUtilsCompanion + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return flowableObserveOn;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Completable completable = (Completable) objArr[0];
        SchedulerFacade schedulerFacade = (SchedulerFacade) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(completable, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Completable completableObserveOn = completable.subscribeOn(schedulerFacade.ColorUtils()).observeOn(schedulerFacade.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
        int i4 = ColorUtilsCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return completableObserveOn;
        }
        throw null;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 77 / 0;
        }
    }

    private static final Unit _CREATION(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Loading(i));
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final void CoroutineDebuggingKt(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Enabled(i));
        int i3 = FlutterError + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static final Completable ColorUtilsCompanion(Completable completable, final MutableLiveData<FinanceButtonState> mutableLiveData, final int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(completable, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 19;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    RXExtKt.ToggleMessageCompanion(mutableLiveData, i);
                    throw null;
                }
                Unit unitToggleMessageCompanion = RXExtKt.ToggleMessageCompanion(mutableLiveData, i);
                int i5 = FlutterError + 29;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitToggleMessageCompanion;
                }
                throw null;
            }
        };
        Completable completableDoOnComplete = completable.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 13;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                RXExtKt.Messages_gKt(function1, obj);
                int i6 = IsEnabledMessage + 49;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
        }).doOnComplete(new Action() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 69;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                MutableLiveData mutableLiveData2 = mutableLiveData;
                if (i5 != 0) {
                    RXExtKt.IsEnabledMessageCompanion(mutableLiveData2, i);
                    return;
                }
                RXExtKt.IsEnabledMessageCompanion(mutableLiveData2, i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 125;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessage = RXExtKt.IsEnabledMessage(mutableLiveData, i);
                int i6 = FlutterError + 89;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessage;
            }
        };
        Completable completableDoOnError = completableDoOnComplete.doOnError(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i4 % 128;
                Object obj2 = null;
                if (i4 % 2 == 0) {
                    RXExtKt.ColorUtilsCompanion(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                RXExtKt.ColorUtilsCompanion(function12, obj);
                int i5 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableDoOnError, "");
        int i3 = ColorUtilsCompanion + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return completableDoOnError;
    }

    private static final Unit ICustomTabsCallback_Parcel(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Disabled(i));
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit CoroutineDebuggingKt(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(ScreenState.FlutterError);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(MutableLiveData mutableLiveData) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.ColorUtilsCompanion);
            unit = Unit.INSTANCE;
            int i3 = 91 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.ColorUtilsCompanion);
            unit = Unit.INSTANCE;
        }
        int i4 = FlutterError + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = FlutterError + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    public static final <T> Single<T> IsEnabledMessage(Single<T> single, final MutableLiveData<ScreenState> mutableLiveData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = RXExtKt.ColorUtilsCompanion(mutableLiveData);
                if (i4 == 0) {
                    int i5 = 95 / 0;
                }
                return unitColorUtilsCompanion;
            }
        };
        Single<T> singleDoOnSubscribe = single.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RXExtKt.WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
                int i5 = ColorUtilsCompanion + 9;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {mutableLiveData};
                    throw null;
                }
                Object[] objArr2 = {mutableLiveData};
                Unit unit = (Unit) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1271153314, -1271153300, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
                int i4 = ColorUtils + 31;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        Single<T> singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    RXExtKt.WakelockPlusApiCompanioncodec2(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                RXExtKt.WakelockPlusApiCompanioncodec2(function12, obj);
                int i4 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 36 / 0;
                }
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = RXExtKt.FlutterError(mutableLiveData);
                    int i4 = 92 / 0;
                } else {
                    unitFlutterError = RXExtKt.FlutterError(mutableLiveData);
                }
                int i5 = IsEnabledMessageCompanion + 47;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Single<T> singleDoOnError = singleDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    RXExtKt.IsEnabledMessage(function13, obj);
                    throw null;
                }
                RXExtKt.IsEnabledMessage(function13, obj);
                int i4 = ColorUtils + 111;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 10 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return singleDoOnError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit _CREATION(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.IsEnabledMessageCompanion);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(ScreenState.IsEnabledMessageCompanion);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = FlutterError + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.FlutterError);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(ScreenState.FlutterError);
        int i3 = 50 / 0;
        return Unit.INSTANCE;
    }

    private static final void ArtificialStackFrames(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.ColorUtilsCompanion);
        } else {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.ColorUtilsCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanioncodec2(MutableLiveData mutableLiveData) {
        Unit unit;
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.IsEnabledMessageCompanion);
            unit = Unit.INSTANCE;
            int i3 = 33 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.IsEnabledMessageCompanion);
            unit = Unit.INSTANCE;
        }
        int i4 = FlutterError + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.FlutterError);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(ScreenState.FlutterError);
        int i3 = 42 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCodec(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(ScreenState.ColorUtilsCompanion);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(ScreenState.IsEnabledMessageCompanion);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(ScreenState.IsEnabledMessageCompanion);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit ICustomTabsService(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Loading(i));
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStubProxy(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Enabled(i));
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Disabled(iIntValue));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Single single = (Single) objArr[0];
        final MutableLiveData mutableLiveData = (MutableLiveData) objArr[1];
        final int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda18
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr2 = {mutableLiveData, Integer.valueOf(iIntValue)};
                    throw null;
                }
                Object[] objArr3 = {mutableLiveData, Integer.valueOf(iIntValue)};
                Unit unit = (Unit) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -165411786, 165411799, objArr3, QueueFile.ElementInputStream.ColorUtilsCompanion());
                int i4 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        Single singleDoOnSubscribe = single.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda19
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    RXExtKt.ToggleMessage(function1, obj);
                    int i4 = 38 / 0;
                } else {
                    RXExtKt.ToggleMessage(function1, obj);
                }
                int i5 = FlutterError + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RXExtKt.WakelockPlusApiCompanioncodec2(mutableLiveData, iIntValue);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitWakelockPlusApiCompanioncodec2 = RXExtKt.WakelockPlusApiCompanioncodec2(mutableLiveData, iIntValue);
                int i4 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitWakelockPlusApiCompanioncodec2;
            }
        };
        Single singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RXExtKt.ToggleMessageCompanion(function12, obj);
                int i5 = FlutterError + 123;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda23
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitMessages_gKt;
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitMessages_gKt = RXExtKt.Messages_gKt(mutableLiveData, iIntValue);
                    int i4 = 59 / 0;
                } else {
                    unitMessages_gKt = RXExtKt.Messages_gKt(mutableLiveData, iIntValue);
                }
                int i5 = FlutterError + 65;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitMessages_gKt;
            }
        };
        Single singleDoOnError = singleDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda24
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr2 = {function13, obj};
                    RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1713454989, -1713454987, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
                } else {
                    Object[] objArr3 = {function13, obj};
                    RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1713454989, -1713454987, objArr3, QueueFile.ElementInputStream.ColorUtilsCompanion());
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return singleDoOnError;
        }
        throw null;
    }

    public static final <T> Single<T> ColorUtilsCompanion(Single<T> single, final MutableLiveData<FinanceButtonState> mutableLiveData, final int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda31
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 61;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitArtificialStackFrames = RXExtKt.ArtificialStackFrames(mutableLiveData, i);
                int i6 = ColorUtils + 1;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitArtificialStackFrames;
            }
        };
        Single<T> singleDoAfterTerminate = single.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda32
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 67;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    RXExtKt.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                RXExtKt.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i5 = IsEnabledMessage + 123;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 45 / 0;
                }
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda34
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 123;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                MutableLiveData mutableLiveData2 = mutableLiveData;
                if (i5 != 0) {
                    RXExtKt.ColorUtils(mutableLiveData2, i);
                } else {
                    RXExtKt.ColorUtils(mutableLiveData2, i);
                    int i6 = 14 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        int i3 = ColorUtilsCompanion + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleDoAfterTerminate;
    }

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCodec(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Loading(i));
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final void _BOUNDARY(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Enabled(i));
        int i3 = FlutterError + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 60 / 0;
        }
    }

    public static final Completable ColorUtils(Completable completable, final MutableLiveData<FinanceButtonState> mutableLiveData, final int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(completable, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda36
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 79;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
                    return (Unit) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -964700983, 964700999, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
                }
                Object[] objArr2 = {mutableLiveData, Integer.valueOf(i)};
                int i5 = 79 / 0;
                return (Unit) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -964700983, 964700999, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
            }
        };
        Completable completableDoAfterTerminate = completable.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda37
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                RXExtKt.IsEnabledMessageCompanion(function1, obj);
                if (i5 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.financecomponenents.patterns.RXExtKt$$ExternalSyntheticLambda38
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 91;
                IsEnabledMessage = i4 % 128;
                Object obj = null;
                if (i4 % 2 == 0) {
                    RXExtKt.WakelockPlusApi(mutableLiveData, i);
                    obj.hashCode();
                    throw null;
                }
                RXExtKt.WakelockPlusApi(mutableLiveData, i);
                int i5 = FlutterError + 93;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableDoAfterTerminate, "");
        int i3 = FlutterError + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return completableDoAfterTerminate;
    }

    private static final Unit ICustomTabsCallbackDefault(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Loading(i));
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return unit;
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ICustomTabsCallback(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Enabled(i));
        int i3 = FlutterError + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Enabled(iIntValue));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return unit;
    }

    private static final Unit ICustomTabsServiceStubProxy(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Disabled(i));
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 52 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Enabled(iIntValue));
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return null;
    }

    private static final Unit ICustomTabsServiceStub(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(new FinanceButtonState.Disabled(i));
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(mutableLiveData, iIntValue);
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return unitICustomTabsCallbackDefault;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsCallbackDefault(mutableLiveData);
        }
        ICustomTabsCallbackDefault(mutableLiveData);
        throw null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsService = ICustomTabsService(mutableLiveData, iIntValue);
        int i4 = ColorUtilsCompanion + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitICustomTabsService;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, -482714392, 482714395, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MutableLiveData mutableLiveData = (MutableLiveData) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, -1569009046, 1569009063, new Object[]{mutableLiveData}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        int i4 = FlutterError + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IEngagementSignalsCallback_Parcel(function1, obj);
        if (i3 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, -482714392, 482714395, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private static final void IEngagementSignalsCallbackDefault(MutableLiveData mutableLiveData, int i) {
        Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 73270288, -73270282, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private static final Unit ICustomTabsCallbackStub(MutableLiveData mutableLiveData, int i) {
        Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -840272357, 840272369, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static final Completable IsEnabledMessage(Completable completable, MutableLiveData<FinanceButtonState> mutableLiveData, int i) {
        Object[] objArr = {completable, mutableLiveData, Integer.valueOf(i)};
        return (Completable) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -792385214, 792385224, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, 1948719476, -1948719461, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private static final Unit Messages_gKt(MutableLiveData mutableLiveData) {
        Object[] objArr = {mutableLiveData};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -1569009046, 1569009063, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static final Completable ColorUtils(Completable completable, SchedulerFacade schedulerFacade) {
        Object[] objArr = {completable, schedulerFacade};
        return (Completable) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private static final void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, -1520489133, 1520489144, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    private static final Unit ICustomTabsServiceDefault(MutableLiveData mutableLiveData, int i) {
        Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1567780755, -1567780754, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static final <T> Single<T> IsEnabledMessageCompanion(Single<T> single, MutableLiveData<FinanceButtonState> mutableLiveData, int i) {
        Object[] objArr = {single, mutableLiveData, Integer.valueOf(i)};
        return (Single) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1423672017, -1423672010, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(MutableLiveData mutableLiveData, int i) {
        Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -964700983, 964700999, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ToggleMessage(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(mutableLiveData);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1(mutableLiveData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService(function1, obj);
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void _CREATION(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, 830304597, -830304597, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, 1713454989, -1713454987, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ArtificialStackFrames(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(mutableLiveData, i);
        int i5 = FlutterError + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unitWakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApi(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanioncodec2(mutableLiveData);
        }
        WakelockPlusApiCompanioncodec2(mutableLiveData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        int i4 = FlutterError + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStubProxy(function1, obj);
        int i4 = FlutterError + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(mutableLiveData);
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
            return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -840272357, 840272369, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        }
        Object[] objArr2 = {mutableLiveData, Integer.valueOf(i)};
        int i4 = 46 / 0;
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -840272357, 840272369, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(MutableLiveData mutableLiveData) {
        Object[] objArr = {mutableLiveData};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1271153314, -1271153300, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(mutableLiveData, i);
        int i5 = FlutterError + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return ICustomTabsServiceStub(mutableLiveData, i);
        }
        ICustomTabsServiceStub(mutableLiveData, i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault(function1, obj);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
    }

    public static /* synthetic */ void ToggleMessage(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 73270288, -73270282, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        int i5 = ColorUtilsCompanion + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(mutableLiveData);
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IEngagementSignalsCallbackStub(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService_Parcel(function1, obj);
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(MutableLiveData mutableLiveData) {
        Object[] objArr = {mutableLiveData};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -75526452, 75526456, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Unit unit_CREATION = _CREATION(mutableLiveData, i);
        int i5 = ColorUtilsCompanion + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return unit_CREATION;
    }

    public static /* synthetic */ void WakelockPlusApi(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ICustomTabsCallback(mutableLiveData, i);
        int i5 = FlutterError + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit Messages_gKt(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
            return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1567780755, -1567780754, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        }
        Object[] objArr2 = {mutableLiveData, Integer.valueOf(i)};
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceDefault(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
            ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, 1948719476, -1948719461, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        } else {
            int iColorUtilsCompanion2 = QueueFile.ElementInputStream.ColorUtilsCompanion();
            ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion2, 1948719476, -1948719461, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
            int i3 = 45 / 0;
        }
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(mutableLiveData);
        int i4 = FlutterError + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Unit unitICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(mutableLiveData, i);
        if (i4 == 0) {
            int i5 = 25 / 0;
        }
        return unitICustomTabsServiceStubProxy;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        int i4 = FlutterError + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            _CREATION(mutableLiveData);
            throw null;
        }
        Unit unit_CREATION = _CREATION(mutableLiveData);
        int i3 = ColorUtilsCompanion + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit_CREATION;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault(function1, obj);
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        _BOUNDARY(mutableLiveData, i);
        if (i4 != 0) {
            int i5 = 41 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, 1965382530, -1965382525, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, -940144546, 940144554, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(MutableLiveData mutableLiveData, int i) {
        Object[] objArr = {mutableLiveData, Integer.valueOf(i)};
        return (Unit) ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -165411786, 165411799, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(MutableLiveData mutableLiveData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(mutableLiveData);
        int i4 = ColorUtilsCompanion + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(function1, obj);
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
            ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion, -1520489133, 1520489144, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
        } else {
            int iColorUtilsCompanion2 = QueueFile.ElementInputStream.ColorUtilsCompanion();
            ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), iColorUtilsCompanion2, -1520489133, 1520489144, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion());
            int i3 = 52 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback(function1, obj);
        int i4 = ColorUtilsCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        CoroutineDebuggingKt(mutableLiveData, i);
        if (i4 == 0) {
            int i5 = 20 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(MutableLiveData mutableLiveData, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(mutableLiveData, i);
        int i5 = ColorUtilsCompanion + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unitICustomTabsCallback_Parcel;
    }
}
