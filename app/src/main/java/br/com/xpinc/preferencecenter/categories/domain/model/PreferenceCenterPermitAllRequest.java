package br.com.xpinc.preferencecenter.categories.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;", "", "", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitCategoryItem;", "categories", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterPermitAllRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getCategories"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterPermitAllRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<PreferenceCenterPermitCategoryItem> categories;

    public PreferenceCenterPermitAllRequest(List<PreferenceCenterPermitCategoryItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.categories = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PreferenceCenterPermitCategoryItem> list = this.categories;
        StringBuilder sb = new StringBuilder("PreferenceCenterPermitAllRequest(categories=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.categories.hashCode();
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PreferenceCenterPermitCategoryItem> getCategories() {
        List<PreferenceCenterPermitCategoryItem> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            list = this.categories;
            int i4 = 61 / 0;
        } else {
            list = this.categories;
        }
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterPermitAllRequest)) {
            int i2 = IsEnabledMessageCompanion + 21;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.categories, ((PreferenceCenterPermitAllRequest) other).categories)) {
            return true;
        }
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        return i3 % 2 == 0;
    }

    public final PreferenceCenterPermitAllRequest copy(List<PreferenceCenterPermitCategoryItem> categories) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(categories, "");
        PreferenceCenterPermitAllRequest preferenceCenterPermitAllRequest = new PreferenceCenterPermitAllRequest(categories);
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterPermitAllRequest;
        }
        throw null;
    }

    public final List<PreferenceCenterPermitCategoryItem> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<PreferenceCenterPermitCategoryItem> list = this.categories;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterPermitAllRequest copy$default(PreferenceCenterPermitAllRequest preferenceCenterPermitAllRequest, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            List<PreferenceCenterPermitCategoryItem> list2 = preferenceCenterPermitAllRequest.categories;
            int i6 = i3 + 113;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            list = list2;
        }
        PreferenceCenterPermitAllRequest preferenceCenterPermitAllRequestCopy = preferenceCenterPermitAllRequest.copy(list);
        int i8 = FlutterError + 19;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return preferenceCenterPermitAllRequestCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
