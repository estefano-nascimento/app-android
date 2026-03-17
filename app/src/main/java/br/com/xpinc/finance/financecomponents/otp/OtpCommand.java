package br.com.xpinc.finance.financecomponents.otp;

import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.financecomponenents.otp.OtpState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00148WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00148WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/otp/OtpCommand;", "Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;)V", "Lkotlin/Function0;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function0;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lkotlin/Lazy;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "WakelockPlusApi", "WakelockPlusApiCodec", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpCommand implements IOtpCommand {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IRxOtpStopWatch ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    @Inject
    public OtpCommand(IReporter iReporter, SchedulerFacade schedulerFacade, IRxOtpStopWatch iRxOtpStopWatch) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iRxOtpStopWatch, "");
        this.IsEnabledMessageCompanion = iReporter;
        this.IsEnabledMessage = schedulerFacade;
        this.ColorUtils = iRxOtpStopWatch;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.otp.OtpCommand$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = OtpCommand.FlutterError();
                int i4 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 73 / 0;
                }
                return singleLiveEventFlutterError;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.otp.OtpCommand$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SingleLiveEvent singleLiveEventIsEnabledMessage;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    singleLiveEventIsEnabledMessage = OtpCommand.IsEnabledMessage();
                    int i3 = 22 / 0;
                } else {
                    singleLiveEventIsEnabledMessage = OtpCommand.IsEnabledMessage();
                }
                int i4 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventIsEnabledMessage;
                }
                throw null;
            }
        });
        this.ToggleMessage = new CompositeDisposable();
    }

    private static final SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.otp.IOtpCommand
    public final SingleLiveEvent<Unit> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.FlutterError.getValue();
        int i4 = ToggleMessage + 19;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    @Override // br.com.xpinc.finance.financecomponents.otp.IOtpCommand
    public final SingleLiveEvent<Long> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Long> singleLiveEvent = (SingleLiveEvent) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessage + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return singleLiveEvent;
    }

    private static final Unit FlutterError(OtpCommand otpCommand, Function0 function0, OtpState otpState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otpCommand, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(otpState, "");
        if (otpState instanceof OtpState.StopwatchPlaceholder) {
            int i2 = ToggleMessage + 65;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            otpCommand.WakelockPlusApiCodec().postValue(Long.valueOf(((OtpState.StopwatchPlaceholder) otpState).ColorUtils()));
        } else {
            if (!(otpState instanceof OtpState.TakeAction)) {
                throw new NoWhenBranchMatchedException();
            }
            function0.invoke();
            int i4 = ToggleMessage + 121;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 5;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.finance.financecomponents.otp.IOtpCommand
    public final void IsEnabledMessage(final Function0<Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.ColorUtils.IsEnabledMessage(), this.IsEnabledMessage), new OtpCommand$execute$1(this.IsEnabledMessageCompanion), new Function1() { // from class: br.com.xpinc.finance.financecomponents.otp.OtpCommand$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OtpCommand otpCommand = this.ColorUtils;
                if (i4 == 0) {
                    return OtpCommand.IsEnabledMessageCompanion(otpCommand, p0, (OtpState) obj);
                }
                Unit unitIsEnabledMessageCompanion = OtpCommand.IsEnabledMessageCompanion(otpCommand, p0, (OtpState) obj);
                int i5 = 62 / 0;
                return unitIsEnabledMessageCompanion;
            }
        }), this.ToggleMessage);
        int i2 = ToggleMessageCompanion + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(OtpCommand otpCommand, Function0 function0, OtpState otpState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(otpCommand, function0, otpState);
        int i4 = ToggleMessageCompanion + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
