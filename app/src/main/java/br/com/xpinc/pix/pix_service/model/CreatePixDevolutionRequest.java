package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CreatePixDevolutionRequest;", "", "", "correlationId", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getCorrelationId", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreatePixDevolutionRequest {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String correlationId;

    public CreatePixDevolutionRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.correlationId = str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
