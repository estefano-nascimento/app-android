package br.com.xpinc.finance.logger;

import br.com.xpinc.finance.logger.model.IFinanceEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/logger/IFinanceUILogger;", "", "", "Lbr/com/xpinc/finance/logger/model/IFinanceEvent;", "p0", "", "FlutterError", "([Lbr/com/xpinc/finance/logger/model/IFinanceEvent;)V", "ColorUtilsCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IFinanceUILogger {
    void ColorUtilsCompanion();

    void FlutterError(IFinanceEvent... p0);
}
