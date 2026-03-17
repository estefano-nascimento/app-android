package br.com.xpinc.commons.xpuzzle.components.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;", "", "", "icon", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellImageTypeData {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String color;
    private final String icon;

    public SomaCellImageTypeData(@JsonProperty("icon") String str, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str2) {
        this.icon = str;
        this.color = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellImageTypeData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.color;
        StringBuilder sb = new StringBuilder("SomaCellImageTypeData(icon=");
        sb.append(str);
        sb.append(", color=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.icon;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.color;
        if (str2 != null) {
            int i4 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str2.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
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
            return true;
        }
        if (!(other instanceof SomaCellImageTypeData)) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 81;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 119;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        SomaCellImageTypeData somaCellImageTypeData = (SomaCellImageTypeData) other;
        if (!Intrinsics.areEqual(this.icon, somaCellImageTypeData.icon)) {
            int i7 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.color, somaCellImageTypeData.color)) {
            return true;
        }
        int i9 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i9 % 128;
        return i9 % 2 == 0;
    }

    public final SomaCellImageTypeData copy(@JsonProperty("icon") String icon, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color) {
        int i = 2 % 2;
        SomaCellImageTypeData somaCellImageTypeData = new SomaCellImageTypeData(icon, color);
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaCellImageTypeData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.color;
        int i4 = i3 + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public static /* synthetic */ SomaCellImageTypeData copy$default(SomaCellImageTypeData somaCellImageTypeData, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = somaCellImageTypeData.icon;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = somaCellImageTypeData.icon;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                str2 = somaCellImageTypeData.color;
                int i5 = 86 / 0;
            } else {
                str2 = somaCellImageTypeData.color;
            }
        }
        return somaCellImageTypeData.copy(str, str2);
    }

    public SomaCellImageTypeData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
