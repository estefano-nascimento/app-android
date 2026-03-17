package rico.com.br.library.bull.socketsdk.extentions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.GenioSimulateResponse;
import rico.com.br.library.model.GenioSimulateResponseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/model/GenioSimulateResponseOuterClass$GenioSimulateResponse;", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "IsEnabledMessageCompanion", "(Lrico/com/br/library/model/GenioSimulateResponseOuterClass$GenioSimulateResponse;)Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GenioEntityExtensionsKt {
    public static final GenioSimulateResponse IsEnabledMessageCompanion(GenioSimulateResponseOuterClass.GenioSimulateResponse genioSimulateResponse) {
        Intrinsics.checkNotNullParameter(genioSimulateResponse, "");
        boolean podeOperar = genioSimulateResponse.getPodeOperar();
        String produto = genioSimulateResponse.getProduto();
        Intrinsics.checkNotNullExpressionValue(produto, "");
        return new GenioSimulateResponse(podeOperar, produto, genioSimulateResponse.getValorInvestimentoLimit(), genioSimulateResponse.getPortfolioRisk(), genioSimulateResponse.getPortfolioRiskWithOperation(), genioSimulateResponse.getPolicyLimit(), genioSimulateResponse.getProfileLimit(), genioSimulateResponse.getElapsedTimeMS());
    }
}
