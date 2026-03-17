package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/StatisticsVO;", "", "", "Lbr/com/xp/dynamic/data/model/StackItemVO;", "stacks", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/dynamic/data/model/StatisticsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getStacks"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StatisticsVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<StackItemVO> stacks;

    @JsonCreator
    public StatisticsVO(@JsonProperty("itens") List<StackItemVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.stacks = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<StackItemVO> list = this.stacks;
        StringBuilder sb = new StringBuilder("StatisticsVO(stacks=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.stacks.hashCode();
        int i4 = FlutterError + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return iHashCode;
    }

    public final List<StackItemVO> getStacks() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<StackItemVO> list = this.stacks;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatisticsVO)) {
            int i5 = i3 + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.stacks, ((StatisticsVO) other).stacks)) {
            int i7 = FlutterError + 43;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        int i9 = FlutterError + 49;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final StatisticsVO copy(@JsonProperty("itens") List<StackItemVO> stacks) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stacks, "");
        StatisticsVO statisticsVO = new StatisticsVO(stacks);
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return statisticsVO;
    }

    public final List<StackItemVO> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<StackItemVO> list = this.stacks;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatisticsVO copy$default(StatisticsVO statisticsVO, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 67;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            list = statisticsVO.stacks;
            int i5 = i4 + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return statisticsVO.copy(list);
    }
}
