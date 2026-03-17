package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractor;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p0", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;)V", "", "ColorUtilsCompanion", "()I", "", "ColorUtils", "()Ljava/lang/String;", "", "IsEnabledMessageCompanion", "(I)V", "FlutterError", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistCreateInteractorImpl implements StockAnalysisWatchlistCreateInteractor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AuthRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtilsCompanion;

    @Inject
    public StockAnalysisWatchlistCreateInteractorImpl(RemoteConfigRepository remoteConfigRepository, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        this.ColorUtilsCompanion = remoteConfigRepository;
        this.FlutterError = authRepository;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractor
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
            throw null;
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i3 = ColorUtils + 73;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 3 / 0;
        }
        return iWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractor
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApiCompanioncodec2 = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2();
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strWakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractor
    public final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.IsEnabledMessage(p0);
            return;
        }
        this.FlutterError.IsEnabledMessage(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
