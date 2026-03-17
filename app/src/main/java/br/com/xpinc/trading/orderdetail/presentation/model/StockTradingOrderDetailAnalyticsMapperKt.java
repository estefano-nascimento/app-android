package br.com.xpinc.trading.orderdetail.presentation.model;

import android.content.res.Resources;
import br.com.xpinc.trading.orderdetail.R;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingOrderDetailButtonsState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "Landroid/content/res/Resources;", "p0", "", "FlutterError", "(Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;Landroid/content/res/Resources;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailAnalyticsMapperKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final String FlutterError(StockTradingOrderDetailButtonsState stockTradingOrderDetailButtonsState, Resources resources) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailButtonsState, "");
        Intrinsics.checkNotNullParameter(resources, "");
        if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.ResendButton.INSTANCE)) {
            String string = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.CancelButton.INSTANCE)) {
            int i2 = IsEnabledMessage + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String string2 = resources.getString(R.string.ArtificialStackFrames);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            return string2;
        }
        if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.ChangeButton.INSTANCE)) {
            int i4 = IsEnabledMessage + 49;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1), "");
                throw null;
            }
            String string3 = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            return string3;
        }
        if (Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.ResendButton.INSTANCE)) {
            String string4 = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            int i5 = FlutterError + 35;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return string4;
        }
        if (!Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.CancelChangeButtons.INSTANCE)) {
            if (!Intrinsics.areEqual(stockTradingOrderDetailButtonsState, StockTradingOrderDetailButtonsState.NoButtons.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            String string5 = resources.getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string5, "");
            return string5;
        }
        String string6 = resources.getString(R.string.ArtificialStackFrames);
        String string7 = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        StringBuilder sb = new StringBuilder();
        sb.append(string6);
        sb.append(" ");
        sb.append(string7);
        return sb.toString();
    }
}
