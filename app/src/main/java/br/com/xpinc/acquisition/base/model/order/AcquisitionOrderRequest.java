package br.com.xpinc.acquisition.base.model.order;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "", "urlPath", "", UserMetadata.KEYDATA_FILENAME, "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "body", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "copy", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrlPath", "Ljava/util/List;", "getKeys", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "getBody"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderRequest {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final AcquisitionRequestBodyVO body;
    private final List<String> keys;
    private final String urlPath;

    public AcquisitionOrderRequest(String str, List<String> list, AcquisitionRequestBodyVO acquisitionRequestBodyVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionRequestBodyVO, "");
        this.urlPath = str;
        this.keys = list;
        this.body = acquisitionRequestBodyVO;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.urlPath;
        List<String> list = this.keys;
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.body;
        StringBuilder sb = new StringBuilder("AcquisitionOrderRequest(urlPath=");
        sb.append(str);
        sb.append(", keys=");
        sb.append(list);
        sb.append(", body=");
        sb.append(acquisitionRequestBodyVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.urlPath.hashCode() * 31) + this.keys.hashCode()) * 31) + this.body.hashCode();
        int i4 = ColorUtilsCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getUrlPath() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.urlPath;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getKeys() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.keys;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final AcquisitionRequestBodyVO getBody() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.body;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionOrderRequest)) {
            return false;
        }
        AcquisitionOrderRequest acquisitionOrderRequest = (AcquisitionOrderRequest) other;
        if (Intrinsics.areEqual(this.urlPath, acquisitionOrderRequest.urlPath)) {
            if (Intrinsics.areEqual(this.keys, acquisitionOrderRequest.keys)) {
                return Intrinsics.areEqual(this.body, acquisitionOrderRequest.body);
            }
            int i2 = FlutterError + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtilsCompanion + 93;
        int i5 = i4 % 128;
        FlutterError = i5;
        boolean z = i4 % 2 != 0;
        int i6 = i5 + 53;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    public final AcquisitionOrderRequest copy(String urlPath, List<String> keys, AcquisitionRequestBodyVO body) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(urlPath, "");
        Intrinsics.checkNotNullParameter(keys, "");
        Intrinsics.checkNotNullParameter(body, "");
        AcquisitionOrderRequest acquisitionOrderRequest = new AcquisitionOrderRequest(urlPath, keys, body);
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionOrderRequest;
        }
        throw null;
    }

    public final AcquisitionRequestBodyVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.body;
        int i4 = i3 + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionRequestBodyVO;
        }
        obj.hashCode();
        throw null;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.keys;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.urlPath;
        int i4 = i3 + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionOrderRequest copy$default(AcquisitionOrderRequest acquisitionOrderRequest, String str, List list, AcquisitionRequestBodyVO acquisitionRequestBodyVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 57;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = acquisitionOrderRequest.urlPath;
                int i4 = 10 / 0;
            } else {
                str = acquisitionOrderRequest.urlPath;
            }
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            list = acquisitionOrderRequest.keys;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 95;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                acquisitionRequestBodyVO = acquisitionOrderRequest.body;
                int i8 = 59 / 0;
            } else {
                acquisitionRequestBodyVO = acquisitionOrderRequest.body;
            }
        }
        return acquisitionOrderRequest.copy(str, list, acquisitionRequestBodyVO);
    }
}
