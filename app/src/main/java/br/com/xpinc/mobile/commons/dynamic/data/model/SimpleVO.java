package br.com.xpinc.mobile.commons.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/data/model/SimpleVO;", "", "", Constants.KEY, "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lbr/com/xpinc/mobile/commons/dynamic/data/model/SimpleVO;", "toString", "Ljava/lang/String;", "getKey", "getTitle", "Ljava/lang/Object;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String key;
    private final String title;
    private final Object value;

    public SimpleVO(@JsonProperty(Constants.KEY) String str, @JsonProperty("title") String str2, @JsonProperty("value") Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        this.title = str2;
        this.value = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimpleVO(String str, String str2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            str2 = "";
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 119;
            IsEnabledMessage = i5 % 128;
            Object obj2 = null;
            if (i5 % 2 != 0) {
                obj2.hashCode();
                throw null;
            }
            int i6 = i4 + 71;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            obj = null;
        }
        this(str, str2, obj);
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        Class<?> cls = getClass();
        Class<?> cls2 = null;
        if (other != null) {
            int i2 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                other.getClass();
                throw null;
            }
            cls2 = other.getClass();
        } else {
            int i3 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if (!Intrinsics.areEqual(cls, cls2)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        SimpleVO simpleVO = (SimpleVO) other;
        if (!Intrinsics.areEqual(this.key, simpleVO.key)) {
            int i5 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, simpleVO.title)) {
            int i7 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.value, simpleVO.value)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r1
      0x0029: PHI (r1v12 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1 r3
      0x0024: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v8 java.lang.String) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.IsEnabledMessage
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1a
            java.lang.String r1 = r7.key
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.title
            if (r3 == 0) goto L29
            goto L24
        L1a:
            java.lang.String r1 = r7.key
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.title
            if (r3 == 0) goto L29
        L24:
            int r3 = r3.hashCode()
            goto L2a
        L29:
            r3 = r2
        L2a:
            java.lang.Object r4 = r7.value
            if (r4 == 0) goto L46
            int r5 = br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.IsEnabledMessageCompanion
            int r5 = r5 + 93
            int r6 = r5 % 128
            br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.IsEnabledMessage = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L3e
            int r4 = r4.hashCode()
            goto L47
        L3e:
            r4.hashCode()
            r0 = 0
            r0.hashCode()
            throw r0
        L46:
            r4 = r2
        L47:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r3 = br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.IsEnabledMessage
            int r3 = r3 + 1
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L5b
            r0 = 68
            int r0 = r0 / r2
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.dynamic.data.model.SimpleVO.hashCode():int");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        String str2 = this.title;
        Object obj = this.value;
        StringBuilder sb = new StringBuilder("SimpleVO(key=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(obj);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 36 / 0;
        }
        return string;
    }

    public final Object getValue() {
        Object obj;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            obj = this.value;
            int i4 = 97 / 0;
        } else {
            obj = this.value;
        }
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return obj;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getKey() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.key;
            int i4 = 57 / 0;
        } else {
            str = this.key;
        }
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SimpleVO copy(@JsonProperty(Constants.KEY) String key, @JsonProperty("title") String title, @JsonProperty("value") Object value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        SimpleVO simpleVO = new SimpleVO(key, title, value);
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return simpleVO;
    }

    public final Object component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = this.value;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.key;
        }
        throw null;
    }

    public static /* synthetic */ SimpleVO copy$default(SimpleVO simpleVO, String str, String str2, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 27;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = simpleVO.key;
            if (i6 != 0) {
                int i7 = 99 / 0;
            }
        }
        if ((i & 2) != 0) {
            str2 = simpleVO.title;
        }
        if ((i & 4) != 0) {
            int i8 = IsEnabledMessage + 47;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                Object obj3 = simpleVO.value;
                Object obj4 = null;
                obj4.hashCode();
                throw null;
            }
            obj = simpleVO.value;
        }
        return simpleVO.copy(str, str2, obj);
    }

    public SimpleVO() {
        this(null, null, null, 7, null);
    }
}
