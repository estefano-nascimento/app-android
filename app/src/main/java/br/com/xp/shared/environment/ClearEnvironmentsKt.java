package br.com.xp.shared.environment;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0002\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t"}, d2 = {"", "Messages_gKt", "Ljava/lang/String;", "FlutterError", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "", "Ljava/util/List;", "WakelockPlusApiCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ClearEnvironmentsKt {
    private static final String ColorUtils = "591b6ff160ac4ae9a73f3fa162609f7e";
    private static final List<String> ColorUtilsCompanion;
    private static final List<String> FlutterError;
    private static final String IsEnabledMessage = "7935281f47a949488cd2df740553ae24";
    private static final String IsEnabledMessageCompanion = "3508e3a662fd4528b6097924f18dd3d0";
    private static final String Messages_gKt = ".xpi.com.br/";
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    static {
        List listSplit$default = StringsKt.split$default((CharSequence) "RQeZkB42znUfsDIIFWIRiYEcKl7nHwNFwWCrnMMJbVc=,Wec45nQiFwKvHtuHxSAMGkt19k+uPSw9JlEkxhvYPHk=,qBRjZmOmkSNJL0p70zek7odSIzqs/muR4Jk9xYyCP+E=", new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        int i = 2 % 2;
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ColorUtilsCompanion = arrayList;
        List listSplit$default2 = StringsKt.split$default((CharSequence) "xpi.com.br,rico.com.vc,clear.com.br", new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
        Iterator it2 = listSplit$default2.iterator();
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it2.hasNext()) {
                FlutterError = arrayList2;
                return;
            }
            int i4 = WakelockPlusApiCompanion + 51;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList2.add(StringsKt.trim((CharSequence) it2.next()).toString());
            i2 = ToggleMessageCompanion + 49;
            WakelockPlusApiCompanion = i2 % 128;
        }
    }

    public static final /* synthetic */ String access$getURL_SUFFIX$p() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 119;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = Messages_gKt;
        int i5 = i2 + 1;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static final /* synthetic */ List access$getSSL_PINNING_FINGERPRINTS$p() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        List<String> list = ColorUtilsCompanion;
        int i5 = i3 + 77;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ String access$getPRD_SUBSCRIPTION_KEY$p() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 29;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = IsEnabledMessageCompanion;
        int i5 = i2 + 103;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public static final /* synthetic */ String access$getHML_SUBSCRIPTION_KEY$p() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 15;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        String str = ColorUtils;
        int i5 = i2 + 71;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static final /* synthetic */ String access$getDSV_SUBSCRIPTION_KEY$p() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 111;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        String str = IsEnabledMessage;
        int i5 = i2 + 33;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ List access$getAPP_PINNING_DOMAINS$p() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = FlutterError;
        int i5 = i2 + 21;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return list;
    }
}
