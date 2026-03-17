package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionHelperComponentResponse;", "", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "components", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/acquisition/base/model/AcquisitionHelperComponentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getComponents"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionHelperComponentResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<AcquisitionComponentResponse> components;

    public AcquisitionHelperComponentResponse(List<AcquisitionComponentResponse> list) {
        this.components = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionHelperComponentResponse(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 31;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 85;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            list = null;
        }
        this(list);
    }

    public final String toString() {
        int i = 2 % 2;
        List<AcquisitionComponentResponse> list = this.components;
        StringBuilder sb = new StringBuilder("AcquisitionHelperComponentResponse(components=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        return r1.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 23;
        r1 = r2 % 128;
        br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.IsEnabledMessageCompanion = r1;
        r2 = r2 % 2;
        r1 = r1 + 45;
        br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.IsEnabledMessageCompanion
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L17
            java.util.List<br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse> r1 = r5.components
            r4 = 61
            int r4 = r4 / r3
            if (r1 != 0) goto L2a
            goto L1b
        L17:
            java.util.List<br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse> r1 = r5.components
            if (r1 != 0) goto L2a
        L1b:
            int r2 = r2 + 23
            int r1 = r2 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.IsEnabledMessageCompanion = r1
            int r2 = r2 % r0
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.ColorUtils = r2
            int r1 = r1 % r0
            goto L2e
        L2a:
            int r3 = r1.hashCode()
        L2e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.AcquisitionHelperComponentResponse.hashCode():int");
    }

    public final List<AcquisitionComponentResponse> getComponents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<AcquisitionComponentResponse> list = this.components;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionHelperComponentResponse)) {
            int i2 = ColorUtils + 11;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 3;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.components, ((AcquisitionHelperComponentResponse) other).components)) {
            int i7 = IsEnabledMessageCompanion + 61;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        int i9 = ColorUtils + 117;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final AcquisitionHelperComponentResponse copy(List<AcquisitionComponentResponse> components) {
        int i = 2 % 2;
        AcquisitionHelperComponentResponse acquisitionHelperComponentResponse = new AcquisitionHelperComponentResponse(components);
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionHelperComponentResponse;
    }

    public final List<AcquisitionComponentResponse> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionComponentResponse> list = this.components;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionHelperComponentResponse copy$default(AcquisitionHelperComponentResponse acquisitionHelperComponentResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 113;
        ColorUtils = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
            list = acquisitionHelperComponentResponse.components;
        }
        AcquisitionHelperComponentResponse acquisitionHelperComponentResponseCopy = acquisitionHelperComponentResponse.copy(list);
        int i5 = IsEnabledMessageCompanion + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionHelperComponentResponseCopy;
    }

    public AcquisitionHelperComponentResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
