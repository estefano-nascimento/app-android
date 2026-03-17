package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xp/dynamic/data/model/CheckValueVO;", "", "Lbr/com/xp/dynamic/data/model/CheckVO;", "value", "<init>", "(Lbr/com/xp/dynamic/data/model/CheckVO;)V", "component1", "()Lbr/com/xp/dynamic/data/model/CheckVO;", "copy", "(Lbr/com/xp/dynamic/data/model/CheckVO;)Lbr/com/xp/dynamic/data/model/CheckValueVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xp/dynamic/data/model/CheckVO;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckValueVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final CheckVO value;

    @JsonCreator
    public CheckValueVO(@JsonProperty("value") CheckVO checkVO) {
        Intrinsics.checkNotNullParameter(checkVO, "");
        this.value = checkVO;
    }

    public final String toString() {
        int i = 2 % 2;
        CheckVO checkVO = this.value;
        StringBuilder sb = new StringBuilder("CheckValueVO(value=");
        sb.append(checkVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.value.hashCode();
        int i4 = FlutterError + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return iHashCode;
    }

    public final CheckVO getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CheckVO checkVO = this.value;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return checkVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xp.dynamic.data.model.CheckValueVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, ((br.com.xp.dynamic.data.model.CheckValueVO) r6).value) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 27;
        br.com.xp.dynamic.data.model.CheckValueVO.ColorUtils = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.data.model.CheckValueVO.ColorUtils
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xp.dynamic.data.model.CheckValueVO.FlutterError = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 76
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 27
            int r6 = r2 % 128
            br.com.xp.dynamic.data.model.CheckValueVO.ColorUtils = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r0 = r6 instanceof br.com.xp.dynamic.data.model.CheckValueVO
            if (r0 != 0) goto L25
            return r4
        L25:
            br.com.xp.dynamic.data.model.CheckValueVO r6 = (br.com.xp.dynamic.data.model.CheckValueVO) r6
            br.com.xp.dynamic.data.model.CheckVO r0 = r5.value
            br.com.xp.dynamic.data.model.CheckVO r6 = r6.value
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L32
            return r4
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.CheckValueVO.equals(java.lang.Object):boolean");
    }

    public final CheckValueVO copy(@JsonProperty("value") CheckVO value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        CheckValueVO checkValueVO = new CheckValueVO(value);
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return checkValueVO;
    }

    public final CheckVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CheckValueVO copy$default(CheckValueVO checkValueVO, CheckVO checkVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 67;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            checkVO = checkValueVO.value;
            int i5 = i4 + 15;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return checkValueVO.copy(checkVO);
    }
}
