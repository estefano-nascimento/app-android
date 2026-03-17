package br.com.xpinc.stock.trading.suitabilityterm.presentation;

import android.content.res.Resources;
import br.com.xpinc.stock.trading.suitabilityterm.R;
import br.com.xpinc.stock.widget.xpviewcomponents.ActionDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/presentation/SuitabilityUIModel;", "Lbr/com/xpinc/stock/trading/suitabilityterm/presentation/SuitabilityUIModelContract;", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "", FirebaseAnalytics.Param.TERM, "Lkotlin/Function0;", "", "funcPositive", "funcNegative", "Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionDialog;", "getDialogSuitability", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionDialog;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SuitabilityUIModel implements SuitabilityUIModelContract {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Resources resources;

    public SuitabilityUIModel(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.resources = resources;
    }

    public ActionDialog getDialogSuitability(String term, Function0<Unit> funcPositive, Function0<Unit> funcNegative) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(term, "");
        Intrinsics.checkNotNullParameter(funcPositive, "");
        Intrinsics.checkNotNullParameter(funcNegative, "");
        String string = this.resources.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.resources.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.resources.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        ActionDialog actionDialog = new ActionDialog(string, term, string2, string3, funcPositive, funcNegative);
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return actionDialog;
    }
}
