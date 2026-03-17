package br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel;

import android.app.Application;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor;
import br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState;
import br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicUIModel;
import br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicUIModelKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.ktor.client.request.BuildersKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010 \u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0017\u0010\u0015\u001a\u00020\u000b8\u0007¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b\u001b\u0010#R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u001e\u0010'\u001a\f\u0012\b\u0012\u0006*\u00020&0&0%8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010!\u001a\b\u0012\u0004\u0012\u00020*0)8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010-R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020/0.8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u00100"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/viewmodel/StockCharacteristicViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Landroid/app/Application;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "", "p5", "Lio/reactivex/subjects/BehaviorSubject;", "p6", "<init>", "(Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroid/app/Application;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;ILio/reactivex/subjects/BehaviorSubject;)V", "", "onCreate", "()V", "FlutterError", "ToggleMessage", "onResume", "onPause", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;", "ColorUtils", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Landroid/app/Application;", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "WakelockPlusApiCompanion", "I", "()I", "Lio/reactivex/subjects/BehaviorSubject;", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "WakelockPlusApi", "Lio/reactivex/subjects/PublishSubject;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState;", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockCharacteristicViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<StockCharacteristicUIModel> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockCharacteristicInteractor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BehaviorSubject<Integer> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Application ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<StockCharacteristicState> WakelockPlusApiCompanion;
    private final PublishSubject<Quote> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i6);
        int i11 = ~i6;
        int i12 = i11 | i;
        int i13 = ~(i5 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i + i6 + i4 + ((-573665793) * i2) + ((-1595597844) * i3);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i) + 959184896 + (1033409659 * i6) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i4) + (1316749312 * i2) + (833617920 * i3) + (497221632 * i18);
        int i20 = ((i * 2143800573) - 1595758) + (i6 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i4 * 2143800411) + (i2 * 1405922725) + (i3 * (-1943733020)) + (i18 * 1827733504);
        switch (i19 + (i20 * i20 * (-911933440))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public StockCharacteristicViewModel(StockCharacteristicInteractor stockCharacteristicInteractor, IReporter iReporter, Application application, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, int i, BehaviorSubject<Integer> behaviorSubject) {
        Intrinsics.checkNotNullParameter(stockCharacteristicInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        this.ColorUtils = stockCharacteristicInteractor;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtilsCompanion = application;
        this.IsEnabledMessage = scheduler;
        this.FlutterError = scheduler2;
        this.ToggleMessage = i;
        this.Messages_gKt = behaviorSubject;
        PublishSubject<Quote> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.WakelockPlusApi = publishSubjectIsEnabledMessage;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.ToggleMessageCompanion = CollectionsKt.emptyList();
    }

    private static final List IsEnabledMessage(StockCharacteristicViewModel stockCharacteristicViewModel, Quote quote, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockCharacteristicViewModel, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Intrinsics.checkNotNullParameter(num, "");
        List listTake = CollectionsKt.take(StockCharacteristicUIModelKt.IsEnabledMessageCompanion(quote, stockCharacteristicViewModel.ColorUtilsCompanion), num.intValue());
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return listTake;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(StockCharacteristicViewModel stockCharacteristicViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockCharacteristicViewModel, "");
        stockCharacteristicViewModel.ToggleMessageCompanion = list;
        stockCharacteristicViewModel.WakelockPlusApiCompanion.postValue(new StockCharacteristicState.Success(list));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel r4, java.lang.Throwable r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.util.List<br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicUIModel> r1 = r4.ToggleMessageCompanion
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L28
            int r2 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 107
            int r3 = r2 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L20
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L38
            goto L28
        L20:
            r1.isEmpty()
            r4 = 0
            r4.hashCode()
            throw r4
        L28:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState> r1 = r4.WakelockPlusApiCompanion
            br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState$Empty r2 = br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState.Empty.INSTANCE
            r1.postValue(r2)
            int r1 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
        L38:
            br.com.xpinc.mobile.commons.reporter.IReporter r4 = r4.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r4.FlutterError(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r5 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 77
            int r1 = r5 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.ColorUtilsCompanion(br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel, java.lang.Throwable):kotlin.Unit");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable observableObserveOn = Observable.combineLatest(this.WakelockPlusApi, this.Messages_gKt, new BiFunction() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (List) StockCharacteristicViewModel.ColorUtilsCompanion(new Object[]{this.IsEnabledMessage, (Quote) obj, (Integer) obj2}, -1789366716, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 1789366720);
                }
                Object[] objArr = {this.IsEnabledMessage, (Quote) obj, (Integer) obj2};
                int i4 = 97 / 0;
                return (List) StockCharacteristicViewModel.ColorUtilsCompanion(objArr, -1789366716, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 1789366720);
            }
        }).subscribeOn(this.FlutterError).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockCharacteristicViewModel.FlutterError(this.IsEnabledMessageCompanion, (List) obj);
                int i5 = FlutterError + 53;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockCharacteristicViewModel.ColorUtilsCompanion(new Object[]{function1, obj}, 967940184, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -967940184);
                    throw null;
                }
                StockCharacteristicViewModel.ColorUtilsCompanion(new Object[]{function1, obj}, 967940184, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -967940184);
                int i4 = IsEnabledMessage + 101;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = StockCharacteristicViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                    int i4 = 30 / 0;
                } else {
                    unitIsEnabledMessage = StockCharacteristicViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                }
                int i5 = FlutterError + 73;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockCharacteristicViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = ColorUtilsCompanion + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        FlutterError();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<Quote> observableObserveOn = this.ColorUtils.IsEnabledMessage().subscribeOn(this.FlutterError).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) StockCharacteristicViewModel.ColorUtilsCompanion(new Object[]{this.ColorUtils, (Quote) obj}, -867860720, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 867860726);
                int i4 = FlutterError + 49;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        Consumer<? super Quote> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockCharacteristicViewModel.IsEnabledMessage(function1, obj);
                if (i4 == 0) {
                    int i5 = 19 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessageCompanion = StockCharacteristicViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                    int i4 = 95 / 0;
                } else {
                    unitIsEnabledMessageCompanion = StockCharacteristicViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                }
                int i5 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockCharacteristicViewModel.ColorUtilsCompanion(function12, obj);
                int i5 = ColorUtilsCompanion + 23;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 36 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit ColorUtils(StockCharacteristicViewModel stockCharacteristicViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockCharacteristicViewModel, "");
        stockCharacteristicViewModel.WakelockPlusApi.onNext(quote);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockCharacteristicViewModel stockCharacteristicViewModel = (StockCharacteristicViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockCharacteristicViewModel, "");
            IReporter iReporter = stockCharacteristicViewModel.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            stockCharacteristicViewModel.FlutterError();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockCharacteristicViewModel, "");
        IReporter iReporter2 = stockCharacteristicViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        stockCharacteristicViewModel.FlutterError();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private void ToggleMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Quote> singleSubscribeOn = this.ColorUtils.ColorUtils().observeOn(this.IsEnabledMessage).subscribeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockCharacteristicViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Quote) obj);
                int i5 = FlutterError + 101;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super Quote> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockCharacteristicViewModel.WakelockPlusApiCompanion(function1, obj);
                    int i4 = 48 / 0;
                } else {
                    StockCharacteristicViewModel.WakelockPlusApiCompanion(function1, obj);
                }
                int i5 = IsEnabledMessage + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockCharacteristicViewModel stockCharacteristicViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return StockCharacteristicViewModel.FlutterError(stockCharacteristicViewModel, th);
                }
                StockCharacteristicViewModel.FlutterError(stockCharacteristicViewModel, th);
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockCharacteristicViewModel.FlutterError(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(StockCharacteristicViewModel stockCharacteristicViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockCharacteristicViewModel, "");
        stockCharacteristicViewModel.WakelockPlusApi.onNext(quote);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ToggleMessage(br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel r4, java.lang.Throwable r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.util.List<br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicUIModel> r1 = r4.ToggleMessageCompanion
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L30
            int r2 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 115
            int r3 = r2 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L2b
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L30
            goto L40
        L2b:
            r1.isEmpty()
            r4 = 0
            throw r4
        L30:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState> r1 = r4.WakelockPlusApiCompanion
            br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState$Empty r2 = br.com.xpinc.stock.commonsui.characteristic.presentation.model.StockCharacteristicState.Empty.INSTANCE
            r1.postValue(r2)
            int r1 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
        L40:
            br.com.xpinc.mobile.commons.reporter.IReporter r4 = r4.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r4.FlutterError(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r5 = br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 21
            int r1 = r5 % 128
            br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel.ToggleMessage(br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel, java.lang.Throwable):kotlin.Unit");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(new Object[]{this}, 1813478150, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1813478149);
            ToggleMessage();
            int i3 = WakelockPlusApiCompanioncodec2 + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ColorUtilsCompanion(new Object[]{this}, 1813478150, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1813478149);
        ToggleMessage();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        if (i3 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockCharacteristicViewModel stockCharacteristicViewModel = (StockCharacteristicViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            stockCharacteristicViewModel.ColorUtils.IsEnabledMessageCompanion();
            return null;
        }
        stockCharacteristicViewModel.ColorUtils.IsEnabledMessageCompanion();
        int i3 = 16 / 0;
        return null;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.FlutterError();
        int i3 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockCharacteristicViewModel stockCharacteristicViewModel = (StockCharacteristicViewModel) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockCharacteristicViewModel, quote);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockCharacteristicViewModel stockCharacteristicViewModel = (StockCharacteristicViewModel) objArr[0];
        Quote quote = (Quote) objArr[1];
        Integer num = (Integer) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockCharacteristicViewModel, quote, num);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List listIsEnabledMessage = IsEnabledMessage(stockCharacteristicViewModel, quote, num);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return listIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(new Object[]{this}, 1813478150, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1813478149);
    }

    public final MutableLiveData<StockCharacteristicState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockCharacteristicState> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 109;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
        return mutableLiveData;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        int i5 = this.ToggleMessage;
        int i6 = i3 + 125;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        ColorUtilsCompanion(new Object[]{function1, obj}, 1640849784, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1640849782);
    }

    private static final Unit ColorUtils(StockCharacteristicViewModel stockCharacteristicViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(new Object[]{stockCharacteristicViewModel, th}, -986293789, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 986293792);
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        ColorUtilsCompanion(new Object[]{function1, obj}, -1848554506, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 1848554511);
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(new Object[]{function1, obj}, 1640849784, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1640849782);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockCharacteristicViewModel stockCharacteristicViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(stockCharacteristicViewModel, th);
        }
        ColorUtilsCompanion(stockCharacteristicViewModel, th);
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockCharacteristicViewModel stockCharacteristicViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(stockCharacteristicViewModel, list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockCharacteristicViewModel, list);
        int i3 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
            ColorUtilsCompanion(objArr, -1848554506, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage, 1848554511);
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        int iIsEnabledMessage2 = BuildersKt.IsEnabledMessage();
        ColorUtilsCompanion(objArr, -1848554506, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage2, 1848554511);
        int i3 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockCharacteristicViewModel stockCharacteristicViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockCharacteristicViewModel, th);
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ List FlutterError(StockCharacteristicViewModel stockCharacteristicViewModel, Quote quote, Integer num) {
        return (List) ColorUtilsCompanion(new Object[]{stockCharacteristicViewModel, quote, num}, -1789366716, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 1789366720);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockCharacteristicViewModel stockCharacteristicViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockCharacteristicViewModel, quote);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockCharacteristicViewModel stockCharacteristicViewModel, Quote quote) {
        return (Unit) ColorUtilsCompanion(new Object[]{stockCharacteristicViewModel, quote}, -867860720, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 867860726);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockCharacteristicViewModel stockCharacteristicViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(new Object[]{stockCharacteristicViewModel, th}, -986293789, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 986293792);
        int i4 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return unit;
    }
}
