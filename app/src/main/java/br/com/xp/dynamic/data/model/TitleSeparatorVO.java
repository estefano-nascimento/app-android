package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xp/dynamic/data/model/TitleSeparatorVO;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/TitleSeparatorVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TitleSeparatorVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String text;

    @JsonCreator
    public TitleSeparatorVO(@JsonProperty("text") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        StringBuilder sb = new StringBuilder("TitleSeparatorVO(text=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getText() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.text;
            int i4 = 44 / 0;
        } else {
            str = this.text;
        }
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(!(other instanceof TitleSeparatorVO))) {
            return Intrinsics.areEqual(this.text, ((TitleSeparatorVO) other).text);
        }
        int i4 = FlutterError;
        int i5 = i4 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 73;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 97 / 0;
        }
        return false;
    }

    public final TitleSeparatorVO copy(@JsonProperty("text") String text) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        TitleSeparatorVO titleSeparatorVO = new TitleSeparatorVO(text);
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
        return titleSeparatorVO;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public static /* synthetic */ TitleSeparatorVO copy$default(TitleSeparatorVO titleSeparatorVO, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = titleSeparatorVO.text;
            int i6 = i3 + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return titleSeparatorVO.copy(str);
    }
}
