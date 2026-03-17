package br.com.xpinc.mobile.soma.list.presentation;

import br.com.xpinc.mobile.soma.list.util.customlisteners.EndlessRecyclerScrollListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListView$endlessScroll$1;", "Lbr/com/xpinc/mobile/soma/list/util/customlisteners/EndlessRecyclerScrollListener;", "", "p0", "", "IsEnabledMessage", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpListView$endlessScroll$1 extends EndlessRecyclerScrollListener {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ Function1<Integer, Unit> ColorUtilsCompanion;

    @Override // br.com.xpinc.mobile.soma.list.util.customlisteners.EndlessRecyclerScrollListener
    public final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(Integer.valueOf(p0));
        int i4 = IsEnabledMessageCompanion + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
