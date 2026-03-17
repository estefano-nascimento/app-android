package br.com.xpinc.xmd.domain.usecase.model;

import br.com.xpinc.xmd.domain.core.model.CollectModel;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x.w4;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/model/XMDSendOutputData;", "Lx/w4;", "Lbr/com/xpinc/xmd/domain/core/model/CollectModel;", "device", "Lbr/com/xpinc/xmd/domain/core/model/CollectModel;", "getDevice", "()Lbr/com/xpinc/xmd/domain/core/model/CollectModel;", "", "fingerPrintSessionId", "Ljava/lang/String;", "getFingerPrintSessionId", "()Ljava/lang/String;", EventHubConstants.EventDataKeys.VERSION, "getVersion", "xmd_release"}, k = 1, mv = {1, 7, 1})
public final /* data */ class XMDSendOutputData extends w4 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @SerializedName("device")
    private final CollectModel device;

    @SerializedName("fingerPrintSessionId")
    private final String fingerPrintSessionId;

    @SerializedName(EventHubConstants.EventDataKeys.VERSION)
    private final String version;

    public final String toString() {
        int i = 2 % 2;
        CollectModel collectModel = this.device;
        String str = this.fingerPrintSessionId;
        String str2 = this.version;
        StringBuilder sb = new StringBuilder("XMDSendOutputData(device=");
        sb.append(collectModel);
        sb.append(", fingerPrintSessionId=");
        sb.append(str);
        sb.append(", version=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.device.hashCode();
        if (i3 != 0) {
            return this.version.hashCode() << ((this.fingerPrintSessionId.hashCode() >>> (iHashCode * 22)) + 5);
        }
        return this.version.hashCode() + ((this.fingerPrintSessionId.hashCode() + (iHashCode * 31)) * 31);
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XMDSendOutputData)) {
            int i2 = ColorUtilsCompanion + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        XMDSendOutputData xMDSendOutputData = (XMDSendOutputData) obj;
        if (!Intrinsics.areEqual(this.device, xMDSendOutputData.device)) {
            int i3 = FlutterError + 25;
            ColorUtilsCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.fingerPrintSessionId, xMDSendOutputData.fingerPrintSessionId) || !Intrinsics.areEqual(this.version, xMDSendOutputData.version)) {
            return false;
        }
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public XMDSendOutputData(CollectModel collectModel, String str, String str2) {
        Intrinsics.checkNotNullParameter(collectModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.device = collectModel;
        this.fingerPrintSessionId = str;
        this.version = str2;
    }
}
