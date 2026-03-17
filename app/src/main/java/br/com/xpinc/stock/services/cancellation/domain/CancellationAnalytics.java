package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalytics;", "", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "p1", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CancellationAnalytics {
    void ColorUtilsCompanion(String p0, String p1);

    void IsEnabledMessage(String p0);

    void IsEnabledMessage(String p0, String p1);

    void IsEnabledMessageCompanion(String p0, CancellationReasonType p1);
}
