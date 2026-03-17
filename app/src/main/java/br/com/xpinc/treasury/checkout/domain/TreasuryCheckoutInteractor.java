package br.com.xpinc.treasury.checkout.domain;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import br.com.xpinc.treasury.checkout.data.ITreasuryCheckoutRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/treasury/checkout/domain/TreasuryCheckoutInteractor;", "Lbr/com/xpinc/treasury/checkout/domain/ITreasuryCheckoutInteractor;", "Lbr/com/xpinc/treasury/checkout/data/ITreasuryCheckoutRepository;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "p1", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;", "p2", "<init>", "(Lbr/com/xpinc/treasury/checkout/data/ITreasuryCheckoutRepository;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;)V", "", "Lio/reactivex/Single;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "", "IsEnabledMessageCompanion", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "Lbr/com/xpinc/treasury/checkout/data/ITreasuryCheckoutRepository;", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "FlutterError", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryCheckoutInteractor implements ITreasuryCheckoutInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DoRiskGeniusSimulate IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITreasuryCheckoutRepository ColorUtils;

    @Inject
    public TreasuryCheckoutInteractor(ITreasuryCheckoutRepository iTreasuryCheckoutRepository, IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> iMapper, DoRiskGeniusSimulate doRiskGeniusSimulate) {
        Intrinsics.checkNotNullParameter(iTreasuryCheckoutRepository, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(doRiskGeniusSimulate, "");
        this.ColorUtils = iTreasuryCheckoutRepository;
        this.FlutterError = iMapper;
        this.IsEnabledMessage = doRiskGeniusSimulate;
    }

    private static final AcquisitionScreenVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) function1.invoke(obj);
        int i4 = FlutterError + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVO;
    }

    @Override // br.com.xpinc.treasury.checkout.domain.ITreasuryCheckoutInteractor
    public final Single<AcquisitionScreenVO> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOFlutterError = TreasuryCheckoutInteractor.FlutterError(this.ColorUtils, (AcquisitionConfigResponse) obj);
                int i5 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 94 / 0;
                }
                return acquisitionScreenVOFlutterError;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                AcquisitionScreenVO acquisitionScreenVOIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    acquisitionScreenVOIsEnabledMessageCompanion = TreasuryCheckoutInteractor.IsEnabledMessageCompanion(function1, obj);
                    int i4 = 59 / 0;
                } else {
                    acquisitionScreenVOIsEnabledMessageCompanion = TreasuryCheckoutInteractor.IsEnabledMessageCompanion(function1, obj);
                }
                int i5 = ColorUtils + 51;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 84 / 0;
                }
                return acquisitionScreenVOIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final AcquisitionScreenVO ColorUtilsCompanion(TreasuryCheckoutInteractor treasuryCheckoutInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO map = treasuryCheckoutInteractor.FlutterError.map(acquisitionConfigResponse);
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // br.com.xpinc.treasury.checkout.domain.ITreasuryCheckoutInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(double r11, br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO r13) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor.FlutterError
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r4 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            int r1 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r1 <= 0) goto L3b
            goto L21
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            int r1 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r1 <= 0) goto L3b
        L21:
            br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate r2 = r10.IsEnabledMessage
            java.lang.String r3 = r13.getTicker()
            java.lang.String r4 = r13.getTermClass()
            java.lang.String r5 = r13.getClassOrAsset()
            boolean r8 = r13.isScheduledOrder()
            boolean r9 = r13.getShouldAuthorize()
            r6 = r11
            r2.ColorUtilsCompanion(r3, r4, r5, r6, r8, r9)
        L3b:
            int r11 = br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor.FlutterError
            int r11 = r11 + 57
            int r12 = r11 % 128
            br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor.IsEnabledMessageCompanion = r12
            int r11 = r11 % r0
            if (r11 == 0) goto L47
            return
        L47:
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor.IsEnabledMessageCompanion(double, br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO):void");
    }

    public static /* synthetic */ AcquisitionScreenVO FlutterError(TreasuryCheckoutInteractor treasuryCheckoutInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(treasuryCheckoutInteractor, acquisitionConfigResponse);
        }
        ColorUtilsCompanion(treasuryCheckoutInteractor, acquisitionConfigResponse);
        throw null;
    }

    public static /* synthetic */ AcquisitionScreenVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return acquisitionScreenVOFlutterError;
    }
}
