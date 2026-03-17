package br.com.xpinc.plugin.digital_wallet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J|\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b.\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b0\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b1\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b2\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b3\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b4\u0010\u0016"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/WalletPushPayload;", "", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;", "address", "", "payload", "last4", "holderName", "name", "phoneNumber", "encryptedPassData", "activationData", "ephemeralPublicKey", "Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;", "cardNetwork", "<init>", "(Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;)V", "component1", "()Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;", "component10", "()Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;)Lbr/com/xpinc/plugin/digital_wallet/model/WalletPushPayload;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getActivationData", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletAddress;", "getAddress", "Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;", "getCardNetwork", "getEncryptedPassData", "getEphemeralPublicKey", "getHolderName", "getLast4", "getName", "getPayload", "getPhoneNumber"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WalletPushPayload {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String activationData;
    private final WalletAddress address;
    private final CardNetwork cardNetwork;
    private final String encryptedPassData;
    private final String ephemeralPublicKey;
    private final String holderName;
    private final String last4;
    private final String name;
    private final String payload;
    private final String phoneNumber;

    public WalletPushPayload(WalletAddress walletAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CardNetwork cardNetwork) {
        Intrinsics.checkNotNullParameter(walletAddress, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(cardNetwork, "");
        this.address = walletAddress;
        this.payload = str;
        this.last4 = str2;
        this.holderName = str3;
        this.name = str4;
        this.phoneNumber = str5;
        this.encryptedPassData = str6;
        this.activationData = str7;
        this.ephemeralPublicKey = str8;
        this.cardNetwork = cardNetwork;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WalletPushPayload(WalletAddress walletAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CardNetwork cardNetwork, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        String str11;
        Object obj = null;
        if ((i & 32) != 0) {
            int i2 = 2 % 2;
            str9 = null;
        } else {
            str9 = str5;
        }
        if ((i & 64) != 0) {
            int i3 = IsEnabledMessage + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str10 = null;
        } else {
            str10 = str6;
        }
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessage + 125;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str11 = null;
        } else {
            str11 = str7;
        }
        this(walletAddress, str, str2, str3, str4, str9, str10, str11, (i & 256) != 0 ? null : str8, cardNetwork);
    }

    public final String toString() {
        int i = 2 % 2;
        WalletAddress walletAddress = this.address;
        String str = this.payload;
        String str2 = this.last4;
        String str3 = this.holderName;
        String str4 = this.name;
        String str5 = this.phoneNumber;
        String str6 = this.encryptedPassData;
        String str7 = this.activationData;
        String str8 = this.ephemeralPublicKey;
        CardNetwork cardNetwork = this.cardNetwork;
        StringBuilder sb = new StringBuilder("WalletPushPayload(address=");
        sb.append(walletAddress);
        sb.append(", payload=");
        sb.append(str);
        sb.append(", last4=");
        sb.append(str2);
        sb.append(", holderName=");
        sb.append(str3);
        sb.append(", name=");
        sb.append(str4);
        sb.append(", phoneNumber=");
        sb.append(str5);
        sb.append(", encryptedPassData=");
        sb.append(str6);
        sb.append(", activationData=");
        sb.append(str7);
        sb.append(", ephemeralPublicKey=");
        sb.append(str8);
        sb.append(", cardNetwork=");
        sb.append(cardNetwork);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode3 = this.address.hashCode();
        int iHashCode4 = this.payload.hashCode();
        int iHashCode5 = this.last4.hashCode();
        int iHashCode6 = this.holderName.hashCode();
        int iHashCode7 = this.name.hashCode();
        String str = this.phoneNumber;
        int iHashCode8 = str == null ? 0 : str.hashCode();
        String str2 = this.encryptedPassData;
        if (str2 == null) {
            int i4 = IsEnabledMessage + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.activationData;
        if (str3 == null) {
            int i6 = FlutterError + 61;
            IsEnabledMessage = i6 % 128;
            iHashCode2 = i6 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.ephemeralPublicKey;
        return (((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode) * 31) + iHashCode2) * 31) + (str4 != null ? str4.hashCode() : 0)) * 31) + this.cardNetwork.hashCode();
    }

    public final String getPhoneNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.phoneNumber;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getPayload() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.payload;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        throw null;
    }

    public final String getLast4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.last4;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return str;
    }

    public final String getHolderName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.holderName;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getEphemeralPublicKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ephemeralPublicKey;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEncryptedPassData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.encryptedPassData;
        int i4 = i2 + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final CardNetwork getCardNetwork() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        CardNetwork cardNetwork = this.cardNetwork;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return cardNetwork;
        }
        throw null;
    }

    public final WalletAddress getAddress() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.address;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getActivationData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.activationData;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 55;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof WalletPushPayload)) {
            return false;
        }
        WalletPushPayload walletPushPayload = (WalletPushPayload) other;
        if (!Intrinsics.areEqual(this.address, walletPushPayload.address)) {
            int i3 = IsEnabledMessage + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.payload, walletPushPayload.payload) || !Intrinsics.areEqual(this.last4, walletPushPayload.last4) || !Intrinsics.areEqual(this.holderName, walletPushPayload.holderName) || !Intrinsics.areEqual(this.name, walletPushPayload.name) || !Intrinsics.areEqual(this.phoneNumber, walletPushPayload.phoneNumber) || !Intrinsics.areEqual(this.encryptedPassData, walletPushPayload.encryptedPassData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.activationData, walletPushPayload.activationData)) {
            int i5 = IsEnabledMessage + 13;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ephemeralPublicKey, walletPushPayload.ephemeralPublicKey)) {
            return false;
        }
        if (this.cardNetwork != walletPushPayload.cardNetwork) {
            int i7 = IsEnabledMessage + 3;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = FlutterError + 113;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 72 / 0;
        }
        return true;
    }

    public final WalletPushPayload copy(WalletAddress address, String payload, String last4, String holderName, String name, String phoneNumber, String encryptedPassData, String activationData, String ephemeralPublicKey, CardNetwork cardNetwork) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(address, "");
        Intrinsics.checkNotNullParameter(payload, "");
        Intrinsics.checkNotNullParameter(last4, "");
        Intrinsics.checkNotNullParameter(holderName, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(cardNetwork, "");
        WalletPushPayload walletPushPayload = new WalletPushPayload(address, payload, last4, holderName, name, phoneNumber, encryptedPassData, activationData, ephemeralPublicKey, cardNetwork);
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return walletPushPayload;
        }
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ephemeralPublicKey;
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.activationData;
            int i4 = 82 / 0;
        } else {
            str = this.activationData;
        }
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.encryptedPassData;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.phoneNumber;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.name;
            int i4 = 5 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.holderName;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.last4;
        int i4 = i3 + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.payload;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final CardNetwork component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cardNetwork;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WalletAddress component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        WalletAddress walletAddress = this.address;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return walletAddress;
    }

    public static /* synthetic */ WalletPushPayload copy$default(WalletPushPayload walletPushPayload, WalletAddress walletAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CardNetwork cardNetwork, int i, Object obj) {
        WalletAddress walletAddress2;
        String str9;
        String str10;
        String str11;
        CardNetwork cardNetwork2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 113;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                WalletAddress walletAddress3 = walletPushPayload.address;
                throw null;
            }
            walletAddress2 = walletPushPayload.address;
        } else {
            walletAddress2 = walletAddress;
        }
        String str12 = (i & 2) != 0 ? walletPushPayload.payload : str;
        if ((i & 4) != 0) {
            str9 = walletPushPayload.last4;
            int i4 = IsEnabledMessage + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str9 = str2;
        }
        String str13 = (i & 8) != 0 ? walletPushPayload.holderName : str3;
        String str14 = (i & 16) != 0 ? walletPushPayload.name : str4;
        if ((i & 32) != 0) {
            str10 = walletPushPayload.phoneNumber;
            int i6 = IsEnabledMessage + 107;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str10 = str5;
        }
        if ((i & 64) != 0) {
            int i8 = IsEnabledMessage + 105;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str11 = walletPushPayload.encryptedPassData;
        } else {
            str11 = str6;
        }
        String str15 = (i & 128) != 0 ? walletPushPayload.activationData : str7;
        String str16 = (i & 256) != 0 ? walletPushPayload.ephemeralPublicKey : str8;
        if ((i & 512) != 0) {
            int i10 = IsEnabledMessage + 25;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            cardNetwork2 = walletPushPayload.cardNetwork;
        } else {
            cardNetwork2 = cardNetwork;
        }
        return walletPushPayload.copy(walletAddress2, str12, str9, str13, str14, str10, str11, str15, str16, cardNetwork2);
    }
}
