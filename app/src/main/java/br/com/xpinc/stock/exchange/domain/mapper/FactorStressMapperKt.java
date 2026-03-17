package br.com.xpinc.stock.exchange.domain.mapper;

import br.com.xpinc.stock.exchange.domain.model.FactorStress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "Lbr/com/xpinc/stock/exchange/domain/model/FactorStress;", "ColorUtils", "(Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;)Lbr/com/xpinc/stock/exchange/domain/model/FactorStress;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FactorStressMapperKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final FactorStress ColorUtils(rico.com.br.library.bull.socketsdk.data.model.FactorStress factorStress) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(factorStress, "");
        String stock = factorStress.getStock();
        Double valueCerm = factorStress.getValueCerm();
        FactorStress factorStress2 = new FactorStress(stock, factorStress.getStress(), valueCerm, factorStress.getCodeFactorCerm(), factorStress.getFactorCerm());
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return factorStress2;
    }
}
