package br.com.xpinc.stock.trading.order.domain;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0012H&¢\u0006\u0004\b\f\u0010\u0013J7\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H&¢\u0006\u0004\b\f\u0010\u0017J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0012H&¢\u0006\u0004\b\u0005\u0010\u0013J?\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H&¢\u0006\u0004\b\f\u0010\u001aJ7\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H&¢\u0006\u0004\b\u000e\u0010\u0017J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0012H&¢\u0006\u0004\b\u0010\u0010\u0013J?\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H&¢\u0006\u0004\b\u000b\u0010\u001aJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalytics;", "", "", "ToggleMessageCompanion", "()V", "IsEnabledMessage", "WakelockPlusApi", "", "p0", "p1", "(II)V", "FlutterError", "ColorUtilsCompanion", "(I)V", "ColorUtils", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "Messages_gKt", "", "(Ljava/lang/String;)V", "p2", "p3", "p4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "p5", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderAnalytics {
    void ColorUtils();

    void ColorUtils(String p0, String p1, String p2, String p3, String p4);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(int p0);

    void ColorUtilsCompanion(String p0);

    void ColorUtilsCompanion(String p0, String p1, String p2, String p3, String p4);

    void ColorUtilsCompanion(boolean p0, String p1, String p2, String p3, String p4, String p5);

    void FlutterError();

    void FlutterError(boolean p0, String p1, String p2, String p3, String p4, String p5);

    void IsEnabledMessage();

    void IsEnabledMessage(int p0, int p1);

    void IsEnabledMessage(String p0);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int p0);

    void IsEnabledMessageCompanion(String p0);

    void Messages_gKt();

    void ToggleMessageCompanion();

    void WakelockPlusApi();

    void WakelockPlusApiCompanion();
}
