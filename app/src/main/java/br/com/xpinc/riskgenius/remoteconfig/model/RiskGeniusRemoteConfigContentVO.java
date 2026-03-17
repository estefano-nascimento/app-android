package br.com.xpinc.riskgenius.remoteconfig.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;", "", "", "agressiveMessage", "moderateMessage", "moderateCheckBoxMessage", "bottomSheetTitle", "", "isGeniusEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAgressiveMessage", "getModerateMessage", "getModerateCheckBoxMessage", "getBottomSheetTitle", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RiskGeniusRemoteConfigContentVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String agressiveMessage;
    private final String bottomSheetTitle;
    private final boolean isGeniusEnabled;
    private final String moderateCheckBoxMessage;
    private final String moderateMessage;

    public RiskGeniusRemoteConfigContentVO(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.agressiveMessage = str;
        this.moderateMessage = str2;
        this.moderateCheckBoxMessage = str3;
        this.bottomSheetTitle = str4;
        this.isGeniusEnabled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.agressiveMessage;
        String str2 = this.moderateMessage;
        String str3 = this.moderateCheckBoxMessage;
        String str4 = this.bottomSheetTitle;
        boolean z = this.isGeniusEnabled;
        StringBuilder sb = new StringBuilder("RiskGeniusRemoteConfigContentVO(agressiveMessage=");
        sb.append(str);
        sb.append(", moderateMessage=");
        sb.append(str2);
        sb.append(", moderateCheckBoxMessage=");
        sb.append(str3);
        sb.append(", bottomSheetTitle=");
        sb.append(str4);
        sb.append(", isGeniusEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isGeniusEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isGeniusEnabled;
        int i5 = i3 + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.agressiveMessage.hashCode() * 31) + this.moderateMessage.hashCode()) * 31) + this.moderateCheckBoxMessage.hashCode()) * 31) + this.bottomSheetTitle.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isGeniusEnabled);
        int i4 = FlutterError + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return iHashCode;
    }

    public final String getModerateMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.moderateMessage;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getModerateCheckBoxMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.moderateCheckBoxMessage;
        }
        throw null;
    }

    public final String getBottomSheetTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bottomSheetTitle;
        }
        throw null;
    }

    public final String getAgressiveMessage() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.agressiveMessage;
            int i4 = 74 / 0;
        } else {
            str = this.agressiveMessage;
        }
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiskGeniusRemoteConfigContentVO)) {
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO = (RiskGeniusRemoteConfigContentVO) other;
        if (!Intrinsics.areEqual(this.agressiveMessage, riskGeniusRemoteConfigContentVO.agressiveMessage) || !Intrinsics.areEqual(this.moderateMessage, riskGeniusRemoteConfigContentVO.moderateMessage)) {
            return false;
        }
        if (Intrinsics.areEqual(this.moderateCheckBoxMessage, riskGeniusRemoteConfigContentVO.moderateCheckBoxMessage)) {
            return Intrinsics.areEqual(this.bottomSheetTitle, riskGeniusRemoteConfigContentVO.bottomSheetTitle) && this.isGeniusEnabled == riskGeniusRemoteConfigContentVO.isGeniusEnabled;
        }
        int i4 = ColorUtils;
        int i5 = i4 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 125;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final RiskGeniusRemoteConfigContentVO copy(String agressiveMessage, String moderateMessage, String moderateCheckBoxMessage, String bottomSheetTitle, boolean isGeniusEnabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(agressiveMessage, "");
        Intrinsics.checkNotNullParameter(moderateMessage, "");
        Intrinsics.checkNotNullParameter(moderateCheckBoxMessage, "");
        Intrinsics.checkNotNullParameter(bottomSheetTitle, "");
        RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO = new RiskGeniusRemoteConfigContentVO(agressiveMessage, moderateMessage, moderateCheckBoxMessage, bottomSheetTitle, isGeniusEnabled);
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return riskGeniusRemoteConfigContentVO;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isGeniusEnabled;
        int i4 = i3 + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bottomSheetTitle;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.moderateCheckBoxMessage;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.moderateMessage;
        int i4 = i3 + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.agressiveMessage;
        }
        throw null;
    }

    public static /* synthetic */ RiskGeniusRemoteConfigContentVO copy$default(RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = riskGeniusRemoteConfigContentVO.agressiveMessage;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = riskGeniusRemoteConfigContentVO.moderateMessage;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str3 = riskGeniusRemoteConfigContentVO.moderateCheckBoxMessage;
            if (i6 != 0) {
                int i7 = 78 / 0;
            }
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = riskGeniusRemoteConfigContentVO.bottomSheetTitle;
            int i8 = FlutterError + 75;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            int i10 = FlutterError + 91;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            z = riskGeniusRemoteConfigContentVO.isGeniusEnabled;
            if (i11 == 0) {
                int i12 = 85 / 0;
            }
        }
        RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVOCopy = riskGeniusRemoteConfigContentVO.copy(str5, str6, str7, str8, z);
        int i13 = ColorUtils + 107;
        FlutterError = i13 % 128;
        int i14 = i13 % 2;
        return riskGeniusRemoteConfigContentVOCopy;
    }
}
