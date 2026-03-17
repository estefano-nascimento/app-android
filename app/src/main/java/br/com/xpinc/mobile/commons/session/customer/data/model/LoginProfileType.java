package br.com.xpinc.mobile.commons.session.customer.data.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/model/LoginProfileType;", "", "", Constants.KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "OWNER", "CO_OWNER", "PROXY"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoginProfileType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoginProfileType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String key;
    public static final LoginProfileType OWNER = new LoginProfileType("OWNER", 0, "titular");
    public static final LoginProfileType CO_OWNER = new LoginProfileType("CO_OWNER", 1, "cotitular");
    public static final LoginProfileType PROXY = new LoginProfileType("PROXY", 2, "procurador");

    private LoginProfileType(String str, int i, String str2) {
        this.key = str2;
    }

    static {
        LoginProfileType[] loginProfileTypeArr$values = $values();
        $VALUES = loginProfileTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(loginProfileTypeArr$values);
        int i = FlutterError + 41;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static LoginProfileType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LoginProfileType loginProfileType = (LoginProfileType) Enum.valueOf(LoginProfileType.class, str);
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return loginProfileType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static LoginProfileType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LoginProfileType[] loginProfileTypeArr = (LoginProfileType[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return loginProfileTypeArr;
        }
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.key;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<LoginProfileType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        EnumEntries<LoginProfileType> enumEntries = $ENTRIES;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ LoginProfileType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LoginProfileType[] loginProfileTypeArr = {OWNER, CO_OWNER, PROXY};
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return loginProfileTypeArr;
    }
}
