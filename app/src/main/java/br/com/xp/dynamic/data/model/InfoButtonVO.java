package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/InfoButtonVO;", "", "", "title", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/InfoButtonVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InfoButtonVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final String title;

    @JsonCreator
    public InfoButtonVO(@JsonProperty("title") String str, @JsonProperty("action") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.action = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        StringBuilder sb = new StringBuilder("InfoButtonVO(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (iHashCode << 75) % this.action.hashCode() : (iHashCode * 31) + this.action.hashCode();
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 60 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InfoButtonVO)) {
            return false;
        }
        InfoButtonVO infoButtonVO = (InfoButtonVO) other;
        if (!Intrinsics.areEqual(this.title, infoButtonVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.action, infoButtonVO.action)) {
            return true;
        }
        int i4 = IsEnabledMessage;
        int i5 = i4 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 117;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final InfoButtonVO copy(@JsonProperty("title") String title, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        InfoButtonVO infoButtonVO = new InfoButtonVO(title, action);
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return infoButtonVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InfoButtonVO copy$default(InfoButtonVO infoButtonVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = infoButtonVO.title;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = infoButtonVO.action;
        }
        InfoButtonVO infoButtonVOCopy = infoButtonVO.copy(str, str2);
        int i5 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return infoButtonVOCopy;
        }
        throw null;
    }
}
