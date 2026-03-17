package br.com.xpinc.treasury.scheduler.domain;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionValidateDateResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/domain/TreasurySchedulerInteractor;", "Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "p0", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;)V", "", "", "Lio/reactivex/Single;", "IsEnabledMessage", "(Ljava/lang/String;D)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySchedulerInteractor implements ITreasurySchedulerInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITreasurySchedulerRepository IsEnabledMessageCompanion;

    @Inject
    public TreasurySchedulerInteractor(IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> iMapper, ITreasurySchedulerRepository iTreasurySchedulerRepository) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iTreasurySchedulerRepository, "");
        this.ColorUtilsCompanion = iMapper;
        this.IsEnabledMessageCompanion = iTreasurySchedulerRepository;
    }

    private static final AcquisitionScreenVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AcquisitionScreenVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final AcquisitionScreenVO IsEnabledMessage(TreasurySchedulerInteractor treasurySchedulerInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO map = treasurySchedulerInteractor.ColorUtilsCompanion.map(acquisitionConfigResponse);
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return map;
        }
        throw null;
    }

    @Override // br.com.xpinc.treasury.scheduler.domain.ITreasurySchedulerInteractor
    public final Single<AcquisitionScreenVO> IsEnabledMessage(String p0, double p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.scheduler.domain.TreasurySchedulerInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasurySchedulerInteractor treasurySchedulerInteractor = this.IsEnabledMessage;
                AcquisitionConfigResponse acquisitionConfigResponse = (AcquisitionConfigResponse) obj;
                if (i4 == 0) {
                    return TreasurySchedulerInteractor.IsEnabledMessageCompanion(treasurySchedulerInteractor, acquisitionConfigResponse);
                }
                TreasurySchedulerInteractor.IsEnabledMessageCompanion(treasurySchedulerInteractor, acquisitionConfigResponse);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.treasury.scheduler.domain.TreasurySchedulerInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    TreasurySchedulerInteractor.IsEnabledMessageCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionScreenVO acquisitionScreenVOIsEnabledMessageCompanion = TreasurySchedulerInteractor.IsEnabledMessageCompanion(function1, obj);
                int i4 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return acquisitionScreenVOIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.treasury.scheduler.domain.ITreasurySchedulerInteractor
    public final Single<AcquisitionValidateDateResponse> ColorUtils(String p0, String p1) {
        Single<AcquisitionValidateDateResponse> singleColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0, p1);
            int i3 = 99 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0, p1);
        }
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    public static /* synthetic */ AcquisitionScreenVO IsEnabledMessageCompanion(TreasurySchedulerInteractor treasurySchedulerInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOIsEnabledMessage = IsEnabledMessage(treasurySchedulerInteractor, acquisitionConfigResponse);
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVOIsEnabledMessage;
    }

    public static /* synthetic */ AcquisitionScreenVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOFlutterError = FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionScreenVOFlutterError;
        }
        throw null;
    }
}
