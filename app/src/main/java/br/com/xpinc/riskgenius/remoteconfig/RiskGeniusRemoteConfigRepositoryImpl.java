package br.com.xpinc.riskgenius.remoteconfig;

import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import io.reactivex.Maybe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepositoryImpl;", "Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;", "p0", "p1", "<init>", "(Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;)V", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;", "ColorUtilsCompanion", "()Lio/reactivex/Maybe;", "FlutterError", "Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusRemoteConfigRepositoryImpl implements RiskGeniusRemoteConfigRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RiskGeniusRemoteConfigDataSource IsEnabledMessage;
    private final RiskGeniusRemoteConfigDataSource IsEnabledMessageCompanion;

    public RiskGeniusRemoteConfigRepositoryImpl(RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSource, RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSource2) {
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigDataSource, "");
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigDataSource2, "");
        this.IsEnabledMessage = riskGeniusRemoteConfigDataSource;
        this.IsEnabledMessageCompanion = riskGeniusRemoteConfigDataSource2;
    }

    @Override // br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository
    public final Maybe<RiskGeniusRemoteConfigContentVO> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Maybe<RiskGeniusRemoteConfigContentVO> maybeOnErrorResumeNext = this.IsEnabledMessage.ColorUtils().switchIfEmpty(this.IsEnabledMessageCompanion.ColorUtils()).onErrorResumeNext(this.IsEnabledMessageCompanion.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(maybeOnErrorResumeNext, "");
        int i4 = ColorUtils + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return maybeOnErrorResumeNext;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
