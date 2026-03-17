package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter;
import br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter;
import br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.text.SimpleDateFormat;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00160\u00172\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0007\u001a\u00020\u00162\b\u0010\t\u001a\u0004\u0018\u00010\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00162\b\u0010\t\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001eJ9\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00162\b\u0010\t\u001a\u0004\u0018\u00010\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0014R\u0014\u0010#\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010$\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010,R\u0014\u0010+\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010-R\u0014\u00100\u001a\u00020.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010/"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "Ljava/text/SimpleDateFormat;", "p5", "p6", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "p7", "<init>", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/text/SimpleDateFormat;Ljava/text/SimpleDateFormat;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;)V", "", "attachView", "()V", "", "", "Lkotlin/Pair;", "", "ColorUtils", "(ILjava/lang/String;)Lkotlin/Pair;", "FlutterError", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(ILbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "detachView", "WakelockPlusApi", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "IsEnabledMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "ToggleMessage", "Ljava/text/SimpleDateFormat;", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionFlowPresenter implements RedemptionFlowContract.IPresenter {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SimpleDateFormat ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RedemptionFlowContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SimpleDateFormat ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AnalyticsCache WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RedemptionFlowContract.IView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i2;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i2 | i8 | i4)) | (~(i7 | i6)) | (~(i10 | i7));
        int i14 = i4 + i6 + i3 + ((-1336646162) * i) + (1706069763 * i5);
        int i15 = i14 * i14;
        int i16 = ((i4 * (-1709230891)) - 203685888) + ((-1709230891) * i6) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i3) + ((-602931200) * i) + ((-1331167232) * i5) + ((-1604583424) * i15);
        int i17 = ((i4 * 112646815) - 831444653) + (i6 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i3 * 112647075) + (i * (-2078048118)) + (i5 * (-2015059991)) + (i15 * (-829161472));
        if (i16 + (i17 * i17 * (-1266417664)) == 1) {
            return FlutterError(objArr);
        }
        RedemptionFlowPresenter redemptionFlowPresenter = (RedemptionFlowPresenter) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i18 = 2 % 2;
        int i19 = Messages_gKt + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i19 % 128;
        int i20 = i19 % 2;
        Intrinsics.checkNotNullParameter(redemptionFlowPresenter, "");
        IReporter iReporter = redemptionFlowPresenter.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(redemptionFlowPresenter.IsEnabledMessageCompanion, null, 1, null);
        redemptionFlowPresenter.IsEnabledMessageCompanion.hideLoadingNow();
        Unit unit = Unit.INSTANCE;
        int i21 = Messages_gKt + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i21 % 128;
        int i22 = i21 % 2;
        return unit;
    }

    @Inject
    public RedemptionFlowPresenter(RedemptionFlowContract.IView iView, RedemptionFlowContract.IInteractor iInteractor, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2, AnalyticsCache analyticsCache) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat2, "");
        Intrinsics.checkNotNullParameter(analyticsCache, "");
        this.IsEnabledMessageCompanion = iView;
        this.IsEnabledMessage = iInteractor;
        this.FlutterError = iReporter;
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ToggleMessageCompanion = simpleDateFormat;
        this.ToggleMessage = simpleDateFormat2;
        this.WakelockPlusApiCompanion = analyticsCache;
        this.Messages_gKt = new CompositeDisposable();
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IPresenter
    public final Pair<Boolean, String> ColorUtils(int p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Pair<Boolean, String> pairIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0, p1);
        int i4 = Messages_gKt + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessageCompanion;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IPresenter
    public final void FlutterError(int p0, String p1, String p2, String p3, String p4) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        if (p1 != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p2);
            ColorUtils(p1, p0, p2, p3, p4);
        }
    }

    private final void ColorUtils(int p0, OrderProductValidation p1, String p2, String p3, String p4) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (p0 == 1) {
            this.IsEnabledMessageCompanion.ColorUtils(new FundsRedemptionFlowPresenter(this.IsEnabledMessageCompanion, p1, p2, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, p3, this.ToggleMessageCompanion, this.ToggleMessage, this.FlutterError, this.WakelockPlusApiCompanion, p4, p0));
            return;
        }
        int i5 = i2 + 87;
        int i6 = i5 % 128;
        Messages_gKt = i6;
        int i7 = i5 % 2;
        if (p0 == 2) {
            RedemptionFlowContract.IView iView = this.IsEnabledMessageCompanion;
            iView.ColorUtils(new FixedIncomeRedemptionFlowPresenter(iView, p1, p2, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, p4, p0));
            int i8 = Messages_gKt + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
            if (i8 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i9 = i6 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
        if (i9 % 2 == 0) {
            if (p0 != 93) {
                return;
            }
        } else if (p0 != 6) {
            return;
        }
        this.IsEnabledMessageCompanion.ColorUtils(new TreasuryRedemptionFlowPresenter(this.IsEnabledMessageCompanion, p1, p2, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, p4, p0));
        int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        Messages_gKt = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 96 / 0;
        }
    }

    private void ColorUtils(final String p0, final int p1, final String p2, final String p3, String p4) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        Single<Pair<Integer, OrderProductValidation>> singleSubscribeOn = this.IsEnabledMessage.IsEnabledMessage(p0, p1, p4).observeOn(this.ColorUtils).subscribeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RedemptionFlowPresenter redemptionFlowPresenter = this.ColorUtils;
                Disposable disposable = (Disposable) obj;
                if (i4 == 0) {
                    return RedemptionFlowPresenter.$r8$lambda$5rosHtr8YVacXs04NHqHilqquw0(redemptionFlowPresenter, disposable);
                }
                Unit unit$r8$lambda$5rosHtr8YVacXs04NHqHilqquw0 = RedemptionFlowPresenter.$r8$lambda$5rosHtr8YVacXs04NHqHilqquw0(redemptionFlowPresenter, disposable);
                int i5 = 62 / 0;
                return unit$r8$lambda$5rosHtr8YVacXs04NHqHilqquw0;
            }
        };
        Single<Pair<Integer, OrderProductValidation>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RedemptionFlowPresenter.$r8$lambda$3oOQ8qiSesjS4cBQJinhw2K1XNE(function1, obj);
                int i5 = IsEnabledMessage + 37;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RedemptionFlowPresenter.$r8$lambda$jv8xKdSah2vaq0kH60_a7AimgJo(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda3
            private static int ToggleMessage = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 49;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM316$r8$lambda$5bbGTTRrPIdCT1YD999LzFFNVc = RedemptionFlowPresenter.m316$r8$lambda$5bbGTTRrPIdCT1YD999LzFFNVc(this.FlutterError, p1, p2, p3, p0, (Pair) obj);
                int i5 = ToggleMessage + 95;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM316$r8$lambda$5bbGTTRrPIdCT1YD999LzFFNVc;
                }
                throw null;
            }
        };
        Consumer<? super Pair<Integer, OrderProductValidation>> consumer = new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RedemptionFlowPresenter.$r8$lambda$E9ovw73uspBQCzO6l2EZIgDHAlE(function12, obj);
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RedemptionFlowPresenter.m318$r8$lambda$qVqX94SorOlcKYR1d5eyHK69uk(this.IsEnabledMessageCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM318$r8$lambda$qVqX94SorOlcKYR1d5eyHK69uk = RedemptionFlowPresenter.m318$r8$lambda$qVqX94SorOlcKYR1d5eyHK69uk(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = IsEnabledMessage + 79;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitM318$r8$lambda$qVqX94SorOlcKYR1d5eyHK69uk;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.RedemptionFlowPresenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    RedemptionFlowPresenter.m317$r8$lambda$716CJZvo1glZFBhr8a8ikS9mIs(function13, obj);
                    int i4 = 47 / 0;
                } else {
                    RedemptionFlowPresenter.m317$r8$lambda$716CJZvo1glZFBhr8a8ikS9mIs(function13, obj);
                }
                int i5 = IsEnabledMessage + 105;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(RedemptionFlowPresenter redemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(redemptionFlowPresenter, "");
        redemptionFlowPresenter.IsEnabledMessageCompanion.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RedemptionFlowPresenter redemptionFlowPresenter = (RedemptionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(redemptionFlowPresenter, "");
            redemptionFlowPresenter.IsEnabledMessageCompanion.hideLoadingNow();
            int i3 = 14 / 0;
        } else {
            Intrinsics.checkNotNullParameter(redemptionFlowPresenter, "");
            redemptionFlowPresenter.IsEnabledMessageCompanion.hideLoadingNow();
        }
        int i4 = Messages_gKt + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
    }

    private static final Unit IsEnabledMessage(RedemptionFlowPresenter redemptionFlowPresenter, int i, String str, String str2, String str3, Pair pair) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(redemptionFlowPresenter, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str3, "");
            KotlinExtensionsKt.ColorUtilsCompanion(((OrderProductValidation) pair.getSecond()).getValidations().getBacenJud());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(redemptionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        if (KotlinExtensionsKt.ColorUtilsCompanion(((OrderProductValidation) pair.getSecond()).getValidations().getBacenJud())) {
            RedemptionFlowContract.IView iView = redemptionFlowPresenter.IsEnabledMessageCompanion;
            String bacenJud = ((OrderProductValidation) pair.getSecond()).getValidations().getBacenJud();
            Intrinsics.checkNotNull(bacenJud);
            iView.FlutterError(bacenJud);
        } else if (KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            int i4 = Messages_gKt + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                redemptionFlowPresenter.IsEnabledMessageCompanion.ColorUtilsCompanion(((OrderProductValidation) pair.getSecond()).getPlusData());
                redemptionFlowPresenter.ColorUtils(i, (OrderProductValidation) pair.getSecond(), str, str2, str3);
                obj.hashCode();
                throw null;
            }
            redemptionFlowPresenter.IsEnabledMessageCompanion.ColorUtilsCompanion(((OrderProductValidation) pair.getSecond()).getPlusData());
            redemptionFlowPresenter.ColorUtils(i, (OrderProductValidation) pair.getSecond(), str, str2, str3);
        } else {
            RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(redemptionFlowPresenter.IsEnabledMessageCompanion, null, 1, null);
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        Messages_gKt = i7 % 128;
        if (i7 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.dispose();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(RedemptionFlowPresenter redemptionFlowPresenter, Throwable th) {
        return (Unit) ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{redemptionFlowPresenter, th}, -632167754, RxAppBarLayout.ColorUtilsCompanion(), 632167754);
    }

    private static final void IsEnabledMessageCompanion(RedemptionFlowPresenter redemptionFlowPresenter) {
        ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{redemptionFlowPresenter}, -322215449, RxAppBarLayout.ColorUtilsCompanion(), 322215450);
    }

    /* JADX INFO: renamed from: $r8$lambda$qVqX94S-orOlcKYR1d5eyHK69uk, reason: not valid java name */
    public static /* synthetic */ Unit m318$r8$lambda$qVqX94SorOlcKYR1d5eyHK69uk(RedemptionFlowPresenter redemptionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{redemptionFlowPresenter, th}, -632167754, RxAppBarLayout.ColorUtilsCompanion(), 632167754);
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$jv8xKdSah2vaq0kH60_a7AimgJo(RedemptionFlowPresenter redemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{redemptionFlowPresenter}, -322215449, RxAppBarLayout.ColorUtilsCompanion(), 322215450);
        } else {
            ColorUtilsCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{redemptionFlowPresenter}, -322215449, RxAppBarLayout.ColorUtilsCompanion(), 322215450);
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$E9ovw73uspBQCzO6l2EZIgDHAlE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$716C-JZvo1glZFBhr8a8ikS9mIs, reason: not valid java name */
    public static /* synthetic */ void m317$r8$lambda$716CJZvo1glZFBhr8a8ikS9mIs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = Messages_gKt + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$5rosHtr8YVacXs04NHqHilqquw0(RedemptionFlowPresenter redemptionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(redemptionFlowPresenter);
        }
        IsEnabledMessage(redemptionFlowPresenter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$5bbG-TTRrPIdCT1YD999LzFFNVc, reason: not valid java name */
    public static /* synthetic */ Unit m316$r8$lambda$5bbGTTRrPIdCT1YD999LzFFNVc(RedemptionFlowPresenter redemptionFlowPresenter, int i, String str, String str2, String str3, Pair pair) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            IsEnabledMessage(redemptionFlowPresenter, i, str, str2, str3, pair);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(redemptionFlowPresenter, i, str, str2, str3, pair);
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$3oOQ8qiSesjS4cBQJinhw2K1XNE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
