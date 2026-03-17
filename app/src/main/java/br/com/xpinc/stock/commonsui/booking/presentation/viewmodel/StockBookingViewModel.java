package br.com.xpinc.stock.commonsui.booking.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor;
import br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingState;
import br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingUIModel;
import br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingUIModelKt;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.Booking;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u0013J\r\u0010 \u001a\u00020\u0011¢\u0006\u0004\b \u0010\u0013J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0016\u0010\u001f\u001a\u00020\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010%\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010&R\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\u001c\u001a\u00020\u000b8\u0007¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b)\u0010,R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020/0.8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b \u00100R\u0016\u0010\u001a\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u00102R\u0016\u0010\"\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u00102R*\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000204*\b\u0012\u0004\u0012\u0002040.0.038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u00109\u001a\u0004\b%\u0010:"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/viewmodel/StockBookingViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractor;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p4", "", "p5", "Lio/reactivex/subjects/BehaviorSubject;", "p6", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;ILio/reactivex/subjects/BehaviorSubject;)V", "", "onStart", "()V", "onResume", "onPause", "onCleared", "onStop", "WakelockPlusApiCodec", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "(Lio/reactivex/Scheduler;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "", "ToggleMessage", "()Z", "Lio/reactivex/Scheduler;", "FlutterError", "Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractor;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "I", "()I", "Lio/reactivex/subjects/BehaviorSubject;", "", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "Ljava/util/List;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/subjects/PublishSubject;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBookingViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<StockBookingState> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public List<StockBookingUIModel> ToggleMessageCompanion;
    private CompositeDisposable Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final StockBookingInteractor FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private CompositeDisposable ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final BehaviorSubject<Integer> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final PublishSubject<List<Booking>> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    @Inject
    public StockBookingViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, StockBookingInteractor stockBookingInteractor, IReporter iReporter, XpIncBrandsRepository xpIncBrandsRepository, int i, BehaviorSubject<Integer> behaviorSubject) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(stockBookingInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.FlutterError = stockBookingInteractor;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtils = xpIncBrandsRepository;
        this.WakelockPlusApiCompanion = i;
        this.WakelockPlusApi = behaviorSubject;
        this.ToggleMessageCompanion = CollectionsKt.emptyList();
        this.Messages_gKt = new CompositeDisposable();
        this.ToggleMessage = new CompositeDisposable();
        PublishSubject<List<Booking>> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.WakelockPlusApiCodec = publishSubjectIsEnabledMessage;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        stockBookingViewModel.ToggleMessageCompanion();
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        super.onPause();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            stockBookingViewModel.getCompositeDisposable().ColorUtilsCompanion();
            stockBookingViewModel.ToggleMessage.ColorUtilsCompanion();
            super.onCleared();
            return null;
        }
        stockBookingViewModel.getCompositeDisposable().ColorUtilsCompanion();
        stockBookingViewModel.ToggleMessage.ColorUtilsCompanion();
        super.onCleared();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStop() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            super.onStop();
            WakelockPlusApiCodec();
            this.Messages_gKt.ColorUtilsCompanion();
            int i3 = 51 / 0;
            return;
        }
        super.onStop();
        WakelockPlusApiCodec();
        this.Messages_gKt.ColorUtilsCompanion();
    }

    private void WakelockPlusApiCodec() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ToggleMessage;
        Completable completableObserveOn = this.FlutterError.Messages_gKt().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        Action action = new Action() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.ColorUtilsCompanion();
                int i5 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockBookingViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 6 / 0;
                }
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockBookingViewModel.WakelockPlusApiCodec(function1, obj);
                    int i4 = 26 / 0;
                } else {
                    StockBookingViewModel.WakelockPlusApiCodec(function1, obj);
                }
                int i5 = FlutterError + 73;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
    }

    private static final Unit WakelockPlusApiCodec(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        IReporter iReporter = stockBookingViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        WakelockPlusApi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r3.FlutterError.IsEnabledMessageCompanion() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r3.FlutterError.IsEnabledMessageCompanion() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        WakelockPlusApiCompanion();
        ColorUtilsCompanion(r3.IsEnabledMessage);
        r1 = br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.WakelockPlusApiCodec + 35;
        br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ToggleMessageCompanion() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1e
            r3.Messages_gKt()
            br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor r1 = r3.FlutterError
            boolean r1 = r1.IsEnabledMessageCompanion()
            r2 = 79
            int r2 = r2 / 0
            if (r1 == 0) goto L3b
            goto L29
        L1e:
            r3.Messages_gKt()
            br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor r1 = r3.FlutterError
            boolean r1 = r1.IsEnabledMessageCompanion()
            if (r1 == 0) goto L3b
        L29:
            r3.WakelockPlusApiCompanion()
            io.reactivex.Scheduler r1 = r3.IsEnabledMessage
            r3.ColorUtilsCompanion(r1)
            int r1 = br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.WakelockPlusApiCodec
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            return
        L3b:
            r3.WakelockPlusApi()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel.ToggleMessageCompanion():void");
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        this.Messages_gKt.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        Observable<StockExchangeConnectionState> observableColorUtils = this.FlutterError.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda21
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockBookingViewModel.IsEnabledMessageCompanion(this.ColorUtils, (StockExchangeConnectionState) obj);
                int i5 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super StockExchangeConnectionState> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.ToggleMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda23
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.FlutterError, (Throwable) obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 755843237, -755843233, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                    int i4 = 85 / 0;
                } else {
                    unit = (Unit) StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.FlutterError, (Throwable) obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 755843237, -755843233, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                }
                int i5 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableColorUtils.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 78 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
            boolean z = stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTED;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (!(stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTED)) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            stockBookingViewModel.getCompositeDisposable().ColorUtilsCompanion();
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ToggleMessageCompanion(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
        }
        IReporter iReporter = stockBookingViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        return Unit.INSTANCE;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.FlutterError.IsEnabledMessage().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda25
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = StockBookingViewModel.ColorUtilsCompanion(this.ColorUtils);
                    int i4 = 13 / 0;
                } else {
                    unitColorUtilsCompanion = StockBookingViewModel.ColorUtilsCompanion(this.ColorUtils);
                }
                int i5 = IsEnabledMessage + 77;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<ConnectionResult> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda26
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda27
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.FlutterError, (ConnectionResult) obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1742602966, 1742602966, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                int i5 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockBookingViewModel.FlutterError(function12, obj);
                    throw null;
                }
                StockBookingViewModel.FlutterError(function12, obj);
                int i4 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Unit unit = (Unit) StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.ColorUtilsCompanion, (Throwable) obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1911647795, 1911647803, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                int i4 = IsEnabledMessage + 105;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function13, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -294570737, 294570749, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                } else {
                    StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function13, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -294570737, 294570749, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                    int i4 = 58 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockBookingViewModel stockBookingViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Loading.INSTANCE);
            int i4 = WakelockPlusApiCodec + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 74 / 0;
        }
        return unit;
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final Unit IsEnabledMessageCompanion(StockBookingViewModel stockBookingViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
            connectionResult.getConnected();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (!connectionResult.getConnected() && stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            int i4 = WakelockPlusApiCodec + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
        }
        IReporter iReporter = stockBookingViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        return Unit.INSTANCE;
    }

    private void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable observableObserveOn = Observable.combineLatest(this.WakelockPlusApiCodec, this.WakelockPlusApi, new BiFunction() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessageCompanion = StockBookingViewModel.IsEnabledMessageCompanion((List) obj, (Integer) obj2);
                int i5 = IsEnabledMessage + 17;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return listIsEnabledMessageCompanion;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockBookingViewModel.IsEnabledMessageCompanion(this.ColorUtils, (List) obj);
                int i5 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockBookingViewModel.ToggleMessageCompanion(function1, obj);
                    throw null;
                }
                StockBookingViewModel.ToggleMessageCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 103;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockBookingViewModel.FlutterError(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.ColorUtils(function12, obj);
                int i5 = IsEnabledMessageCompanion + 87;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 59 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
    }

    private static final List ColorUtilsCompanion(List list, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(num, "");
            CollectionsKt.take(list, num.intValue());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(num, "");
        List listTake = CollectionsKt.take(list, num.intValue());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return listTake;
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        Intrinsics.checkNotNull(list);
        if (true ^ list.isEmpty()) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            int i2 = WakelockPlusApiCodec + 7;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            while (it.hasNext()) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
                WakelockPlusApiCodec = i4 % 128;
                if (i4 % 2 == 0) {
                    arrayList.add(StockBookingUIModelKt.IsEnabledMessage((Booking) it.next()));
                    int i5 = 14 / 0;
                } else {
                    arrayList.add(StockBookingUIModelKt.IsEnabledMessage((Booking) it.next()));
                }
            }
            ArrayList arrayList2 = arrayList;
            stockBookingViewModel.ToggleMessageCompanion = arrayList2;
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(new StockBookingState.Success(arrayList2));
        } else {
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessage(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
            stockBookingViewModel.ToggleMessageCompanion.isEmpty();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            int i3 = WakelockPlusApiCodec + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 != 0) {
                stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
                obj.hashCode();
                throw null;
            }
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
        }
        IReporter iReporter = stockBookingViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        return Unit.INSTANCE;
    }

    private void ColorUtilsCompanion(final Scheduler p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<Booking>> singleObserveOn = this.FlutterError.ColorUtilsCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel stockBookingViewModel = this.ColorUtils;
                if (i4 == 0) {
                    return StockBookingViewModel.FlutterError(stockBookingViewModel);
                }
                StockBookingViewModel.FlutterError(stockBookingViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<List<Booking>> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockBookingViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, p0, (List) obj);
                int i5 = ColorUtils + 113;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        Consumer<? super List<Booking>> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function12, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1942409842, -1942409835, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                } else {
                    StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function12, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1942409842, -1942409835, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                    int i4 = 30 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.FlutterError, (Throwable) obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 563729641, -563729640, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda19
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockBookingViewModel.WakelockPlusApiCompanion(function13, obj);
                int i5 = ColorUtils + 103;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StockBookingViewModel stockBookingViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Loading.INSTANCE);
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 20 / 0;
        }
    }

    private static final Unit ColorUtils(StockBookingViewModel stockBookingViewModel, Scheduler scheduler, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
            Intrinsics.checkNotNullParameter(scheduler, "");
            stockBookingViewModel.WakelockPlusApiCodec.onNext(list);
            stockBookingViewModel.IsEnabledMessage(scheduler);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        stockBookingViewModel.WakelockPlusApiCodec.onNext(list);
        stockBookingViewModel.IsEnabledMessage(scheduler);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCodec = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit ArtificialStackFrames(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        if (stockBookingViewModel.ToggleMessageCompanion.isEmpty()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
                throw null;
            }
            stockBookingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(StockBookingState.Empty.INSTANCE);
        }
        IReporter iReporter = stockBookingViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private void IsEnabledMessage(Scheduler p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessage.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.ToggleMessage;
        Flowable<List<Booking>> flowableThrottleLast = this.FlutterError.ToggleMessageCompanion().subscribeOn(p0).observeOn(this.ColorUtilsCompanion).throttleLast(500L, TimeUnit.MILLISECONDS, p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.IsEnabledMessageCompanion, (List) obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1997012335, -1997012326, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                int i4 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 52 / 0;
                }
                return unit;
            }
        };
        Consumer<? super List<Booking>> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 307675001, -307674996, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                    obj2.hashCode();
                    throw null;
                }
                StockBookingViewModel.ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 307675001, -307674996, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                int i4 = IsEnabledMessage + 55;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitMessages_gKt = StockBookingViewModel.Messages_gKt(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 61;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitMessages_gKt;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableThrottleLast.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockBookingViewModel.IsEnabledMessageCompanion(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                StockBookingViewModel.IsEnabledMessageCompanion(function12, obj);
                int i4 = IsEnabledMessage + 95;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockBookingViewModel stockBookingViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
            stockBookingViewModel.WakelockPlusApiCodec.onNext(list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        stockBookingViewModel.WakelockPlusApiCodec.onNext(list);
        int i3 = 76 / 0;
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 34 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanion(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
            IReporter iReporter = stockBookingViewModel.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockBookingViewModel, "");
        IReporter iReporter2 = stockBookingViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.FlutterError();
        } else {
            this.FlutterError.FlutterError();
            int i3 = 9 / 0;
        }
    }

    public final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i5));
        int i11 = ~(i9 | i4);
        int i12 = i10 | i11;
        int i13 = ~i5;
        int i14 = i11 | (~(i13 | i4));
        int i15 = (~(i6 | i7 | i13)) | (~(i13 | i9 | i4));
        int i16 = i5 + i4 + i + ((-1369571145) * i3) + ((-720088171) * i2);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i5) - 252706816) + ((-260227018) * i4) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i) + (565182464 * i3) + (1611661312 * i2) + ((-409206784) * i17);
        int i19 = ((i5 * (-1931095572)) - 2087550970) + (i4 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i * (-1931095207)) + (i3 * (-789048161)) + (i2 * 356376013) + (i17 * 423362560);
        switch (i18 + (i19 * i19 * (-1901854720))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ColorUtils(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return WakelockPlusApiCompanion(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return ArtificialStackFrames(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            default:
                StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
                ConnectionResult connectionResult = (ConnectionResult) objArr[1];
                int i20 = 2 % 2;
                int i21 = WakelockPlusApiCodec + 79;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i21 % 128;
                int i22 = i21 % 2;
                Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockBookingViewModel, connectionResult);
                int i23 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
                WakelockPlusApiCodec = i23 % 128;
                int i24 = i23 % 2;
                return unitIsEnabledMessageCompanion;
        }
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ICustomTabsCallbackDefault(function1, obj);
        if (i3 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockBookingViewModel, list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        Unit unit = (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, th}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -796743971, 796743974, iFlutterError);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy(function1, obj);
        if (i3 != 0) {
            return null;
        }
        int i4 = 46 / 0;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        if (i3 == 0) {
            return null;
        }
        int i4 = 0 / 0;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(stockBookingViewModel, th);
        int i4 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(stockBookingViewModel, th);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return unitArtificialStackFrames;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1797001600, -1797001598, iFlutterError);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 487740523, -487740510, iFlutterError);
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 77;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.WakelockPlusApiCompanion;
        int i6 = i2 + 67;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 34 / 0;
        }
        return i5;
    }

    public final MutableLiveData<StockBookingState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 63;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<StockBookingState> mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i2 + 29;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 2031750449, -2031750438, iFlutterError);
    }

    private static final Unit WakelockPlusApi(StockBookingViewModel stockBookingViewModel, Throwable th) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, th}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -796743971, 796743974, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    private static final Unit FlutterError(StockBookingViewModel stockBookingViewModel, List list) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, list}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1745859865, -1745859859, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    private static final Unit ColorUtils(StockBookingViewModel stockBookingViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, stockExchangeConnectionState}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1299240843, -1299240833, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(List list, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(list, num);
        }
        ColorUtilsCompanion(list, num);
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockBookingViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit FlutterError(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockBookingViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(function1, obj);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        int i4 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -294570737, 294570749, iFlutterError);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBookingViewModel stockBookingViewModel, Scheduler scheduler, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockBookingViewModel, scheduler, list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 2031750449, -2031750438, iFlutterError);
        int i4 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBookingViewModel stockBookingViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        Unit unit = (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, list}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1745859865, -1745859859, iFlutterError);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 307675001, -307674996, iFlutterError);
    }

    public static /* synthetic */ Unit ColorUtils(StockBookingViewModel stockBookingViewModel, List list) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, list}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1997012335, -1997012326, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{function1, obj}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1942409842, -1942409835, iFlutterError);
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback(function1, obj);
        int i4 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBookingViewModel stockBookingViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
            throw null;
        }
        int iFlutterError2 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        Unit unit = (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, stockExchangeConnectionState}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1299240843, -1299240833, iFlutterError2);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockBookingViewModel stockBookingViewModel, Throwable th) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, th}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1911647795, 1911647803, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ Unit FlutterError(StockBookingViewModel stockBookingViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockBookingViewModel);
        int i4 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockBookingViewModel stockBookingViewModel, ConnectionResult connectionResult) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, connectionResult}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1742602966, 1742602966, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBookingViewModel stockBookingViewModel, Throwable th) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, th}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 563729641, -563729640, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        _CREATION(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBookingViewModel stockBookingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(stockBookingViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBookingViewModel stockBookingViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockBookingViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockBookingViewModel stockBookingViewModel, Throwable th) {
        return (Unit) ColorUtils(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockBookingViewModel, th}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 755843237, -755843233, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStub(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
    }
}
