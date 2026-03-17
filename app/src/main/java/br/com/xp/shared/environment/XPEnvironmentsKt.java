package br.com.xp.shared.environment;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0003"}, d2 = {"", "", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPEnvironmentsKt {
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
            int i = IsEnabledMessage + 13;
            ColorUtils = i % 128;
            int i2 = i % 2;
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        FlutterError = arrayList;
        List listSplit$default2 = StringsKt.split$default((CharSequence) "xpi.com.br,rico.com.vc,clear.com.br", new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
        Iterator it2 = listSplit$default2.iterator();
        while (!(!it2.hasNext())) {
            arrayList2.add(StringsKt.trim((CharSequence) it2.next()).toString());
            int i3 = ColorUtils + 81;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        ColorUtilsCompanion = arrayList2;
        int i6 = ColorUtils + 57;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ List access$getSSL_PINNING_FINGERPRINTS$p() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = FlutterError;
        int i5 = i2 + 43;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ List access$getAPP_PINNING_DOMAINS$p() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = ColorUtilsCompanion;
        int i5 = i3 + 93;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
