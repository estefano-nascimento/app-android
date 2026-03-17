package br.com.xpinc.stock.home.content.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/home/content/domain/model/ContentItem;", "", "", "imageUrl", "title", "description", "url", "", "isMovie", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/stock/home/content/domain/model/ContentItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImageUrl", "getTitle", "getDescription", "getUrl", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContentItem {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String imageUrl;
    private final boolean isMovie;
    private final String title;
    private final String url;

    public ContentItem(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.imageUrl = str;
        this.title = str2;
        this.description = str3;
        this.url = str4;
        this.isMovie = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ContentItem(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            int i2 = ColorUtilsCompanion + 55;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 43;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z = false;
        }
        this(str, str2, str3, str4, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.imageUrl;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.url;
        boolean z = this.isMovie;
        StringBuilder sb = new StringBuilder("ContentItem(imageUrl=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", isMovie=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isMovie() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isMovie;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.imageUrl.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isMovie);
        int i4 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.imageUrl;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentItem)) {
            return false;
        }
        ContentItem contentItem = (ContentItem) other;
        if (!Intrinsics.areEqual(this.imageUrl, contentItem.imageUrl)) {
            int i2 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, contentItem.title)) {
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, contentItem.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, contentItem.url)) {
            if (this.isMovie != contentItem.isMovie) {
                return false;
            }
            int i6 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            throw null;
        }
        int i7 = IsEnabledMessage + 95;
        int i8 = i7 % 128;
        ColorUtilsCompanion = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 91;
        IsEnabledMessage = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final ContentItem copy(String imageUrl, String title, String description, String url, boolean isMovie) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageUrl, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(url, "");
        ContentItem contentItem = new ContentItem(imageUrl, title, description, url, isMovie);
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return contentItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isMovie;
        int i4 = i2 + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.imageUrl;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ContentItem copy$default(ContentItem contentItem, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = contentItem.imageUrl;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i6 = i3 + 83;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str6 = contentItem.title;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = contentItem.title;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = contentItem.description;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            int i7 = i3 + 43;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str4 = contentItem.url;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            z = contentItem.isMovie;
        }
        return contentItem.copy(str5, str7, str8, str9, z);
    }
}
