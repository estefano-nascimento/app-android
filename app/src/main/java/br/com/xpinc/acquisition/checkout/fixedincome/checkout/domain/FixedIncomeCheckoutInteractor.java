package br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutRepository;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/FixedIncomeCheckoutInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutRepository;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "p1", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;", "p2", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutRepository;Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "", "ColorUtils", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeCheckoutInteractor implements IFixedIncomeCheckoutInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FixedIncomeCheckoutRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DoRiskGeniusSimulate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionScreenMapper ColorUtilsCompanion;

    @Inject
    public FixedIncomeCheckoutInteractor(FixedIncomeCheckoutRepository fixedIncomeCheckoutRepository, AcquisitionScreenMapper acquisitionScreenMapper, DoRiskGeniusSimulate doRiskGeniusSimulate) {
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutRepository, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenMapper, "");
        Intrinsics.checkNotNullParameter(doRiskGeniusSimulate, "");
        this.IsEnabledMessageCompanion = fixedIncomeCheckoutRepository;
        this.ColorUtilsCompanion = acquisitionScreenMapper;
        this.FlutterError = doRiskGeniusSimulate;
    }

    private static final AcquisitionScreenVO IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AcquisitionScreenVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.IFixedIncomeCheckoutInteractor
    public final Single<AcquisitionScreenVO> FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOIsEnabledMessage = FixedIncomeCheckoutInteractor.IsEnabledMessage(this.FlutterError, (AcquisitionConfigResponse) obj);
                int i5 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionScreenVOIsEnabledMessage;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FixedIncomeCheckoutInteractor.FlutterError(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionScreenVO acquisitionScreenVOFlutterError = FixedIncomeCheckoutInteractor.FlutterError(function1, obj);
                int i4 = FlutterError + 65;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return acquisitionScreenVOFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final AcquisitionScreenVO FlutterError(FixedIncomeCheckoutInteractor fixedIncomeCheckoutInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO acquisitionScreenVOColorUtils = fixedIncomeCheckoutInteractor.ColorUtilsCompanion.ColorUtils(acquisitionConfigResponse);
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return acquisitionScreenVOColorUtils;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.IFixedIncomeCheckoutInteractor
    public final void ColorUtils(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i4 = IsEnabledMessage + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            this.FlutterError.ColorUtilsCompanion(p1.getTicker(), p1.getTermClass(), p1.getClassOrAsset(), p0, p1.isScheduledOrder(), p1.getShouldAuthorize());
            int i6 = FlutterError + 107;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public static /* synthetic */ AcquisitionScreenVO IsEnabledMessage(FixedIncomeCheckoutInteractor fixedIncomeCheckoutInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOFlutterError = FlutterError(fixedIncomeCheckoutInteractor, acquisitionConfigResponse);
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVOFlutterError;
    }

    public static /* synthetic */ AcquisitionScreenVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionScreenVOIsEnabledMessage;
        }
        throw null;
    }
}
