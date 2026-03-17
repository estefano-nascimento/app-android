package br.com.xpinc.finance.service.core.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B;\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012JT\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00028\u00008\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\u0005\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b$\u0010\u0010R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b%\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/XPPaymentBody;", "T", "", "result", "", "isParamValid", "", "", "validationErrorMessages", "hasHandlerBeenProcessedWithoutErrors", "processErrorMessages", "<init>", "(Ljava/lang/Object;ZLjava/util/List;ZLjava/util/List;)V", "component1", "()Ljava/lang/Object;", "component2", "()Z", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Ljava/lang/Object;ZLjava/util/List;ZLjava/util/List;)Lbr/com/xpinc/finance/service/core/model/XPPaymentBody;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getResult", "Z", "Ljava/util/List;", "getValidationErrorMessages", "getHasHandlerBeenProcessedWithoutErrors", "getProcessErrorMessages"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPPaymentBody<T> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final boolean hasHandlerBeenProcessedWithoutErrors;
    private final boolean isParamValid;
    private final List<String> processErrorMessages;
    private final T result;
    private final List<String> validationErrorMessages;

    public XPPaymentBody(T t, boolean z, List<String> list, boolean z2, List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.result = t;
        this.isParamValid = z;
        this.validationErrorMessages = list;
        this.hasHandlerBeenProcessedWithoutErrors = z2;
        this.processErrorMessages = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        T t = this.result;
        boolean z = this.isParamValid;
        List<String> list = this.validationErrorMessages;
        boolean z2 = this.hasHandlerBeenProcessedWithoutErrors;
        List<String> list2 = this.processErrorMessages;
        StringBuilder sb = new StringBuilder("XPPaymentBody(result=");
        sb.append(t);
        sb.append(", isParamValid=");
        sb.append(z);
        sb.append(", validationErrorMessages=");
        sb.append(list);
        sb.append(", hasHandlerBeenProcessedWithoutErrors=");
        sb.append(z2);
        sb.append(", processErrorMessages=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isParamValid() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isParamValid;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        T t = this.result;
        if (t == null) {
            int i4 = i2 + 109;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = t.hashCode();
        }
        return (((((((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isParamValid)) * 31) + this.validationErrorMessages.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasHandlerBeenProcessedWithoutErrors)) * 31) + this.processErrorMessages.hashCode();
    }

    public final List<String> getValidationErrorMessages() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.validationErrorMessages;
        }
        throw null;
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        T t = this.result;
        int i4 = i2 + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return t;
        }
        obj.hashCode();
        throw null;
    }

    public final List<String> getProcessErrorMessages() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.processErrorMessages;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean getHasHandlerBeenProcessedWithoutErrors() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasHandlerBeenProcessedWithoutErrors;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof XPPaymentBody)) {
            int i3 = IsEnabledMessage + 73;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        XPPaymentBody xPPaymentBody = (XPPaymentBody) other;
        if (!Intrinsics.areEqual(this.result, xPPaymentBody.result)) {
            int i4 = FlutterError + 105;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.isParamValid != xPPaymentBody.isParamValid) {
            return false;
        }
        if (!Intrinsics.areEqual(this.validationErrorMessages, xPPaymentBody.validationErrorMessages)) {
            int i6 = FlutterError + 39;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.hasHandlerBeenProcessedWithoutErrors == xPPaymentBody.hasHandlerBeenProcessedWithoutErrors) {
            return Intrinsics.areEqual(this.processErrorMessages, xPPaymentBody.processErrorMessages);
        }
        int i8 = FlutterError + 23;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final XPPaymentBody<T> copy(T result, boolean isParamValid, List<String> validationErrorMessages, boolean hasHandlerBeenProcessedWithoutErrors, List<String> processErrorMessages) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(validationErrorMessages, "");
        Intrinsics.checkNotNullParameter(processErrorMessages, "");
        XPPaymentBody<T> xPPaymentBody = new XPPaymentBody<>(result, isParamValid, validationErrorMessages, hasHandlerBeenProcessedWithoutErrors, processErrorMessages);
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
        return xPPaymentBody;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<String> list = this.processErrorMessages;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return list;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasHandlerBeenProcessedWithoutErrors;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component3() {
        List<String> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.validationErrorMessages;
            int i4 = 52 / 0;
        } else {
            list = this.validationErrorMessages;
        }
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isParamValid;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final T component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        T t = this.result;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPPaymentBody copy$default(XPPaymentBody xPPaymentBody, Object obj, boolean z, List list, boolean z2, List list2, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            obj = xPPaymentBody.result;
        }
        Object obj3 = obj;
        if ((i & 2) != 0) {
            int i7 = i3 + 53;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            z = xPPaymentBody.isParamValid;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            list = xPPaymentBody.validationErrorMessages;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            z2 = xPPaymentBody.hasHandlerBeenProcessedWithoutErrors;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            list2 = xPPaymentBody.processErrorMessages;
        }
        return xPPaymentBody.copy(obj3, z3, list3, z4, list2);
    }
}
