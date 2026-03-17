package br.com.xpinc.xmd.domain.core.model;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x.w4;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lbr/com/xpinc/xmd/domain/core/model/XMDOutputData;", "Lx/w4;", "", "iv", "Ljava/lang/String;", "getIv", "()Ljava/lang/String;", "data", "getData", EventHubConstants.EventDataKeys.VERSION, "getVersion", "alg", "getAlg", "xmd_release"}, k = 1, mv = {1, 7, 1})
public final /* data */ class XMDOutputData extends w4 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @SerializedName("alg")
    private final String alg;

    @SerializedName("data")
    private final String data;

    @SerializedName("iv")
    private final String iv;

    @SerializedName(EventHubConstants.EventDataKeys.VERSION)
    private final String version;

    public final String toString() {
        int i = 2 % 2;
        String str = this.iv;
        String str2 = this.data;
        String str3 = this.version;
        String str4 = this.alg;
        StringBuilder sb = new StringBuilder("XMDOutputData(iv=");
        sb.append(str);
        sb.append(", data=");
        sb.append(str2);
        sb.append(", version=");
        sb.append(str3);
        sb.append(", alg=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.iv;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode2 = this.data.hashCode();
        int iHashCode3 = this.alg.hashCode() + ((this.version.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31)) * 31);
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode3;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XMDOutputData)) {
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        XMDOutputData xMDOutputData = (XMDOutputData) obj;
        if (!Intrinsics.areEqual(this.iv, xMDOutputData.iv) || !Intrinsics.areEqual(this.data, xMDOutputData.data) || !Intrinsics.areEqual(this.version, xMDOutputData.version)) {
            return false;
        }
        if (Intrinsics.areEqual(this.alg, xMDOutputData.alg)) {
            return true;
        }
        int i4 = FlutterError + 113;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 93;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public XMDOutputData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter("2.0.40", "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.iv = str;
        this.data = str2;
        this.version = "2.0.40";
        this.alg = str3;
    }
}
