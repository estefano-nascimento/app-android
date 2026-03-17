package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixStatusEnumResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Created", "FraudValidation", "Requested", "SecondAuthenticationRequested", "CorporateValidationRequested", "Authorized", "Rejected", "Provisioned", "SentToProvider", "ErrorOnProvider", "Settled", "Completed", "Cancelled", "Scheduled", "RejectedByLimit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixStatusEnumResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixStatusEnumResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final PixStatusEnumResponse Unknown = new PixStatusEnumResponse("Unknown", 0);
    public static final PixStatusEnumResponse Created = new PixStatusEnumResponse("Created", 1);
    public static final PixStatusEnumResponse FraudValidation = new PixStatusEnumResponse("FraudValidation", 2);
    public static final PixStatusEnumResponse Requested = new PixStatusEnumResponse("Requested", 3);
    public static final PixStatusEnumResponse SecondAuthenticationRequested = new PixStatusEnumResponse("SecondAuthenticationRequested", 4);
    public static final PixStatusEnumResponse CorporateValidationRequested = new PixStatusEnumResponse("CorporateValidationRequested", 5);
    public static final PixStatusEnumResponse Authorized = new PixStatusEnumResponse("Authorized", 6);
    public static final PixStatusEnumResponse Rejected = new PixStatusEnumResponse("Rejected", 7);
    public static final PixStatusEnumResponse Provisioned = new PixStatusEnumResponse("Provisioned", 8);
    public static final PixStatusEnumResponse SentToProvider = new PixStatusEnumResponse("SentToProvider", 9);
    public static final PixStatusEnumResponse ErrorOnProvider = new PixStatusEnumResponse("ErrorOnProvider", 10);
    public static final PixStatusEnumResponse Settled = new PixStatusEnumResponse("Settled", 11);
    public static final PixStatusEnumResponse Completed = new PixStatusEnumResponse("Completed", 12);
    public static final PixStatusEnumResponse Cancelled = new PixStatusEnumResponse("Cancelled", 13);
    public static final PixStatusEnumResponse Scheduled = new PixStatusEnumResponse("Scheduled", 14);
    public static final PixStatusEnumResponse RejectedByLimit = new PixStatusEnumResponse("RejectedByLimit", 15);

    private PixStatusEnumResponse(String str, int i) {
    }

    static {
        PixStatusEnumResponse[] pixStatusEnumResponseArr$values = $values();
        $VALUES = pixStatusEnumResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixStatusEnumResponseArr$values);
        int i = ColorUtils + 117;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixStatusEnumResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PixStatusEnumResponse) Enum.valueOf(PixStatusEnumResponse.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixStatusEnumResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixStatusEnumResponse[] pixStatusEnumResponseArr = (PixStatusEnumResponse[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pixStatusEnumResponseArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PixStatusEnumResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PixStatusEnumResponse> enumEntries = $ENTRIES;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PixStatusEnumResponse[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PixStatusEnumResponse[] pixStatusEnumResponseArr = {Unknown, Created, FraudValidation, Requested, SecondAuthenticationRequested, CorporateValidationRequested, Authorized, Rejected, Provisioned, SentToProvider, ErrorOnProvider, Settled, Completed, Cancelled, Scheduled, RejectedByLimit};
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixStatusEnumResponseArr;
    }
}
