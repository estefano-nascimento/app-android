package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xp/dynamic/data/model/HeaderStatisticsVO;", "", "", "title", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/HeaderStatisticsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HeaderStatisticsVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String title;

    @JsonCreator
    public HeaderStatisticsVO(@JsonProperty("title") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        StringBuilder sb = new StringBuilder("HeaderStatisticsVO(title=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderStatisticsVO)) {
            int i2 = FlutterError + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, ((HeaderStatisticsVO) other).title)) {
            int i4 = IsEnabledMessage + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = IsEnabledMessage + 21;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 28 / 0;
        }
        return true;
    }

    public final HeaderStatisticsVO copy(@JsonProperty("title") String title) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        HeaderStatisticsVO headerStatisticsVO = new HeaderStatisticsVO(title);
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return headerStatisticsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ HeaderStatisticsVO copy$default(HeaderStatisticsVO headerStatisticsVO, String str, int i, Object obj) {
        String str2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 83;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                str2 = headerStatisticsVO.title;
                int i5 = 41 / 0;
            } else {
                str2 = headerStatisticsVO.title;
            }
            int i6 = i3 + 21;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = str2;
        }
        return headerStatisticsVO.copy(str);
    }
}
