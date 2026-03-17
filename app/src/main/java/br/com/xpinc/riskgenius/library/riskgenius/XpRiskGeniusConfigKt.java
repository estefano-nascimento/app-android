package br.com.xpinc.riskgenius.library.riskgenius;

import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a&\u0010\n\u001a\u00020\t2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlin/Function1;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig$Builder;", "", "Lkotlin/ExtensionFunctionType;", "p0", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$Builder;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XpRiskGeniusConfigKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final XpRiskGeniusConfig.XpRiskGeniusNetworkConfig ColorUtilsCompanion(Function1<? super XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder builder = new XpRiskGeniusConfig.XpRiskGeniusNetworkConfig.Builder();
        function1.invoke(builder);
        XpRiskGeniusConfig.XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfigIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion();
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return xpRiskGeniusNetworkConfigIsEnabledMessageCompanion;
    }

    public static final XpRiskGeniusConfig FlutterError(Function1<? super XpRiskGeniusConfig.Builder, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        XpRiskGeniusConfig.Builder builder = new XpRiskGeniusConfig.Builder();
        function1.invoke(builder);
        XpRiskGeniusConfig xpRiskGeniusConfigIsEnabledMessage = builder.IsEnabledMessage();
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xpRiskGeniusConfigIsEnabledMessage;
    }
}
