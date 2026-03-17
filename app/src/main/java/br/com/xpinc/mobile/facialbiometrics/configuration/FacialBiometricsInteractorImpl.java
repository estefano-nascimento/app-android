package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u001eB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractorImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor$Listener;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "p1", "Lio/reactivex/disposables/CompositeDisposable;", "p2", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "p3", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor$Listener;Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;Lio/reactivex/disposables/CompositeDisposable;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;)V", "", "", "", "IsEnabledMessageCompanion", "(IJ)V", "()V", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "(Lio/reactivex/Single;IJ)Lio/reactivex/Single;", "ColorUtils", "(IJ)J", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor$Listener;", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "IsEnabledMessage", "Lio/reactivex/disposables/CompositeDisposable;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "PendingUserException"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsInteractorImpl implements FacialBiometricsInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AppSchedulers FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RecognitionRouterRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FacialBiometricsInteractor.Listener ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = (~(i2 | i)) | i5;
        int i8 = (~((~i) | i2)) | i5;
        int i9 = (~i5) | i2;
        int i10 = i5 + i2 + i4 + (440753341 * i6) + ((-634449194) * i3);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i5) + 1075183616 + ((-1421434046) * i2) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i4) + (780402688 * i6) + ((-180879360) * i3) + (353763328 * i11);
        int i13 = (i5 * 892202253) + 1676176333 + (i2 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i4 * 892200819) + (i6 * (-770690073)) + (i3 * 448958498) + (i11 * 1390542848);
        switch (i12 + (i13 * i13 * (-1042677760))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public FacialBiometricsInteractorImpl(FacialBiometricsInteractor.Listener listener, RecognitionRouterRepository recognitionRouterRepository, CompositeDisposable compositeDisposable, AppSchedulers appSchedulers) {
        Intrinsics.checkNotNullParameter(recognitionRouterRepository, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        Intrinsics.checkNotNullParameter(appSchedulers, "");
        this.ColorUtils = listener;
        this.IsEnabledMessage = recognitionRouterRepository;
        this.ColorUtilsCompanion = compositeDisposable;
        this.FlutterError = appSchedulers;
    }

    private static final SingleSource IsEnabledMessageCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
            return facialBiometricsInteractorImpl.IsEnabledMessage.ColorUtils();
        }
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        facialBiometricsInteractorImpl.IsEnabledMessage.ColorUtils();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (FacialBiometricsUserStatusEnum) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final FacialBiometricsUserStatusEnum ColorUtilsCompanion(UserStatusResponse userStatusResponse) throws PendingUserException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(userStatusResponse, "");
            userStatusResponse.getStatus();
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = FacialBiometricsUserStatusEnum.PENDING;
            throw null;
        }
        Intrinsics.checkNotNullParameter(userStatusResponse, "");
        if (userStatusResponse.getStatus() == FacialBiometricsUserStatusEnum.PENDING) {
            throw PendingUserException.INSTANCE;
        }
        FacialBiometricsUserStatusEnum status = userStatusResponse.getStatus();
        int i3 = ColorUtilsCompanion + 55;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return status;
    }

    private static final FacialBiometricsResult ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 5;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsResult;
    }

    private static final void WakelockPlusApiCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        facialBiometricsInteractorImpl.ColorUtils = null;
        int i4 = ColorUtilsCompanion + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 33;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        FacialBiometricsInteractor.Listener listener = facialBiometricsInteractorImpl.ColorUtils;
        if (listener != null) {
            int i4 = WakelockPlusApi + 69;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.checkNotNull(facialBiometricsResult);
            listener.IsEnabledMessageCompanion(facialBiometricsResult);
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ColorUtilsCompanion + 47;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
            boolean z = th instanceof PendingUserException;
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        if (th instanceof PendingUserException) {
            FacialBiometricsInteractor.Listener listener = facialBiometricsInteractorImpl.ColorUtils;
            if (listener != null) {
                int i3 = ColorUtilsCompanion + 31;
                WakelockPlusApi = i3 % 128;
                if (i3 % 2 == 0) {
                    listener.IsEnabledMessageCompanion(FacialBiometricsResult.UserStatus.Pending.INSTANCE);
                    obj.hashCode();
                    throw null;
                }
                listener.IsEnabledMessageCompanion(FacialBiometricsResult.UserStatus.Pending.INSTANCE);
            }
        } else {
            FacialBiometricsInteractor.Listener listener2 = facialBiometricsInteractorImpl.ColorUtils;
            if (listener2 != null) {
                listener2.IsEnabledMessageCompanion(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractor
    public final void IsEnabledMessageCompanion(int p0, long p1) {
        int i = 2 % 2;
        Single singleDefer = Single.defer(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = FacialBiometricsInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessage);
                int i5 = IsEnabledMessageCompanion + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws FacialBiometricsInteractorImpl.PendingUserException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtils = i3 % 128;
                UserStatusResponse userStatusResponse = (UserStatusResponse) obj;
                if (i3 % 2 == 0) {
                    return FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(userStatusResponse);
                }
                FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(userStatusResponse);
                throw null;
            }
        };
        Single map = singleDefer.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (FacialBiometricsUserStatusEnum) FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 307742096, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -307742091, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                }
                int i4 = 25 / 0;
                return (FacialBiometricsUserStatusEnum) FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 307742096, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -307742091, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        Single single = (Single) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1816965103, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1816965101, new Object[]{this, map, Integer.valueOf(p0), Long.valueOf(p1)}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        final FacialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3 facialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3 = FacialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3.ColorUtilsCompanion;
        Single singleDoFinally = single.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsResult facialBiometricsResultFlutterError = FacialBiometricsInteractorImpl.FlutterError(facialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3, obj);
                int i5 = ColorUtils + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return facialBiometricsResultFlutterError;
            }
        }).observeOn(this.FlutterError.IsEnabledMessageCompanion()).subscribeOn(this.FlutterError.ColorUtilsCompanion()).doFinally(new Action() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsInteractorImpl.FlutterError(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = FacialBiometricsInteractorImpl.FlutterError(this.IsEnabledMessageCompanion, (FacialBiometricsResult) obj);
                int i5 = FlutterError + 77;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2063194044, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2063194050, new Object[]{function12, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                } else {
                    FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2063194044, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2063194050, new Object[]{function12, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsInteractorImpl.ColorUtils(this.ColorUtils, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = FacialBiometricsInteractorImpl.ColorUtils(this.ColorUtils, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 11;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        Disposable disposableSubscribe = singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsInteractorImpl.ToggleMessageCompanion(function13, obj);
                int i5 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.ColorUtilsCompanion);
        int i2 = ColorUtilsCompanion + 105;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final FacialBiometricsUserStatusEnum WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (FacialBiometricsUserStatusEnum) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = (FacialBiometricsUserStatusEnum) function1.invoke(obj);
        int i3 = 89 / 0;
        return facialBiometricsUserStatusEnum;
    }

    private static final FacialBiometricsResult WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricsResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void ColorUtils(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        facialBiometricsInteractorImpl.ColorUtils = null;
        int i4 = WakelockPlusApi + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 35;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        FacialBiometricsInteractor.Listener listener = facialBiometricsInteractorImpl.ColorUtils;
        if (listener != null) {
            int i4 = WakelockPlusApi + 105;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.checkNotNull(facialBiometricsResult);
                listener.IsEnabledMessageCompanion(facialBiometricsResult);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNull(facialBiometricsResult);
            listener.IsEnabledMessageCompanion(facialBiometricsResult);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 89 / 0;
        return null;
    }

    private static final Unit FlutterError(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
            FacialBiometricsInteractor.Listener listener = facialBiometricsInteractorImpl.ColorUtils;
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        FacialBiometricsInteractor.Listener listener2 = facialBiometricsInteractorImpl.ColorUtils;
        if (listener2 != null) {
            listener2.IsEnabledMessageCompanion(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 115;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractor
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<UserStatusResponse> singleColorUtils = this.IsEnabledMessage.ColorUtils();
        final FacialBiometricsInteractorImpl$listenForUserStatusOnce$1 facialBiometricsInteractorImpl$listenForUserStatusOnce$1 = new PropertyReference1Impl() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$listenForUserStatusOnce$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsUserStatusEnum status = ((UserStatusResponse) obj).getStatus();
                int i5 = IsEnabledMessageCompanion + 75;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return status;
                }
                throw null;
            }

            static {
                int i2 = ColorUtils + 45;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 85 / 0;
                }
            }
        };
        Single<R> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnumMessages_gKt = FacialBiometricsInteractorImpl.Messages_gKt(facialBiometricsInteractorImpl$listenForUserStatusOnce$1, obj);
                int i5 = ColorUtils + 49;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return facialBiometricsUserStatusEnumMessages_gKt;
                }
                throw null;
            }
        });
        final FacialBiometricsInteractorImpl$listenForUserStatusOnce$2 facialBiometricsInteractorImpl$listenForUserStatusOnce$2 = FacialBiometricsInteractorImpl$listenForUserStatusOnce$2.IsEnabledMessage;
        Single singleDoFinally = map.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(facialBiometricsInteractorImpl$listenForUserStatusOnce$2, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                FacialBiometricsResult facialBiometricsResultIsEnabledMessageCompanion = FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(facialBiometricsInteractorImpl$listenForUserStatusOnce$2, obj);
                int i4 = ColorUtils + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 0 / 0;
                }
                return facialBiometricsResultIsEnabledMessageCompanion;
            }
        }).observeOn(this.FlutterError.IsEnabledMessageCompanion()).subscribeOn(this.FlutterError.ColorUtilsCompanion()).doFinally(new Action() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda14
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsInteractorImpl.IsEnabledMessage(this.FlutterError);
                int i5 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda15
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(this.ColorUtils, (FacialBiometricsResult) obj);
                int i5 = FlutterError + 9;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 691885708, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -691885701, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                } else {
                    FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 691885708, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -691885701, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                    int i4 = 27 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda17
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 107;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda18
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsInteractorImpl.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 81;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.ColorUtilsCompanion);
        int i2 = WakelockPlusApi + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final FacialBiometricsInteractorImpl facialBiometricsInteractorImpl = (FacialBiometricsInteractorImpl) objArr[0];
        Single single = (Single) objArr[1];
        final int iIntValue = ((Number) objArr[2]).intValue();
        final long jLongValue = ((Number) objArr[3]).longValue();
        int i = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    FacialBiometricsInteractorImpl.FlutterError(iIntValue, facialBiometricsInteractorImpl, jLongValue, (Flowable) obj);
                    throw null;
                }
                Publisher publisherFlutterError = FacialBiometricsInteractorImpl.FlutterError(iIntValue, facialBiometricsInteractorImpl, jLongValue, (Flowable) obj);
                int i4 = IsEnabledMessage + 35;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return publisherFlutterError;
            }
        };
        Single singleRetryWhen = single.retryWhen(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherToggleMessage = FacialBiometricsInteractorImpl.ToggleMessage(function1, obj);
                if (i4 != 0) {
                    int i5 = 98 / 0;
                }
                return publisherToggleMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleRetryWhen, "");
        int i2 = WakelockPlusApi + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return singleRetryWhen;
    }

    private static final Publisher _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Publisher ColorUtils(final int i, final FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, final long j, Flowable flowable) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsInteractorImpl, "");
        Intrinsics.checkNotNullParameter(flowable, "");
        final AtomicInteger atomicInteger = new AtomicInteger();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 5;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 != 0) {
                    return FacialBiometricsInteractorImpl.ColorUtilsCompanion(atomicInteger, i, facialBiometricsInteractorImpl, j, (Throwable) obj);
                }
                FacialBiometricsInteractorImpl.ColorUtilsCompanion(atomicInteger, i, facialBiometricsInteractorImpl, j, (Throwable) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 41;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Publisher publisher = (Publisher) FacialBiometricsInteractorImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1829392986, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1829392989, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                int i6 = FlutterError + 93;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return publisher;
                }
                throw null;
            }
        });
        int i3 = WakelockPlusApi + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return flowableFlatMap;
        }
        throw null;
    }

    private static final Publisher ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 71;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final org.reactivestreams.Publisher FlutterError(java.util.concurrent.atomic.AtomicInteger r3, int r4, br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl r5, long r6, java.lang.Throwable r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            int r1 = r3.get()
            r2 = 0
            if (r1 == r4) goto L3b
            int r4 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.WakelockPlusApi
            int r4 = r4 + 29
            int r1 = r4 % 128
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl$PendingUserException r4 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.PendingUserException.INSTANCE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r4 == 0) goto L3b
            int r3 = r3.getAndIncrement()
            long r3 = ColorUtils(r3, r6)
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers r5 = r5.FlutterError
            io.reactivex.Scheduler r5 = r5.ColorUtils()
            io.reactivex.Flowable r3 = io.reactivex.Flowable.timer(r3, r6, r5)
            goto L68
        L3b:
            boolean r3 = r8 instanceof br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.PendingUserException
            if (r3 != 0) goto L64
            int r3 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.ColorUtilsCompanion
            int r3 = r3 + 101
            int r4 = r3 % 128
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.WakelockPlusApi = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L5e
            boolean r3 = r8 instanceof br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UserStatusRequestException
            if (r3 != 0) goto L64
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException r3 = new br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException
            java.lang.String r4 = r8.getMessage()
            r3.<init>(r4)
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            io.reactivex.Flowable r3 = io.reactivex.Flowable.error(r3)
            goto L68
        L5e:
            boolean r3 = r8 instanceof br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UserStatusRequestException
            r2.hashCode()
            throw r2
        L64:
            io.reactivex.Flowable r3 = io.reactivex.Flowable.error(r8)
        L68:
            org.reactivestreams.Publisher r3 = (org.reactivestreams.Publisher) r3
            int r4 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.WakelockPlusApi
            int r4 = r4 + 79
            int r5 = r4 % 128
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L76
            return r3
        L76:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl.FlutterError(java.util.concurrent.atomic.AtomicInteger, int, br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractorImpl, long, java.lang.Throwable):org.reactivestreams.Publisher");
    }

    private static long ColorUtils(int p0, long p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? ((long) Math.pow(2.0d, p0)) - p1 : ((long) Math.pow(2.0d, p0)) * p1;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractorImpl$PendingUserException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class PendingUserException extends Exception {
        private static int ColorUtilsCompanion = 1;
        public static final PendingUserException INSTANCE = new PendingUserException();
        private static int IsEnabledMessageCompanion;

        private PendingUserException() {
        }

        static {
            int i = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = ColorUtilsCompanion + 89;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(function1, obj);
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        int i5 = ColorUtilsCompanion + 81;
        WakelockPlusApi = i5 % 128;
        Object obj2 = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = (FacialBiometricsUserStatusEnum) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 391443731, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -391443730, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        int i3 = WakelockPlusApi + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsUserStatusEnum;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        int i4 = WakelockPlusApi + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherICustomTabsCallbackDefault;
        }
        throw null;
    }

    private final Single<FacialBiometricsUserStatusEnum> IsEnabledMessageCompanion(Single<FacialBiometricsUserStatusEnum> single, int i, long j) {
        return (Single) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1816965103, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1816965101, new Object[]{this, single, Integer.valueOf(i), Long.valueOf(j)}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2000279076, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2000279076, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static final FacialBiometricsUserStatusEnum ArtificialStackFrames(Function1 function1, Object obj) {
        return (FacialBiometricsUserStatusEnum) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 391443731, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -391443730, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -76033737, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 76033741, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(facialBiometricsInteractorImpl);
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Publisher ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher_BOUNDARY = _BOUNDARY(function1, obj);
        int i4 = ColorUtilsCompanion + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return publisher_BOUNDARY;
    }

    public static /* synthetic */ FacialBiometricsUserStatusEnum WakelockPlusApiCompanion(Function1 function1, Object obj) {
        return (FacialBiometricsUserStatusEnum) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 307742096, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -307742091, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public static /* synthetic */ FacialBiometricsUserStatusEnum IsEnabledMessageCompanion(UserStatusResponse userStatusResponse) throws PendingUserException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnumColorUtilsCompanion = ColorUtilsCompanion(userStatusResponse);
        int i4 = ColorUtilsCompanion + 3;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsUserStatusEnumColorUtilsCompanion;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2000279076, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2000279076, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        int i4 = WakelockPlusApi + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(facialBiometricsInteractorImpl, facialBiometricsResult);
        int i4 = WakelockPlusApi + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ FacialBiometricsUserStatusEnum Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2(function1, obj);
            throw null;
        }
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnumWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i3 = WakelockPlusApi + 41;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return facialBiometricsUserStatusEnumWakelockPlusApiCompanioncodec2;
        }
        throw null;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1829392986, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1829392989, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -76033737, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 76033741, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -76033737, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 76033741, new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        int i3 = ColorUtilsCompanion + 67;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(facialBiometricsInteractorImpl, th);
        int i4 = ColorUtilsCompanion + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(facialBiometricsInteractorImpl, facialBiometricsResult);
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ FacialBiometricsResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsResult facialBiometricsResultWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = ColorUtilsCompanion + 101;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsResultWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ FacialBiometricsResult FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsResult facialBiometricsResultICustomTabsCallback = ICustomTabsCallback(function1, obj);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        int i5 = WakelockPlusApi + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return facialBiometricsResultICustomTabsCallback;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(AtomicInteger atomicInteger, int i, FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, long j, Throwable th) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Publisher publisherFlutterError = FlutterError(atomicInteger, i, facialBiometricsInteractorImpl, j, th);
        int i5 = WakelockPlusApi + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return publisherFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(facialBiometricsInteractorImpl);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(facialBiometricsInteractorImpl);
        int i4 = WakelockPlusApi + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(facialBiometricsInteractorImpl, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(facialBiometricsInteractorImpl, th);
        int i3 = WakelockPlusApi + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Publisher FlutterError(int i, FacialBiometricsInteractorImpl facialBiometricsInteractorImpl, long j, Flowable flowable) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 23;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return ColorUtils(i, facialBiometricsInteractorImpl, j, flowable);
        }
        ColorUtils(i, facialBiometricsInteractorImpl, j, flowable);
        throw null;
    }
}
