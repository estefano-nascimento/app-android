package br.com.xpinc.plugin.digital_wallet.model;

import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012J|\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0012R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0012R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b\r\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b-\u0010\u0012R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b.\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b1\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b2\u0010\u0012"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "", "", SpaySdk.WALLET_USER_ID, SpaySdk.DEVICE_ID, "", "certificates", "nonce", "nonceSignature", "walletId", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkState;", "state", "", "isCardAdded", "serviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkState;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "component7", "()Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkState;", "component8", "()Z", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkState;ZLjava/lang/String;)Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getCertificates", "Ljava/lang/String;", "getDeviceId", "Z", "getNonce", "getNonceSignature", "getServiceId", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkState;", "getState", "getWalletId", "getWalletUserId"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WalletSdkInfo {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<String> certificates;
    private final String deviceId;
    private final boolean isCardAdded;
    private final String nonce;
    private final String nonceSignature;
    private final String serviceId;
    private final WalletSdkState state;
    private final String walletId;
    private final String walletUserId;

    public WalletSdkInfo(String str, String str2, List<String> list, String str3, String str4, String str5, WalletSdkState walletSdkState, boolean z, String str6) {
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(walletSdkState, "");
        this.walletUserId = str;
        this.deviceId = str2;
        this.certificates = list;
        this.nonce = str3;
        this.nonceSignature = str4;
        this.walletId = str5;
        this.state = walletSdkState;
        this.isCardAdded = z;
        this.serviceId = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WalletSdkInfo(String str, String str2, List list, String str3, String str4, String str5, WalletSdkState walletSdkState, boolean z, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        String str10;
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 29;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str7 = null;
        } else {
            str7 = str;
        }
        if ((i & 2) != 0) {
            int i3 = 2 % 2;
            str8 = null;
        } else {
            str8 = str2;
        }
        List list2 = (i & 4) != 0 ? null : list;
        if ((i & 8) != 0) {
            int i4 = ColorUtils + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i & 16) != 0) {
            int i6 = ColorUtils + 123;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
            int i7 = 2 % 2;
            str10 = null;
        } else {
            str10 = str4;
        }
        this(str7, str8, list2, str9, str10, str5, walletSdkState, (i & 128) != 0 ? false : z, (i & 256) != 0 ? "" : str6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.walletUserId;
        String str2 = this.deviceId;
        List<String> list = this.certificates;
        String str3 = this.nonce;
        String str4 = this.nonceSignature;
        String str5 = this.walletId;
        WalletSdkState walletSdkState = this.state;
        boolean z = this.isCardAdded;
        String str6 = this.serviceId;
        StringBuilder sb = new StringBuilder("WalletSdkInfo(walletUserId=");
        sb.append(str);
        sb.append(", deviceId=");
        sb.append(str2);
        sb.append(", certificates=");
        sb.append(list);
        sb.append(", nonce=");
        sb.append(str3);
        sb.append(", nonceSignature=");
        sb.append(str4);
        sb.append(", walletId=");
        sb.append(str5);
        sb.append(", state=");
        sb.append(walletSdkState);
        sb.append(", isCardAdded=");
        sb.append(z);
        sb.append(", serviceId=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isCardAdded() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isCardAdded;
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode3 = (i2 % 2 != 0 ? (str = this.walletUserId) != null : (str = this.walletUserId) != null) ? str.hashCode() : 0;
        String str2 = this.deviceId;
        if (str2 == null) {
            int i3 = ColorUtils;
            int i4 = i3 + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 31;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 4;
            }
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        List<String> list = this.certificates;
        int iHashCode4 = list == null ? 0 : list.hashCode();
        String str3 = this.nonce;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.nonceSignature;
        if (str4 == null) {
            int i8 = ColorUtils + 85;
            IsEnabledMessageCompanion = i8 % 128;
            iHashCode2 = i8 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str4.hashCode();
        }
        int iHashCode6 = this.walletId.hashCode();
        int iHashCode7 = this.state.hashCode();
        boolean z = this.isCardAdded;
        ?? r7 = z ? 1 : z;
        String str5 = this.serviceId;
        return (((((((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode2) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + r7) * 31) + (str5 != null ? str5.hashCode() : 0);
    }

    public final String getWalletUserId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.walletUserId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getWalletId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.walletId;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WalletSdkState getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        WalletSdkState walletSdkState = this.state;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return walletSdkState;
    }

    public final String getServiceId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.serviceId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNonceSignature() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nonceSignature;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNonce() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nonce;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDeviceId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.deviceId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getCertificates() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.certificates;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletSdkInfo)) {
            return false;
        }
        WalletSdkInfo walletSdkInfo = (WalletSdkInfo) other;
        if (!Intrinsics.areEqual(this.walletUserId, walletSdkInfo.walletUserId) || !Intrinsics.areEqual(this.deviceId, walletSdkInfo.deviceId) || !Intrinsics.areEqual(this.certificates, walletSdkInfo.certificates)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nonce, walletSdkInfo.nonce)) {
            int i3 = IsEnabledMessageCompanion + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.nonceSignature, walletSdkInfo.nonceSignature)) {
            int i5 = ColorUtils + 23;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(!Intrinsics.areEqual(this.walletId, walletSdkInfo.walletId))) {
            return this.state == walletSdkInfo.state && this.isCardAdded == walletSdkInfo.isCardAdded && Intrinsics.areEqual(this.serviceId, walletSdkInfo.serviceId);
        }
        int i6 = IsEnabledMessageCompanion + 41;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final WalletSdkInfo copy(String walletUserId, String deviceId, List<String> certificates, String nonce, String nonceSignature, String walletId, WalletSdkState state, boolean isCardAdded, String serviceId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(walletId, "");
        Intrinsics.checkNotNullParameter(state, "");
        WalletSdkInfo walletSdkInfo = new WalletSdkInfo(walletUserId, deviceId, certificates, nonce, nonceSignature, walletId, state, isCardAdded, serviceId);
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return walletSdkInfo;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.serviceId;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isCardAdded;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WalletSdkState component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        WalletSdkState walletSdkState = this.state;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return walletSdkState;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.walletId;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.nonceSignature;
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nonce;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.certificates;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceId;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.walletUserId;
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WalletSdkInfo copy$default(WalletSdkInfo walletSdkInfo, String str, String str2, List list, String str3, String str4, String str5, WalletSdkState walletSdkState, boolean z, String str6, int i, Object obj) {
        String str7;
        String str8;
        WalletSdkState walletSdkState2;
        boolean z2;
        String str9;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        String str10 = (i & 1) != 0 ? walletSdkInfo.walletUserId : str;
        if ((i & 2) != 0) {
            int i6 = i3 + 77;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str7 = walletSdkInfo.deviceId;
        } else {
            str7 = str2;
        }
        List list2 = (i & 4) != 0 ? walletSdkInfo.certificates : list;
        String str11 = (i & 8) != 0 ? walletSdkInfo.nonce : str3;
        String str12 = (i & 16) != 0 ? walletSdkInfo.nonceSignature : str4;
        if ((i & 32) != 0) {
            int i8 = i3 + 89;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                str8 = walletSdkInfo.walletId;
                int i9 = 59 / 0;
            } else {
                str8 = walletSdkInfo.walletId;
            }
        } else {
            str8 = str5;
        }
        if ((i & 64) != 0) {
            int i10 = i3 + 119;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            walletSdkState2 = walletSdkInfo.state;
        } else {
            walletSdkState2 = walletSdkState;
        }
        if ((i & 128) != 0) {
            z2 = walletSdkInfo.isCardAdded;
            int i12 = i3 + 89;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
        } else {
            z2 = z;
        }
        if ((i & 256) != 0) {
            int i14 = ColorUtils + 97;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            str9 = walletSdkInfo.serviceId;
        } else {
            str9 = str6;
        }
        return walletSdkInfo.copy(str10, str7, list2, str11, str12, str8, walletSdkState2, z2, str9);
    }
}
