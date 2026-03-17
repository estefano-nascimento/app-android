package br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/model/NoCustomerPortfolioException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/model/NoCustomerPortfolioException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NoCustomerPortfolioException extends Exception {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String message;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NoCustomerPortfolioException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 125;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 107;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = "Has no current customer to update Portfolio";
        }
        this(str);
    }

    public NoCustomerPortfolioException(String str) {
        this.message = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.message;
        StringBuilder sb = new StringBuilder("NoCustomerPortfolioException(message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        String str = this.message;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        int iHashCode = str.hashCode();
        int i3 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof NoCustomerPortfolioException)) {
            int i4 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.message, ((NoCustomerPortfolioException) other).message)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final NoCustomerPortfolioException copy(String message) {
        int i = 2 % 2;
        NoCustomerPortfolioException noCustomerPortfolioException = new NoCustomerPortfolioException(message);
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return noCustomerPortfolioException;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.message;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ NoCustomerPortfolioException copy$default(NoCustomerPortfolioException noCustomerPortfolioException, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = noCustomerPortfolioException.message;
            int i3 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        NoCustomerPortfolioException noCustomerPortfolioExceptionCopy = noCustomerPortfolioException.copy(str);
        int i5 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return noCustomerPortfolioExceptionCopy;
    }

    public NoCustomerPortfolioException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
