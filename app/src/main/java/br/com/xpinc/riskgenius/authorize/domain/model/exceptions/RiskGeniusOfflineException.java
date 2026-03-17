package br.com.xpinc.riskgenius.authorize.domain.model.exceptions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/RiskGeniusOfflineException;", "", "", "p0", "<init>", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusOfflineException extends Throwable {
    public RiskGeniusOfflineException(int i) {
        StringBuilder sb = new StringBuilder("Risk Genius authorization api is currently offline. Status code is: ");
        sb.append(i);
        sb.append(".");
        super(sb.toString());
    }
}
