package br.com.xpinc.finance.transference.lobby.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/domain/model/BetweenMyAccountsText;", "", "", "heading", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/lobby/domain/model/BetweenMyAccountsText;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getHeading", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BetweenMyAccountsText {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String heading;

    public BetweenMyAccountsText(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.heading = str;
        this.description = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.heading;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("BetweenMyAccountsText(heading=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.heading.hashCode() * 31) + this.description.hashCode();
        int i4 = FlutterError + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return iHashCode;
    }

    public final String getHeading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.heading;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 109;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!(other instanceof BetweenMyAccountsText)) {
            int i7 = i2 + 43;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        BetweenMyAccountsText betweenMyAccountsText = (BetweenMyAccountsText) other;
        if (!Intrinsics.areEqual(this.heading, betweenMyAccountsText.heading)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, betweenMyAccountsText.description)) {
            return true;
        }
        int i9 = FlutterError + 71;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final BetweenMyAccountsText copy(String heading, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(heading, "");
        Intrinsics.checkNotNullParameter(description, "");
        BetweenMyAccountsText betweenMyAccountsText = new BetweenMyAccountsText(heading, description);
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return betweenMyAccountsText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.heading;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ BetweenMyAccountsText copy$default(BetweenMyAccountsText betweenMyAccountsText, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = betweenMyAccountsText.heading;
        }
        if ((i & 2) != 0) {
            str2 = betweenMyAccountsText.description;
            int i3 = IsEnabledMessage + 45;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        BetweenMyAccountsText betweenMyAccountsTextCopy = betweenMyAccountsText.copy(str, str2);
        int i5 = FlutterError + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return betweenMyAccountsTextCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
