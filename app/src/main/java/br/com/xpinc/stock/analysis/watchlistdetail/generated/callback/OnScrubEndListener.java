package br.com.xpinc.stock.analysis.watchlistdetail.generated.callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnScrubEndListener implements br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    final Listener FlutterError;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void FlutterError(int i);
    }

    public OnScrubEndListener(Listener listener, int i) {
        this.FlutterError = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.FlutterError(this.IsEnabledMessageCompanion);
            return;
        }
        this.FlutterError.FlutterError(this.IsEnabledMessageCompanion);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
