package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/data/model/FeedHeaderVO;", "", "", "title", "", "actionCount", "", "isLive", "<init>", "(Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Z", "copy", "(Ljava/lang/String;IZ)Lbr/com/xp/dynamic/data/model/FeedHeaderVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getActionCount", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedHeaderVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final int actionCount;
    private final boolean isLive;
    private final String title;

    @JsonCreator
    public FeedHeaderVO(@JsonProperty("title") String str, @JsonProperty("actionCount") int i, @JsonProperty("isLive") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.actionCount = i;
        this.isLive = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.actionCount;
        boolean z = this.isLive;
        StringBuilder sb = new StringBuilder("FeedHeaderVO(title=");
        sb.append(str);
        sb.append(", actionCount=");
        sb.append(i2);
        sb.append(", isLive=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 77 / 0;
        }
        return string;
    }

    public final boolean isLive() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isLive;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.actionCount) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isLive);
        int i4 = ColorUtils + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getActionCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.actionCount;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedHeaderVO)) {
            return false;
        }
        FeedHeaderVO feedHeaderVO = (FeedHeaderVO) other;
        if (!Intrinsics.areEqual(this.title, feedHeaderVO.title)) {
            int i2 = FlutterError + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.actionCount == feedHeaderVO.actionCount) {
            if (this.isLive == feedHeaderVO.isLive) {
                return true;
            }
            int i4 = ColorUtils + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = FlutterError + 117;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FeedHeaderVO copy(@JsonProperty("title") String title, @JsonProperty("actionCount") int actionCount, @JsonProperty("isLive") boolean isLive) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        FeedHeaderVO feedHeaderVO = new FeedHeaderVO(title, actionCount, isLive);
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return feedHeaderVO;
    }

    public final boolean component3() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            z = this.isLive;
            int i4 = 95 / 0;
        } else {
            z = this.isLive;
        }
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return z;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.actionCount;
        if (i3 != 0) {
            int i5 = 56 / 0;
        }
        return i4;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 93 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ FeedHeaderVO copy$default(FeedHeaderVO feedHeaderVO, String str, int i, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils + 27;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            str = feedHeaderVO.title;
        }
        if ((i2 & 2) != 0) {
            int i7 = i5 + 123;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            i = feedHeaderVO.actionCount;
        }
        if ((i2 & 4) != 0) {
            z = feedHeaderVO.isLive;
            int i9 = ColorUtils + 69;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return feedHeaderVO.copy(str, i, z);
    }
}
