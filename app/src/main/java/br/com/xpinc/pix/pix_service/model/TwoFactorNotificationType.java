package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/TwoFactorNotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "TwoFactorEmailNotification", "TwoFactorSmsNotification", "TwoFactorWhatsAppNotification"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TwoFactorNotificationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TwoFactorNotificationType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final TwoFactorNotificationType TwoFactorEmailNotification = new TwoFactorNotificationType("TwoFactorEmailNotification", 0);
    public static final TwoFactorNotificationType TwoFactorSmsNotification = new TwoFactorNotificationType("TwoFactorSmsNotification", 1);
    public static final TwoFactorNotificationType TwoFactorWhatsAppNotification = new TwoFactorNotificationType("TwoFactorWhatsAppNotification", 2);

    private TwoFactorNotificationType(String str, int i) {
    }

    static {
        TwoFactorNotificationType[] twoFactorNotificationTypeArr$values = $values();
        $VALUES = twoFactorNotificationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(twoFactorNotificationTypeArr$values);
        int i = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static TwoFactorNotificationType valueOf(String str) {
        TwoFactorNotificationType twoFactorNotificationType;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            twoFactorNotificationType = (TwoFactorNotificationType) Enum.valueOf(TwoFactorNotificationType.class, str);
            int i3 = 94 / 0;
        } else {
            twoFactorNotificationType = (TwoFactorNotificationType) Enum.valueOf(TwoFactorNotificationType.class, str);
        }
        int i4 = ColorUtilsCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return twoFactorNotificationType;
    }

    public static TwoFactorNotificationType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TwoFactorNotificationType[] twoFactorNotificationTypeArr = (TwoFactorNotificationType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return twoFactorNotificationTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<TwoFactorNotificationType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<TwoFactorNotificationType> enumEntries = $ENTRIES;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ TwoFactorNotificationType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        TwoFactorNotificationType[] twoFactorNotificationTypeArr = {TwoFactorEmailNotification, TwoFactorSmsNotification, TwoFactorWhatsAppNotification};
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return twoFactorNotificationTypeArr;
    }
}
