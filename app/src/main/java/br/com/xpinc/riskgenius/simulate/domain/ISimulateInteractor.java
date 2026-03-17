package br.com.xpinc.riskgenius.simulate.domain;

import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateRiskContent;
import io.reactivex.Maybe;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateInteractor;", "", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;)Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "()Lio/reactivex/Maybe;", "", "ColorUtilsCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ISimulateInteractor {
    Maybe<SimulateRiskContent> ColorUtils();

    Single<SimulateRiskContent> ColorUtils(RequestSimulate p0);

    void ColorUtilsCompanion();
}
