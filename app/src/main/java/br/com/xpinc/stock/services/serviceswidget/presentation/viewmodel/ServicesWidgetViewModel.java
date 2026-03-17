package br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget;
import br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidgetItem;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetAnalytics;
import br.com.xpinc.stock.services.serviceswidget.domain.ServicesWidgetInteractor;
import br.com.xpinc.stock.services.serviceswidget.domain.model.ServicesWidgetAnalyticsData;
import br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ScreenState;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0!8\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0016\u0010$"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractor;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;)V", "", "", "FlutterError", "(Z)V", "", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetInteractor;", "ColorUtils", "WakelockPlusApiCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/stock/services/serviceswidget/domain/ServicesWidgetAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ScreenState;", "Landroidx/lifecycle/MutableLiveData;", "Messages_gKt", "Landroidx/lifecycle/LiveData;", "ToggleMessageCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesWidgetViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ServicesWidgetAnalytics FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ServicesWidgetInteractor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LiveData<ScreenState> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final CrashReporter IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i2));
        int i11 = (~(i6 | i2)) | (~((~i2) | i7 | i9));
        int i12 = i7 | i2 | i9;
        int i13 = i2 + i5 + i3 + (1362283521 * i) + ((-853422242) * i4);
        int i14 = i13 * i13;
        int i15 = ((1713903284 * i2) - 1228931072) + ((-782767794) * i5) + (i10 * 1248335539) + (1248335539 * i11) + ((-1248335539) * i12) + (i3 * 465567744) + (465567744 * i) + (1887436800 * i4) + ((-1154482176) * i14);
        int i16 = ((i2 * 722868660) - 41817558) + (i5 * 722869710) + (i10 * (-525)) + (i11 * (-525)) + (i12 * 525) + (i3 * 722869185) + (i * 1172694977) + (i4 * (-747618338)) + (i14 * 791674880);
        int i17 = i15 + (i16 * i16 * 751828992);
        if (i17 != 1) {
            return i17 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
        }
        ServicesWidgetViewModel servicesWidgetViewModel = (ServicesWidgetViewModel) objArr[0];
        ServicesWidget servicesWidget = (ServicesWidget) objArr[1];
        int i18 = 2 % 2;
        int i19 = Messages_gKt + 47;
        WakelockPlusApi = i19 % 128;
        int i20 = i19 % 2;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), -558113725, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), new Object[]{servicesWidgetViewModel, servicesWidget}, 558113725, WebSocketReader.ColorUtils());
        int i21 = Messages_gKt + 73;
        WakelockPlusApi = i21 % 128;
        int i22 = i21 % 2;
        return unit;
    }

    @Inject
    public ServicesWidgetViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, ServicesWidgetInteractor servicesWidgetInteractor, CrashReporter crashReporter, ServicesWidgetAnalytics servicesWidgetAnalytics) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(servicesWidgetInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(servicesWidgetAnalytics, "");
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = servicesWidgetInteractor;
        this.IsEnabledMessage = crashReporter;
        this.FlutterError = servicesWidgetAnalytics;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>(ScreenState.Loading.INSTANCE);
        this.Messages_gKt = mutableLiveData;
        this.WakelockPlusApi = mutableLiveData;
    }

    public final void FlutterError(final boolean p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ServicesWidget> singleObserveOn = this.ColorUtils.ColorUtilsCompanion().subscribeOn(this.ColorUtilsCompanion).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean z = p0;
                if (i4 != 0) {
                    return ServicesWidgetViewModel.IsEnabledMessage(z, this);
                }
                ServicesWidgetViewModel.IsEnabledMessage(z, this);
                throw null;
            }
        };
        Single<ServicesWidget> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ServicesWidgetViewModel.ColorUtils(function1, obj);
                int i5 = ColorUtils + 105;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) ServicesWidgetViewModel.IsEnabledMessage(WebSocketReader.ColorUtils(), -1656710721, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), new Object[]{this.FlutterError, (ServicesWidget) obj}, 1656710722, WebSocketReader.ColorUtils());
                int i5 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        Consumer<? super ServicesWidget> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ServicesWidgetViewModel.IsEnabledMessage(function12, obj);
                int i5 = FlutterError + 43;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 30 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ServicesWidgetViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = FlutterError + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 92 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ServicesWidgetViewModel.FlutterError(function13, obj);
                int i5 = ColorUtilsCompanion + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = Messages_gKt + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 69;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        ServicesWidgetViewModel servicesWidgetViewModel = (ServicesWidgetViewModel) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(servicesWidgetViewModel, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(servicesWidgetViewModel, "");
        if (zBooleanValue) {
            servicesWidgetViewModel.Messages_gKt.setValue(ScreenState.Loading.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 75;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 7;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ServicesWidgetViewModel servicesWidgetViewModel = (ServicesWidgetViewModel) objArr[0];
        ServicesWidget servicesWidget = (ServicesWidget) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(servicesWidgetViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = servicesWidgetViewModel.Messages_gKt;
        Intrinsics.checkNotNull(servicesWidget);
        mutableLiveData.setValue(new ScreenState.Success(servicesWidget));
        servicesWidgetViewModel.FlutterError(servicesWidget.getItems());
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApi + 81;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(ServicesWidgetViewModel servicesWidgetViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(servicesWidgetViewModel, "");
        servicesWidgetViewModel.Messages_gKt.setValue(ScreenState.Error.INSTANCE);
        CrashReporter crashReporter = servicesWidgetViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private void FlutterError(List<ServicesWidgetItem> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<ServicesWidgetItem> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = Messages_gKt + 125;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                ServicesWidgetItem servicesWidgetItem = (ServicesWidgetItem) it.next();
                servicesWidgetItem.getTitle();
                servicesWidgetItem.getError();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ServicesWidgetItem servicesWidgetItem2 = (ServicesWidgetItem) it.next();
            String title = servicesWidgetItem2.getTitle();
            String error = servicesWidgetItem2.getError();
            if (error == null) {
                int i3 = WakelockPlusApi + 87;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                error = servicesWidgetItem2.getTag();
                if (error == null) {
                    int i5 = WakelockPlusApi + 71;
                    Messages_gKt = i5 % 128;
                    int i6 = i5 % 2;
                    error = this.FlutterError.IsEnabledMessage();
                    int i7 = WakelockPlusApi + 105;
                    Messages_gKt = i7 % 128;
                    int i8 = i7 % 2;
                }
            }
            arrayList.add(new ServicesWidgetAnalyticsData(title, error));
            int i9 = WakelockPlusApi + 55;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
        }
        this.FlutterError.IsEnabledMessageCompanion(arrayList);
    }

    public final LiveData<ScreenState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        LiveData<ScreenState> liveData = this.WakelockPlusApi;
        int i5 = i3 + 1;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 67 / 0;
        }
        return liveData;
    }

    private static final Unit ColorUtils(ServicesWidgetViewModel servicesWidgetViewModel, ServicesWidget servicesWidget) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), -558113725, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), new Object[]{servicesWidgetViewModel, servicesWidget}, 558113725, WebSocketReader.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(boolean z, ServicesWidgetViewModel servicesWidgetViewModel) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), 1658950768, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), new Object[]{Boolean.valueOf(z), servicesWidgetViewModel}, -1658950766, WebSocketReader.ColorUtils());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApi + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApi + 21;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ServicesWidgetViewModel servicesWidgetViewModel, ServicesWidget servicesWidget) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), -1656710721, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), new Object[]{servicesWidgetViewModel, servicesWidget}, 1656710722, WebSocketReader.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ServicesWidgetViewModel servicesWidgetViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(servicesWidgetViewModel, th);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(servicesWidgetViewModel, th);
        int i3 = WakelockPlusApi + 13;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(boolean z, ServicesWidgetViewModel servicesWidgetViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), 1658950768, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), new Object[]{Boolean.valueOf(z), servicesWidgetViewModel}, -1658950766, WebSocketReader.ColorUtils());
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApi + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
    }
}
