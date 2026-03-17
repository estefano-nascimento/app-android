package br.com.xpinc.stock.commonsui.header.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commonsui.header.presentation.model.StockHeaderQuoteUIModel;
import br.com.xpinc.stock.commonsui.header.presentation.model.StockHeaderUIModelKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/commonsui/header/presentation/viewmodel/StockHeaderViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ColorUtils", "IsEnabledMessageCompanion", "Lio/reactivex/subjects/BehaviorSubject;", "FlutterError", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/header/presentation/model/StockHeaderQuoteUIModel;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockHeaderViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<StockHeaderQuoteUIModel> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CrashReporter ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i3);
        int i11 = ~i3;
        int i12 = i11 | i5;
        int i13 = ~(i6 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i5 + i3 + i2 + ((-573665793) * i4) + ((-1595597844) * i);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i5) + 959184896 + (1033409659 * i3) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i2) + (1316749312 * i4) + (833617920 * i) + (497221632 * i18);
        int i20 = ((i5 * 2143800573) - 1595758) + (i3 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i2 * 2143800411) + (i4 * 1405922725) + (i * (-1943733020)) + (i18 * 1827733504);
        if (i19 + (i20 * i20 * (-911933440)) == 1) {
            return FlutterError(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i21 = 2 % 2;
        int i22 = Messages_gKt + 19;
        ToggleMessage = i22 % 128;
        int i23 = i22 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i24 = Messages_gKt + 119;
        ToggleMessage = i24 % 128;
        int i25 = i24 % 2;
        return null;
    }

    @Inject
    public StockHeaderViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, BehaviorSubject<Quote> behaviorSubject, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.FlutterError = behaviorSubject;
        this.ColorUtils = crashReporter;
        this.ColorUtilsCompanion = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        super.onCreate();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<Quote> observableObserveOn = this.FlutterError.subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.header.presentation.viewmodel.StockHeaderViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockHeaderViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Quote) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockHeaderViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Quote) obj);
                int i4 = FlutterError + 83;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super Quote> consumer = new Consumer() { // from class: br.com.xpinc.stock.commonsui.header.presentation.viewmodel.StockHeaderViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockHeaderViewModel.FlutterError(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.commonsui.header.presentation.viewmodel.StockHeaderViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitFlutterError = StockHeaderViewModel.FlutterError(this.FlutterError, (Throwable) obj);
                    int i4 = 66 / 0;
                } else {
                    unitFlutterError = StockHeaderViewModel.FlutterError(this.FlutterError, (Throwable) obj);
                }
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.commonsui.header.presentation.viewmodel.StockHeaderViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockHeaderViewModel.IsEnabledMessage(function12, obj);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = Messages_gKt + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 123;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(StockHeaderViewModel stockHeaderViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockHeaderViewModel, "");
        MutableLiveData<StockHeaderQuoteUIModel> mutableLiveData = stockHeaderViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(quote);
        mutableLiveData.setValue(StockHeaderUIModelKt.FlutterError(quote));
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockHeaderViewModel stockHeaderViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockHeaderViewModel, "");
            CrashReporter crashReporter = stockHeaderViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 56 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockHeaderViewModel, "");
            CrashReporter crashReporter2 = stockHeaderViewModel.ColorUtils;
            Intrinsics.checkNotNull(th);
            crashReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final MutableLiveData<StockHeaderQuoteUIModel> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockHeaderQuoteUIModel> mutableLiveData = this.ColorUtilsCompanion;
        int i5 = i3 + 21;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return mutableLiveData;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        ColorUtils(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{function1, obj}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1257888024, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1257888024, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        ColorUtils(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{function1, obj}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1146622599, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1146622598, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{function1, obj}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1257888024, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1257888024, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        ColorUtils(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{function1, obj}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1257888024, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1257888024, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        int i3 = ToggleMessage + 11;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), new Object[]{function1, obj}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1146622599, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1146622598, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        int i4 = Messages_gKt + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(StockHeaderViewModel stockHeaderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(stockHeaderViewModel, th);
        }
        IsEnabledMessageCompanion(stockHeaderViewModel, th);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockHeaderViewModel stockHeaderViewModel, Quote quote) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockHeaderViewModel, quote);
        int i4 = ToggleMessage + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
