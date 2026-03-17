package br.com.xpinc.stock.services.list.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/ServicesStatus;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesStatus {
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ ServicesStatus[] IsEnabledMessageCompanion;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;
    public static final ServicesStatus ColorUtilsCompanion = new ServicesStatus("CONTRACTED", 0, "1");
    public static final ServicesStatus ColorUtils = new ServicesStatus("UNCONTRACTED", 1, "2");

    private ServicesStatus(String str, int i, String str2) {
        this.ColorUtilsCompanion = str2;
    }

    static {
        ServicesStatus[] servicesStatusArrColorUtilsCompanion = ColorUtilsCompanion();
        IsEnabledMessageCompanion = servicesStatusArrColorUtilsCompanion;
        FlutterError = EnumEntriesKt.enumEntries(servicesStatusArrColorUtilsCompanion);
        int i = WakelockPlusApi + 63;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static ServicesStatus valueOf(String str) {
        ServicesStatus servicesStatus;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            servicesStatus = (ServicesStatus) Enum.valueOf(ServicesStatus.class, str);
            int i3 = 35 / 0;
        } else {
            servicesStatus = (ServicesStatus) Enum.valueOf(ServicesStatus.class, str);
        }
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesStatus;
    }

    public static ServicesStatus[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesStatus[] servicesStatusArr = (ServicesStatus[]) IsEnabledMessageCompanion.clone();
        int i4 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesStatusArr;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 73;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final /* synthetic */ ServicesStatus[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 117;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ServicesStatus[] servicesStatusArr = {ColorUtilsCompanion, ColorUtils};
        int i5 = i2 + 33;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return servicesStatusArr;
        }
        throw null;
    }
}
