package br.com.xpinc.financecomponenents.patterns.model;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/model/MfaEnrollmentDialogAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MfaEnrollmentDialogAction implements IHomeAction {
    public static final MfaEnrollmentDialogAction INSTANCE = new MfaEnrollmentDialogAction();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private MfaEnrollmentDialogAction() {
    }

    static {
        int i = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
