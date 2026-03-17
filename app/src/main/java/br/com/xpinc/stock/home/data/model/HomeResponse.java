package br.com.xpinc.stock.home.data.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/HomeResponse;", "", "", "Lbr/com/xpinc/stock/home/data/model/WidgetResponse;", "widgets", "<init>", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/home/data/model/Home;", "toDomain", "()Lbr/com/xpinc/stock/home/data/model/Home;", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/home/data/model/HomeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getWidgets"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<WidgetResponse> widgets;

    public HomeResponse(List<WidgetResponse> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.widgets = list;
    }

    public final Home toDomain() {
        int i = 2 % 2;
        List<WidgetResponse> list = this.widgets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtils + 15;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                arrayList.add(((WidgetResponse) it.next()).toDomain());
                throw null;
            }
            arrayList.add(((WidgetResponse) it.next()).toDomain());
        }
        return new Home(arrayList);
    }

    public final String toString() {
        int i = 2 % 2;
        List<WidgetResponse> list = this.widgets;
        StringBuilder sb = new StringBuilder("HomeResponse(widgets=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.widgets.hashCode();
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<WidgetResponse> getWidgets() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.widgets;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.home.data.model.HomeResponse) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 95;
        br.com.xpinc.stock.home.data.model.HomeResponse.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if ((r1 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.widgets, ((br.com.xpinc.stock.home.data.model.HomeResponse) r6).widgets) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = br.com.xpinc.stock.home.data.model.HomeResponse.IsEnabledMessage + 57;
        br.com.xpinc.stock.home.data.model.HomeResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.data.model.HomeResponse.ColorUtils
            int r2 = r1 + 113
            int r3 = r2 % 128
            br.com.xpinc.stock.home.data.model.HomeResponse.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 66
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.stock.home.data.model.HomeResponse
            if (r2 != 0) goto L28
            int r1 = r1 + 95
            int r6 = r1 % 128
            br.com.xpinc.stock.home.data.model.HomeResponse.IsEnabledMessage = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L27
            return r3
        L27:
            return r4
        L28:
            br.com.xpinc.stock.home.data.model.HomeResponse r6 = (br.com.xpinc.stock.home.data.model.HomeResponse) r6
            java.util.List<br.com.xpinc.stock.home.data.model.WidgetResponse> r1 = r5.widgets
            java.util.List<br.com.xpinc.stock.home.data.model.WidgetResponse> r6 = r6.widgets
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L3e
            int r6 = br.com.xpinc.stock.home.data.model.HomeResponse.IsEnabledMessage
            int r6 = r6 + 57
            int r1 = r6 % 128
            br.com.xpinc.stock.home.data.model.HomeResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.data.model.HomeResponse.equals(java.lang.Object):boolean");
    }

    public final HomeResponse copy(List<WidgetResponse> widgets) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(widgets, "");
        HomeResponse homeResponse = new HomeResponse(widgets);
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return homeResponse;
    }

    public final List<WidgetResponse> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<WidgetResponse> list = this.widgets;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeResponse copy$default(HomeResponse homeResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 41;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 3;
            int i7 = i6 % 128;
            ColorUtils = i7;
            int i8 = i6 % 2;
            List<WidgetResponse> list2 = homeResponse.widgets;
            int i9 = i7 + 7;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            list = list2;
        }
        return homeResponse.copy(list);
    }
}
