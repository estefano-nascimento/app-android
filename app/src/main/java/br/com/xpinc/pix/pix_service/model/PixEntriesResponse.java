package br.com.xpinc.pix.pix_service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixEntriesResponse;", "", "", "date", "", "Lbr/com/xpinc/pix/pix_service/model/PixStatementResponse;", "statements", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/pix/pix_service/model/PixEntriesResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "Ljava/util/List;", "getStatements"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixEntriesResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String date;
    private final List<PixStatementResponse> statements;

    public PixEntriesResponse(String str, List<PixStatementResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.date = str;
        this.statements = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        List<PixStatementResponse> list = this.statements;
        StringBuilder sb = new StringBuilder("PixEntriesResponse(date=");
        sb.append(str);
        sb.append(", statements=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.date.hashCode() - 100) % this.statements.hashCode() : (this.date.hashCode() * 31) + this.statements.hashCode();
        int i3 = FlutterError + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PixStatementResponse> getStatements() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<PixStatementResponse> list = this.statements;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 117;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof PixEntriesResponse)) {
            int i8 = i4 + 75;
            FlutterError = i8 % 128;
            return i8 % 2 != 0;
        }
        PixEntriesResponse pixEntriesResponse = (PixEntriesResponse) other;
        if (!Intrinsics.areEqual(this.date, pixEntriesResponse.date)) {
            int i9 = ColorUtils + 69;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.statements, pixEntriesResponse.statements))) {
            return true;
        }
        int i11 = FlutterError + 87;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final PixEntriesResponse copy(String date, List<PixStatementResponse> statements) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(statements, "");
        PixEntriesResponse pixEntriesResponse = new PixEntriesResponse(date, statements);
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixEntriesResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PixStatementResponse> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<PixStatementResponse> list = this.statements;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixEntriesResponse copy$default(PixEntriesResponse pixEntriesResponse, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = pixEntriesResponse.date;
            int i6 = i4 + 25;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtils + 67;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                List<PixStatementResponse> list2 = pixEntriesResponse.statements;
                throw null;
            }
            list = pixEntriesResponse.statements;
        }
        return pixEntriesResponse.copy(str, list);
    }
}
