package br.com.xpinc.finance.navigations.deeplinks.transference;

import br.com.xpinc.finance.navigations.deeplinks.transference.model.BankContactsLobbyType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/BankContactsHubDeeplink;", "", "", "p0", "Lbr/com/xpinc/finance/navigations/deeplinks/transference/model/BankContactsLobbyType;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/navigations/deeplinks/transference/model/BankContactsLobbyType;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/navigations/deeplinks/transference/model/BankContactsLobbyType;", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankContactsHubDeeplink {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final BankContactsLobbyType IsEnabledMessageCompanion;

    public BankContactsHubDeeplink(String str, BankContactsLobbyType bankContactsLobbyType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bankContactsLobbyType, "");
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = bankContactsLobbyType;
        this.FlutterError = "?isInternalDeeplink=true";
        int iOrdinal = bankContactsLobbyType.ordinal();
        StringBuilder sb = new StringBuilder("&lobbyType=");
        sb.append(iOrdinal);
        this.ColorUtils = sb.toString();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.FlutterError;
        String str3 = this.ColorUtils;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://finance/bankcontacts");
        sb.append(str2);
        sb.append(str3);
        String string = sb.toString();
        int i2 = IsEnabledMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        BankContactsLobbyType bankContactsLobbyType = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("BankContactsHubDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(bankContactsLobbyType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessage.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
        int i4 = Messages_gKt + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (p0 instanceof BankContactsHubDeeplink) {
            BankContactsHubDeeplink bankContactsHubDeeplink = (BankContactsHubDeeplink) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, bankContactsHubDeeplink.IsEnabledMessage) && this.IsEnabledMessageCompanion == bankContactsHubDeeplink.IsEnabledMessageCompanion;
        }
        int i4 = i3 + 11;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 != 0;
    }
}
