package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/data/model/PlaceHolderVO;", "", "", SearchIntents.EXTRA_QUERY, "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/PlaceHolderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getQuery", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PlaceHolderVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String query;
    private final String url;

    @JsonCreator
    public PlaceHolderVO(@JsonProperty(SearchIntents.EXTRA_QUERY) String str, @JsonProperty("url") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.query = str;
        this.url = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.query;
        String str2 = this.url;
        StringBuilder sb = new StringBuilder("PlaceHolderVO(query=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.query.hashCode() / 85) - this.url.hashCode() : (this.query.hashCode() * 31) + this.url.hashCode();
        int i3 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.query;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof PlaceHolderVO)) {
            int i3 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 == 0;
        }
        PlaceHolderVO placeHolderVO = (PlaceHolderVO) other;
        if (!Intrinsics.areEqual(this.query, placeHolderVO.query)) {
            int i4 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.url, placeHolderVO.url)) {
            return false;
        }
        int i6 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PlaceHolderVO copy(@JsonProperty(SearchIntents.EXTRA_QUERY) String query, @JsonProperty("url") String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(query, "");
        Intrinsics.checkNotNullParameter(url, "");
        PlaceHolderVO placeHolderVO = new PlaceHolderVO(query, url);
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return placeHolderVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.query;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PlaceHolderVO copy$default(PlaceHolderVO placeHolderVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 21;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 41;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = placeHolderVO.query;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 85;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = placeHolderVO.url;
        }
        return placeHolderVO.copy(str, str2);
    }
}
