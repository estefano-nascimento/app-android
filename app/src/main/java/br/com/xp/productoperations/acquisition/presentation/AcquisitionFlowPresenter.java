package br.com.xp.productoperations.acquisition.presentation;

import br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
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
import kotlinx.serialization.json.internal.JsonToStringWriter;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\r2\b\u0010\n\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001eJ9\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\r2\b\u0010\n\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020!H\u0016¢\u0006\u0004\b\u001f\u0010\"J\u000f\u0010#\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%J+\u0010'\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\r0&2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00100\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R\u0014\u00102\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00104R\u0014\u0010+\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00105R\u0014\u00106\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010-\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00108R\u0017\u0010<\u001a\u0002098\u0006¢\u0006\f\n\u0004\b/\u0010:\u0012\u0004\b;\u0010\u0019"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "Ljava/text/SimpleDateFormat;", "p5", "", "p6", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "p7", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p8", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "p9", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/text/SimpleDateFormat;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;)V", "", "attachView", "()V", "", "ColorUtils", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(ILbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;Z)V", "detachView", "IsEnabledMessageCompanion", "(I)Z", "Lkotlin/Pair;", "FlutterError", "(ILjava/lang/String;)Lkotlin/Pair;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Messages_gKt", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "ToggleMessage", "Lio/reactivex/Scheduler;", "ToggleMessageCompanion", "Ljava/text/SimpleDateFormat;", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable$annotations", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AcquisitionFlowPresenter implements AcquisitionFlowContract.IPresenter {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AnalyticsCache Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SimpleDateFormat ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ApprovalsAnswerObserver WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;
    private final RemoteConfig WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i2);
        int i9 = ~i5;
        int i10 = ~i2;
        int i11 = i8 | (~(i9 | i10 | i4));
        int i12 = (~(i2 | i9 | i4)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i5 + i4 + i3 + (762713021 * i6) + (1579510587 * i);
        int i15 = i14 * i14;
        int i16 = ((i5 * (-1846875272)) - 1480523776) + ((-1846875272) * i4) + (i11 * (-1613556599)) + (i12 * (-1613556599)) + ((-1613556599) * i13) + (834535424 * i3) + ((-750387200) * i6) + ((-523632640) * i) + ((-1971257344) * i15);
        int i17 = ((i5 * (-1364308824)) - 1074288667) + (i4 * (-1364308824)) + (i11 * 659) + (i12 * 659) + (i13 * 659) + (i3 * (-1364308165)) + (i6 * (-893132913)) + (i * 986770329) + (i15 * (-1162149888));
        int i18 = i16 + (i17 * i17 * (-1529413632));
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public AcquisitionFlowPresenter(AcquisitionFlowContract.IView iView, AcquisitionFlowContract.IInteractor iInteractor, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, SimpleDateFormat simpleDateFormat, @Named(IsEnabledMessage = "BaseUrl") String str, AnalyticsCache analyticsCache, RemoteConfig remoteConfig, ApprovalsAnswerObserver approvalsAnswerObserver) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsCache, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(approvalsAnswerObserver, "");
        this.FlutterError = iView;
        this.IsEnabledMessageCompanion = iInteractor;
        this.IsEnabledMessage = iReporter;
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ToggleMessage = simpleDateFormat;
        this.ToggleMessageCompanion = str;
        this.Messages_gKt = analyticsCache;
        this.WakelockPlusApiCompanion = remoteConfig;
        this.WakelockPlusApi = approvalsAnswerObserver;
        this.WakelockPlusApiCompanioncodec2 = new CompositeDisposable();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AcquisitionFlowPresenter acquisitionFlowPresenter = (AcquisitionFlowPresenter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        String str = (String) objArr[2];
        String str2 = (String) objArr[3];
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            acquisitionFlowPresenter.FlutterError.FlutterError();
            obj.hashCode();
            throw null;
        }
        acquisitionFlowPresenter.FlutterError.FlutterError();
        if (str != null && str2 != null) {
            int i3 = WakelockPlusApiCompanioncodec2 + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            acquisitionFlowPresenter.ColorUtilsCompanion(str, iIntValue, str2, str3, str4);
            if (i4 == 0) {
                throw null;
            }
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private final void ColorUtils(final int p0, final OrderProductValidation p1, final String p2, final String p3, final String p4) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Single<Double> singleSubscribeOn = this.IsEnabledMessageCompanion.ColorUtilsCompanion(p1.getValidations().getBalance()).observeOn(this.ColorUtils).subscribeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda0
            private static int ToggleMessage = 1;
            private static int WakelockPlusApi;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 63;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$dEzaybFkTlLhNZ19dbzwnuXfWmE = AcquisitionFlowPresenter.$r8$lambda$dEzaybFkTlLhNZ19dbzwnuXfWmE(p0, this, p1, p2, p3, p4, (Double) obj);
                if (i4 != 0) {
                    int i5 = 71 / 0;
                }
                int i6 = WakelockPlusApi + 125;
                ToggleMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return unit$r8$lambda$dEzaybFkTlLhNZ19dbzwnuXfWmE;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Double> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    AcquisitionFlowPresenter.$r8$lambda$m_wte8d_73RbVXHzJTDGM7VcRmo(function1, obj);
                    throw null;
                }
                AcquisitionFlowPresenter.$r8$lambda$m_wte8d_73RbVXHzJTDGM7VcRmo(function1, obj);
                int i4 = IsEnabledMessage + 97;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$RyfpTWcBJ93eQ9d86sziSjLUQGc = AcquisitionFlowPresenter.$r8$lambda$RyfpTWcBJ93eQ9d86sziSjLUQGc(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$RyfpTWcBJ93eQ9d86sziSjLUQGc;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    AcquisitionFlowPresenter.m250$r8$lambda$4THfkJ9as8pr6kwODpFFumqbIo(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionFlowPresenter.m250$r8$lambda$4THfkJ9as8pr6kwODpFFumqbIo(function12, obj);
                int i4 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r20) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit IsEnabledMessage(AcquisitionFlowPresenter acquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionFlowPresenter, "");
            IReporter iReporter = acquisitionFlowPresenter.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(acquisitionFlowPresenter, "");
        IReporter iReporter2 = acquisitionFlowPresenter.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private void ColorUtilsCompanion(final String p0, final int p1, final String p2, final String p3, String p4) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Flowable<Pair<Integer, OrderProductValidation>> flowableSubscribeOn = this.IsEnabledMessageCompanion.ColorUtils(p1, p0, p4).observeOn(this.ColorUtils).subscribeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionFlowPresenter acquisitionFlowPresenter = this.IsEnabledMessage;
                Subscription subscription = (Subscription) obj;
                if (i4 == 0) {
                    return AcquisitionFlowPresenter.m252$r8$lambda$nN4Y9VNVa7O07I67euvGEahKA(acquisitionFlowPresenter, subscription);
                }
                AcquisitionFlowPresenter.m252$r8$lambda$nN4Y9VNVa7O07I67euvGEahKA(acquisitionFlowPresenter, subscription);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<Pair<Integer, OrderProductValidation>> flowableDoFinally = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    AcquisitionFlowPresenter.$r8$lambda$sOK7fmddm7496Hehr2DTz2vBqVw(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionFlowPresenter.$r8$lambda$sOK7fmddm7496Hehr2DTz2vBqVw(function1, obj);
                int i4 = IsEnabledMessageCompanion + 101;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 80 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionFlowPresenter.$r8$lambda$WaefCCXZVK1Kr2DfqsLkI_7peTA(this.IsEnabledMessageCompanion);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda8
            private static int ToggleMessage = 1;
            private static int WakelockPlusApiCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 71;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$prwGF7HGHvjjzjXoo4AG447TZmQ = AcquisitionFlowPresenter.$r8$lambda$prwGF7HGHvjjzjXoo4AG447TZmQ(this.ColorUtilsCompanion, p1, p2, p0, p3, (Pair) obj);
                int i5 = WakelockPlusApiCompanion + 9;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$prwGF7HGHvjjzjXoo4AG447TZmQ;
            }
        };
        Consumer<? super Pair<Integer, OrderProductValidation>> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    AcquisitionFlowPresenter.m251$r8$lambda$P776Y2NjfXQaSFACAaJeYmf9JM(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionFlowPresenter.m251$r8$lambda$P776Y2NjfXQaSFACAaJeYmf9JM(function12, obj);
                int i4 = ColorUtils + 39;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    AcquisitionFlowPresenter.m253$r8$lambda$oKekjQaeSxkYBFg90t0Ns8h9dQ(this.FlutterError, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM253$r8$lambda$oKekjQaeSxkYBFg90t0Ns8h9dQ = AcquisitionFlowPresenter.m253$r8$lambda$oKekjQaeSxkYBFg90t0Ns8h9dQ(this.FlutterError, (Throwable) obj);
                int i4 = ColorUtils + 67;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitM253$r8$lambda$oKekjQaeSxkYBFg90t0Ns8h9dQ;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionFlowPresenter.$r8$lambda$vGbPhNewQTUo_exdGP2CI0TUCgs(function13, obj);
                int i5 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionFlowPresenter acquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowPresenter, "");
        acquisitionFlowPresenter.FlutterError.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void ColorUtils(AcquisitionFlowPresenter acquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowPresenter, "");
        acquisitionFlowPresenter.FlutterError.hideLoadingNow();
        int i4 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 30 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(AcquisitionFlowPresenter acquisitionFlowPresenter, int i, String str, String str2, String str3, Pair pair) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            int i3 = WakelockPlusApiCompanioncodec2 + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            if (i3 % 2 == 0) {
                acquisitionFlowPresenter.ColorUtils(i, (OrderProductValidation) pair.getSecond(), str, str2, str3);
                int i4 = 9 / 0;
            } else {
                acquisitionFlowPresenter.ColorUtils(i, (OrderProductValidation) pair.getSecond(), str, str2, str3);
            }
        } else {
            acquisitionFlowPresenter.FlutterError.WakelockPlusApiCompanion();
            int i5 = WakelockPlusApiCompanioncodec2 + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter r3, java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r3.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1.FlutterError(r4)
            boolean r1 = r4 instanceof java.net.SocketTimeoutException
            r2 = 1
            if (r1 == r2) goto L3a
            int r1 = br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L29
            boolean r4 = r4 instanceof java.util.concurrent.TimeoutException
            r1 = 70
            int r1 = r1 / 0
            if (r4 != 0) goto L3a
            goto L2d
        L29:
            boolean r4 = r4 instanceof java.util.concurrent.TimeoutException
            if (r4 != 0) goto L3a
        L2d:
            int r2 = r2 + 61
            int r4 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2 = r4
            int r2 = r2 % r0
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r4 = r3.FlutterError
            r4.WakelockPlusApiCompanion()
            goto L3f
        L3a:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r4 = r3.FlutterError
            r4.ToggleMessage()
        L3f:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r3 = r3.FlutterError
            r3.hideLoadingNow()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter.IsEnabledMessageCompanion(br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter, java.lang.Throwable):kotlin.Unit");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IPresenter
    public final void ColorUtilsCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        if (KotlinExtensionsKt.ColorUtilsCompanion(p0)) {
            AcquisitionFlowContract.IInteractor iInteractor = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(p0);
            iInteractor.ColorUtils(p0, p1);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage();
        this.WakelockPlusApiCompanioncodec2.dispose();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IPresenter
    public final boolean IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        int i4 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionFlowPresenter acquisitionFlowPresenter = (AcquisitionFlowPresenter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Pair<Boolean, String> pairFlutterError = acquisitionFlowPresenter.IsEnabledMessageCompanion.FlutterError(iIntValue, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return pairFlutterError;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IPresenter
    public final Pair<Boolean, String> FlutterError(int p0, String p1) {
        return (Pair) ColorUtilsCompanion(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0), p1}, JsonToStringWriter.IsEnabledMessage(), -1346136254, 1346136255, JsonToStringWriter.IsEnabledMessage());
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IPresenter
    public final void ColorUtils(int i, String str, String str2, String str3, String str4) {
        ColorUtilsCompanion(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this, Integer.valueOf(i), str, str2, str3, str4}, JsonToStringWriter.IsEnabledMessage(), -1607961851, 1607961853, JsonToStringWriter.IsEnabledMessage());
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
    }

    private static final Unit ColorUtils(int i, AcquisitionFlowPresenter acquisitionFlowPresenter, OrderProductValidation orderProductValidation, String str, String str2, String str3, Double d) {
        return (Unit) ColorUtilsCompanion(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{Integer.valueOf(i), acquisitionFlowPresenter, orderProductValidation, str, str2, str3, d}, JsonToStringWriter.IsEnabledMessage(), -135696766, 135696766, JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void $r8$lambda$vGbPhNewQTUo_exdGP2CI0TUCgs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$sOK7fmddm7496Hehr2DTz2vBqVw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$prwGF7HGHvjjzjXoo4AG447TZmQ(AcquisitionFlowPresenter acquisitionFlowPresenter, int i, String str, String str2, String str3, Pair pair) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(acquisitionFlowPresenter, i, str, str2, str3, pair);
        int i5 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$oKekjQaeSxk-YBFg90t0Ns8h9dQ, reason: not valid java name */
    public static /* synthetic */ Unit m253$r8$lambda$oKekjQaeSxkYBFg90t0Ns8h9dQ(AcquisitionFlowPresenter acquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(acquisitionFlowPresenter, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionFlowPresenter, th);
        int i3 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$nN4Y9VNVa7O07I67euvG-Eah-KA, reason: not valid java name */
    public static /* synthetic */ Unit m252$r8$lambda$nN4Y9VNVa7O07I67euvGEahKA(AcquisitionFlowPresenter acquisitionFlowPresenter, Subscription subscription) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionFlowPresenter);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void $r8$lambda$m_wte8d_73RbVXHzJTDGM7VcRmo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$dEzaybFkTlLhNZ19dbzwnuXfWmE(int i, AcquisitionFlowPresenter acquisitionFlowPresenter, OrderProductValidation orderProductValidation, String str, String str2, String str3, Double d) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{Integer.valueOf(i), acquisitionFlowPresenter, orderProductValidation, str, str2, str3, d}, JsonToStringWriter.IsEnabledMessage(), -135696766, 135696766, JsonToStringWriter.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$WaefCCXZVK1Kr2DfqsLkI_7peTA(AcquisitionFlowPresenter acquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(acquisitionFlowPresenter);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$RyfpTWcBJ93eQ9d86sziSjLUQGc(AcquisitionFlowPresenter acquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(acquisitionFlowPresenter, th);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(acquisitionFlowPresenter, th);
        int i3 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$P776Y2NjfXQ-aSFACAaJeYmf9JM, reason: not valid java name */
    public static /* synthetic */ void m251$r8$lambda$P776Y2NjfXQaSFACAaJeYmf9JM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        FlutterError(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$4TH-fkJ9as8pr6kwODpFFumqbIo, reason: not valid java name */
    public static /* synthetic */ void m250$r8$lambda$4THfkJ9as8pr6kwODpFFumqbIo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
