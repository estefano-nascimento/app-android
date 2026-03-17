package br.com.xpinc.stock.services.list.presentation.viewmodel;

import android.net.Uri;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import br.com.xpinc.stock.commons.exceptions.ServicesException;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor;
import br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState;
import br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import io.flutter.plugins.webviewflutter.ResultCompat;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 D2\u00020\u0001:\u0001DB=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0011J\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0011J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0014J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001d¢\u0006\u0004\b\u0010\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001f¢\u0006\u0004\b \u0010!R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010 \u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020-008\u0007¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u00107R \u00103\u001a\b\u0012\u0004\u0012\u000206008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b+\u00104R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010/R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u00102R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b\u0019\u00104R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010/R \u00101\u001a\b\u0012\u0004\u0012\u00020\u0012008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\b\u0016\u00104R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006*\u00020\u00120\u00120,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010/R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u0012008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b.\u00104R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b@\u00102\u001a\u0004\b8\u00104R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001d0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010/R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u001d008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b \u00104R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bC\u0010/"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "p2", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "p3", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p4", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "ColorUtilsCompanion", "()V", "", "ColorUtils", "(Z)V", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "(Landroid/net/Uri;)V", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "FlutterError", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApi", "", "(I)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lio/reactivex/Scheduler;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "_CREATION", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "CoroutineDebuggingKt", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ToggleMessage", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/ScreenState;", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "ICustomTabsCallbackDefault", "Landroidx/lifecycle/LiveData;", "Messages_gKt", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/AcceptanceState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCompanion", "ICustomTabsCallbackStub", "", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "WakelockPlusApiCodec", "ICustomTabsServiceDefault", "ArtificialStackFrames", "_BOUNDARY", "ICustomTabsCallback", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "ICustomTabsService", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceStubProxy = 0;
    private static int IEngagementSignalsCallbackDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final LiveData<Boolean> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final CrashReporter ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final LiveData<String> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final LiveData<ScreenState> WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final LiveData<AcceptanceState> Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final MutableLiveData<List<TagAnalyticsItem>> ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final LiveData<List<TagAnalyticsItem>> ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> _CREATION;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SingleLiveEvent<AcceptanceState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<List<TagAnalyticsItem>> WakelockPlusApiCodec;
    private final MutableLiveData<ScreenState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final NewServicesTabAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final LiveData<Boolean> ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final LiveData<String> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final NewServicesTabLandingPageInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final LiveData<Integer> ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~((~i) | i7);
        int i9 = ~i3;
        int i10 = ~(i9 | i4);
        int i11 = ~(i7 | i3);
        int i12 = i8 | i10 | i11;
        int i13 = ~(i9 | i7 | i);
        int i14 = (~(i | i7)) | i10 | i11;
        int i15 = i3 + i4 + i6 + (2052055731 * i2) + (1687666023 * i5);
        int i16 = i15 * i15;
        int i17 = (i3 * (-1966771951)) + 1000013824 + ((-1966771951) * i4) + ((-617538080) * i12) + ((-926307120) * i13) + (308769040 * i14) + (2019426304 * i6) + (632946688 * i2) + ((-741212160) * i5) + (2121465856 * i16);
        int i18 = (i3 * 1533266457) + 1248777597 + (i4 * 1533266457) + (i12 * (-800)) + (i13 * (-1200)) + (i14 * 400) + (i6 * 1533266057) + (i2 * 706030027) + (i5 * 1023530015) + (i16 * (-2088042496));
        switch (i17 + (i18 * i18 * 1434255360)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return Messages_gKt(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public NewServicesTabLandingPageViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, NewServicesTabAnalytics newServicesTabAnalytics, NewServicesTabLandingPageInteractor newServicesTabLandingPageInteractor, RemoteConfigRepository remoteConfigRepository, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(newServicesTabAnalytics, "");
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageInteractor, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.FlutterError = scheduler;
        this.ColorUtils = scheduler2;
        this.IsEnabledMessage = newServicesTabAnalytics;
        this.ColorUtilsCompanion = newServicesTabLandingPageInteractor;
        this.IsEnabledMessageCompanion = remoteConfigRepository;
        this.ToggleMessage = crashReporter;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>();
        this.ToggleMessageCompanion = mutableLiveData;
        this.WakelockPlusApi = mutableLiveData;
        SingleLiveEvent<AcceptanceState> singleLiveEvent = new SingleLiveEvent<>();
        this.WakelockPlusApiCompanion = singleLiveEvent;
        this.Messages_gKt = singleLiveEvent;
        MutableLiveData<List<TagAnalyticsItem>> mutableLiveData2 = new MutableLiveData<>();
        this.WakelockPlusApiCodec = mutableLiveData2;
        this.ArtificialStackFrames = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = mutableLiveData3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = mutableLiveData4;
        this.ICustomTabsCallbackDefault = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>(Boolean.FALSE);
        this._BOUNDARY = mutableLiveData5;
        this.ICustomTabsCallback = mutableLiveData5;
        MutableLiveData<String> mutableLiveData6 = new MutableLiveData<>();
        this._CREATION = mutableLiveData6;
        this.CoroutineDebuggingKt = mutableLiveData6;
        MutableLiveData<Integer> mutableLiveData7 = new MutableLiveData<>();
        this.ICustomTabsCallback_Parcel = mutableLiveData7;
        this.ICustomTabsCallbackStubProxy = mutableLiveData7;
        this.ICustomTabsServiceDefault = new MutableLiveData<>();
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 43;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        NewServicesTabLandingPageInteractor newServicesTabLandingPageInteractor = this.ColorUtilsCompanion;
        Integer value = this.ICustomTabsCallbackStubProxy.getValue();
        if (value != null) {
            Single<NewServicesTabLandingPageResponse> singleObserveOn = newServicesTabLandingPageInteractor.IsEnabledMessage(value.intValue()).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 87;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        unit = (Unit) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1318474141, 1318474147, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.IsEnabledMessage});
                        int i6 = 55 / 0;
                    } else {
                        unit = (Unit) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1318474141, 1318474147, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.IsEnabledMessage});
                    }
                    int i7 = ColorUtilsCompanion + 87;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        return unit;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Single<NewServicesTabLandingPageResponse> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 75;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        NewServicesTabLandingPageViewModel.ColorUtils(function1, obj);
                        int i6 = 78 / 0;
                    } else {
                        NewServicesTabLandingPageViewModel.ColorUtils(function1, obj);
                    }
                    int i7 = IsEnabledMessage + 33;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda5
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 71;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtilsCompanion = NewServicesTabLandingPageViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (NewServicesTabLandingPageResponse) obj);
                    int i7 = IsEnabledMessageCompanion + 31;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return unitColorUtilsCompanion;
                }
            };
            Consumer<? super NewServicesTabLandingPageResponse> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda6
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 39;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    NewServicesTabLandingPageViewModel.WakelockPlusApi(function12, obj);
                    int i7 = IsEnabledMessageCompanion + 25;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda7
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 65;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return (Unit) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -795615354, 795615361, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.ColorUtils, (Throwable) obj});
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda8
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 3;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    NewServicesTabLandingPageViewModel.Messages_gKt(function13, obj);
                    if (i6 == 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }));
        }
        int i4 = ICustomTabsCallbackStubProxy + 55;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 73;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
        newServicesTabLandingPageViewModel.ToggleMessageCompanion.setValue(ScreenState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackStubProxy + 121;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 59;
        ICustomTabsCallback_Parcel = i2 % 128;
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

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 19;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStubProxy + 69;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r6, br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Boolean r1 = r7.getHasOtp()
            if (r1 == 0) goto L20
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r6.WakelockPlusApiCompanionExternalSyntheticLambda0
            java.lang.Boolean r2 = r7.getHasOtp()
            r1.setValue(r2)
        L20:
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r6.WakelockPlusApiCompanioncodec2
            java.lang.String r2 = r7.getFaqLink()
            r1.setValue(r2)
            androidx.lifecycle.MutableLiveData<java.util.List<br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem>> r1 = r6.WakelockPlusApiCodec
            br.com.xpinc.stock.services.list.data.model.Footer r2 = r7.getFooter()
            r3 = 0
            if (r2 == 0) goto L4f
            int r4 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel
            int r4 = r4 + 51
            int r5 = r4 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy = r5
            int r4 = r4 % r0
            br.com.xpinc.stock.services.list.data.model.Button r2 = r2.getButton()
            if (r2 == 0) goto L4f
            int r4 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy
            int r4 = r4 + 11
            int r5 = r4 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel = r5
            int r4 = r4 % r0
            java.util.List r0 = r2.getTagAnalyticsError()
            goto L50
        L4f:
            r0 = r3
        L50:
            r1.setValue(r0)
            androidx.lifecycle.MutableLiveData<java.util.List<br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem>> r0 = r6.ICustomTabsServiceDefault
            java.util.List r1 = r7.getTagAnalyticsFaqClick()
            r0.setValue(r1)
            br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem r0 = new br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem
            java.util.List r1 = r7.getTagAnalytics()
            r2 = 1
            r0.<init>(r3, r1, r2, r3)
            r6.FlutterError(r0)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState> r6 = r6.ToggleMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState$Success r0 = new br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState$Success
            r0.<init>(r7)
            r6.setValue(r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ColorUtils(br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel, br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse):kotlin.Unit");
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 119;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 71;
        ICustomTabsCallbackStubProxy = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
        if (!(!(th instanceof ServicesException))) {
            int i2 = ICustomTabsCallbackStubProxy + 103;
            ICustomTabsCallback_Parcel = i2 % 128;
            ScreenState.Error error = null;
            if (i2 % 2 != 0) {
                newServicesTabLandingPageViewModel.ToggleMessage.FlutterError(th);
                MutableLiveData<ScreenState> mutableLiveData = newServicesTabLandingPageViewModel.ToggleMessageCompanion;
                ((ServicesException) th).IsEnabledMessage();
                error.hashCode();
                throw null;
            }
            newServicesTabLandingPageViewModel.ToggleMessage.FlutterError(th);
            MutableLiveData<ScreenState> mutableLiveData2 = newServicesTabLandingPageViewModel.ToggleMessageCompanion;
            ErrorResponse errorResponseIsEnabledMessage = ((ServicesException) th).IsEnabledMessage();
            if (errorResponseIsEnabledMessage != null) {
                error = new ScreenState.Error(errorResponseIsEnabledMessage.getTitle(), errorResponseIsEnabledMessage.getMessage());
                int i3 = ICustomTabsCallback_Parcel + 7;
                ICustomTabsCallbackStubProxy = i3 % 128;
                int i4 = i3 % 2;
            }
            mutableLiveData2.setValue(error);
        } else {
            newServicesTabLandingPageViewModel.ToggleMessageCompanion.setValue(new ScreenState.Error(newServicesTabLandingPageViewModel.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0(), newServicesTabLandingPageViewModel.IsEnabledMessageCompanion.ArtificialStackFrames()));
        }
        return Unit.INSTANCE;
    }

    public final void ColorUtils(boolean p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        NewServicesTabLandingPageInteractor newServicesTabLandingPageInteractor = this.ColorUtilsCompanion;
        Integer value = this.ICustomTabsCallbackStubProxy.getValue();
        if (value != null) {
            Single<Feedback> singleObserveOn = newServicesTabLandingPageInteractor.IsEnabledMessageCompanion(value.intValue(), p0).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 97;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit = (Unit) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 832476271, -832476271, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.ColorUtils});
                    int i5 = FlutterError + 87;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 63 / 0;
                    }
                    return unit;
                }
            };
            Single<Feedback> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda9
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 37;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -2103503868, 2103503873, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{function1, obj});
                    int i5 = ColorUtils + 95;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda10
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 7;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitIsEnabledMessage = NewServicesTabLandingPageViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Feedback) obj);
                    int i5 = ColorUtils + 119;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 73 / 0;
                    }
                    return unitIsEnabledMessage;
                }
            };
            Consumer<? super Feedback> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda11
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 5;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        NewServicesTabLandingPageViewModel.FlutterError(function12, obj);
                        throw null;
                    }
                    NewServicesTabLandingPageViewModel.FlutterError(function12, obj);
                    int i4 = IsEnabledMessageCompanion + 111;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda12
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 49;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = this.ColorUtilsCompanion;
                    Throwable th = (Throwable) obj;
                    if (i4 != 0) {
                        return NewServicesTabLandingPageViewModel.IsEnabledMessage(newServicesTabLandingPageViewModel, th);
                    }
                    NewServicesTabLandingPageViewModel.IsEnabledMessage(newServicesTabLandingPageViewModel, th);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda13
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 91;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    NewServicesTabLandingPageViewModel.ToggleMessage(function13, obj);
                    if (i4 != 0) {
                        throw null;
                    }
                }
            }));
            int i2 = ICustomTabsCallbackStubProxy + 3;
            ICustomTabsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ICustomTabsCallback_Parcel + 25;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 119;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 90 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsCallbackStubProxy + 107;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return null;
    }

    private static final Unit WakelockPlusApiCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 5;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
            newServicesTabLandingPageViewModel.WakelockPlusApiCompanion.setValue(AcceptanceState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
        newServicesTabLandingPageViewModel.WakelockPlusApiCompanion.setValue(AcceptanceState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallback_Parcel + 69;
        ICustomTabsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 59;
        ICustomTabsCallback_Parcel = i2 % 128;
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

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 121;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 45;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Feedback feedback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
        newServicesTabLandingPageViewModel.FlutterError(new NewServicesTabAnalyticsItem(null, feedback.getTagAnalytics(), 1, null));
        SingleLiveEvent<AcceptanceState> singleLiveEvent = newServicesTabLandingPageViewModel.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(feedback);
        singleLiveEvent.setValue(new AcceptanceState.Success(feedback));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallback_Parcel + 121;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit WakelockPlusApiCompanion(br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r5, java.lang.Throwable r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L6f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xpinc.commons.shared.reporter.CrashReporter r1 = r5.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1.FlutterError(r6)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState> r1 = r5.WakelockPlusApiCompanion
            boolean r2 = r6 instanceof br.com.xpinc.stock.services.feedback.FeedbackException
            if (r2 == 0) goto L4a
            int r2 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel
            int r2 = r2 + 3
            int r4 = r2 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L41
            br.com.xpinc.stock.services.feedback.FeedbackException r6 = (br.com.xpinc.stock.services.feedback.FeedbackException) r6
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r0 = r6.IsEnabledMessageCompanion()
            if (r0 == 0) goto L4a
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorFeedback r5 = new br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorFeedback
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r6 = r6.IsEnabledMessageCompanion()
            r5.<init>(r6)
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState r5 = (br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState) r5
            goto L69
        L41:
            br.com.xpinc.stock.services.feedback.FeedbackException r6 = (br.com.xpinc.stock.services.feedback.FeedbackException) r6
            r6.IsEnabledMessageCompanion()
            r3.hashCode()
            throw r3
        L4a:
            androidx.lifecycle.LiveData<java.util.List<br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem>> r6 = r5.ArtificialStackFrames
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem r0 = new br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem
            r2 = 1
            r0.<init>(r3, r6, r2, r3)
            r5.FlutterError(r0)
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorAlert r6 = new br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorAlert
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r5 = r5.IsEnabledMessageCompanion
            java.lang.String r5 = r5.WakelockPlusApiCompanion()
            r6.<init>(r5)
            r5 = r6
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState r5 = (br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState) r5
        L69:
            r1.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xpinc.commons.shared.reporter.CrashReporter r0 = r5.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r0.FlutterError(r6)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState> r5 = r5.WakelockPlusApiCompanion
            boolean r5 = r6 instanceof br.com.xpinc.stock.services.feedback.FeedbackException
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.WakelockPlusApiCompanion(br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel, java.lang.Throwable):kotlin.Unit");
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 81;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            getCompositeDisposable();
            this.ICustomTabsCallbackStubProxy.getValue();
            throw null;
        }
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        NewServicesTabLandingPageInteractor newServicesTabLandingPageInteractor = this.ColorUtilsCompanion;
        Integer value = this.ICustomTabsCallbackStubProxy.getValue();
        if (value != null) {
            Single<Survey> singleObserveOn = newServicesTabLandingPageInteractor.ColorUtilsCompanion(value.intValue()).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda14
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 73;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Unit unitColorUtils = NewServicesTabLandingPageViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                    int i6 = IsEnabledMessage + 1;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return unitColorUtils;
                }
            };
            Single<Survey> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda15
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 31;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        NewServicesTabLandingPageViewModel.ColorUtilsCompanion(function1, obj);
                        int i5 = 89 / 0;
                    } else {
                        NewServicesTabLandingPageViewModel.ColorUtilsCompanion(function1, obj);
                    }
                    int i6 = FlutterError + 111;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        throw null;
                    }
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda16
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 95;
                    ColorUtilsCompanion = i4 % 128;
                    Object obj2 = null;
                    if (i4 % 2 != 0) {
                        NewServicesTabLandingPageViewModel.FlutterError(this.FlutterError, (Survey) obj);
                        obj2.hashCode();
                        throw null;
                    }
                    Unit unitFlutterError = NewServicesTabLandingPageViewModel.FlutterError(this.FlutterError, (Survey) obj);
                    int i5 = IsEnabledMessageCompanion + 45;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return unitFlutterError;
                    }
                    throw null;
                }
            };
            Consumer<? super Survey> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda17
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 91;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    NewServicesTabLandingPageViewModel.IsEnabledMessage(function12, obj);
                    int i6 = ColorUtils + 37;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        throw null;
                    }
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 79;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        unit = (Unit) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1642219448, -1642219439, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj});
                        int i5 = 99 / 0;
                    } else {
                        unit = (Unit) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1642219448, -1642219439, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj});
                    }
                    int i6 = ColorUtilsCompanion + 7;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 23 / 0;
                    }
                    return unit;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 97;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    NewServicesTabLandingPageViewModel.WakelockPlusApiCompanion(function13, obj);
                    int i6 = ColorUtilsCompanion + 117;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                }
            }));
            int i3 = ICustomTabsCallback_Parcel + 15;
            ICustomTabsCallbackStubProxy = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final Unit IsEnabledMessageCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 63;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
            newServicesTabLandingPageViewModel.WakelockPlusApiCompanion.setValue(AcceptanceState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
        newServicesTabLandingPageViewModel.WakelockPlusApiCompanion.setValue(AcceptanceState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallback_Parcel + 101;
        ICustomTabsCallbackStubProxy = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 85 / 0;
        }
        return unit2;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 53;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 91;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStubProxy + 121;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 61;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsCallbackStubProxy + 121;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 36 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Survey survey) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageViewModel, "");
        SingleLiveEvent<AcceptanceState> singleLiveEvent = newServicesTabLandingPageViewModel.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(survey);
        singleLiveEvent.setValue(new AcceptanceState.SuccessForm(survey));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallbackStubProxy + 31;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r5, java.lang.Throwable r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            br.com.xpinc.commons.shared.reporter.CrashReporter r1 = r5.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1.FlutterError(r6)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState> r1 = r5.WakelockPlusApiCompanion
            boolean r2 = r6 instanceof br.com.xpinc.stock.services.feedback.FeedbackException
            if (r2 == 0) goto L33
            br.com.xpinc.stock.services.feedback.FeedbackException r6 = (br.com.xpinc.stock.services.feedback.FeedbackException) r6
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r2 = r6.IsEnabledMessageCompanion()
            if (r2 == 0) goto L33
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorFeedback r5 = new br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorFeedback
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r6 = r6.IsEnabledMessageCompanion()
            r5.<init>(r6)
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState r5 = (br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState) r5
            goto L4c
        L33:
            androidx.lifecycle.LiveData<java.util.List<br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem>> r6 = r5.ArtificialStackFrames
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem r2 = new br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem
            r3 = 1
            r4 = 0
            r2.<init>(r4, r6, r3, r4)
            r5.FlutterError(r2)
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorAlert r5 = new br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState$ErrorAlert
            r5.<init>(r4)
            br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState r5 = (br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState) r5
        L4c:
            r1.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            int r6 = br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallback_Parcel
            int r6 = r6 + 49
            int r1 = r6 % 128
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy = r1
            int r6 = r6 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel.ColorUtils(br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel, java.lang.Throwable):kotlin.Unit");
    }

    public final void IsEnabledMessageCompanion(Uri p0) {
        String queryParameter;
        int i = 2 % 2;
        Object obj = null;
        if (p0 != null) {
            int i2 = ICustomTabsCallback_Parcel + 39;
            ICustomTabsCallbackStubProxy = i2 % 128;
            int i3 = i2 % 2;
            String queryParameter2 = p0.getQueryParameter("productId");
            if (queryParameter2 != null) {
                int i4 = ICustomTabsCallbackStubProxy + 55;
                ICustomTabsCallback_Parcel = i4 % 128;
                if (i4 % 2 != 0) {
                    StringsKt.toIntOrNull(queryParameter2);
                    obj.hashCode();
                    throw null;
                }
                Integer intOrNull = StringsKt.toIntOrNull(queryParameter2);
                if (intOrNull != null) {
                    int i5 = ICustomTabsCallbackStubProxy + 51;
                    ICustomTabsCallback_Parcel = i5 % 128;
                    int i6 = i5 % 2;
                    ColorUtilsCompanion(intOrNull.intValue());
                    int i7 = ICustomTabsCallbackStubProxy + 67;
                    ICustomTabsCallback_Parcel = i7 % 128;
                    int i8 = i7 % 2;
                }
            }
        }
        if (p0 == null || (queryParameter = p0.getQueryParameter("title")) == null) {
            return;
        }
        if (!(!StringsKt.isBlank(queryParameter))) {
            queryParameter = null;
        }
        if (queryParameter != null) {
            int i9 = ICustomTabsCallbackStubProxy + 31;
            ICustomTabsCallback_Parcel = i9 % 128;
            int i10 = i9 % 2;
            IsEnabledMessage(queryParameter);
            if (i10 != 0) {
                obj.hashCode();
                throw null;
            }
            int i11 = ICustomTabsCallbackStubProxy + 27;
            ICustomTabsCallback_Parcel = i11 % 128;
            int i12 = i11 % 2;
        }
    }

    public final void FlutterError(NewServicesTabAnalyticsItem p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 11;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
        } else {
            this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
            throw null;
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 109;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtils();
            return;
        }
        this.IsEnabledMessage.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        int i = 2 % 2;
        Object obj = null;
        newServicesTabLandingPageViewModel.IsEnabledMessage.FlutterError(new NewServicesTabAnalyticsItem(null, newServicesTabLandingPageViewModel.ICustomTabsServiceDefault.getValue(), 1, null), "FAQ");
        int i2 = ICustomTabsCallbackStubProxy + 29;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(p0);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = ICustomTabsCallbackStubProxy + 73;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 87;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this._BOUNDARY.setValue(Boolean.valueOf(p0));
        int i4 = ICustomTabsCallback_Parcel + 103;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 3;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallback_Parcel.setValue(Integer.valueOf(p0));
        int i4 = ICustomTabsCallback_Parcel + 89;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 103;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this._CREATION.setValue(p0);
        int i4 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 89;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(newServicesTabLandingPageViewModel, th);
        }
        ColorUtils(newServicesTabLandingPageViewModel, th);
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 43;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(newServicesTabLandingPageViewModel, th);
        int i4 = ICustomTabsCallbackStubProxy + 87;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 25;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(newServicesTabLandingPageViewModel);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 13;
        ICustomTabsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 71;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1494030415, 1494030417, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{function1, obj});
        int i4 = ICustomTabsCallbackStubProxy + 33;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy;
        int i3 = i2 + 9;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        LiveData<Integer> liveData = newServicesTabLandingPageViewModel.ICustomTabsCallbackStubProxy;
        int i5 = i2 + 123;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 9;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        Object obj = null;
        LiveData<String> liveData = newServicesTabLandingPageViewModel.CoroutineDebuggingKt;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 87;
        ICustomTabsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return liveData;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 27;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(newServicesTabLandingPageViewModel);
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 7;
        ICustomTabsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public final void WakelockPlusApi() {
        IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1058351915, 1058351919, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this});
    }

    public final LiveData<Boolean> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 121;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        LiveData<Boolean> liveData = this.ICustomTabsCallback;
        int i5 = i3 + 51;
        ICustomTabsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    public final LiveData<AcceptanceState> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 77;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        LiveData<AcceptanceState> liveData = this.Messages_gKt;
        int i5 = i3 + 75;
        ICustomTabsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    public final LiveData<ScreenState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 69;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<String> WakelockPlusApiCompanion() {
        return (LiveData) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1642858171, 1642858172, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this});
    }

    public final LiveData<Integer> IsEnabledMessage() {
        return (LiveData) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -566893871, 566893874, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this});
    }

    public final LiveData<Boolean> IsEnabledMessageCompanion() {
        LiveData<Boolean> liveData;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy;
        int i3 = i2 + 83;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            liveData = this.ICustomTabsCallbackDefault;
            int i4 = 32 / 0;
        } else {
            liveData = this.ICustomTabsCallbackDefault;
        }
        int i5 = i2 + 49;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    public final LiveData<String> FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 49;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        LiveData<String> liveData = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i3 + 121;
        ICustomTabsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return liveData;
        }
        throw null;
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1494030415, 1494030417, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -118631262, 118631270, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{function1, obj});
    }

    static {
        int i = IEngagementSignalsCallbackDefault + 67;
        ICustomTabsServiceStubProxy = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel) {
        return (Unit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1318474141, 1318474147, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{newServicesTabLandingPageViewModel});
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 123;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 19;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1642219448, -1642219439, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{newServicesTabLandingPageViewModel, th});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, NewServicesTabLandingPageResponse newServicesTabLandingPageResponse) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 97;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(newServicesTabLandingPageViewModel, newServicesTabLandingPageResponse);
        int i4 = ICustomTabsCallbackStubProxy + 91;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel) {
        return (Unit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 832476271, -832476271, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{newServicesTabLandingPageViewModel});
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 95;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanion(newServicesTabLandingPageViewModel, th);
        }
        WakelockPlusApiCompanion(newServicesTabLandingPageViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 65;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -118631262, 118631270, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{function1, obj});
        int i4 = ICustomTabsCallback_Parcel + 83;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        WakelockPlusApiCodec(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallbackStubProxy + 17;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 123;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 95;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallbackStubProxy + 117;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -795615354, 795615361, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{newServicesTabLandingPageViewModel, th});
    }

    public static /* synthetic */ Unit FlutterError(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Survey survey) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 37;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(newServicesTabLandingPageViewModel, survey);
        }
        ColorUtilsCompanion(newServicesTabLandingPageViewModel, survey);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ICustomTabsCallbackStubProxy + 75;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 49;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(function1, obj);
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel, Feedback feedback) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 65;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(newServicesTabLandingPageViewModel, feedback);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(newServicesTabLandingPageViewModel, feedback);
        int i3 = ICustomTabsCallbackStubProxy + 7;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 75;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 21;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(newServicesTabLandingPageViewModel);
        }
        IsEnabledMessageCompanion(newServicesTabLandingPageViewModel);
        throw null;
    }
}
