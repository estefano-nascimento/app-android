package br.com.xpinc.stock.services.cancellation.domain.model;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationFormResponse;
import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFormResponse;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFormResponse;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CancellationFormKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final CancellationForm IsEnabledMessageCompanion(CancellationFormResponse cancellationFormResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationFormResponse, "");
        String question = cancellationFormResponse.getQuestion();
        List<CancellationReasonResponse> reasons = cancellationFormResponse.getReasons();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reasons, 10));
        Iterator<T> it = reasons.iterator();
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            arrayList.add(CancellationReasonKt.ColorUtilsCompanion((CancellationReasonResponse) it.next()));
        }
        CancellationForm cancellationForm = new CancellationForm(question, arrayList);
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return cancellationForm;
        }
        throw null;
    }
}
