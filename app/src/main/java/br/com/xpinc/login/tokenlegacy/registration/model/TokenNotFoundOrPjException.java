package br.com.xpinc.login.tokenlegacy.registration.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/model/TokenNotFoundOrPjException;", "", "", "p0", "<init>", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TokenNotFoundOrPjException extends Throwable {
    public TokenNotFoundOrPjException(int i) {
        StringBuilder sb = new StringBuilder("Token wasn't found or don't have a current token activated or it is a XP PJ account. Status code: ");
        sb.append(i);
        super(sb.toString());
    }
}
