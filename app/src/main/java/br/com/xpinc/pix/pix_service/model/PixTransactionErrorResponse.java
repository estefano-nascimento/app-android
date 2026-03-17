package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixTransactionErrorResponse;", "", "", "code", "mainMessage", "descriptionMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixTransactionErrorResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getMainMessage", "getDescriptionMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixTransactionErrorResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String code;
    private final String descriptionMessage;
    private final String mainMessage;

    public PixTransactionErrorResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.code = str;
        this.mainMessage = str2;
        this.descriptionMessage = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        String str2 = this.mainMessage;
        String str3 = this.descriptionMessage;
        StringBuilder sb = new StringBuilder("PixTransactionErrorResponse(code=");
        sb.append(str);
        sb.append(", mainMessage=");
        sb.append(str2);
        sb.append(", descriptionMessage=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        String str = this.code;
        if (str == null) {
            int i3 = ColorUtils + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode = str.hashCode();
            int i5 = ColorUtilsCompanion + 125;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode;
        }
        return (((i * 31) + this.mainMessage.hashCode()) * 31) + this.descriptionMessage.hashCode();
    }

    public final String getMainMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainMessage;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescriptionMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.descriptionMessage;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.code;
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 37;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof PixTransactionErrorResponse)) {
            int i3 = ColorUtilsCompanion + 67;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        PixTransactionErrorResponse pixTransactionErrorResponse = (PixTransactionErrorResponse) other;
        if (!Intrinsics.areEqual(this.code, pixTransactionErrorResponse.code)) {
            int i5 = ColorUtilsCompanion + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.mainMessage, pixTransactionErrorResponse.mainMessage) || !Intrinsics.areEqual(this.descriptionMessage, pixTransactionErrorResponse.descriptionMessage)) {
            return false;
        }
        int i7 = ColorUtilsCompanion + 73;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixTransactionErrorResponse copy(String code, String mainMessage, String descriptionMessage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mainMessage, "");
        Intrinsics.checkNotNullParameter(descriptionMessage, "");
        PixTransactionErrorResponse pixTransactionErrorResponse = new PixTransactionErrorResponse(code, mainMessage, descriptionMessage);
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return pixTransactionErrorResponse;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.descriptionMessage;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.mainMessage;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixTransactionErrorResponse copy$default(PixTransactionErrorResponse pixTransactionErrorResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = pixTransactionErrorResponse.code;
        }
        if ((i & 2) != 0) {
            str2 = pixTransactionErrorResponse.mainMessage;
        }
        if ((i & 4) != 0) {
            int i5 = i3 + 29;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = pixTransactionErrorResponse.descriptionMessage;
                throw null;
            }
            str3 = pixTransactionErrorResponse.descriptionMessage;
        }
        PixTransactionErrorResponse pixTransactionErrorResponseCopy = pixTransactionErrorResponse.copy(str, str2, str3);
        int i6 = ColorUtilsCompanion + 63;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 61 / 0;
        }
        return pixTransactionErrorResponseCopy;
    }
}
