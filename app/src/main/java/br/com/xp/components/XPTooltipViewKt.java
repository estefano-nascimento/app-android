package br.com.xp.components;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0005\u001a\u00020\u00012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Function1;", "Lbr/com/xp/components/XPTooltipView;", "", "Lkotlin/ExtensionFunctionType;", "p0", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xp/components/XPTooltipView;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPTooltipViewKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final XPTooltipView ColorUtils(Function1<? super XPTooltipView, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        XPTooltipView xPTooltipView = new XPTooltipView();
        function1.invoke(xPTooltipView);
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 19 / 0;
        }
        return xPTooltipView;
    }
}
