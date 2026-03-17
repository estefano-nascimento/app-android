package com.xpinc.soma.tooltip;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaTooltipKt {
    public static /* synthetic */ SomaTooltip IsEnabledMessage(Function1 function1) {
        int i = R.style.ColorUtilsCompanion;
        int i2 = R.attr.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(function1, "");
        SomaTooltip somaTooltip = new SomaTooltip(i2, i);
        function1.invoke(somaTooltip);
        return somaTooltip;
    }
}
