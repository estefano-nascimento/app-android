package br.com.xpinc.login.tokenlegacy.registration.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/model/UserTokenStatus;", "", "<init>", "(Ljava/lang/String;I)V", "TOKEN_REGISTERED", "TOKEN_PENDING_ACTIVATION", "TOKEN_DISABLED", "TOKEN_NOT_FOUND"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserTokenStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserTokenStatus[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final UserTokenStatus TOKEN_REGISTERED = new UserTokenStatus("TOKEN_REGISTERED", 0);
    public static final UserTokenStatus TOKEN_PENDING_ACTIVATION = new UserTokenStatus("TOKEN_PENDING_ACTIVATION", 1);
    public static final UserTokenStatus TOKEN_DISABLED = new UserTokenStatus("TOKEN_DISABLED", 2);
    public static final UserTokenStatus TOKEN_NOT_FOUND = new UserTokenStatus("TOKEN_NOT_FOUND", 3);

    private UserTokenStatus(String str, int i) {
    }

    static {
        UserTokenStatus[] userTokenStatusArr$values = $values();
        $VALUES = userTokenStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(userTokenStatusArr$values);
        int i = ColorUtils + 33;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 56 / 0;
        }
    }

    public static UserTokenStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        UserTokenStatus userTokenStatus = (UserTokenStatus) Enum.valueOf(UserTokenStatus.class, str);
        int i3 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return userTokenStatus;
        }
        throw null;
    }

    public static UserTokenStatus[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        UserTokenStatus[] userTokenStatusArr = (UserTokenStatus[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return userTokenStatusArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<UserTokenStatus> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<UserTokenStatus> enumEntries = $ENTRIES;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ UserTokenStatus[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        UserTokenStatus[] userTokenStatusArr = {TOKEN_REGISTERED, TOKEN_PENDING_ACTIVATION, TOKEN_DISABLED, TOKEN_NOT_FOUND};
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return userTokenStatusArr;
        }
        throw null;
    }
}
