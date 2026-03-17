package br.com.xpinc.acquisition.checkout.fixedincome.term.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.checkout.fixedincome.term.data.IFixedIncomeTermRepository;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/FixedIncomeTermInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/IFixedIncomeTermInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/IFixedIncomeTermRepository;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/IFixedIncomeTermRepository;Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/IFixedIncomeTermRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeTermInteractor implements IFixedIncomeTermInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AcquisitionScreenMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IFixedIncomeTermRepository ColorUtils;

    @Inject
    public FixedIncomeTermInteractor(IFixedIncomeTermRepository iFixedIncomeTermRepository, AcquisitionScreenMapper acquisitionScreenMapper) {
        Intrinsics.checkNotNullParameter(iFixedIncomeTermRepository, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenMapper, "");
        this.ColorUtils = iFixedIncomeTermRepository;
        this.ColorUtilsCompanion = acquisitionScreenMapper;
    }

    private static final AcquisitionScreenVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) function1.invoke(obj);
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return acquisitionScreenVO;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.term.domain.IFixedIncomeTermInteractor
    public final Single<AcquisitionScreenVO> ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.domain.FixedIncomeTermInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    FixedIncomeTermInteractor.ColorUtils(this.FlutterError, (AcquisitionConfigResponse) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionScreenVO acquisitionScreenVOColorUtils = FixedIncomeTermInteractor.ColorUtils(this.FlutterError, (AcquisitionConfigResponse) obj);
                int i4 = IsEnabledMessage + 39;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 92 / 0;
                }
                return acquisitionScreenVOColorUtils;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.domain.FixedIncomeTermInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOFlutterError = FixedIncomeTermInteractor.FlutterError(function1, obj);
                int i5 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionScreenVOFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
        return map;
    }

    private static final AcquisitionScreenVO IsEnabledMessageCompanion(FixedIncomeTermInteractor fixedIncomeTermInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO acquisitionScreenVOColorUtils = fixedIncomeTermInteractor.ColorUtilsCompanion.ColorUtils(acquisitionConfigResponse);
        int i4 = IsEnabledMessage + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVOColorUtils;
    }

    public static /* synthetic */ AcquisitionScreenVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionScreenVO ColorUtils(FixedIncomeTermInteractor fixedIncomeTermInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(fixedIncomeTermInteractor, acquisitionConfigResponse);
        int i4 = FlutterError + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return acquisitionScreenVOIsEnabledMessageCompanion;
    }
}
