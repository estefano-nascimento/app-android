package br.com.xpinc.pix.pix_charge.flow.domain.model;

import com.squareup.moshi.JsonClass;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ<\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010!"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "", "", "amount", "", Constants.KEY, "maskedKey", "description", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Double;", "getAmount", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/String;", "getKey", "setKey", "(Ljava/lang/String;)V", "getMaskedKey", "setMaskedKey", "getDescription", "setDescription", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GenerateQrCodeRequest {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private Double amount;
    private String description;
    private String key;
    private String maskedKey;

    public GenerateQrCodeRequest(Double d, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.amount = d;
        this.key = str;
        this.maskedKey = str2;
        this.description = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GenerateQrCodeRequest(Double d, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            d = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = "";
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 23;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            str2 = "";
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 19;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            int i10 = 2 % 2;
            str3 = null;
        }
        this(d, str, str2, str3);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.amount;
        String str = this.key;
        String str2 = this.maskedKey;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("GenerateQrCodeRequest(amount=");
        sb.append(d);
        sb.append(", key=");
        sb.append(str);
        sb.append(", maskedKey=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setMaskedKey(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.maskedKey = str;
        int i4 = FlutterError + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setKey(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        int i4 = FlutterError + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setAmount(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.amount = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.amount;
        int iHashCode2 = 0;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i4 = IsEnabledMessageCompanion + 57;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        int iHashCode3 = this.key.hashCode();
        int iHashCode4 = this.maskedKey.hashCode();
        String str = this.description;
        if (str != null) {
            iHashCode2 = str.hashCode();
            int i6 = FlutterError + 75;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode2;
    }

    public final String getMaskedKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.maskedKey;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 8 / 0;
        }
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final Double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateQrCodeRequest)) {
            int i5 = i3 + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        GenerateQrCodeRequest generateQrCodeRequest = (GenerateQrCodeRequest) other;
        if (!Intrinsics.areEqual((Object) this.amount, (Object) generateQrCodeRequest.amount) || !Intrinsics.areEqual(this.key, generateQrCodeRequest.key) || !Intrinsics.areEqual(this.maskedKey, generateQrCodeRequest.maskedKey)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, generateQrCodeRequest.description)) {
            int i7 = FlutterError + 17;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        int i8 = IsEnabledMessageCompanion + 37;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final GenerateQrCodeRequest copy(Double amount, String key, String maskedKey, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(maskedKey, "");
        GenerateQrCodeRequest generateQrCodeRequest = new GenerateQrCodeRequest(amount, key, maskedKey, description);
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return generateQrCodeRequest;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.maskedKey;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ GenerateQrCodeRequest copy$default(GenerateQrCodeRequest generateQrCodeRequest, Double d, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            d = generateQrCodeRequest.amount;
        }
        if ((i & 2) != 0) {
            str = generateQrCodeRequest.key;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 95;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = generateQrCodeRequest.maskedKey;
        }
        if ((i & 8) != 0) {
            str3 = generateQrCodeRequest.description;
        }
        GenerateQrCodeRequest generateQrCodeRequestCopy = generateQrCodeRequest.copy(d, str, str2, str3);
        int i7 = FlutterError + 113;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return generateQrCodeRequestCopy;
        }
        throw null;
    }

    public GenerateQrCodeRequest() {
        this(null, null, null, null, 15, null);
    }

    static {
        int i = ColorUtils + 43;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
