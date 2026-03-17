package br.com.xpinc.pix.pix_charge.qrcode.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModelState;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0011\u0010\u0017R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00190\u00128GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "p0", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/IPixChargeQrCodeUIModel;", "p1", "<init>", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/IPixChargeQrCodeUIModel;)V", "", "onCreate", "()V", "WakelockPlusApi", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "FlutterError", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/IPixChargeQrCodeUIModel;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModelState;", "IsEnabledMessage", "Lkotlin/Lazy;", "ToggleMessage", "()Landroidx/lifecycle/MutableLiveData;", "ColorUtils", "Lbr/com/xpinc/pix/pix_charge/qrcode/domain/model/QrCodeToShareVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeQrCodeViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final QrCodeData FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IPixChargeQrCodeUIModel IsEnabledMessageCompanion;
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i3 | i7);
        int i9 = i5 | i8;
        int i10 = ~i5;
        int i11 = i8 | (~(i7 | i10));
        int i12 = (~(i7 | i5)) | (~(i10 | i2));
        int i13 = i2 + i5 + i + (513088896 * i4) + ((-1342203445) * i6);
        int i14 = i13 * i13;
        int i15 = (665020156 * i2) + 661520384 + (1303681286 * i5) + ((-638661130) * i9) + (638661130 * i11) + (319330565 * i12) + (984350720 * i) + ((-771751936) * i4) + (1382285312 * i6) + ((-350355456) * i14);
        int i16 = ((i2 * (-363642324)) - 614971735) + (i5 * (-363641282)) + (i9 * (-1042)) + (i11 * 1042) + (i12 * 521) + (i * (-363641803)) + (i4 * (-2127225984)) + (i6 * (-1080704249)) + (i14 * (-1523187712));
        if (i15 + (i16 * i16 * (-227409920)) == 1) {
            return ColorUtilsCompanion(objArr);
        }
        PixChargeQrCodeViewModel pixChargeQrCodeViewModel = (PixChargeQrCodeViewModel) objArr[0];
        int i17 = 2 % 2;
        int i18 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i18 % 128;
        int i19 = i18 % 2;
        MutableLiveData mutableLiveData = (MutableLiveData) pixChargeQrCodeViewModel.ColorUtilsCompanion.getValue();
        int i20 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i20 % 128;
        int i21 = i20 % 2;
        return mutableLiveData;
    }

    @Inject
    public PixChargeQrCodeViewModel(QrCodeData qrCodeData, IPixChargeQrCodeUIModel iPixChargeQrCodeUIModel) {
        Intrinsics.checkNotNullParameter(qrCodeData, "");
        Intrinsics.checkNotNullParameter(iPixChargeQrCodeUIModel, "");
        this.FlutterError = qrCodeData;
        this.IsEnabledMessageCompanion = iPixChargeQrCodeUIModel;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 111;
                FlutterError = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    PixChargeQrCodeViewModel.ColorUtilsCompanion();
                    throw null;
                }
                MutableLiveData mutableLiveDataColorUtilsCompanion = PixChargeQrCodeViewModel.ColorUtilsCompanion();
                int i3 = ColorUtils + 15;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return mutableLiveDataColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    PixChargeQrCodeViewModel.IsEnabledMessage();
                    obj.hashCode();
                    throw null;
                }
                MutableLiveData mutableLiveDataIsEnabledMessage = PixChargeQrCodeViewModel.IsEnabledMessage();
                int i3 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return mutableLiveDataIsEnabledMessage;
                }
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 65;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    PixChargeQrCodeViewModel.FlutterError();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                MutableLiveData mutableLiveDataFlutterError = PixChargeQrCodeViewModel.FlutterError();
                int i3 = IsEnabledMessageCompanion + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return mutableLiveDataFlutterError;
            }
        });
    }

    private static final MutableLiveData WakelockPlusApiCodec() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<PixChargeQrCodeViewModelState> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<PixChargeQrCodeViewModelState> mutableLiveData = (MutableLiveData) this.IsEnabledMessage.getValue();
        int i3 = Messages_gKt + 75;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<QrCodeData> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<QrCodeData> mutableLiveData = (MutableLiveData) this.ColorUtils.getValue();
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData Messages_gKt() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().setValue(this.FlutterError);
        ((MutableLiveData) ColorUtilsCompanion(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 819718262, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}, -819718262, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion())).setValue(this.IsEnabledMessageCompanion.ColorUtils(this.FlutterError));
        int i4 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PixChargeQrCodeViewModel pixChargeQrCodeViewModel = (PixChargeQrCodeViewModel) objArr[0];
        int i = 2 % 2;
        pixChargeQrCodeViewModel.ToggleMessage().setValue(new PixChargeQrCodeViewModelState.OnShareQrCode(pixChargeQrCodeViewModel.FlutterError.getQrcodeBase64()));
        int i2 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ToggleMessage().setValue(new PixChargeQrCodeViewModelState.OnShareCode(this.FlutterError.getQrcodePayload(), this.IsEnabledMessageCompanion.FlutterError()));
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void WakelockPlusApi() {
        ColorUtilsCompanion(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1539011512, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}, 1539011513, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    public final MutableLiveData<QrCodeToShareVO> ColorUtils() {
        return (MutableLiveData) ColorUtilsCompanion(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 819718262, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}, -819718262, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataMessages_gKt = Messages_gKt();
        int i4 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataMessages_gKt;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i4 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataToggleMessageCompanion;
        }
        throw null;
    }
}
