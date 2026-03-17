package br.com.xpinc.treasury.summary.domain;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.summary.data.ITreasurySummaryRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/treasury/summary/domain/TreasurySummaryInteractor;", "Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "p0", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryRepository;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryRepository;)V", "", "", "p2", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySummaryInteractor implements ITreasurySummaryInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITreasurySummaryRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> IsEnabledMessage;

    @Inject
    public TreasurySummaryInteractor(IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> iMapper, ITreasurySummaryRepository iTreasurySummaryRepository) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iTreasurySummaryRepository, "");
        this.IsEnabledMessage = iMapper;
        this.ColorUtilsCompanion = iTreasurySummaryRepository;
    }

    private static final AcquisitionScreenVO IsEnabledMessage(TreasurySummaryInteractor treasurySummaryInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO map = treasurySummaryInteractor.IsEnabledMessage.map(acquisitionConfigResponse);
        int i4 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    private static final AcquisitionScreenVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AcquisitionScreenVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) function1.invoke(obj);
        int i3 = 76 / 0;
        return acquisitionScreenVO;
    }

    @Override // br.com.xpinc.treasury.summary.domain.ITreasurySummaryInteractor
    public final Single<AcquisitionScreenVO> IsEnabledMessageCompanion(String p0, double p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.summary.domain.TreasurySummaryInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasurySummaryInteractor.ColorUtils(this.FlutterError, (AcquisitionConfigResponse) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionScreenVO acquisitionScreenVOColorUtils = TreasurySummaryInteractor.ColorUtils(this.FlutterError, (AcquisitionConfigResponse) obj);
                int i4 = IsEnabledMessageCompanion + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return acquisitionScreenVOColorUtils;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.treasury.summary.domain.TreasurySummaryInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOIsEnabledMessage = TreasurySummaryInteractor.IsEnabledMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionScreenVOIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionScreenVO IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionScreenVOIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionScreenVO ColorUtils(TreasurySummaryInteractor treasurySummaryInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOIsEnabledMessage = IsEnabledMessage(treasurySummaryInteractor, acquisitionConfigResponse);
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionScreenVOIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
