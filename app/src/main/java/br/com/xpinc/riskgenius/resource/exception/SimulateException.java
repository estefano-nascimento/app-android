package br.com.xpinc.riskgenius.resource.exception;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/resource/exception/SimulateException;", "", "", "p0", "<init>", "(I)V", "IsEnabledMessageCompanion", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateException extends Throwable {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public SimulateException(int i) {
        StringBuilder sb = new StringBuilder("RiskGenius simulation failed due to an error: ");
        sb.append(i);
        super(sb.toString());
        this.IsEnabledMessage = i;
    }
}
