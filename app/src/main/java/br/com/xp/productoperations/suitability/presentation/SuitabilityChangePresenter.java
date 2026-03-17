package br.com.xp.productoperations.suitability.presentation;

import android.os.Process;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo;
import br.com.xp.productoperations.suitability.domain.ISuitabilityInfoAnalytics;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import com.google.android.gms.internal.gtm.zzqq;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0010\u0010\u0016J\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010 \u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0014\u0010\"\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010&"}, d2 = {"Lbr/com/xp/productoperations/suitability/presentation/SuitabilityChangePresenter;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;", "p0", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;", "p1", "Lbr/com/xp/productoperations/suitability/domain/ISuitabilityInfoAnalytics;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;Lbr/com/xp/productoperations/suitability/domain/ISuitabilityInfoAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "detachView", "()V", "attachView", "", "(ZZ)V", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfoOption;", "(Ljava/util/List;)V", "Messages_gKt", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;", "ColorUtils", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xp/productoperations/suitability/domain/ISuitabilityInfoAnalytics;", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "FlutterError", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityChangePresenter implements SuitabilityChangeContract.IPresenter {
    public static int ColorUtilsCompanion = 0;
    public static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ISuitabilityInfoAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SuitabilityChangeContract.IView ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SuitabilityChangeContract.IInteractor IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~(i7 | i5)) | i3;
        int i9 = ~i5;
        int i10 = ~i3;
        int i11 = (~(i9 | i10)) | i2;
        int i12 = (~(i3 | i9 | i2)) | (~(i7 | i9 | i10)) | (~(i10 | i5 | i2));
        int i13 = i5 + i2 + i6 + ((-104759182) * i) + ((-453318476) * i4);
        int i14 = i13 * i13;
        int i15 = (i5 * 1504131295) + 1805123584 + (1504131295 * i2) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i6) + (711983104 * i) + (1180696576 * i4) + (1022754816 * i14);
        int i16 = ((i5 * (-1431886989)) - 1507491630) + (i2 * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i6 * (-1431886867)) + (i * 722567050) + (i4 * (-1618605404)) + (i14 * 297664512);
        if (i15 + (i16 * i16 * (-277217280)) != 1) {
            return IsEnabledMessage(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i17 = 2 % 2;
        int i18 = ToggleMessage + 53;
        WakelockPlusApi = i18 % 128;
        int i19 = i18 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i20 = WakelockPlusApi + 3;
        ToggleMessage = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    @Inject
    public SuitabilityChangePresenter(SuitabilityChangeContract.IView iView, SuitabilityChangeContract.IInteractor iInteractor, ISuitabilityInfoAnalytics iSuitabilityInfoAnalytics, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iSuitabilityInfoAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = iView;
        this.IsEnabledMessageCompanion = iInteractor;
        this.ColorUtilsCompanion = iSuitabilityInfoAnalytics;
        this.IsEnabledMessage = scheduler;
        this.FlutterError = scheduler2;
        this.ToggleMessageCompanion = new CompositeDisposable();
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 17;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(SuitabilityChangePresenter suitabilityChangePresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(suitabilityChangePresenter, "");
            suitabilityChangePresenter.ColorUtils.showLoading();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(suitabilityChangePresenter, "");
        suitabilityChangePresenter.ColorUtils.showLoading();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(SuitabilityChangePresenter suitabilityChangePresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityChangePresenter, "");
        suitabilityChangePresenter.ColorUtils.hideLoadingNow();
        int i4 = ToggleMessage + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[PHI: r1
      0x004f: PHI (r1v7 int) = (r1v6 int), (r1v10 int) binds: [B:24:0x004d, B:21:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a A[PHI: r4
      0x006a: PHI (r4v3 br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo) = 
      (r4v2 br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo)
      (r4v7 br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo)
     binds: [B:24:0x004d, B:21:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter r3, kotlin.Pair r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.WakelockPlusApi
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.Object r1 = r4.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r4 = r4.component2()
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo r4 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo) r4
            java.util.List r2 = r4.getOptions()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L4f
            goto L6a
        L30:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.Object r1 = r4.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r4 = r4.component2()
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo r4 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo) r4
            java.util.List r2 = r4.getOptions()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6a
        L4f:
            boolean r4 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            if (r4 == 0) goto L5b
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract$IView r3 = r3.ColorUtils
            r3.IsEnabledMessage()
            goto L6f
        L5b:
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract$IView r3 = r3.ColorUtils
            r3.FlutterError()
            int r3 = br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ToggleMessage
            int r3 = r3 + 61
            int r4 = r3 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.WakelockPlusApi = r4
            int r3 = r3 % r0
            goto L6f
        L6a:
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract$IView r3 = r3.ColorUtils
            r3.IsEnabledMessageCompanion(r4)
        L6f:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ColorUtilsCompanion(br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter, kotlin.Pair):kotlin.Unit");
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final SuitabilityChangePresenter suitabilityChangePresenter = (SuitabilityChangePresenter) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        double dDoubleValue = ((Number) objArr[3]).doubleValue();
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Single<Pair<Integer, SuitabilityInfo>> singleSubscribeOn = suitabilityChangePresenter.IsEnabledMessageCompanion.FlutterError(str, str2, dDoubleValue, str3, str4).observeOn(suitabilityChangePresenter.IsEnabledMessage).subscribeOn(suitabilityChangePresenter.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SuitabilityChangePresenter.m338$r8$lambda$KbpCmlUNgJdBKGAsPy_N94fjo(this.IsEnabledMessage, (Disposable) obj);
                    throw null;
                }
                Unit unitM338$r8$lambda$KbpCmlUNgJdBKGAsPy_N94fjo = SuitabilityChangePresenter.m338$r8$lambda$KbpCmlUNgJdBKGAsPy_N94fjo(this.IsEnabledMessage, (Disposable) obj);
                int i4 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitM338$r8$lambda$KbpCmlUNgJdBKGAsPy_N94fjo;
            }
        };
        Single<Pair<Integer, SuitabilityInfo>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityChangePresenter.m341$r8$lambda$dXKb6WPTCOlaZjtAZfGPMwescE(function1, obj);
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityChangePresenter.$r8$lambda$RBBdX5AY1iBv16knahrvX1K3qCs(this.ColorUtils);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM340$r8$lambda$U97Gzps2_x1pXj8JntmgZc_H_o = SuitabilityChangePresenter.m340$r8$lambda$U97Gzps2_x1pXj8JntmgZc_H_o(this.IsEnabledMessageCompanion, (Pair) obj);
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitM340$r8$lambda$U97Gzps2_x1pXj8JntmgZc_H_o;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Pair<Integer, SuitabilityInfo>> consumer = new Consumer() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityChangePresenter.$r8$lambda$8Ldy9AL2_0OhGlTTJUkPcpWPHeI(function12, obj);
                int i5 = IsEnabledMessageCompanion + 11;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitM339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    unitM339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE = SuitabilityChangePresenter.m339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE(this.ColorUtilsCompanion, (Throwable) obj);
                    int i4 = 6 / 0;
                } else {
                    unitM339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE = SuitabilityChangePresenter.m339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE(this.ColorUtilsCompanion, (Throwable) obj);
                }
                int i5 = FlutterError + 33;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitM339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE;
                }
                throw null;
            }
        };
        suitabilityChangePresenter.ToggleMessageCompanion.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityChangePresenter.$r8$lambda$5vKchW9pl6Udv4c2DJzaymMmMHY(function13, obj);
                if (i4 != 0) {
                    int i5 = 93 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(SuitabilityChangePresenter suitabilityChangePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityChangePresenter, "");
        ISuitabilityInfoAnalytics iSuitabilityInfoAnalytics = suitabilityChangePresenter.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        iSuitabilityInfoAnalytics.IsEnabledMessage(th);
        SuitabilityChangeContract.IView iView = suitabilityChangePresenter.ColorUtils;
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IPresenter
    public final void ColorUtilsCompanion(boolean p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 97;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (p0) {
            SuitabilityChangeContract.IView iView = this.ColorUtils;
            iView.IsEnabledMessage(iView.ColorUtils(0));
            return;
        }
        if (p1) {
            int i5 = i2 + 1;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            SuitabilityChangeContract.IView iView2 = this.ColorUtils;
            iView2.IsEnabledMessage(iView2.ColorUtils(1));
            int i7 = WakelockPlusApi + 1;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 5;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0019, code lost:
    
        if (r5.size() == 4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0023, code lost:
    
        if (r5.size() == 2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0025, code lost:
    
        r4.ColorUtils.ColorUtils(r5.get(0));
        r4.ColorUtils.IsEnabledMessageCompanion(r5.get(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        r4.ColorUtils.ColorUtils(r5.get(0));
        r5 = br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ToggleMessage + 7;
        br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.WakelockPlusApi = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        return;
     */
    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(java.util.List<br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption> r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.WakelockPlusApi
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.size()
            r3 = 4
            if (r1 != r3) goto L3d
            goto L25
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.size()
            if (r1 != r0) goto L3d
        L25:
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract$IView r0 = r4.ColorUtils
            java.lang.Object r1 = r5.get(r2)
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption r1 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption) r1
            r0.ColorUtils(r1)
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract$IView r0 = r4.ColorUtils
            r1 = 1
            java.lang.Object r5 = r5.get(r1)
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption r5 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption) r5
            r0.IsEnabledMessageCompanion(r5)
            return
        L3d:
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract$IView r1 = r4.ColorUtils
            java.lang.Object r5 = r5.get(r2)
            br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption r5 = (br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoOption) r5
            r1.ColorUtils(r5)
            int r5 = br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ToggleMessage
            int r5 = r5 + 7
            int r1 = r5 % 128
            br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.WakelockPlusApi = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter.ColorUtilsCompanion(java.util.List):void");
    }

    public static int ColorUtilsCompanion() {
        int i = ColorUtilsCompanion;
        int i2 = i % 7630379;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iMyUid = Process.myUid();
        FlutterError = iMyUid;
        return iMyUid;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IPresenter
    public final void ColorUtilsCompanion(String p0, String p1, double p2, String p3, String p4) {
        ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), new Object[]{this, p0, p1, Double.valueOf(p2), p3, p4}, 973333387, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -973333387, zzqq.ColorUtilsCompanion());
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, -813294899, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 813294900, zzqq.ColorUtilsCompanion());
    }

    /* JADX INFO: renamed from: $r8$lambda$dXKb-6WPTCOlaZjtAZfGPMwescE */
    public static /* synthetic */ void m341$r8$lambda$dXKb6WPTCOlaZjtAZfGPMwescE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApi + 43;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$U-97Gzps2_x1pXj8JntmgZc_H_o */
    public static /* synthetic */ Unit m340$r8$lambda$U97Gzps2_x1pXj8JntmgZc_H_o(SuitabilityChangePresenter suitabilityChangePresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(suitabilityChangePresenter, pair);
        int i4 = WakelockPlusApi + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$RBBdX5AY1iBv16knahrvX1K3qCs(SuitabilityChangePresenter suitabilityChangePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(suitabilityChangePresenter);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        int i5 = WakelockPlusApi + 21;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$QUXQ3Rto0A-_eC9LyMPtJTSqWkE */
    public static /* synthetic */ Unit m339$r8$lambda$QUXQ3Rto0A_eC9LyMPtJTSqWkE(SuitabilityChangePresenter suitabilityChangePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(suitabilityChangePresenter, th);
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$KbpCmlUNgJd-BKG-AsPy_N94fjo */
    public static /* synthetic */ Unit m338$r8$lambda$KbpCmlUNgJdBKGAsPy_N94fjo(SuitabilityChangePresenter suitabilityChangePresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(suitabilityChangePresenter);
        }
        IsEnabledMessageCompanion(suitabilityChangePresenter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$8Ldy9AL2_0OhGlTTJUkPcpWPHeI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, -813294899, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 813294900, zzqq.ColorUtilsCompanion());
            int i3 = 36 / 0;
        } else {
            ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, -813294899, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 813294900, zzqq.ColorUtilsCompanion());
        }
        int i4 = ToggleMessage + 23;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$5vKchW9pl6Udv4c2DJzaymMmMHY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }
}
