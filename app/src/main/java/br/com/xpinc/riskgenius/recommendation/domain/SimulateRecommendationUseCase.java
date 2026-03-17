package br.com.xpinc.riskgenius.recommendation.domain;

import br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent;
import br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContentKt;
import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import br.com.xpinc.riskgenius.simulate.model.SimulateResultVO;
import io.reactivex.Scheduler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/domain/SimulateRecommendationUseCase;", "", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "p0", "Lio/reactivex/Scheduler;", "p1", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;Lio/reactivex/Scheduler;)V", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "IsEnabledMessageCompanion", "FlutterError", "Lio/reactivex/Scheduler;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateRecommendationUseCase {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ISimulateRepository IsEnabledMessageCompanion;

    @Inject
    public SimulateRecommendationUseCase(ISimulateRepository iSimulateRepository, Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(iSimulateRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        this.IsEnabledMessageCompanion = iSimulateRepository;
        this.IsEnabledMessage = scheduler;
    }

    private static final RiskSimulateRecommendationContent IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RiskSimulateRecommendationContent riskSimulateRecommendationContent = (RiskSimulateRecommendationContent) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return riskSimulateRecommendationContent;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final RiskSimulateRecommendationContent ColorUtilsCompanion(SimulateResultVO simulateResultVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(simulateResultVO, "");
            RiskSimulateRecommendationContentKt.ColorUtilsCompanion(simulateResultVO.getContent());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(simulateResultVO, "");
        RiskSimulateRecommendationContent riskSimulateRecommendationContentColorUtilsCompanion = RiskSimulateRecommendationContentKt.ColorUtilsCompanion(simulateResultVO.getContent());
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return riskSimulateRecommendationContentColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/domain/SimulateRecommendationUseCase$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 9;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ RiskSimulateRecommendationContent ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(function1, obj);
            throw null;
        }
        RiskSimulateRecommendationContent riskSimulateRecommendationContentIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return riskSimulateRecommendationContentIsEnabledMessageCompanion;
    }

    public static /* synthetic */ RiskSimulateRecommendationContent ColorUtils(SimulateResultVO simulateResultVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(simulateResultVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RiskSimulateRecommendationContent riskSimulateRecommendationContentColorUtilsCompanion = ColorUtilsCompanion(simulateResultVO);
        int i3 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return riskSimulateRecommendationContentColorUtilsCompanion;
    }
}
