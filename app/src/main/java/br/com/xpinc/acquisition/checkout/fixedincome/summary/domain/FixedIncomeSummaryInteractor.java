package br.com.xpinc.acquisition.checkout.fixedincome.summary.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryRepository;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/FixedIncomeSummaryInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/IFixedIncomeSummaryInteractor;", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryRepository;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryRepository;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "ColorUtils", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeSummaryInteractor implements IFixedIncomeSummaryInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FixedIncomeSummaryRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AcquisitionScreenMapper ColorUtils;

    @Inject
    public FixedIncomeSummaryInteractor(AcquisitionScreenMapper acquisitionScreenMapper, FixedIncomeSummaryRepository fixedIncomeSummaryRepository) {
        Intrinsics.checkNotNullParameter(acquisitionScreenMapper, "");
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryRepository, "");
        this.ColorUtils = acquisitionScreenMapper;
        this.FlutterError = fixedIncomeSummaryRepository;
    }

    private static final AcquisitionScreenVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AcquisitionScreenVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) function1.invoke(obj);
        int i3 = 27 / 0;
        return acquisitionScreenVO;
    }

    private static final AcquisitionScreenVO FlutterError(FixedIncomeSummaryInteractor fixedIncomeSummaryInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeSummaryInteractor, "");
            Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
            return fixedIncomeSummaryInteractor.ColorUtils.ColorUtils(acquisitionConfigResponse);
        }
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        fixedIncomeSummaryInteractor.ColorUtils.ColorUtils(acquisitionConfigResponse);
        throw null;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.IFixedIncomeSummaryInteractor
    public final Single<AcquisitionScreenVO> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleFlutterError = this.FlutterError.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.FixedIncomeSummaryInteractor$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOColorUtilsCompanion = FixedIncomeSummaryInteractor.ColorUtilsCompanion(this.ColorUtils, (AcquisitionConfigResponse) obj);
                if (i4 == 0) {
                    int i5 = 64 / 0;
                }
                return acquisitionScreenVOColorUtilsCompanion;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.FixedIncomeSummaryInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return FixedIncomeSummaryInteractor.FlutterError(function12, obj);
                }
                FixedIncomeSummaryInteractor.FlutterError(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ AcquisitionScreenVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOColorUtils = ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        int i5 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
        return acquisitionScreenVOColorUtils;
    }

    public static /* synthetic */ AcquisitionScreenVO ColorUtilsCompanion(FixedIncomeSummaryInteractor fixedIncomeSummaryInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOFlutterError = FlutterError(fixedIncomeSummaryInteractor, acquisitionConfigResponse);
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVOFlutterError;
    }
}
