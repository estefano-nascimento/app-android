package br.com.xpinc.stock.analysis.watchlistdetail.generated.callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnScrubListener implements br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final int ColorUtils;
    final Listener ColorUtilsCompanion;

    public interface Listener {
        void IsEnabledMessage(int i, int i2);
    }

    public OnScrubListener(Listener listener, int i) {
        this.ColorUtilsCompanion = listener;
        this.ColorUtils = i;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubListener
    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils, i);
            throw null;
        }
        this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils, i);
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
