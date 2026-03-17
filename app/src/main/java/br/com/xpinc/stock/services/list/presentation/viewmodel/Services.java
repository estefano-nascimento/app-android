package br.com.xpinc.stock.services.list.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/Services;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Services {
    private static final /* synthetic */ Services[] ColorUtils;
    private static int ColorUtilsCompanion = 0;
    private static final /* synthetic */ EnumEntries FlutterError;
    public static final Services IsEnabledMessageCompanion = new Services("IAXP");
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final int IsEnabledMessage = 1;

    private Services(String str) {
    }

    static {
        Services[] servicesArrFlutterError = FlutterError();
        ColorUtils = servicesArrFlutterError;
        FlutterError = EnumEntriesKt.enumEntries(servicesArrFlutterError);
        int i = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Services valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Services services = (Services) Enum.valueOf(Services.class, str);
        int i4 = ColorUtilsCompanion + 65;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return services;
    }

    public static Services[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Services[]) ColorUtils.clone();
        }
        throw null;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessage;
        int i6 = i2 + 1;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static final /* synthetic */ Services[] FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Services[] servicesArr = {IsEnabledMessageCompanion};
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return servicesArr;
    }
}
