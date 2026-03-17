package br.com.xpinc.finance.service.core.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JJ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\t\u001a\u00028\u0000HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0007\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b \u0010\rR\u001a\u0010\t\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "T", "", "", "", "errorMessages", "", "isValid", "messages", "result", "<init>", "(Ljava/util/List;ZLjava/util/List;Ljava/lang/Object;)V", "component1", "()Ljava/util/List;", "component2", "()Z", "component3", "component4", "()Ljava/lang/Object;", "copy", "(Ljava/util/List;ZLjava/util/List;Ljava/lang/Object;)Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getErrorMessages", "Z", "getMessages", "Ljava/lang/Object;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPDigitalAccountBody<T> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<String> errorMessages;
    private final boolean isValid;
    private final List<String> messages;
    private final T result;

    public XPDigitalAccountBody(List<String> list, boolean z, List<String> list2, T t) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.errorMessages = list;
        this.isValid = z;
        this.messages = list2;
        this.result = t;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.errorMessages;
        boolean z = this.isValid;
        List<String> list2 = this.messages;
        T t = this.result;
        StringBuilder sb = new StringBuilder("XPDigitalAccountBody(errorMessages=");
        sb.append(list);
        sb.append(", isValid=");
        sb.append(z);
        sb.append(", messages=");
        sb.append(list2);
        sb.append(", result=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isValid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isValid;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.errorMessages.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isValid);
        int iHashCode3 = this.messages.hashCode();
        T t = this.result;
        if (t == null) {
            int i4 = IsEnabledMessage + 85;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = t.hashCode();
        }
        int i6 = (((((iHashCode2 * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode;
        int i7 = FlutterError + 37;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        T t = this.result;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return t;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getMessages() {
        List<String> list;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            list = this.messages;
            int i4 = 47 / 0;
        } else {
            list = this.messages;
        }
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getErrorMessages() {
        List<String> list;
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            list = this.errorMessages;
            int i4 = 76 / 0;
        } else {
            list = this.errorMessages;
        }
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPDigitalAccountBody)) {
            return false;
        }
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) other;
        if (!Intrinsics.areEqual(this.errorMessages, xPDigitalAccountBody.errorMessages) || this.isValid != xPDigitalAccountBody.isValid) {
            return false;
        }
        if (!Intrinsics.areEqual(this.messages, xPDigitalAccountBody.messages)) {
            int i4 = IsEnabledMessage + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.result, xPDigitalAccountBody.result)) {
            return true;
        }
        int i6 = IsEnabledMessage + 73;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 84 / 0;
        }
        return false;
    }

    public final XPDigitalAccountBody<T> copy(List<String> errorMessages, boolean isValid, List<String> messages, T result) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorMessages, "");
        Intrinsics.checkNotNullParameter(messages, "");
        XPDigitalAccountBody<T> xPDigitalAccountBody = new XPDigitalAccountBody<>(errorMessages, isValid, messages, result);
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return xPDigitalAccountBody;
        }
        throw null;
    }

    public final T component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.result;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.messages;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValid;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.errorMessages;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPDigitalAccountBody copy$default(XPDigitalAccountBody xPDigitalAccountBody, List list, boolean z, List list2, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = xPDigitalAccountBody.errorMessages;
            int i3 = FlutterError + 47;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 % 5;
            }
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 113;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                boolean z2 = xPDigitalAccountBody.isValid;
                throw null;
            }
            z = xPDigitalAccountBody.isValid;
        }
        if ((i & 4) != 0) {
            list2 = xPDigitalAccountBody.messages;
            int i6 = FlutterError + 75;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 8) != 0) {
            obj = xPDigitalAccountBody.result;
        }
        XPDigitalAccountBody xPDigitalAccountBodyCopy = xPDigitalAccountBody.copy(list, z, list2, obj);
        int i8 = FlutterError + 41;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return xPDigitalAccountBodyCopy;
    }
}
