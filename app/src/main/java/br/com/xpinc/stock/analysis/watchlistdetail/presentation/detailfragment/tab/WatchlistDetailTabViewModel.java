package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data.WatchlistDetailTabInteractor;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.domain.IWatchlistDetailTabAnalytics;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import io.grpc.internal.DelayedStream;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0014\u0010!\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\"8\u0007¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b \u0010$R\u0016\u0010(\u001a\u00020&8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0018\u0010'"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/data/WatchlistDetailTabInteractor;", "p0", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/domain/IWatchlistDetailTabAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/data/WatchlistDetailTabInteractor;Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/domain/IWatchlistDetailTabAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "", "", "ColorUtils", "(ILjava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/data/WatchlistDetailTabInteractor;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/domain/IWatchlistDetailTabAnalytics;", "ColorUtilsCompanion", "Messages_gKt", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ToggleMessage", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "", "Z", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailTabViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IWatchlistDetailTabAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WatchlistDetailTabInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CrashReporter ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<Integer> WakelockPlusApiCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i3;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~i;
        int i11 = (~(i7 | i10)) | (~(i8 | i4 | i));
        int i12 = (~(i | i7)) | (~(i8 | i10));
        int i13 = i4 + i3 + i6 + ((-1255669517) * i5) + (533247121 * i2);
        int i14 = i13 * i13;
        int i15 = ((i4 * (-1895547823)) - 858849280) + ((-1895547823) * i3) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i6) + (760610816 * i5) + ((-1057882112) * i2) + (1344208896 * i14);
        int i16 = ((i4 * (-122328301)) - 2132886715) + (i3 * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i6 * (-122328029)) + (i5 * (-1196579527)) + (i2 * 656595923) + (i14 * 138215424);
        return i15 + ((i16 * i16) * (-833028096)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public WatchlistDetailTabViewModel(WatchlistDetailTabInteractor watchlistDetailTabInteractor, IWatchlistDetailTabAnalytics iWatchlistDetailTabAnalytics, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(watchlistDetailTabInteractor, "");
        Intrinsics.checkNotNullParameter(iWatchlistDetailTabAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = watchlistDetailTabInteractor;
        this.ColorUtilsCompanion = iWatchlistDetailTabAnalytics;
        this.ColorUtils = crashReporter;
        this.FlutterError = remoteConfigRepository;
        this.IsEnabledMessageCompanion = scheduler;
        this.WakelockPlusApi = scheduler2;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.ToggleMessageCompanion = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<InsightContent> singleObserveOn = this.IsEnabledMessage.ColorUtils().subscribeOn(this.WakelockPlusApi).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistDetailTabViewModel.ColorUtils(this.ColorUtilsCompanion, (InsightContent) obj);
                int i5 = IsEnabledMessageCompanion + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super InsightContent> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailTabViewModel.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessage + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.FlutterError, (Throwable) obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.FlutterError, (Throwable) obj};
                Unit unit = (Unit) WatchlistDetailTabViewModel.IsEnabledMessageCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), objArr2, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 571010504, -571010503, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                int i4 = IsEnabledMessageCompanion + 75;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 4 / 0;
                }
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailTabViewModel.ColorUtils(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[PHI: r1
      0x005f: PHI (r1v8 java.lang.Integer) = (r1v4 int), (r1v9 int) binds: [B:8:0x002a, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r1 r5
      0x002c: PHI (r1v5 java.lang.Integer) = (r1v4 int), (r1v9 int) binds: [B:8:0x002a, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r5v2 br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom) = 
      (r5v1 br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom)
      (r5v11 br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom)
     binds: [B:8:0x002a, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel r4, br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel.WakelockPlusApiCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 1
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom r5 = r5.getCustomData()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            if (r5 == 0) goto L5f
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom r5 = r5.getCustomData()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            if (r5 == 0) goto L5f
        L2c:
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r2 = r4.FlutterError
            boolean r2 = r2.ICustomTabsServiceStub()
            if (r2 == 0) goto L59
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r4 = r4.WakelockPlusApiCompanion
            java.util.List r1 = r5.getReports()
            if (r1 == 0) goto L51
            java.util.List r5 = r5.getInfoMoneyNews()
            if (r5 == 0) goto L51
            int r5 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel.ToggleMessageCompanion
            int r5 = r5 + 59
            int r1 = r5 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel.WakelockPlusApiCompanion = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L4f
            r5 = 5
            goto L50
        L4f:
            r5 = 3
        L50:
            r3 = r5
        L51:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r4.setValue(r5)
            goto L64
        L59:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r4 = r4.WakelockPlusApiCompanion
            r4.setValue(r1)
            goto L64
        L5f:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r4 = r4.WakelockPlusApiCompanion
            r4.setValue(r1)
        L64:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel.ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel, br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent):kotlin.Unit");
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(WatchlistDetailTabViewModel watchlistDetailTabViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailTabViewModel, "");
        watchlistDetailTabViewModel.WakelockPlusApiCompanion.setValue(1);
        CrashReporter crashReporter = watchlistDetailTabViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return unit;
    }

    public final void ColorUtils(int p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (!this.ToggleMessageCompanion) {
            if (p0 != 0) {
                int i4 = WakelockPlusApiCompanion + 47;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 != 0 ? p0 == 1 : p0 == 0) {
                    this.ColorUtilsCompanion.FlutterError(p1, "Caracteristicas");
                } else if (p0 == 2) {
                    this.ColorUtilsCompanion.FlutterError(p1, "Livro de Ofertas");
                } else if (p0 == 3) {
                    this.ColorUtilsCompanion.FlutterError(p1, "Noticias");
                    int i5 = WakelockPlusApiCompanion + 29;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            } else {
                this.ColorUtilsCompanion.FlutterError(p1, "Analises XP");
            }
        }
        this.IsEnabledMessage.FlutterError();
        getCompositeDisposable().ColorUtilsCompanion(KotlinExtensionsKt.IsEnabledMessageCompanion(this, 500L, this.WakelockPlusApi, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    Object[] objArr = {this.FlutterError};
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.FlutterError};
                Unit unit = (Unit) WatchlistDetailTabViewModel.IsEnabledMessageCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), objArr2, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -46932389, 46932389, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                int i9 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 21 / 0;
                }
                return unit;
            }
        }));
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistDetailTabViewModel watchlistDetailTabViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailTabViewModel, "");
        watchlistDetailTabViewModel.IsEnabledMessage.IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WatchlistDetailTabViewModel watchlistDetailTabViewModel = (WatchlistDetailTabViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(watchlistDetailTabViewModel, th);
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return unitColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistDetailTabViewModel watchlistDetailTabViewModel = (WatchlistDetailTabViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(watchlistDetailTabViewModel);
        }
        IsEnabledMessageCompanion(watchlistDetailTabViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.ToggleMessageCompanion = false;
        int i5 = i3 + 119;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final MutableLiveData<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 49;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Integer> mutableLiveData = this.WakelockPlusApiCompanion;
        int i4 = i2 + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return mutableLiveData;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailTabViewModel watchlistDetailTabViewModel, InsightContent insightContent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(watchlistDetailTabViewModel, insightContent);
        }
        ColorUtilsCompanion(watchlistDetailTabViewModel, insightContent);
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistDetailTabViewModel watchlistDetailTabViewModel, Throwable th) {
        Object[] objArr = {watchlistDetailTabViewModel, th};
        return (Unit) IsEnabledMessageCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), objArr, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 571010504, -571010503, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit FlutterError(WatchlistDetailTabViewModel watchlistDetailTabViewModel) {
        Object[] objArr = {watchlistDetailTabViewModel};
        return (Unit) IsEnabledMessageCompanion(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), objArr, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -46932389, 46932389, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
