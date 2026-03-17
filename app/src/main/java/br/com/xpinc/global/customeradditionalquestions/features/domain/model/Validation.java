package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "", "", "requiredMessage", "invalidMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getRequiredMessage", "getInvalidMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Validation {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String invalidMessage;
    private final String requiredMessage;

    public Validation(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.requiredMessage = str;
        this.invalidMessage = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.requiredMessage;
        String str2 = this.invalidMessage;
        StringBuilder sb = new StringBuilder("Validation(requiredMessage=");
        sb.append(str);
        sb.append(", invalidMessage=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.requiredMessage.hashCode() * 31) + this.invalidMessage.hashCode();
        int i4 = FlutterError + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return iHashCode;
    }

    public final String getRequiredMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.requiredMessage;
        int i4 = i2 + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return str;
    }

    public final String getInvalidMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.invalidMessage;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Validation)) {
            int i5 = i3 + 37;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        Validation validation = (Validation) other;
        if (Intrinsics.areEqual(this.requiredMessage, validation.requiredMessage)) {
            return !(Intrinsics.areEqual(this.invalidMessage, validation.invalidMessage) ^ true);
        }
        int i6 = IsEnabledMessageCompanion;
        int i7 = i6 + 47;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i6 + 77;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 8 / 0;
        }
        return false;
    }

    public final Validation copy(String requiredMessage, String invalidMessage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(requiredMessage, "");
        Intrinsics.checkNotNullParameter(invalidMessage, "");
        Validation validation = new Validation(requiredMessage, invalidMessage);
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return validation;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.invalidMessage;
            int i4 = 2 / 0;
        } else {
            str = this.invalidMessage;
        }
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 15 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.requiredMessage;
        int i4 = i3 + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ Validation copy$default(Validation validation, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = validation.requiredMessage;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 3;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = validation.invalidMessage;
                throw null;
            }
            str2 = validation.invalidMessage;
        }
        Validation validationCopy = validation.copy(str, str2);
        int i7 = FlutterError + 63;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 62 / 0;
        }
        return validationCopy;
    }
}
