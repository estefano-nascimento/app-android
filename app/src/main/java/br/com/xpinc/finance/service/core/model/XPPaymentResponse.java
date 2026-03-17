package br.com.xpinc.finance.service.core.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014Jh\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b\u0005\u0010\u0012R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010\u0012R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b(\u0010\u0014R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b)\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/XPPaymentResponse;", "T", "", "result", "", "isParamValid", "", "", "validationErrorMessages", "hasHandlerBeenProcessedWithoutErrors", "processErrorMessages", "Lbr/com/xpinc/finance/service/core/model/ProcessErrorDetails;", "processErrorDetails", "<init>", "(Ljava/lang/Object;ZLjava/util/List;ZLjava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/Object;", "component2", "()Z", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "copy", "(Ljava/lang/Object;ZLjava/util/List;ZLjava/util/List;Ljava/util/List;)Lbr/com/xpinc/finance/service/core/model/XPPaymentResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getResult", "Z", "Ljava/util/List;", "getValidationErrorMessages", "getHasHandlerBeenProcessedWithoutErrors", "getProcessErrorMessages", "getProcessErrorDetails"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPPaymentResponse<T> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final boolean hasHandlerBeenProcessedWithoutErrors;
    private final boolean isParamValid;
    private final List<ProcessErrorDetails> processErrorDetails;
    private final List<String> processErrorMessages;
    private final T result;
    private final List<String> validationErrorMessages;

    public XPPaymentResponse(T t, boolean z, List<String> list, boolean z2, List<String> list2, List<ProcessErrorDetails> list3) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.result = t;
        this.isParamValid = z;
        this.validationErrorMessages = list;
        this.hasHandlerBeenProcessedWithoutErrors = z2;
        this.processErrorMessages = list2;
        this.processErrorDetails = list3;
    }

    public final String toString() {
        int i = 2 % 2;
        T t = this.result;
        boolean z = this.isParamValid;
        List<String> list = this.validationErrorMessages;
        boolean z2 = this.hasHandlerBeenProcessedWithoutErrors;
        List<String> list2 = this.processErrorMessages;
        List<ProcessErrorDetails> list3 = this.processErrorDetails;
        StringBuilder sb = new StringBuilder("XPPaymentResponse(result=");
        sb.append(t);
        sb.append(", isParamValid=");
        sb.append(z);
        sb.append(", validationErrorMessages=");
        sb.append(list);
        sb.append(", hasHandlerBeenProcessedWithoutErrors=");
        sb.append(z2);
        sb.append(", processErrorMessages=");
        sb.append(list2);
        sb.append(", processErrorDetails=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isParamValid() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            z = this.isParamValid;
            int i4 = 42 / 0;
        } else {
            z = this.isParamValid;
        }
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        T t;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0 ? (t = this.result) != null : (t = this.result) != null) {
            iHashCode = t.hashCode();
        } else {
            int i4 = i3 + 59;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isParamValid);
        int iHashCode2 = this.validationErrorMessages.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.hasHandlerBeenProcessedWithoutErrors);
        int iHashCode3 = this.processErrorMessages.hashCode();
        List<ProcessErrorDetails> list = this.processErrorDetails;
        return (((((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + iM2) * 31) + iHashCode3) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final List<String> getValidationErrorMessages() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.validationErrorMessages;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.result;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getProcessErrorMessages() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.processErrorMessages;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return list;
    }

    public final List<ProcessErrorDetails> getProcessErrorDetails() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<ProcessErrorDetails> list = this.processErrorDetails;
        int i4 = i3 + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean getHasHandlerBeenProcessedWithoutErrors() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.hasHandlerBeenProcessedWithoutErrors;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPPaymentResponse)) {
            return false;
        }
        XPPaymentResponse xPPaymentResponse = (XPPaymentResponse) other;
        if (!Intrinsics.areEqual(this.result, xPPaymentResponse.result)) {
            int i2 = FlutterError + 109;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.isParamValid != xPPaymentResponse.isParamValid) {
            int i7 = FlutterError + 99;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.validationErrorMessages, xPPaymentResponse.validationErrorMessages) || this.hasHandlerBeenProcessedWithoutErrors != xPPaymentResponse.hasHandlerBeenProcessedWithoutErrors || !Intrinsics.areEqual(this.processErrorMessages, xPPaymentResponse.processErrorMessages)) {
            return false;
        }
        if (Intrinsics.areEqual(this.processErrorDetails, xPPaymentResponse.processErrorDetails)) {
            return true;
        }
        int i9 = FlutterError + 17;
        int i10 = i9 % 128;
        ColorUtilsCompanion = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 53;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final XPPaymentResponse<T> copy(T result, boolean isParamValid, List<String> validationErrorMessages, boolean hasHandlerBeenProcessedWithoutErrors, List<String> processErrorMessages, List<ProcessErrorDetails> processErrorDetails) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(validationErrorMessages, "");
        Intrinsics.checkNotNullParameter(processErrorMessages, "");
        XPPaymentResponse<T> xPPaymentResponse = new XPPaymentResponse<>(result, isParamValid, validationErrorMessages, hasHandlerBeenProcessedWithoutErrors, processErrorMessages, processErrorDetails);
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return xPPaymentResponse;
    }

    public final List<ProcessErrorDetails> component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.processErrorDetails;
        }
        throw null;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.processErrorMessages;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasHandlerBeenProcessedWithoutErrors;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<String> list = this.validationErrorMessages;
        int i4 = i3 + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean component2() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isParamValid;
            int i4 = 60 / 0;
        } else {
            z = this.isParamValid;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return z;
    }

    public final T component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        T t = this.result;
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return t;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPPaymentResponse copy$default(XPPaymentResponse xPPaymentResponse, Object obj, boolean z, List list, boolean z2, List list2, List list3, int i, Object obj2) {
        List list4;
        int i2 = 2 % 2;
        int i3 = FlutterError + 79;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        Object obj3 = (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? obj : xPPaymentResponse.result;
        boolean z3 = (i & 2) != 0 ? xPPaymentResponse.isParamValid : z;
        List list5 = (i & 4) != 0 ? xPPaymentResponse.validationErrorMessages : list;
        boolean z4 = (i & 8) != 0 ? xPPaymentResponse.hasHandlerBeenProcessedWithoutErrors : z2;
        List list6 = (i & 16) != 0 ? xPPaymentResponse.processErrorMessages : list2;
        if ((i & 32) != 0) {
            list4 = xPPaymentResponse.processErrorDetails;
            int i5 = i4 + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } else {
            list4 = list3;
        }
        return xPPaymentResponse.copy(obj3, z3, list5, z4, list6, list4);
    }
}
