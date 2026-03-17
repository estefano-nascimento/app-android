package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import br.com.xpinc.login.tokenlegacy.registration.model.UserTokenStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContextResult;", "", "Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "tokenStatus", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;", "userDomain", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;)V", "component1", "()Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "component2", "()Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;", "copy", "(Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContextResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "getTokenStatus", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;", "getUserDomain"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountContextResult {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final UserTokenStatus tokenStatus;
    private final AccountContext userDomain;

    public AccountContextResult(UserTokenStatus userTokenStatus, AccountContext accountContext) {
        Intrinsics.checkNotNullParameter(userTokenStatus, "");
        Intrinsics.checkNotNullParameter(accountContext, "");
        this.tokenStatus = userTokenStatus;
        this.userDomain = accountContext;
    }

    public final String toString() {
        int i = 2 % 2;
        UserTokenStatus userTokenStatus = this.tokenStatus;
        AccountContext accountContext = this.userDomain;
        StringBuilder sb = new StringBuilder("AccountContextResult(tokenStatus=");
        sb.append(userTokenStatus);
        sb.append(", userDomain=");
        sb.append(accountContext);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (this.tokenStatus.hashCode() % 2) / this.userDomain.hashCode();
        }
        return this.userDomain.hashCode() + (this.tokenStatus.hashCode() * 31);
    }

    public final AccountContext getUserDomain() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AccountContext accountContext = this.userDomain;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return accountContext;
        }
        throw null;
    }

    public final UserTokenStatus getTokenStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UserTokenStatus userTokenStatus = this.tokenStatus;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return userTokenStatus;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r7 = (br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r6.tokenStatus == r7.tokenStatus) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r1 = r1 + 99;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.userDomain, r7.userDomain) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r7 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils + 41;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtilsCompanion = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 3;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtilsCompanion
            int r2 = r1 + 19
            int r3 = r2 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 73
            int r2 = r2 / r4
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r1 = r1 + 3
            int r7 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils = r7
            int r1 = r1 % r0
            return r3
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult
            if (r2 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult r7 = (br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult) r7
            br.com.xpinc.login.tokenlegacy.registration.model.UserTokenStatus r2 = r6.tokenStatus
            br.com.xpinc.login.tokenlegacy.registration.model.UserTokenStatus r5 = r7.tokenStatus
            if (r2 == r5) goto L35
            int r1 = r1 + 99
            int r7 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils = r7
            int r1 = r1 % r0
            return r4
        L35:
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContext r1 = r6.userDomain
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContext r7 = r7.userDomain
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r7 != 0) goto L49
            int r7 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtils
            int r7 = r7 + 41
            int r1 = r7 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.ColorUtilsCompanion = r1
            int r7 = r7 % r0
            return r4
        L49:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AccountContextResult.equals(java.lang.Object):boolean");
    }

    public final AccountContextResult copy(UserTokenStatus tokenStatus, AccountContext userDomain) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(tokenStatus, "");
        Intrinsics.checkNotNullParameter(userDomain, "");
        AccountContextResult accountContextResult = new AccountContextResult(tokenStatus, userDomain);
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return accountContextResult;
        }
        throw null;
    }

    public final AccountContext component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userDomain;
        }
        throw null;
    }

    public final UserTokenStatus component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        UserTokenStatus userTokenStatus = this.tokenStatus;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return userTokenStatus;
    }

    public static /* synthetic */ AccountContextResult copy$default(AccountContextResult accountContextResult, UserTokenStatus userTokenStatus, AccountContext accountContext, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 123;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            userTokenStatus = accountContextResult.tokenStatus;
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 33;
            int i9 = i8 % 128;
            ColorUtilsCompanion = i9;
            int i10 = i8 % 2;
            AccountContext accountContext2 = accountContextResult.userDomain;
            int i11 = i9 + 61;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            accountContext = accountContext2;
        }
        return accountContextResult.copy(userTokenStatus, accountContext);
    }
}
