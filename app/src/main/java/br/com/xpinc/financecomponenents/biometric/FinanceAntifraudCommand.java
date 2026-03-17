package br.com.xpinc.financecomponenents.biometric;

import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "", "p1", "Lbr/com/xpinc/antifraud/AntifraudResult;", "(ILjava/lang/String;)Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FinanceAntifraudCommand {
    void ColorUtilsCompanion();

    Single<MFAEnrollmentResult> IsEnabledMessageCompanion();

    Single<AntifraudResult> IsEnabledMessageCompanion(int p0, String p1);
}
