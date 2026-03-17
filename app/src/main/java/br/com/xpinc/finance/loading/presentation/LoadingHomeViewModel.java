package br.com.xpinc.finance.loading.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.loading.domain.interactor.ILoadingHomeInteractor;
import br.com.xpinc.finance.loading.presentation.model.FinanceNavigationType;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u0012\u0010\u001cR!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0018\u0010\u001f"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/finance/loading/domain/interactor/ILoadingHomeInteractor;", "p2", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/loading/domain/interactor/ILoadingHomeInteractor;)V", "", "onCreate", "()V", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)V", "WakelockPlusApiCompanion", "ToggleMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "Lbr/com/xpinc/finance/loading/domain/interactor/ILoadingHomeInteractor;", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingHomeViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ILoadingHomeInteractor FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i4;
        int i9 = i8 | i2;
        int i10 = (~(i7 | i8)) | (~(i7 | i2)) | (~i9);
        int i11 = ~i2;
        int i12 = (~(i4 | i11 | i5)) | (~(i7 | i11 | i8)) | (~(i9 | i5));
        int i13 = ~(i8 | i11 | i5);
        int i14 = i2 + i5 + i3 + ((-973178360) * i6) + (1542423572 * i);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i2) - 1073741824) + ((-187520530) * i5) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i3) + (1207959552 * i6) + ((-1275068416) * i) + (196542464 * i15);
        int i17 = (i2 * (-490823948)) + 944362368 + (i5 * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i3 * (-490822951)) + (i6 * 2145288392) + (i * 779328756) + (i15 * (-1138819072));
        int i18 = i16 + (i17 * i17 * 1440284672);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    public static final /* synthetic */ void IsEnabledMessage(LoadingHomeViewModel loadingHomeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        loadingHomeViewModel.ToggleMessage();
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Inject
    public LoadingHomeViewModel(SchedulerFacade schedulerFacade, IReporter iReporter, ILoadingHomeInteractor iLoadingHomeInteractor) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iLoadingHomeInteractor, "");
        this.ColorUtilsCompanion = schedulerFacade;
        this.IsEnabledMessageCompanion = iReporter;
        this.FlutterError = iLoadingHomeInteractor;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 95;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return LoadingHomeViewModel.ColorUtils();
                }
                LoadingHomeViewModel.ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SingleLiveEvent singleLiveEventIsEnabledMessage;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    singleLiveEventIsEnabledMessage = LoadingHomeViewModel.IsEnabledMessage();
                    int i3 = 27 / 0;
                } else {
                    singleLiveEventIsEnabledMessage = LoadingHomeViewModel.IsEnabledMessage();
                }
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventIsEnabledMessage;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/loading/presentation/LoadingHomeViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<FinanceNavigationType> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.ColorUtils.getValue();
        }
        int i3 = 41 / 0;
        return (MutableLiveData) this.ColorUtils.getValue();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        LoadingHomeViewModel loadingHomeViewModel = (LoadingHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleLiveEvent) loadingHomeViewModel.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent Messages_gKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate();
            WakelockPlusApiCompanion();
            int i3 = ToggleMessageCompanion + 113;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onCreate();
        WakelockPlusApiCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(Throwable p0) {
        SingleLiveEvent singleLiveEvent;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 45;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.FlutterError(p0);
            singleLiveEvent = (SingleLiveEvent) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError());
            i = 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.FlutterError(p0);
            singleLiveEvent = (SingleLiveEvent) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError());
            i = 1;
        }
        singleLiveEvent.setValue(i);
    }

    private static final Unit ColorUtilsCompanion(LoadingHomeViewModel loadingHomeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loadingHomeViewModel, "");
        ((SingleLiveEvent) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError())).setValue(0);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 67;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(LoadingHomeViewModel loadingHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loadingHomeViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        loadingHomeViewModel.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return unit;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Completable completableMerge = Completable.merge(CollectionsKt.listOf(this.FlutterError.ColorUtils().subscribeOn(this.ColorUtilsCompanion.ColorUtils()).onErrorComplete()));
        Intrinsics.checkNotNullExpressionValue(completableMerge, "");
        Object[] objArr = {completableMerge, this.ColorUtilsCompanion};
        Completable completable = (Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    LoadingHomeViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = LoadingHomeViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                int i4 = FlutterError + 31;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Completable completableDoOnSubscribe = completable.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                LoadingHomeViewModel.FlutterError(function1, obj);
                int i5 = ColorUtils + 81;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableDoOnSubscribe, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = LoadingHomeViewModel.FlutterError(this.ColorUtils, (Throwable) obj);
                int i5 = FlutterError + 103;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }, new LoadingHomeViewModel$runInitialRequests$2(this)), getCompositeDisposable());
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 85;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(LoadingHomeViewModel loadingHomeViewModel, Throwable th) {
        SingleLiveEvent singleLiveEvent;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 77;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(loadingHomeViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            singleLiveEvent = (SingleLiveEvent) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError());
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(loadingHomeViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            singleLiveEvent = (SingleLiveEvent) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError());
            i = 1;
        }
        singleLiveEvent.setValue(i);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.FlutterError.FlutterError(), this.ColorUtilsCompanion);
        final LoadingHomeViewModel$resolveHome$1 loadingHomeViewModel$resolveHome$1 = new LoadingHomeViewModel$resolveHome$1(this.IsEnabledMessageCompanion);
        Single singleDoOnError = singleFlutterError.doOnError(new Consumer() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    LoadingHomeViewModel.IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel$resolveHome$1, obj}, 1394489073, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1394489073, PdfViewerRepositoryImpl.FlutterError());
                    throw null;
                }
                LoadingHomeViewModel.IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel$resolveHome$1, obj}, 1394489073, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1394489073, PdfViewerRepositoryImpl.FlutterError());
                int i4 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) LoadingHomeViewModel.IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{this.IsEnabledMessage, (Throwable) obj}, -270079312, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 270079313, PdfViewerRepositoryImpl.FlutterError());
                }
                throw null;
            }
        }, new LoadingHomeViewModel$resolveHome$2(IsEnabledMessageCompanion())), getCompositeDisposable());
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        LoadingHomeViewModel loadingHomeViewModel = (LoadingHomeViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(loadingHomeViewModel, th);
        int i4 = ToggleMessageCompanion + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ToggleMessage + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return null;
    }

    public final SingleLiveEvent<Integer> FlutterError() {
        return (SingleLiveEvent) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError());
    }

    private static final MutableLiveData ColorUtilsCompanion() {
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError3 = PdfViewerRepositoryImpl.FlutterError();
        return (MutableLiveData) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[0], 558782529, iFlutterError2, iFlutterError, -558782526, iFlutterError3);
    }

    static {
        int i = WakelockPlusApiCompanion + 113;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(LoadingHomeViewModel loadingHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(loadingHomeViewModel, th);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(loadingHomeViewModel, th);
        int i3 = ToggleMessageCompanion + 61;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(LoadingHomeViewModel loadingHomeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(loadingHomeViewModel);
        int i4 = ToggleMessage + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 87;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return Messages_gKt();
        }
        Messages_gKt();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(LoadingHomeViewModel loadingHomeViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel, th}, -270079312, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 270079313, PdfViewerRepositoryImpl.FlutterError());
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
            int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
            int iFlutterError3 = PdfViewerRepositoryImpl.FlutterError();
            return (MutableLiveData) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[0], 558782529, iFlutterError2, iFlutterError, -558782526, iFlutterError3);
        }
        int iFlutterError4 = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError5 = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError6 = PdfViewerRepositoryImpl.FlutterError();
        int i3 = 20 / 0;
        return (MutableLiveData) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[0], 558782529, iFlutterError5, iFlutterError4, -558782526, iFlutterError6);
    }
}
