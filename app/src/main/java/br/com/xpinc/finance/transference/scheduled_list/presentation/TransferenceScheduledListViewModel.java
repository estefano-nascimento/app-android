package br.com.xpinc.finance.transference.scheduled_list.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.transference.scheduled_list.domain.interactor.ITransferenceScheduledListInteractor;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListIntent;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ%\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00132\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020!0 8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b\u001d\u0010#R!\u0010)\u001a\b\u0012\u0004\u0012\u00020%0$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010(R!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b*\u0010(R!\u0010'\u001a\b\u0012\u0004\u0012\u00020+0$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b&\u0010(R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130$8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010("}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/ITransferenceScheduledListUIModel;", "p3", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/scheduled_list/presentation/ITransferenceScheduledListUIModel;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent;", "FlutterError", "(Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListIntent;)V", "ArtificialStackFrames", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "", "", "(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;Ljava/util/List;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/ITransferenceScheduledListUIModel;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "ToggleMessage", "Messages_gKt", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCompanion", "WakelockPlusApi", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceScheduledListViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ITransferenceScheduledListInteractor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ITransferenceScheduledListUIModel ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = (~(i7 | i4)) | (~(i7 | i8));
        int i10 = ~i4;
        int i11 = (~(i2 | i10 | i5)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i4 + i5 + i6 + ((-1228711472) * i) + ((-141981132) * i3);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i4) - 2072313856) + (1118068377 * i5) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i6) + ((-287309824) * i) + ((-1573388288) * i3) + ((-2138374144) * i14);
        int i16 = ((i4 * (-646461497)) - 273503129) + (i5 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i6 * (-646461009)) + (i * 1623110960) + (i3 * (-2035004020)) + (i14 * 33882112);
        int i17 = i15 + (i16 * i16 * (-1051394048));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public TransferenceScheduledListViewModel(SchedulerFacade schedulerFacade, ITransferenceScheduledListInteractor iTransferenceScheduledListInteractor, IReporter iReporter, ITransferenceScheduledListUIModel iTransferenceScheduledListUIModel) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iTransferenceScheduledListInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iTransferenceScheduledListUIModel, "");
        this.ColorUtilsCompanion = schedulerFacade;
        this.FlutterError = iTransferenceScheduledListInteractor;
        this.IsEnabledMessage = iReporter;
        this.ColorUtils = iTransferenceScheduledListUIModel;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtils = TransferenceScheduledListViewModel.ColorUtils();
                int i4 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 34 / 0;
                }
                return mutableLiveDataColorUtils;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 37;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = TransferenceScheduledListViewModel.FlutterError();
                int i4 = FlutterError + 29;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventFlutterError;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 91;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtilsCompanion = TransferenceScheduledListViewModel.ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventColorUtilsCompanion;
                }
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessage = TransferenceScheduledListViewModel.IsEnabledMessage();
                int i4 = IsEnabledMessageCompanion + 117;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 29;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int iColorUtils = WebSocketReader.ColorUtils();
                int iColorUtils2 = WebSocketReader.ColorUtils();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) TransferenceScheduledListViewModel.ColorUtilsCompanion(WebSocketReader.ColorUtils(), iColorUtils, WebSocketReader.ColorUtils(), -659139895, 659139898, iColorUtils2, new Object[0]);
                int i4 = FlutterError + 77;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 22 / 0;
                }
                return singleLiveEvent;
            }
        });
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = (TransferenceScheduledListViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData mutableLiveData = (MutableLiveData) transferenceScheduledListViewModel.IsEnabledMessageCompanion.getValue();
        int i3 = Messages_gKt + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 93 / 0;
        }
        return mutableLiveData;
    }

    private static final MutableLiveData WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    private static final SingleLiveEvent _BOUNDARY() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<FutureWithdrawalVO> Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent WakelockPlusApiCodec() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<Withdrawal> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ToggleMessage.getValue();
        }
        int i3 = 67 / 0;
        return (SingleLiveEvent) this.ToggleMessage.getValue();
    }

    private static final SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<SomaAlertVO> ToggleMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.Messages_gKt.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Withdrawal> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) this.WakelockPlusApi.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = (TransferenceScheduledListViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        transferenceScheduledListViewModel.ArtificialStackFrames();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError(TransferenceScheduledListIntent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        if (p0 instanceof TransferenceScheduledListIntent.CancelClicked) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                WakelockPlusApiCompanion().setValue(((TransferenceScheduledListIntent.CancelClicked) p0).ColorUtilsCompanion());
                return;
            } else {
                WakelockPlusApiCompanion().setValue(((TransferenceScheduledListIntent.CancelClicked) p0).ColorUtilsCompanion());
                obj.hashCode();
                throw null;
            }
        }
        if (!(p0 instanceof TransferenceScheduledListIntent.RetryClicked)) {
            if (!(p0 instanceof TransferenceScheduledListIntent.RequestWithdrawalCancellation)) {
                throw new NoWhenBranchMatchedException();
            }
            TransferenceScheduledListIntent.RequestWithdrawalCancellation requestWithdrawalCancellation = (TransferenceScheduledListIntent.RequestWithdrawalCancellation) p0;
            FlutterError(requestWithdrawalCancellation.FlutterError(), requestWithdrawalCancellation.IsEnabledMessageCompanion());
            return;
        }
        int i3 = Messages_gKt + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            ArtificialStackFrames();
        } else {
            ArtificialStackFrames();
            throw null;
        }
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(this.FlutterError.IsEnabledMessageCompanion(), this.ColorUtilsCompanion), (MutableLiveData<ScreenState>) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -764034945, 764034946, WebSocketReader.ColorUtils(), new Object[]{this})), new TransferenceScheduledListViewModel$getWithdrawalScheduleList$2(this.IsEnabledMessage), new TransferenceScheduledListViewModel$getWithdrawalScheduleList$1(Messages_gKt())), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(TransferenceScheduledListViewModel transferenceScheduledListViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListViewModel, "");
        ((MutableLiveData) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -764034945, 764034946, WebSocketReader.ColorUtils(), new Object[]{transferenceScheduledListViewModel})).setValue(ScreenState.FlutterError);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(TransferenceScheduledListViewModel transferenceScheduledListViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListViewModel, "");
        ((MutableLiveData) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -764034945, 764034946, WebSocketReader.ColorUtils(), new Object[]{transferenceScheduledListViewModel})).setValue(ScreenState.ColorUtilsCompanion);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    private static final Unit ColorUtils(TransferenceScheduledListViewModel transferenceScheduledListViewModel, Withdrawal withdrawal, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceScheduledListViewModel, "");
        Intrinsics.checkNotNullParameter(withdrawal, "");
        SingleLiveEvent<SomaAlertVO> singleLiveEventToggleMessage = transferenceScheduledListViewModel.ToggleMessage();
        ITransferenceScheduledListUIModel iTransferenceScheduledListUIModel = transferenceScheduledListViewModel.ColorUtils;
        Intrinsics.checkNotNull(bool);
        singleLiveEventToggleMessage.setValue(iTransferenceScheduledListUIModel.IsEnabledMessageCompanion(bool.booleanValue()));
        if (bool.booleanValue()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            transferenceScheduledListViewModel.WakelockPlusApi().setValue(withdrawal);
            int i6 = Messages_gKt + 111;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void FlutterError(final Withdrawal p0, List<String> p1) {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.FlutterError.ColorUtilsCompanion(p0.getWithdrawalCode(), p1), this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TransferenceScheduledListViewModel.IsEnabledMessage(this.FlutterError);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = TransferenceScheduledListViewModel.IsEnabledMessage(this.FlutterError);
                int i4 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single singleDoAfterTerminate = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TransferenceScheduledListViewModel.ColorUtils(function1, obj);
                int i5 = FlutterError + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TransferenceScheduledListViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                if (i4 != 0) {
                    int i5 = 81 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) TransferenceScheduledListViewModel.ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1515318468, -1515318466, WebSocketReader.ColorUtils(), new Object[]{this.ColorUtils, (Throwable) obj});
                int i4 = FlutterError + 109;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) TransferenceScheduledListViewModel.ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1450296947, 1450296951, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage, p0, (Boolean) obj});
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
    }

    private static final Unit IsEnabledMessage(TransferenceScheduledListViewModel transferenceScheduledListViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(transferenceScheduledListViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            transferenceScheduledListViewModel.IsEnabledMessage.FlutterError(th);
            transferenceScheduledListViewModel.ToggleMessage().setValue(transferenceScheduledListViewModel.ColorUtils.IsEnabledMessageCompanion(th));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(transferenceScheduledListViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        transferenceScheduledListViewModel.IsEnabledMessage.FlutterError(th);
        transferenceScheduledListViewModel.ToggleMessage().setValue(transferenceScheduledListViewModel.ColorUtils.IsEnabledMessageCompanion(th));
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = (TransferenceScheduledListViewModel) objArr[0];
        Withdrawal withdrawal = (Withdrawal) objArr[1];
        Boolean bool = (Boolean) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(transferenceScheduledListViewModel, withdrawal, bool);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(transferenceScheduledListViewModel, withdrawal, bool);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
        }
        return unitColorUtils;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = (TransferenceScheduledListViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferenceScheduledListViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return unitIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 254668928, -254668928, WebSocketReader.ColorUtils(), new Object[]{this});
    }

    public final MutableLiveData<ScreenState> ToggleMessageCompanion() {
        return (MutableLiveData) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -764034945, 764034946, WebSocketReader.ColorUtils(), new Object[]{this});
    }

    public static /* synthetic */ Unit FlutterError(TransferenceScheduledListViewModel transferenceScheduledListViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1515318468, -1515318466, WebSocketReader.ColorUtils(), new Object[]{transferenceScheduledListViewModel, th});
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2();
            throw null;
        }
        MutableLiveData mutableLiveDataWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i3 = Messages_gKt + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TransferenceScheduledListViewModel transferenceScheduledListViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(transferenceScheduledListViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtils(TransferenceScheduledListViewModel transferenceScheduledListViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(transferenceScheduledListViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        return (SingleLiveEvent) ColorUtilsCompanion(WebSocketReader.ColorUtils(), iColorUtils, WebSocketReader.ColorUtils(), -659139895, 659139898, iColorUtils2, new Object[0]);
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent_BOUNDARY = _BOUNDARY();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent_BOUNDARY;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i4 = Messages_gKt + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
        return singleLiveEventWakelockPlusApiCodec;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            throw null;
        }
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i3 = Messages_gKt + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TransferenceScheduledListViewModel transferenceScheduledListViewModel, Withdrawal withdrawal, Boolean bool) {
        return (Unit) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1450296947, 1450296951, WebSocketReader.ColorUtils(), new Object[]{transferenceScheduledListViewModel, withdrawal, bool});
    }
}
