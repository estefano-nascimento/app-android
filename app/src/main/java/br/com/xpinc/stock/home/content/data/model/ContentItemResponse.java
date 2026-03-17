package br.com.xpinc.stock.home.content.data.model;

import br.com.xpinc.stock.home.content.domain.model.ContentItem;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/home/content/data/model/ContentItemResponse;", "", "", "imageUrl", "title", "text", "url", "", "isMovie", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lbr/com/xpinc/stock/home/content/domain/model/ContentItem;", "toDomain", "()Lbr/com/xpinc/stock/home/content/domain/model/ContentItem;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/stock/home/content/data/model/ContentItemResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getText", "getUrl", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContentItemResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String imageUrl;
    private final boolean isMovie;
    private final String text;
    private final String title;
    private final String url;

    public ContentItemResponse(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.imageUrl = str;
        this.title = str2;
        this.text = str3;
        this.url = str4;
        this.isMovie = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ContentItemResponse(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessageCompanion + 107;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z = false;
        }
        this(str, str2, str3, str4, z);
    }

    public final ContentItem toDomain() {
        int i = 2 % 2;
        ContentItem contentItem = new ContentItem(this.imageUrl, this.title, this.text, this.url, this.isMovie);
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
        return contentItem;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.imageUrl;
        String str2 = this.title;
        String str3 = this.text;
        String str4 = this.url;
        boolean z = this.isMovie;
        StringBuilder sb = new StringBuilder("ContentItemResponse(imageUrl=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", text=");
        sb.append(str3);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", isMovie=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
        return string;
    }

    public final boolean isMovie() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isMovie;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.imageUrl.hashCode() * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + this.url.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isMovie);
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.url;
        int i4 = i2 + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof ContentItemResponse)) {
            return false;
        }
        ContentItemResponse contentItemResponse = (ContentItemResponse) other;
        if (!Intrinsics.areEqual(this.imageUrl, contentItemResponse.imageUrl)) {
            int i6 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, contentItemResponse.title)) {
            int i8 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 != 0;
        }
        if (!(!Intrinsics.areEqual(this.text, contentItemResponse.text))) {
            return Intrinsics.areEqual(this.url, contentItemResponse.url) && this.isMovie == contentItemResponse.isMovie;
        }
        int i9 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i9 % 128;
        return i9 % 2 == 0;
    }

    public final ContentItemResponse copy(String imageUrl, String title, String text, String url, boolean isMovie) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageUrl, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        ContentItemResponse contentItemResponse = new ContentItemResponse(imageUrl, title, text, url, isMovie);
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return contentItemResponse;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isMovie;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ContentItemResponse copy$default(ContentItemResponse contentItemResponse, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        String str5;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = contentItemResponse.imageUrl;
            int i3 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                String str7 = contentItemResponse.title;
                throw null;
            }
            str2 = contentItemResponse.title;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = contentItemResponse.text;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                str5 = contentItemResponse.url;
                int i7 = 28 / 0;
            } else {
                str5 = contentItemResponse.url;
            }
            str4 = str5;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            z = contentItemResponse.isMovie;
        }
        return contentItemResponse.copy(str6, str8, str9, str10, z);
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.imageUrl;
        int i4 = i2 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
