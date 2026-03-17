package br.com.xpinc.stock.searchasset.presentation.model;

import br.com.xpinc.stock.searchasset.data.model.Asset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/searchasset/data/model/Asset;", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "toUIModel", "(Lbr/com/xpinc/stock/searchasset/data/model/Asset;)Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "", "EMPTY_STRING", "Ljava/lang/String;", "LOGO_URL"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AssetMapperKt {
    private static int ColorUtilsCompanion = 1;
    public static final String EMPTY_STRING = "";
    private static int IsEnabledMessageCompanion = 0;
    public static final String LOGO_URL = "https://xpmobilestatic.xpi.com.br/tickers/%s.png";

    public static final AssetUIModel toUIModel(Asset asset) {
        String symbol;
        String str = "";
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(asset, "");
        String symbol2 = asset.getSymbol();
        String description = asset.getDescription();
        try {
            Object[] objArr = new Object[1];
            if (asset.getSymbol().length() >= 4) {
                int i4 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    symbol = asset.getSymbol().substring(1, 2);
                    Intrinsics.checkNotNullExpressionValue(symbol, "");
                } else {
                    symbol = asset.getSymbol().substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(symbol, "");
                }
            } else {
                symbol = asset.getSymbol();
            }
            objArr[0] = symbol;
            String str2 = String.format(LOGO_URL, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            str = str2;
        } catch (Exception unused) {
        }
        return new AssetUIModel(symbol2, description, str);
    }
}
