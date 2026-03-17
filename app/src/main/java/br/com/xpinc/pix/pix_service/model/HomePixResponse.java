package br.com.xpinc.pix.pix_service.model;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ2\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/HomePixResponse;", "", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", UserMetadata.KEYDATA_FILENAME, "Lbr/com/xpinc/pix/pix_service/model/PixStatementResponse;", "lastTransactions", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/pix/pix_service/model/HomePixResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getKeys", "getLastTransactions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomePixResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<PixKeyResponse> keys;
    private final List<PixStatementResponse> lastTransactions;

    public HomePixResponse(List<PixKeyResponse> list, List<PixStatementResponse> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        this.keys = list;
        this.lastTransactions = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HomePixResponse(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 73;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 19;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            list2 = null;
        }
        this(list, list2);
    }

    public final String toString() {
        int i = 2 % 2;
        List<PixKeyResponse> list = this.keys;
        List<PixStatementResponse> list2 = this.lastTransactions;
        StringBuilder sb = new StringBuilder("HomePixResponse(keys=");
        sb.append(list);
        sb.append(", lastTransactions=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.keys.hashCode();
        List<PixStatementResponse> list = this.lastTransactions;
        if (list == null) {
            int i5 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            int iHashCode2 = list.hashCode();
            int i7 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final List<PixStatementResponse> getLastTransactions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<PixStatementResponse> list = this.lastTransactions;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<PixKeyResponse> getKeys() {
        List<PixKeyResponse> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.keys;
            int i4 = 71 / 0;
        } else {
            list = this.keys;
        }
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this != other) {
            if (!(other instanceof HomePixResponse)) {
                return false;
            }
            HomePixResponse homePixResponse = (HomePixResponse) other;
            return !(Intrinsics.areEqual(this.keys, homePixResponse.keys) ^ true) && Intrinsics.areEqual(this.lastTransactions, homePixResponse.lastTransactions);
        }
        int i4 = i3 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final HomePixResponse copy(List<PixKeyResponse> keys, List<PixStatementResponse> lastTransactions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(keys, "");
        HomePixResponse homePixResponse = new HomePixResponse(keys, lastTransactions);
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return homePixResponse;
    }

    public final List<PixStatementResponse> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<PixStatementResponse> list = this.lastTransactions;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PixKeyResponse> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<PixKeyResponse> list = this.keys;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomePixResponse copy$default(HomePixResponse homePixResponse, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            list = homePixResponse.keys;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            list2 = homePixResponse.lastTransactions;
        }
        HomePixResponse homePixResponseCopy = homePixResponse.copy(list, list2);
        int i7 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return homePixResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
