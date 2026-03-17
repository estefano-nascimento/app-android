package br.com.xp.productoperations.acquisition.domain.model;

import br.com.xp.components.keyboard.model.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "", "Lbr/com/xp/components/keyboard/model/Key;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OrderProductValidationKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static final List<Key> ColorUtilsCompanion(List<String> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            arrayList.add(new Key((String) it.next(), CollectionsKt.emptyList()));
            i2 = FlutterError + 29;
            IsEnabledMessage = i2 % 128;
        }
    }
}
