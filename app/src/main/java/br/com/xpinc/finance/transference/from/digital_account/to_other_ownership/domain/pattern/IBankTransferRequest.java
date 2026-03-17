package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8'@'X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IBankTransferRequest;", "", "", "getValue", "()D", "setValue", "(D)V", "value", "", "getSchedulingDate", "()Ljava/lang/String;", "setSchedulingDate", "(Ljava/lang/String;)V", "schedulingDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankTransferRequest {
    String getSchedulingDate();

    double getValue();

    void setSchedulingDate(String str);

    void setValue(double d);
}
