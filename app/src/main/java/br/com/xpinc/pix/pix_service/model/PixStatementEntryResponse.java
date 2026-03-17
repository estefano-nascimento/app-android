package br.com.xpinc.pix.pix_service.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixStatementEntryResponse;", "", "", "Lbr/com/xpinc/pix/pix_service/model/PixEntriesResponse;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/pix/pix_service/model/PixStatementEntryResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getEntries"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixStatementEntryResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<PixEntriesResponse> entries;

    public PixStatementEntryResponse(List<PixEntriesResponse> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.entries = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PixEntriesResponse> list = this.entries;
        StringBuilder sb = new StringBuilder("PixStatementEntryResponse(entries=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.entries.hashCode();
        int i4 = IsEnabledMessage + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<PixEntriesResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<PixEntriesResponse> list = this.entries;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof PixStatementEntryResponse))) {
            if (!Intrinsics.areEqual(this.entries, ((PixStatementEntryResponse) other).entries)) {
                return false;
            }
            int i5 = ColorUtils + 81;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 42 / 0;
            }
            return true;
        }
        int i7 = i2 + 87;
        int i8 = i7 % 128;
        IsEnabledMessage = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 83;
        ColorUtils = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixStatementEntryResponse copy(List<PixEntriesResponse> entries) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(entries, "");
        PixStatementEntryResponse pixStatementEntryResponse = new PixStatementEntryResponse(entries);
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixStatementEntryResponse;
    }

    public final List<PixEntriesResponse> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<PixEntriesResponse> list = this.entries;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixStatementEntryResponse copy$default(PixStatementEntryResponse pixStatementEntryResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            list = pixStatementEntryResponse.entries;
        }
        PixStatementEntryResponse pixStatementEntryResponseCopy = pixStatementEntryResponse.copy(list);
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return pixStatementEntryResponseCopy;
    }
}
