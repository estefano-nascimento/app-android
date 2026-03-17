package br.com.xpinc.credit.rotativeloan.presentation.contracts.details;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.di.contracts.details.RotativeLoanContractsDetailsQualifier;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsDetailsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.analytics.RotativeLoanContractsDetailsAnalytics;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u0006*\u00020\u001b0\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsDetailsRepository;", "p1", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalytics;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsDetailsRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "FlutterError", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsDetailsRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalytics;", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewState;", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApi", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsDetailsViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<RotativeLoanContractsDetailsViewState> WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RotativeLoanContractsDetailsAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RotativeLoanContractsDetailsRepository ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i | i2);
        int i8 = (~i3) | (~i2);
        int i9 = (~i8) | i;
        int i10 = (~(i2 | i3)) | (~((~i) | i3)) | (~(i8 | i));
        int i11 = i3 + i + i5 + ((-101282902) * i6) + ((-829309908) * i4);
        int i12 = i11 * i11;
        int i13 = ((i3 * 42798203) - 224002048) + (42798203 * i) + ((-1233194106) * i7) + (1828579084 * i9) + (1233194106 * i10) + ((-1190395904) * i5) + (1710751744 * i6) + ((-1643118592) * i4) + ((-1134166016) * i12);
        int i14 = (i3 * 1745018779) + 1790267665 + (i * 1745018779) + (i7 * (-58)) + (i9 * PaymentManager.ERROR_SPAY_RESET) + (i10 * 58) + (i5 * 1745018721) + (i6 * (-1587019414)) + (i4 * (-1871011668)) + (i12 * 1017511936);
        int i15 = i13 + (i14 * i14 * (-1139146752));
        return i15 != 1 ? i15 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public RotativeLoanContractsDetailsViewModel(@RotativeLoanContractsDetailsQualifier String str, RotativeLoanContractsDetailsRepository rotativeLoanContractsDetailsRepository, RotativeLoanContractsDetailsAnalytics rotativeLoanContractsDetailsAnalytics, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = str;
        this.ColorUtilsCompanion = rotativeLoanContractsDetailsRepository;
        this.IsEnabledMessage = rotativeLoanContractsDetailsAnalytics;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtils = scheduler2;
        this.WakelockPlusApi = new MutableLiveData<>(new RotativeLoanContractsDetailsViewState(false, false, false, null, null, null, null, 127, null));
        IsEnabledMessage();
    }

    public final LiveData<RotativeLoanContractsDetailsViewState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<RotativeLoanContractsDetailsViewState> mutableLiveData = this.WakelockPlusApi;
        int i5 = i3 + 75;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 74 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r3
      0x0034: PHI (r3v5 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState>) = 
      (r3v1 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState>)
      (r3v6 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState>)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[PHI: r1 r3
      0x002f: PHI (r1v6 br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState) = 
      (r1v5 br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState)
      (r1v11 br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r3v2 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState>) = 
      (r3v1 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState>)
      (r3v6 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState>)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel.WakelockPlusApi
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState> r3 = r3.WakelockPlusApi
            java.lang.Object r1 = r3.getValue()
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState r1 = (br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState) r1
            r2 = 47
            int r2 = r2 / 0
            if (r1 == 0) goto L34
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState> r3 = r3.WakelockPlusApi
            java.lang.Object r1 = r3.getValue()
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState r1 = (br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState) r1
            if (r1 == 0) goto L34
        L2f:
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewState r0 = r1.ToggleMessageCompanion()
            goto L43
        L34:
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel.ToggleMessageCompanion
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L42
            r0 = 3
            int r0 = r0 / 5
        L42:
            r0 = 0
        L43:
            r3.setValue(r0)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel.IsEnabledMessage(br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel):kotlin.Unit");
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel, RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel) {
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsViewModel, "");
        MutableLiveData<RotativeLoanContractsDetailsViewState> mutableLiveData = rotativeLoanContractsDetailsViewModel.WakelockPlusApi;
        if (mutableLiveData.getValue() != null) {
            Intrinsics.checkNotNull(rotativeLoanContractsDetailsModel);
            rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion = RotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion(rotativeLoanContractsDetailsModel);
        } else {
            int i4 = WakelockPlusApi + 117;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion = null;
        }
        mutableLiveData.setValue(rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion);
        Unit unit = Unit.INSTANCE;
        int i6 = ToggleMessageCompanion + 103;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 0 / 0;
        }
    }

    private static final Unit FlutterError(RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessageCompanion = i2 % 128;
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewStateFlutterError = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsViewModel, "");
            rotativeLoanContractsDetailsViewModel.WakelockPlusApi.getValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsViewModel, "");
        MutableLiveData<RotativeLoanContractsDetailsViewState> mutableLiveData = rotativeLoanContractsDetailsViewModel.WakelockPlusApi;
        RotativeLoanContractsDetailsViewState value = mutableLiveData.getValue();
        if (value != null) {
            Intrinsics.checkNotNull(th);
            rotativeLoanContractsDetailsViewStateFlutterError = value.FlutterError(ThrowableExtKt.ColorUtils(th));
        }
        mutableLiveData.setValue(rotativeLoanContractsDetailsViewStateFlutterError);
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        Single<RotativeLoanContractsDetailsModel> singleObserveOn = this.ColorUtilsCompanion.IsEnabledMessage(this.FlutterError).subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) RotativeLoanContractsDetailsViewModel.IsEnabledMessage(-406055854, new Object[]{this.IsEnabledMessage}, FinanceStringExtKt.IsEnabledMessage(), 406055854, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
                }
                int i4 = 59 / 0;
                return (Unit) RotativeLoanContractsDetailsViewModel.IsEnabledMessage(-406055854, new Object[]{this.IsEnabledMessage}, FinanceStringExtKt.IsEnabledMessage(), 406055854, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
            }
        };
        Single<RotativeLoanContractsDetailsModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanContractsDetailsViewModel.IsEnabledMessage(1759963583, new Object[]{function1, obj}, FinanceStringExtKt.IsEnabledMessage(), -1759963581, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
                int i5 = IsEnabledMessageCompanion + 43;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanContractsDetailsViewModel.ColorUtils(this.IsEnabledMessageCompanion, (RotativeLoanContractsDetailsModel) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = RotativeLoanContractsDetailsViewModel.ColorUtils(this.IsEnabledMessageCompanion, (RotativeLoanContractsDetailsModel) obj);
                int i4 = ColorUtils + 57;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 71 / 0;
                }
                return unitColorUtils;
            }
        };
        Consumer<? super RotativeLoanContractsDetailsModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanContractsDetailsViewModel.IsEnabledMessageCompanion(function12, obj);
                    int i4 = 1 / 0;
                } else {
                    RotativeLoanContractsDetailsViewModel.IsEnabledMessageCompanion(function12, obj);
                }
                int i5 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanContractsDetailsViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 41;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 15 / 0;
                }
                return unitColorUtils;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanContractsDetailsViewModel.FlutterError(function13, obj);
                    int i4 = 56 / 0;
                } else {
                    RotativeLoanContractsDetailsViewModel.FlutterError(function13, obj);
                }
                int i5 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel = (RotativeLoanContractsDetailsViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            rotativeLoanContractsDetailsViewModel.IsEnabledMessage.FlutterError(str);
            int i3 = 53 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            rotativeLoanContractsDetailsViewModel.IsEnabledMessage.FlutterError(str);
        }
        int i4 = ToggleMessageCompanion + 43;
        WakelockPlusApi = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel = (RotativeLoanContractsDetailsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanContractsDetailsViewModel);
        int i4 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(String p0) {
        IsEnabledMessage(-227270431, new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage(), 227270432, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(rotativeLoanContractsDetailsViewModel, th);
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel, RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanContractsDetailsViewModel, rotativeLoanContractsDetailsModel);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanContractsDetailsViewModel rotativeLoanContractsDetailsViewModel) {
        return (Unit) IsEnabledMessage(-406055854, new Object[]{rotativeLoanContractsDetailsViewModel}, FinanceStringExtKt.IsEnabledMessage(), 406055854, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        int i5 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
    }
}
