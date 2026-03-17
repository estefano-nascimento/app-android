package br.com.xpinc.stock.home.content.presentation.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "", "", "imageUrl", "title", "description", "url", "", "isMovie", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImageUrl", "getTitle", "getDescription", "getUrl", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContentItemUiModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String imageUrl;
    private final boolean isMovie;
    private final String title;
    private final String url;

    public ContentItemUiModel(String str, String str2, String str3, String str4, boolean z) {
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

    public final String toString() {
        int i = 2 % 2;
        String str = this.imageUrl;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.url;
        boolean z = this.isMovie;
        StringBuilder sb = new StringBuilder("ContentItemUiModel(imageUrl=");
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
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return string;
    }

    public final boolean isMovie() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isMovie;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.imageUrl.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isMovie);
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.imageUrl;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 85;
            ColorUtils = i3 % 128;
            boolean z = i3 % 2 != 0;
            int i4 = i2 + 51;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(other instanceof ContentItemUiModel)) {
            int i6 = ColorUtils + 119;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        ContentItemUiModel contentItemUiModel = (ContentItemUiModel) other;
        if (!Intrinsics.areEqual(this.imageUrl, contentItemUiModel.imageUrl)) {
            int i8 = IsEnabledMessageCompanion + 27;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, contentItemUiModel.title) || !Intrinsics.areEqual(this.description, contentItemUiModel.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, contentItemUiModel.url)) {
            return this.isMovie == contentItemUiModel.isMovie;
        }
        int i10 = ColorUtils + 33;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final ContentItemUiModel copy(String imageUrl, String title, String description, String url, boolean isMovie) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageUrl, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(url, "");
        ContentItemUiModel contentItemUiModel = new ContentItemUiModel(imageUrl, title, description, url, isMovie);
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return contentItemUiModel;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isMovie;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageUrl;
        }
        throw null;
    }

    public static /* synthetic */ ContentItemUiModel copy$default(ContentItemUiModel contentItemUiModel, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        boolean z2;
        String str5;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = contentItemUiModel.imageUrl;
            int i3 = ColorUtils + 99;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str2 = contentItemUiModel.title;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 25;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                str5 = contentItemUiModel.description;
                int i8 = 8 / 0;
            } else {
                str5 = contentItemUiModel.description;
            }
            str3 = str5;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = contentItemUiModel.url;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i9 = ColorUtils + 35;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                z2 = contentItemUiModel.isMovie;
                int i10 = 61 / 0;
            } else {
                z2 = contentItemUiModel.isMovie;
            }
            z = z2;
        }
        return contentItemUiModel.copy(str6, str7, str8, str9, z);
    }
}
