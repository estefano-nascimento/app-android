package br.com.xpinc.stock.services.cancellation.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFormResponse;", "", "", "question", "", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonResponse;", "reasons", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFormResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getQuestion", "Ljava/util/List;", "getReasons"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationFormResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String question;
    private final List<CancellationReasonResponse> reasons;

    public CancellationFormResponse(String str, List<CancellationReasonResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.question = str;
        this.reasons = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.question;
        List<CancellationReasonResponse> list = this.reasons;
        StringBuilder sb = new StringBuilder("CancellationFormResponse(question=");
        sb.append(str);
        sb.append(", reasons=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 75 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.question.hashCode() * 31) + this.reasons.hashCode();
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<CancellationReasonResponse> getReasons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<CancellationReasonResponse> list = this.reasons;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getQuestion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.question;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancellationFormResponse)) {
            return false;
        }
        CancellationFormResponse cancellationFormResponse = (CancellationFormResponse) other;
        if (!Intrinsics.areEqual(this.question, cancellationFormResponse.question)) {
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.reasons, cancellationFormResponse.reasons)) {
            return true;
        }
        int i4 = FlutterError + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final CancellationFormResponse copy(String question, List<CancellationReasonResponse> reasons) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(question, "");
        Intrinsics.checkNotNullParameter(reasons, "");
        CancellationFormResponse cancellationFormResponse = new CancellationFormResponse(question, reasons);
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return cancellationFormResponse;
    }

    public final List<CancellationReasonResponse> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reasons;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.question;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CancellationFormResponse copy$default(CancellationFormResponse cancellationFormResponse, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = cancellationFormResponse.question;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 13;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            List<CancellationReasonResponse> list2 = cancellationFormResponse.reasons;
            int i6 = i3 + 105;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 5 / 5;
            }
            list = list2;
        }
        CancellationFormResponse cancellationFormResponseCopy = cancellationFormResponse.copy(str, list);
        int i8 = IsEnabledMessage + 25;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return cancellationFormResponseCopy;
    }
}
