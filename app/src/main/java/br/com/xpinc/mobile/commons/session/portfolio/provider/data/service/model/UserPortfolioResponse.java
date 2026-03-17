package br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.model;

import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/UserPortfolioResponse;", "", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;", "PosicaoDetalhada", "<init>", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;)V", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "toUserPortfolio", "()Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "component1", "()Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;", "copy", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/UserPortfolioResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/model/PosicaoDetalhada;", "getPosicaoDetalhada"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserPortfolioResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final PosicaoDetalhada PosicaoDetalhada;

    public UserPortfolioResponse(PosicaoDetalhada posicaoDetalhada) {
        Intrinsics.checkNotNullParameter(posicaoDetalhada, "");
        this.PosicaoDetalhada = posicaoDetalhada;
    }

    public final UserPortfolio toUserPortfolio() {
        int i = 2 % 2;
        UserPortfolio userPortfolio = new UserPortfolio(this.PosicaoDetalhada.getPatrimonioTotal(), this.PosicaoDetalhada.getFinanceiro().getValorDisponivel(), this.PosicaoDetalhada.getFinanceiro().getValorTotal(), this.PosicaoDetalhada.getFinanceiro().getValorProjetadoTotal(), this.PosicaoDetalhada.getDataAtualizacao(), this.PosicaoDetalhada.getInvestimentos(), this.PosicaoDetalhada.getFinanceiro().getValorProjetadoD3(), this.PosicaoDetalhada.getFinanceiro().getDataPosicaoD0(), this.PosicaoDetalhada.getFinanceiro().getDataPosicaoD1(), this.PosicaoDetalhada.getFinanceiro().getDataPosicaoD2(), this.PosicaoDetalhada.getFinanceiro().getDataPosicaoD3(), this.PosicaoDetalhada.getFinanceiro().getValorResgatePendente(), this.PosicaoDetalhada.getFinanceiro().getValorTermoLiquidar(), this.PosicaoDetalhada.getFinanceiro().getValorGarantia(), this.PosicaoDetalhada.getFinanceiro().getValorProjetadoD1(), this.PosicaoDetalhada.getFinanceiro().getValorProjetadoD2(), this.PosicaoDetalhada.getFinanceiro().getValorAcaoDia(), this.PosicaoDetalhada.getFinanceiro().getValorOpcaoDia(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 786432, null);
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return userPortfolio;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        PosicaoDetalhada posicaoDetalhada = this.PosicaoDetalhada;
        StringBuilder sb = new StringBuilder("UserPortfolioResponse(PosicaoDetalhada=");
        sb.append(posicaoDetalhada);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.PosicaoDetalhada.hashCode();
            throw null;
        }
        int iHashCode = this.PosicaoDetalhada.hashCode();
        int i3 = IsEnabledMessage + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 80 / 0;
        }
        return iHashCode;
    }

    public final PosicaoDetalhada getPosicaoDetalhada() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PosicaoDetalhada posicaoDetalhada = this.PosicaoDetalhada;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return posicaoDetalhada;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPortfolioResponse)) {
            return false;
        }
        if (Intrinsics.areEqual(this.PosicaoDetalhada, ((UserPortfolioResponse) other).PosicaoDetalhada)) {
            return true;
        }
        int i4 = IsEnabledMessage + 123;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 17;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final UserPortfolioResponse copy(PosicaoDetalhada PosicaoDetalhada) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(PosicaoDetalhada, "");
        UserPortfolioResponse userPortfolioResponse = new UserPortfolioResponse(PosicaoDetalhada);
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 68 / 0;
        }
        return userPortfolioResponse;
    }

    public final PosicaoDetalhada component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PosicaoDetalhada posicaoDetalhada = this.PosicaoDetalhada;
        int i4 = i3 + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return posicaoDetalhada;
    }

    public static /* synthetic */ UserPortfolioResponse copy$default(UserPortfolioResponse userPortfolioResponse, PosicaoDetalhada posicaoDetalhada, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 55;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            posicaoDetalhada = userPortfolioResponse.PosicaoDetalhada;
            int i5 = i4 + 17;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return userPortfolioResponse.copy(posicaoDetalhada);
    }
}
