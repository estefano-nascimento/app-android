package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "androidAction", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "getAndroidAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionNavigationActionResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final AcquisitionActionResponse androidAction;

    public AcquisitionNavigationActionResponse(AcquisitionActionResponse acquisitionActionResponse) {
        Intrinsics.checkNotNullParameter(acquisitionActionResponse, "");
        this.androidAction = acquisitionActionResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        StringBuilder sb = new StringBuilder("AcquisitionNavigationActionResponse(androidAction=");
        sb.append(acquisitionActionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.androidAction.hashCode();
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final AcquisitionActionResponse getAndroidAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        return acquisitionActionResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r5 instanceof br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r4.androidAction, ((br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse) r5).androidAction)) == true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        r5 = br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.IsEnabledMessage + 73;
        br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.ColorUtilsCompanion = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if ((r5 % 2) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.ColorUtilsCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            r1 = 52
            int r1 = r1 / r2
            if (r4 != r5) goto L19
            goto L18
        L16:
            if (r4 != r5) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r5 instanceof br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse
            if (r1 != 0) goto L1e
            return r2
        L1e:
            br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse r5 = (br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse) r5
            br.com.xpinc.acquisition.base.model.AcquisitionActionResponse r1 = r4.androidAction
            br.com.xpinc.acquisition.base.model.AcquisitionActionResponse r5 = r5.androidAction
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            r5 = r5 ^ r3
            if (r5 == r3) goto L2c
            return r3
        L2c:
            int r5 = br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.IsEnabledMessage
            int r5 = r5 + 73
            int r1 = r5 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.ColorUtilsCompanion = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L38
            return r3
        L38:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.AcquisitionNavigationActionResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionNavigationActionResponse copy(AcquisitionActionResponse androidAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(androidAction, "");
        AcquisitionNavigationActionResponse acquisitionNavigationActionResponse = new AcquisitionNavigationActionResponse(androidAction);
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionNavigationActionResponse;
    }

    public final AcquisitionActionResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return acquisitionActionResponse;
    }

    public static /* synthetic */ AcquisitionNavigationActionResponse copy$default(AcquisitionNavigationActionResponse acquisitionNavigationActionResponse, AcquisitionActionResponse acquisitionActionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                AcquisitionActionResponse acquisitionActionResponse2 = acquisitionNavigationActionResponse.androidAction;
                throw null;
            }
            acquisitionActionResponse = acquisitionNavigationActionResponse.androidAction;
        }
        AcquisitionNavigationActionResponse acquisitionNavigationActionResponseCopy = acquisitionNavigationActionResponse.copy(acquisitionActionResponse);
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionNavigationActionResponseCopy;
    }
}
