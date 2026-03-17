package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;", "", "", "requiredMessage", "invalidMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getRequiredMessage", "getInvalidMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ValidationDTO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String invalidMessage;
    private final String requiredMessage;

    public ValidationDTO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.requiredMessage = str;
        this.invalidMessage = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.requiredMessage;
        String str2 = this.invalidMessage;
        StringBuilder sb = new StringBuilder("ValidationDTO(requiredMessage=");
        sb.append(str);
        sb.append(", invalidMessage=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.requiredMessage.hashCode() + 56) % this.invalidMessage.hashCode() : (this.requiredMessage.hashCode() * 31) + this.invalidMessage.hashCode();
        int i3 = IsEnabledMessageCompanion + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 90 / 0;
        }
        return iHashCode;
    }

    public final String getRequiredMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requiredMessage;
        }
        throw null;
    }

    public final String getInvalidMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.invalidMessage;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ValidationDTO)) {
            return false;
        }
        ValidationDTO validationDTO = (ValidationDTO) other;
        if (!Intrinsics.areEqual(this.requiredMessage, validationDTO.requiredMessage)) {
            return false;
        }
        if (Intrinsics.areEqual(this.invalidMessage, validationDTO.invalidMessage)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ValidationDTO copy(String requiredMessage, String invalidMessage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(requiredMessage, "");
        Intrinsics.checkNotNullParameter(invalidMessage, "");
        ValidationDTO validationDTO = new ValidationDTO(requiredMessage, invalidMessage);
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return validationDTO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.invalidMessage;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.requiredMessage;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return str;
    }

    public static /* synthetic */ ValidationDTO copy$default(ValidationDTO validationDTO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 87;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = validationDTO.requiredMessage;
        }
        if ((i & 2) != 0) {
            str2 = validationDTO.invalidMessage;
            int i5 = i4 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 / 2;
            }
        }
        ValidationDTO validationDTOCopy = validationDTO.copy(str, str2);
        int i7 = IsEnabledMessageCompanion + 113;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            return validationDTOCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
