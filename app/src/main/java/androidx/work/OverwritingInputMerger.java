package androidx.work;

import androidx.work.Data;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class OverwritingInputMerger extends InputMerger {
    @Override // androidx.work.InputMerger
    public final Data IsEnabledMessageCompanion(List<Data> list) throws Throwable {
        Data.Builder builder = new Data.Builder();
        HashMap map = new HashMap();
        Iterator<Data> it = list.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(it.next().IsEnabledMessageCompanion));
        }
        builder.FlutterError(map);
        Data data = new Data((Map<String, ?>) builder.FlutterError);
        Data.IsEnabledMessage(data);
        return data;
    }
}
