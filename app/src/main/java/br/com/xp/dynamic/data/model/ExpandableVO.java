package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/ExpandableVO;", "", "", "value", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "future", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/ExpandableVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue", "Ljava/util/List;", "getFuture"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExpandableVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<SimpleVO> future;
    private final String value;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public ExpandableVO(@JsonProperty("value") String str, @JsonProperty("future") List<? extends SimpleVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.value = str;
        this.future = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        List<SimpleVO> list = this.future;
        StringBuilder sb = new StringBuilder("ExpandableVO(value=");
        sb.append(str);
        sb.append(", future=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.value.hashCode();
        return i3 != 0 ? (iHashCode * 25) / this.future.hashCode() : (iHashCode * 31) + this.future.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final List<SimpleVO> getFuture() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.future;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof ExpandableVO) {
            ExpandableVO expandableVO = (ExpandableVO) other;
            return Intrinsics.areEqual(this.value, expandableVO.value) && Intrinsics.areEqual(this.future, expandableVO.future);
        }
        int i4 = i3 + 125;
        FlutterError = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final ExpandableVO copy(@JsonProperty("value") String value, @JsonProperty("future") List<? extends SimpleVO> future) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(future, "");
        ExpandableVO expandableVO = new ExpandableVO(value, future);
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return expandableVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SimpleVO> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<SimpleVO> list = this.future;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExpandableVO copy$default(ExpandableVO expandableVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 71;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = expandableVO.value;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 101;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            list = expandableVO.future;
        }
        return expandableVO.copy(str, list);
    }
}
