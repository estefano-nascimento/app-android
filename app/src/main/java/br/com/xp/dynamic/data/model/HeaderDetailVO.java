package br.com.xp.dynamic.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/HeaderDetailVO;", "", "", "text", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/HeaderDetailVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HeaderDetailVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String color;
    private final String text;

    @JsonCreator
    public HeaderDetailVO(@JsonProperty("text") String str, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.text = str;
        this.color = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HeaderDetailVO(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 105;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.color;
        StringBuilder sb = new StringBuilder("HeaderDetailVO(text=");
        sb.append(str);
        sb.append(", color=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.text.hashCode() * 31) + this.color.hashCode();
        int i4 = FlutterError + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof HeaderDetailVO)) {
            int i4 = FlutterError;
            int i5 = i4 + 23;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 39;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        HeaderDetailVO headerDetailVO = (HeaderDetailVO) other;
        if (!Intrinsics.areEqual(this.text, headerDetailVO.text)) {
            int i9 = IsEnabledMessage + 45;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.color, headerDetailVO.color)) {
            return true;
        }
        int i11 = IsEnabledMessage + 43;
        int i12 = i11 % 128;
        FlutterError = i12;
        int i13 = i11 % 2;
        int i14 = i12 + 45;
        IsEnabledMessage = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final HeaderDetailVO copy(@JsonProperty("text") String text, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(color, "");
        HeaderDetailVO headerDetailVO = new HeaderDetailVO(text, color);
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return headerDetailVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.color;
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ HeaderDetailVO copy$default(HeaderDetailVO headerDetailVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 101;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 1;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str3 = headerDetailVO.text;
                throw null;
            }
            str = headerDetailVO.text;
        }
        if ((i & 2) != 0) {
            str2 = headerDetailVO.color;
        }
        HeaderDetailVO headerDetailVOCopy = headerDetailVO.copy(str, str2);
        int i7 = FlutterError + 33;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return headerDetailVOCopy;
        }
        throw null;
    }

    @JsonCreator
    public HeaderDetailVO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
