package br.com.xpinc.stock.home.footerlinks.presentation.viewmodel;

import android.net.Uri;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.home.footerlinks.data.model.FooterLinks;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksAnalytics;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksInteractor;
import br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.ScreenState;
import com.google.android.gms.internal.measurement.zzee;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0015¢\u0006\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020%0'8\u0007¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b\u001d\u0010)R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120'8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b \u0010)"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractor;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalytics;", "p4", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "IsEnabledMessage", "()V", "Landroid/net/Uri;", "ColorUtils", "(Landroid/net/Uri;)V", "", "(Ljava/lang/String;)V", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "WakelockPlusApi", "IsEnabledMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractor;", "FlutterError", "Messages_gKt", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/ScreenState;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterLinksViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XpIncBrandsRepository ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LiveData<Uri> WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<Uri> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FooterLinksAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final FooterLinksInteractor FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LiveData<ScreenState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i | i5;
        int i8 = ~i4;
        int i9 = i7 | i8;
        int i10 = ~(i8 | i);
        int i11 = (~i7) | i10;
        int i12 = i10 | (~((~i) | (~i5)));
        int i13 = i + i5 + i2 + (1699743442 * i3) + (2071835342 * i6);
        int i14 = i13 * i13;
        int i15 = ((i * (-557635572)) - 1375207424) + ((-557635572) * i5) + (i9 * (-2106796043)) + (2106796043 * i11) + ((-2106796043) * i12) + (1630535680 * i2) + ((-648019968) * i3) + ((-1801453568) * i6) + (1296564224 * i14);
        int i16 = ((i * (-355764420)) - 259725689) + (i5 * (-355764420)) + (i9 * 521) + (i11 * AppToAppConstants.ERROR_CARD_IDV_NOT_SUPPORTED) + (i12 * 521) + (i2 * (-355763899)) + (i3 * 2119243930) + (i6 * (-943812730)) + (i14 * (-597164032));
        int i17 = i15 + (i16 * i16 * 58195968);
        return i17 != 1 ? i17 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public FooterLinksViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, FooterLinksInteractor footerLinksInteractor, CrashReporter crashReporter, FooterLinksAnalytics footerLinksAnalytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(footerLinksInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(footerLinksAnalytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.ColorUtils = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.FlutterError = footerLinksInteractor;
        this.ColorUtilsCompanion = crashReporter;
        this.IsEnabledMessage = footerLinksAnalytics;
        this.ToggleMessageCompanion = xpIncBrandsRepository;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>(ScreenState.Loading.INSTANCE);
        this.ToggleMessage = mutableLiveData;
        this.WakelockPlusApiCompanion = mutableLiveData;
        SingleLiveEvent<Uri> singleLiveEvent = new SingleLiveEvent<>();
        this.Messages_gKt = singleLiveEvent;
        this.WakelockPlusApi = singleLiveEvent;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<FooterLinks> singleObserveOn = this.FlutterError.FlutterError().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) FooterLinksViewModel.IsEnabledMessage(new Object[]{this.IsEnabledMessage}, 835736793, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -835736793, zzee.ColorUtils());
                int i5 = ColorUtils + 3;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Single<FooterLinks> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FooterLinksViewModel.IsEnabledMessage(new Object[]{function1, obj}, 707588964, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -707588962, zzee.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 11;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = FooterLinksViewModel.FlutterError(this.ColorUtilsCompanion, (FooterLinks) obj);
                int i5 = FlutterError + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 12 / 0;
                }
                return unitFlutterError;
            }
        };
        Consumer<? super FooterLinks> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FooterLinksViewModel.IsEnabledMessage(new Object[]{function12, obj}, 1800713318, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1800713317, zzee.ColorUtils());
                int i5 = ColorUtilsCompanion + 85;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FooterLinksViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = FooterLinksViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                int i4 = FlutterError + 85;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 75 / 0;
                }
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FooterLinksViewModel.IsEnabledMessage(function13, obj);
                int i5 = FlutterError + 71;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(FooterLinksViewModel footerLinksViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(footerLinksViewModel, "");
            footerLinksViewModel.ToggleMessage.setValue(ScreenState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 60 / 0;
        } else {
            Intrinsics.checkNotNullParameter(footerLinksViewModel, "");
            footerLinksViewModel.ToggleMessage.setValue(ScreenState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 77 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(FooterLinksViewModel footerLinksViewModel, FooterLinks footerLinks) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(footerLinksViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = footerLinksViewModel.ToggleMessage;
        Intrinsics.checkNotNull(footerLinks);
        mutableLiveData.setValue(new ScreenState.Success(footerLinks));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(FooterLinksViewModel footerLinksViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(footerLinksViewModel, "");
        footerLinksViewModel.ToggleMessage.setValue(ScreenState.Error.INSTANCE);
        CrashReporter crashReporter = footerLinksViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtils(Uri p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt.setValue(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt.setValue(p0);
            int i3 = 18 / 0;
        }
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.FlutterError(p0);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        FlutterError(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FooterLinksViewModel footerLinksViewModel = (FooterLinksViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(footerLinksViewModel);
        }
        ColorUtilsCompanion(footerLinksViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<ScreenState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LiveData<ScreenState> liveData = this.WakelockPlusApiCompanion;
        int i4 = i2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return liveData;
    }

    public final LiveData<Uri> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LiveData<Uri> liveData = this.WakelockPlusApi;
        int i4 = i2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return liveData;
    }

    static {
        int i = WakelockPlusApiCompanioncodec2 + 81;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(FooterLinksViewModel footerLinksViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(footerLinksViewModel, th);
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(FooterLinksViewModel footerLinksViewModel) {
        return (Unit) IsEnabledMessage(new Object[]{footerLinksViewModel}, 835736793, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -835736793, zzee.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(FooterLinksViewModel footerLinksViewModel, FooterLinks footerLinks) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(footerLinksViewModel, footerLinks);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(footerLinksViewModel, footerLinks);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }
}
