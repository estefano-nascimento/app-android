package br.com.xpinc.stock.home.content.data.model;

import br.com.xpinc.stock.home.content.domain.model.Content;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/content/data/model/ContentResponse;", "", "", "title", "", "Lbr/com/xpinc/stock/home/content/data/model/ContentItemResponse;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/content/domain/model/Content;", "toDomain", "()Lbr/com/xpinc/stock/home/content/domain/model/Content;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/home/content/data/model/ContentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContentResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<ContentItemResponse> items;
    private final String title;

    public ContentResponse(String str, List<ContentItemResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.items = list;
    }

    public final Content toDomain() {
        int i = 2 % 2;
        String str = this.title;
        List<ContentItemResponse> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtils + 89;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                arrayList.add(((ContentItemResponse) it.next()).toDomain());
                throw null;
            }
            arrayList.add(((ContentItemResponse) it.next()).toDomain());
        }
        return new Content(str, arrayList);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<ContentItemResponse> list = this.items;
        StringBuilder sb = new StringBuilder("ContentResponse(title=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (iHashCode - 122) >>> this.items.hashCode() : (iHashCode * 31) + this.items.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final List<ContentItemResponse> getItems() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<ContentItemResponse> list = this.items;
        int i4 = i2 + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (other instanceof ContentResponse) {
                ContentResponse contentResponse = (ContentResponse) other;
                return Intrinsics.areEqual(this.title, contentResponse.title) && Intrinsics.areEqual(this.items, contentResponse.items);
            }
            int i2 = ColorUtils + 63;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        int i3 = ColorUtils;
        int i4 = i3 + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 17;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 60 / 0;
        }
        return true;
    }

    public final ContentResponse copy(String title, List<ContentItemResponse> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(items, "");
        ContentResponse contentResponse = new ContentResponse(title, items);
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 51 / 0;
        }
        return contentResponse;
    }

    public final List<ContentItemResponse> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<ContentItemResponse> list = this.items;
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentResponse copy$default(ContentResponse contentResponse, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = contentResponse.title;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 5;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                List<ContentItemResponse> list2 = contentResponse.items;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = contentResponse.items;
        }
        return contentResponse.copy(str, list);
    }
}
