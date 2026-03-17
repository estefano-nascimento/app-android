package br.com.xpinc.pix.pix_charge.flow.presentation;

import androidx.view.MutableLiveData;
import androidx.view.ViewModelKt;
import br.com.xpinc.finance.navigations.model.pix.PixChargeVO;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.flow.domain.IPixChargeFlowInteractor;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState;
import br.com.xpinc.pix.pix_charge.flow.presentation.analytics.IPixChargeFlowAnalytics;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.model.PixKeyDropdownItem;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010#\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0007¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b\u001c\u0010(R \u0010+\u001a\b\u0012\u0004\u0012\u00020*0%8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b\u001d\u0010("}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/pix_charge/flow/domain/IPixChargeFlowInteractor;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "p2", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "p3", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/IPixChargeFlowAnalytics;", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "<init>", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/IPixChargeFlowInteractor;Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/IPixChargeFlowAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreate", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "", "", "IsEnabledMessage", "(Ljava/lang/Object;DLjava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/pix/pix_charge/flow/domain/IPixChargeFlowInteractor;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/IPixChargeFlowAnalytics;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApi", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModelState;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeFlowViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IPixChargeFlowInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DispatcherFacade ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Integer> WakelockPlusApi;
    private final IPixChargeFlowAnalytics IsEnabledMessage;
    private final GenerateQrCodeRequest IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PixChargeVO FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<PixChargeFlowViewModelState> Messages_gKt;
    private final IReporter WakelockPlusApiCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i6) | i7 | i3);
        int i9 = (~(i7 | (~i3))) | (~(i3 | i6));
        int i10 = (~(i6 | i5)) | i3;
        int i11 = i3 + i5 + i2 + ((-407681510) * i) + ((-298114539) * i4);
        int i12 = i11 * i11;
        int i13 = ((-1498977624) * i3) + 672923648 + (2103481690 * i5) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i2) + ((-328728576) * i) + ((-2108424192) * i4) + ((-1296629760) * i12);
        int i14 = ((i3 * 57881544) - 1472685786) + (i5 * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i2 * 57881749) + (i * 289608994) + (i4 * 969284153) + (i12 * 813891584);
        return i13 + ((i14 * i14) * 454098944) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    public static final /* synthetic */ DispatcherFacade ColorUtils(PixChargeFlowViewModel pixChargeFlowViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 21;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        DispatcherFacade dispatcherFacade = pixChargeFlowViewModel.ColorUtils;
        int i5 = i2 + 17;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return dispatcherFacade;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PixChargeFlowViewModel pixChargeFlowViewModel = (PixChargeFlowViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        IReporter iReporter = pixChargeFlowViewModel.WakelockPlusApiCompanion;
        if (i4 == 0) {
            int i5 = 95 / 0;
        }
        int i6 = i2 + 87;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return iReporter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ GenerateQrCodeRequest IsEnabledMessage(PixChargeFlowViewModel pixChargeFlowViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        GenerateQrCodeRequest generateQrCodeRequest = pixChargeFlowViewModel.IsEnabledMessageCompanion;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 21;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return generateQrCodeRequest;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixChargeFlowViewModel pixChargeFlowViewModel = (PixChargeFlowViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        IPixChargeFlowInteractor iPixChargeFlowInteractor = pixChargeFlowViewModel.ColorUtilsCompanion;
        int i5 = i2 + 115;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return iPixChargeFlowInteractor;
    }

    @Inject
    public PixChargeFlowViewModel(IPixChargeFlowInteractor iPixChargeFlowInteractor, GenerateQrCodeRequest generateQrCodeRequest, DispatcherFacade dispatcherFacade, PixChargeVO pixChargeVO, IPixChargeFlowAnalytics iPixChargeFlowAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iPixChargeFlowInteractor, "");
        Intrinsics.checkNotNullParameter(generateQrCodeRequest, "");
        Intrinsics.checkNotNullParameter(dispatcherFacade, "");
        Intrinsics.checkNotNullParameter(iPixChargeFlowAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iPixChargeFlowInteractor;
        this.IsEnabledMessageCompanion = generateQrCodeRequest;
        this.ColorUtils = dispatcherFacade;
        this.FlutterError = pixChargeVO;
        this.IsEnabledMessage = iPixChargeFlowAnalytics;
        this.WakelockPlusApiCompanion = iReporter;
        this.WakelockPlusApi = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0021 A[PHI: r1
      0x0021: PHI (r1v5 br.com.xpinc.finance.navigations.model.pix.PixChargeVO) = 
      (r1v4 br.com.xpinc.finance.navigations.model.pix.PixChargeVO)
      (r1v9 br.com.xpinc.finance.navigations.model.pix.PixChargeVO)
     binds: [B:23:0x001f, B:20:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel.ToggleMessage
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1a
            super.onCreate()
            br.com.xpinc.finance.navigations.model.pix.PixChargeVO r1 = r4.FlutterError
            r2 = 41
            int r2 = r2 / 0
            if (r1 == 0) goto L30
            goto L21
        L1a:
            super.onCreate()
            br.com.xpinc.finance.navigations.model.pix.PixChargeVO r1 = r4.FlutterError
            if (r1 == 0) goto L30
        L21:
            br.com.xpinc.pix.pix_charge.flow.presentation.analytics.IPixChargeFlowAnalytics r2 = r4.IsEnabledMessage
            r2.ColorUtilsCompanion()
            androidx.lifecycle.MutableLiveData<br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState> r2 = r4.Messages_gKt
            br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState$OnChargeVOReceived r3 = new br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState$OnChargeVOReceived
            r3.<init>(r1)
            r2.setValue(r3)
        L30:
            int r1 = br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel.Messages_gKt
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3f
            r0 = 23
            int r0 = r0 / 0
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel.onCreate():void");
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.Messages_gKt.setValue(new PixChargeFlowViewModelState.OnChangeToolbarTitle(p0));
        int i2 = ToggleMessage + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void IsEnabledMessage(Object p0, double p1, String p2) {
        PixKeyDropdownItem pixKeyDropdownItem;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (!(p0 instanceof PixKeyDropdownItem)) {
            pixKeyDropdownItem = null;
        } else {
            int i2 = Messages_gKt;
            int i3 = i2 + 85;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            pixKeyDropdownItem = (PixKeyDropdownItem) p0;
            int i5 = i2 + 1;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if (pixKeyDropdownItem != null) {
            int i7 = Messages_gKt + 41;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                this.IsEnabledMessageCompanion.setKey(pixKeyDropdownItem.getRealValue());
                this.IsEnabledMessageCompanion.setMaskedKey(pixKeyDropdownItem.getValue());
                int i8 = 71 / 0;
            } else {
                this.IsEnabledMessageCompanion.setKey(pixKeyDropdownItem.getRealValue());
                this.IsEnabledMessageCompanion.setMaskedKey(pixKeyDropdownItem.getValue());
            }
            int i9 = ToggleMessage + 35;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
        }
        this.IsEnabledMessageCompanion.setAmount(p1 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? Double.valueOf(p1) : null);
        this.IsEnabledMessageCompanion.setDescription(p2);
        this.Messages_gKt.setValue(PixChargeFlowViewModelState.OnGoToSummary.INSTANCE);
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new PixChargeFlowViewModel$onGenerateQrCodeClick$1(this, null), 3, null);
        int i2 = Messages_gKt + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final MutableLiveData<PixChargeFlowViewModelState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        MutableLiveData<PixChargeFlowViewModelState> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 91;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 55;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.WakelockPlusApi;
        int i5 = i2 + 41;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ IReporter ColorUtilsCompanion(PixChargeFlowViewModel pixChargeFlowViewModel) {
        return (IReporter) FlutterError(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{pixChargeFlowViewModel}, -2119260499, d.g.ColorUtils(), 2119260499, d.g.ColorUtils());
    }

    public static final /* synthetic */ IPixChargeFlowInteractor IsEnabledMessageCompanion(PixChargeFlowViewModel pixChargeFlowViewModel) {
        return (IPixChargeFlowInteractor) FlutterError(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{pixChargeFlowViewModel}, -240928716, d.g.ColorUtils(), 240928717, d.g.ColorUtils());
    }
}
