package br.com.xpinc.stock.services.list.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import br.com.xpinc.stock.commons.exceptions.ServicesException;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.data.model.Item;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabResponse;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabInteractor;
import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModelState;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0004\u001a\u00020\u0015¢\u0006\u0004\b\u0012\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001c¢\u0006\u0004\b\u0018\u0010\u001dJ\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020(0*8\u0007¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0018\u0010-"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "p2", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractor;", "p3", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p4", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractor;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "", "Lbr/com/xpinc/stock/services/list/data/model/Item;", "", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;)V", "FlutterError", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;Ljava/lang/String;)V", "", "(Z)V", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabInteractor;", "Messages_gKt", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModelState;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "WakelockPlusApi", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Scheduler ColorUtils;
    private final NewServicesTabInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<NewServicesTabViewModelState> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final NewServicesTabAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final LiveData<NewServicesTabViewModelState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final CrashReporter ToggleMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = (~(i6 | i2)) | i;
        int i8 = (~((~i2) | i6)) | i;
        int i9 = (~i) | i6;
        int i10 = i + i6 + i4 + (440753341 * i3) + ((-634449194) * i5);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i) + 1075183616 + ((-1421434046) * i6) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i4) + (780402688 * i3) + ((-180879360) * i5) + (353763328 * i11);
        int i13 = (i * 892202253) + 1676176333 + (i6 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i4 * 892200819) + (i3 * (-770690073)) + (i5 * 448958498) + (i11 * 1390542848);
        int i14 = i12 + (i13 * i13 * (-1042677760));
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public NewServicesTabViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, NewServicesTabAnalytics newServicesTabAnalytics, NewServicesTabInteractor newServicesTabInteractor, RemoteConfigRepository remoteConfigRepository, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(newServicesTabAnalytics, "");
        Intrinsics.checkNotNullParameter(newServicesTabInteractor, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.IsEnabledMessageCompanion = newServicesTabAnalytics;
        this.ColorUtilsCompanion = newServicesTabInteractor;
        this.FlutterError = remoteConfigRepository;
        this.ToggleMessageCompanion = crashReporter;
        MutableLiveData<NewServicesTabViewModelState> mutableLiveData = new MutableLiveData<>();
        this.Messages_gKt = mutableLiveData;
        this.WakelockPlusApiCompanion = mutableLiveData;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(1042040667, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1042040664);
        int i4 = ToggleMessageCompanion + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final NewServicesTabViewModel newServicesTabViewModel = (NewServicesTabViewModel) objArr[0];
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = newServicesTabViewModel.getCompositeDisposable();
        Single<NewServicesTabResponse> singleObserveOn = newServicesTabViewModel.ColorUtilsCompanion.FlutterError().subscribeOn(newServicesTabViewModel.IsEnabledMessage).observeOn(newServicesTabViewModel.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    NewServicesTabViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = NewServicesTabViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<NewServicesTabResponse> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    NewServicesTabViewModel.FlutterError(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                NewServicesTabViewModel.FlutterError(function1, obj);
                int i4 = FlutterError + 23;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = NewServicesTabViewModel.ColorUtils(this.IsEnabledMessage, (NewServicesTabResponse) obj);
                int i5 = ColorUtils + 125;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super NewServicesTabResponse> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    NewServicesTabViewModel.FlutterError(-1008251400, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{function12, obj}, 1008251402);
                    int i4 = 68 / 0;
                } else {
                    NewServicesTabViewModel.FlutterError(-1008251400, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{function12, obj}, 1008251402);
                }
                int i5 = FlutterError + 73;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtils = NewServicesTabViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                    int i4 = 62 / 0;
                } else {
                    unitColorUtils = NewServicesTabViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                }
                int i5 = ColorUtils + 47;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabViewModel.IsEnabledMessage(function13, obj);
                int i5 = IsEnabledMessage + 23;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 87 / 0;
                }
            }
        }));
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 69 / 0;
        }
        return null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        NewServicesTabViewModel newServicesTabViewModel = (NewServicesTabViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabViewModel, "");
            newServicesTabViewModel.Messages_gKt.setValue(NewServicesTabViewModelState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(newServicesTabViewModel, "");
        newServicesTabViewModel.Messages_gKt.setValue(NewServicesTabViewModelState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        NewServicesTabViewModel newServicesTabViewModel = (NewServicesTabViewModel) objArr[0];
        NewServicesTabResponse newServicesTabResponse = (NewServicesTabResponse) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabViewModel, "");
        newServicesTabViewModel.ColorUtils(new NewServicesTabAnalyticsItem(newServicesTabResponse.getItems(), newServicesTabResponse.getTagAnalytics()));
        MutableLiveData<NewServicesTabViewModelState> mutableLiveData = newServicesTabViewModel.Messages_gKt;
        Intrinsics.checkNotNull(newServicesTabResponse);
        mutableLiveData.setValue(new NewServicesTabViewModelState.Success(newServicesTabResponse));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 101;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 8 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(NewServicesTabViewModel newServicesTabViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabViewModel, "");
        if (th instanceof ServicesException) {
            int i4 = ToggleMessage + 87;
            ToggleMessageCompanion = i4 % 128;
            NewServicesTabViewModelState.Error error = null;
            if (i4 % 2 == 0) {
                newServicesTabViewModel.FlutterError();
                newServicesTabViewModel.ToggleMessageCompanion.FlutterError(th);
                MutableLiveData<NewServicesTabViewModelState> mutableLiveData = newServicesTabViewModel.Messages_gKt;
                ((ServicesException) th).IsEnabledMessage();
                error.hashCode();
                throw null;
            }
            newServicesTabViewModel.FlutterError();
            newServicesTabViewModel.ToggleMessageCompanion.FlutterError(th);
            MutableLiveData<NewServicesTabViewModelState> mutableLiveData2 = newServicesTabViewModel.Messages_gKt;
            ErrorResponse errorResponseIsEnabledMessage = ((ServicesException) th).IsEnabledMessage();
            if (errorResponseIsEnabledMessage != null) {
                error = new NewServicesTabViewModelState.Error(errorResponseIsEnabledMessage.getTitle(), errorResponseIsEnabledMessage.getMessage());
                int i5 = ToggleMessage + 43;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            mutableLiveData2.setValue(error);
        } else {
            newServicesTabViewModel.FlutterError();
            newServicesTabViewModel.Messages_gKt.setValue(new NewServicesTabViewModelState.Error(newServicesTabViewModel.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(), newServicesTabViewModel.FlutterError.ArtificialStackFrames()));
        }
        return Unit.INSTANCE;
    }

    private void ColorUtils(NewServicesTabAnalyticsItem p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void FlutterError(NewServicesTabAnalyticsItem p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.FlutterError(p0, p1);
        int i4 = ToggleMessage + 37;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtils(boolean p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.FlutterError(p0);
        int i4 = ToggleMessageCompanion + 113;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils();
        } else {
            this.IsEnabledMessageCompanion.ColorUtils();
            int i3 = 5 / 0;
        }
    }

    public static List<Item> ColorUtilsCompanion(List<Item> p0, String p1) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ToggleMessageCompanion + 43;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                next = it.next();
                int i5 = 65 / 0;
                if (Intrinsics.areEqual(((Item) next).getStatus(), p1)) {
                    arrayList.add(next);
                }
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((Item) next).getStatus(), p1)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ToggleMessageCompanion + 1;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final LiveData<NewServicesTabViewModelState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        LiveData<NewServicesTabViewModelState> liveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 109;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    public final void ColorUtilsCompanion() {
        FlutterError(1042040667, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1042040664);
    }

    private static final Unit IsEnabledMessage(NewServicesTabViewModel newServicesTabViewModel, NewServicesTabResponse newServicesTabResponse) {
        return (Unit) FlutterError(2071817211, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{newServicesTabViewModel, newServicesTabResponse}, -2071817211);
    }

    private static final Unit FlutterError(NewServicesTabViewModel newServicesTabViewModel) {
        return (Unit) FlutterError(-1073383141, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{newServicesTabViewModel}, 1073383142);
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabViewModel newServicesTabViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(-1073383141, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{newServicesTabViewModel}, 1073383142);
        int i4 = ToggleMessageCompanion + 71;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(NewServicesTabViewModel newServicesTabViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(newServicesTabViewModel, th);
        int i4 = ToggleMessageCompanion + 19;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(NewServicesTabViewModel newServicesTabViewModel, NewServicesTabResponse newServicesTabResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(2071817211, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{newServicesTabViewModel, newServicesTabResponse}, -2071817211);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
