package br.com.xpinc.mobile.facialbiometrics.signup.data.models.request;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "CUSTOMER_ABANDONED_EXPERIENCE", "MISSING_PERMISSION_IN_APP", "DEVICE_FAILURES_BY_FACETEC_SDK", "DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserStatusReasonEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserStatusReasonEnum[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int value;
    public static final UserStatusReasonEnum CUSTOMER_ABANDONED_EXPERIENCE = new UserStatusReasonEnum("CUSTOMER_ABANDONED_EXPERIENCE", 0, 14);
    public static final UserStatusReasonEnum MISSING_PERMISSION_IN_APP = new UserStatusReasonEnum("MISSING_PERMISSION_IN_APP", 1, 15);
    public static final UserStatusReasonEnum DEVICE_FAILURES_BY_FACETEC_SDK = new UserStatusReasonEnum("DEVICE_FAILURES_BY_FACETEC_SDK", 2, 16);
    public static final UserStatusReasonEnum DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK = new UserStatusReasonEnum("DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK", 3, 17);

    private UserStatusReasonEnum(String str, int i, int i2) {
        this.value = i2;
    }

    static {
        UserStatusReasonEnum[] userStatusReasonEnumArr$values = $values();
        $VALUES = userStatusReasonEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(userStatusReasonEnumArr$values);
        int i = ColorUtils + 33;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static UserStatusReasonEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        UserStatusReasonEnum userStatusReasonEnum = (UserStatusReasonEnum) Enum.valueOf(UserStatusReasonEnum.class, str);
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return userStatusReasonEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static UserStatusReasonEnum[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UserStatusReasonEnum[] userStatusReasonEnumArr = (UserStatusReasonEnum[]) $VALUES.clone();
        int i3 = IsEnabledMessageCompanion + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return userStatusReasonEnumArr;
    }

    public final int getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.value;
        int i6 = i3 + 7;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static EnumEntries<UserStatusReasonEnum> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<UserStatusReasonEnum> enumEntries = $ENTRIES;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ UserStatusReasonEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        UserStatusReasonEnum[] userStatusReasonEnumArr = {CUSTOMER_ABANDONED_EXPERIENCE, MISSING_PERMISSION_IN_APP, DEVICE_FAILURES_BY_FACETEC_SDK, DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK};
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return userStatusReasonEnumArr;
    }
}
