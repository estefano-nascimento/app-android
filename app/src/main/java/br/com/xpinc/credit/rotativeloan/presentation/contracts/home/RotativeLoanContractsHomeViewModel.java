package br.com.xpinc.credit.rotativeloan.presentation.contracts.home;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsHomeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006*\u00020\u001e0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0!8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020%0!8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\""}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsHomeRepository;", "p0", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalytics;", "p1", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsHomeRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalytics;Lbr/com/xpinc/mobile/commons/cache/ICache;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "ColorUtils", "()V", "", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "WakelockPlusApi", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsHomeRepository;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalytics;", "FlutterError", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ToggleMessage", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "Landroidx/lifecycle/MutableLiveData;", "ToggleMessageCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewAction;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomeViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final ICache ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<RotativeLoanContractsHomeViewState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanContractsHomeViewAction> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RotativeLoanContractsHomeAnalytics FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RotativeLoanContractsHomeRepository IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i));
        int i10 = ~((~i) | i4 | i5);
        int i11 = i9 | i10;
        int i12 = (~(i | i8 | i4)) | i10;
        int i13 = i4 | i5;
        int i14 = i4 + i5 + i2 + ((-1865910757) * i6) + ((-1665280692) * i3);
        int i15 = i14 * i14;
        int i16 = ((i4 * (-906343980)) - 215482368) + ((-906343980) * i5) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i2) + ((-1540882432) * i6) + ((-912261120) * i3) + (1566179328 * i15);
        int i17 = (i4 * (-52584228)) + 761582770 + (i5 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i2 * (-52583813)) + (i6 * (-195242759)) + (i3 * 1657508740) + (i15 * (-834797568));
        int i18 = i16 + (i17 * i17 * 1251344384);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public RotativeLoanContractsHomeViewModel(RotativeLoanContractsHomeRepository rotativeLoanContractsHomeRepository, RotativeLoanContractsHomeAnalytics rotativeLoanContractsHomeAnalytics, ICache iCache, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeAnalytics, "");
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = rotativeLoanContractsHomeRepository;
        this.FlutterError = rotativeLoanContractsHomeAnalytics;
        this.ColorUtils = iCache;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ToggleMessageCompanion = new MutableLiveData<>(new RotativeLoanContractsHomeViewState(null, null, 3, null));
        this.Messages_gKt = new SingleLiveEvent<>();
        ColorUtils();
    }

    public final LiveData<RotativeLoanContractsHomeViewState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion;
        }
        MutableLiveData<RotativeLoanContractsHomeViewState> mutableLiveData = this.ToggleMessageCompanion;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<RotativeLoanContractsHomeViewAction> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            SingleLiveEvent<RotativeLoanContractsHomeViewAction> singleLiveEvent = this.Messages_gKt;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<RotativeLoanContractsHomeViewAction> singleLiveEvent2 = this.Messages_gKt;
        int i4 = i3 + 83;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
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

    private static final Unit ColorUtils(RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel) {
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewStateColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeViewModel, "");
        MutableLiveData<RotativeLoanContractsHomeViewState> mutableLiveData = rotativeLoanContractsHomeViewModel.ToggleMessageCompanion;
        if (mutableLiveData.getValue() != null) {
            int i4 = Messages_gKt + 81;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                rotativeLoanContractsHomeViewStateColorUtilsCompanion = RotativeLoanContractsHomeViewState.ColorUtilsCompanion();
                int i5 = 18 / 0;
            } else {
                rotativeLoanContractsHomeViewStateColorUtilsCompanion = RotativeLoanContractsHomeViewState.ColorUtilsCompanion();
            }
        } else {
            rotativeLoanContractsHomeViewStateColorUtilsCompanion = null;
        }
        mutableLiveData.setValue(rotativeLoanContractsHomeViewStateColorUtilsCompanion);
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040 A[PHI: r1
      0x0040: PHI (r1v10 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState>) = 
      (r1v2 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState>)
      (r1v11 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState>)
     binds: [B:8:0x0036, B:5:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038 A[PHI: r1
      0x0038: PHI (r1v3 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState>) = 
      (r1v2 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState>)
      (r1v11 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState>)
     binds: [B:8:0x0036, B:5:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel r1 = (br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel) r1
            r2 = 1
            r5 = r5[r2]
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel r5 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel.WakelockPlusApiCompanion
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel.Messages_gKt = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 != 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState> r1 = r1.ToggleMessageCompanion
            java.lang.Object r3 = r1.getValue()
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState r3 = (br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState) r3
            r4 = 23
            int r4 = r4 / r0
            if (r3 == 0) goto L40
            goto L38
        L2b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState> r1 = r1.ToggleMessageCompanion
            java.lang.Object r3 = r1.getValue()
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState r3 = (br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState) r3
            if (r3 == 0) goto L40
        L38:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState r5 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewState.FlutterError(r5)
            goto L41
        L40:
            r5 = 0
        L41:
            r1.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel.WakelockPlusApiCompanion
            int r1 = r1 + 77
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel.Messages_gKt = r3
            int r1 = r1 % r2
            if (r1 != 0) goto L54
            r1 = 63
            int r1 = r1 / r0
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel = (RotativeLoanContractsHomeViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeViewModel, "");
        MutableLiveData<RotativeLoanContractsHomeViewState> mutableLiveData = rotativeLoanContractsHomeViewModel.ToggleMessageCompanion;
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewStateColorUtilsCompanion = null;
        if (mutableLiveData.getValue() != null) {
            int i4 = Messages_gKt + 29;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.checkNotNull(th);
                RotativeLoanContractsHomeViewState.ColorUtilsCompanion(ThrowableExtKt.ColorUtils(th));
                rotativeLoanContractsHomeViewStateColorUtilsCompanion.hashCode();
                throw null;
            }
            Intrinsics.checkNotNull(th);
            rotativeLoanContractsHomeViewStateColorUtilsCompanion = RotativeLoanContractsHomeViewState.ColorUtilsCompanion(ThrowableExtKt.ColorUtils(th));
        }
        mutableLiveData.setValue(rotativeLoanContractsHomeViewStateColorUtilsCompanion);
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        Single<RotativeLoanContractsHomeModel> singleObserveOn = this.IsEnabledMessage.ColorUtils().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanContractsHomeViewModel.FlutterError(this.IsEnabledMessageCompanion);
                    throw null;
                }
                Unit unitFlutterError = RotativeLoanContractsHomeViewModel.FlutterError(this.IsEnabledMessageCompanion);
                int i4 = ColorUtils + 115;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Single<RotativeLoanContractsHomeModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanContractsHomeViewModel.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                RotativeLoanContractsHomeViewModel.ColorUtilsCompanion(function1, obj);
                int i4 = FlutterError + 73;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 45 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RotativeLoanContractsHomeViewModel.IsEnabledMessage(this.ColorUtils, (RotativeLoanContractsHomeModel) obj);
                int i5 = FlutterError + 61;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super RotativeLoanContractsHomeModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanContractsHomeViewModel.FlutterError(function12, obj);
                if (i4 == 0) {
                    int i5 = 88 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanContractsHomeViewModel.ColorUtils(this.FlutterError, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 89;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 82 / 0;
                }
                return unitColorUtils;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanContractsHomeViewModel.IsEnabledMessage(function13, obj);
                int i5 = FlutterError + 93;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.ColorUtils(p0);
        int i4 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            bool = (Boolean) this.ColorUtils.ColorUtils("credit_update_screen_cache");
            int i3 = 47 / 0;
            if (bool == null) {
                return;
            }
        } else {
            bool = (Boolean) this.ColorUtils.ColorUtils("credit_update_screen_cache");
            if (bool == null) {
                return;
            }
        }
        int i4 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            bool.booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!bool.booleanValue()) {
            return;
        }
        int i5 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        ColorUtils();
        this.ColorUtils.IsEnabledMessageCompanion("credit_update_screen_cache");
    }

    public final void IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!StringsKt.contains$default((CharSequence) p0, (CharSequence) "rotative-loan-contracts-details", false, 2, (Object) null)) {
            this.FlutterError.FlutterError(p1);
        } else {
            this.FlutterError.IsEnabledMessage(p1);
            int i4 = WakelockPlusApiCompanion + 35;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        this.Messages_gKt.setValue(new RotativeLoanContractsHomeViewAction.NavigateDeeplink(p0));
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 246135443, -246135442, new Object[]{function1, obj}, PdfViewerRepositoryImpl.FlutterError());
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel, Throwable th) {
        return (Unit) FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 278119194, -278119194, new Object[]{rotativeLoanContractsHomeViewModel, th}, PdfViewerRepositoryImpl.FlutterError());
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel, RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel) {
        return (Unit) FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1286244176, 1286244178, new Object[]{rotativeLoanContractsHomeViewModel, rotativeLoanContractsHomeModel}, PdfViewerRepositoryImpl.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 278119194, -278119194, new Object[]{rotativeLoanContractsHomeViewModel, th}, PdfViewerRepositoryImpl.FlutterError());
        int i4 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel, RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = rotativeLoanContractsHomeViewModel;
            objArr[1] = rotativeLoanContractsHomeModel;
            obj.hashCode();
            throw null;
        }
        objArr[0] = rotativeLoanContractsHomeViewModel;
        objArr[1] = rotativeLoanContractsHomeModel;
        Unit unit = (Unit) FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1286244176, 1286244178, objArr, PdfViewerRepositoryImpl.FlutterError());
        int i3 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 246135443, -246135442, new Object[]{function1, obj}, PdfViewerRepositoryImpl.FlutterError());
            throw null;
        }
        FlutterError(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 246135443, -246135442, new Object[]{function1, obj}, PdfViewerRepositoryImpl.FlutterError());
        int i3 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(rotativeLoanContractsHomeViewModel);
        }
        ColorUtils(rotativeLoanContractsHomeViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
