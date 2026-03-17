package br.com.xpinc.login.tokenlegacy.core.library.logger;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "", "", "p0", "p1", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p2", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TokenLogger {
    void IsEnabledMessage(String p0, String p1);

    void IsEnabledMessageCompanion(String p0, String p1, Exception p2);
}
