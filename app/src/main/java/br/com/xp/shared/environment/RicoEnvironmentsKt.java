package br.com.xp.shared.environment;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0003"}, d2 = {"", "", "ColorUtilsCompanion", "Ljava/util/List;", "ColorUtils", "FlutterError"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RicoEnvironmentsKt {
    private static int ColorUtils = 0;
    private static final List<String> ColorUtilsCompanion;
    private static final List<String> FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    static {
        List listSplit$default = StringsKt.split$default((CharSequence) "RQeZkB42znUfsDIIFWIRiYEcKl7nHwNFwWCrnMMJbVc=,Wec45nQiFwKvHtuHxSAMGkt19k+uPSw9JlEkxhvYPHk=,qBRjZmOmkSNJL0p70zek7odSIzqs/muR4Jk9xYyCP+E=", new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
            int i = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        }
        ColorUtilsCompanion = arrayList;
        List listSplit$default2 = StringsKt.split$default((CharSequence) "xpi.com.br,rico.com.vc,clear.com.br", new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
        Iterator it2 = listSplit$default2.iterator();
        int i3 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 2 % 2;
        }
        while (it2.hasNext()) {
            arrayList2.add(StringsKt.trim((CharSequence) it2.next()).toString());
            int i5 = 2 % 2;
        }
        FlutterError = arrayList2;
    }

    public static final /* synthetic */ List access$getRICO_SSL_PINNING_FINGERPRINTS$p() {
        List<String> list;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            list = ColorUtilsCompanion;
            int i4 = 35 / 0;
        } else {
            list = ColorUtilsCompanion;
        }
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public static final /* synthetic */ List access$getAPP_PINNING_DOMAINS$p() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = FlutterError;
        int i5 = i2 + 49;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
