package x;

import br.com.xpinc.xmd.common.external.ExtraItem;
import br.com.xpinc.xmd.common.external.ExtraParam;
import br.com.xpinc.xmd.common.external.ExtraValue;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.TimeSource;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements l0 {
    public final List<g2> ColorUtils;
    public final v IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x.x4
    public final k0 IsEnabledMessageCompanion(j0 j0Var) {
        j0 j0Var2 = j0Var;
        Intrinsics.checkNotNullParameter(j0Var2, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventHubConstants.EventDataKeys.VERSION, "2.0.40");
        Iterator<T> it = this.ColorUtils.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            g2 g2Var = (g2) it.next();
            long jM3357markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m3357markNowz9LOYto();
            h2 h2VarFlutterError = g2Var.FlutterError(j0Var2);
            long jM3362elapsedNowUwyO8pc = TimeSource.Monotonic.ValueTimeMark.m3362elapsedNowUwyO8pc(jM3357markNowz9LOYto);
            if (h2VarFlutterError != null) {
                h2VarFlutterError.put("ms", Long.valueOf(Duration.m3236getInWholeMillisecondsimpl(jM3362elapsedNowUwyO8pc)));
                String str = h2VarFlutterError.CoroutineDebuggingKt;
                ExtraParam extraParam = j0Var2.ColorUtilsCompanion;
                if (extraParam != null) {
                    Iterator<T> it2 = extraParam.IsEnabledMessageCompanion.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((ExtraItem) next).IsEnabledMessageCompanion.IsEnabledMessage(), str)) {
                            obj = next;
                            break;
                        }
                    }
                    ExtraItem extraItem = (ExtraItem) obj;
                    if (extraItem != null) {
                        for (ExtraValue extraValue : extraItem.FlutterError) {
                            h2VarFlutterError.put(extraValue.ColorUtilsCompanion, extraValue.FlutterError);
                        }
                    }
                }
                linkedHashMap.put(str, h2VarFlutterError);
            }
        }
        for (Map.Entry entry : this.IsEnabledMessageCompanion.IsEnabledMessage().entrySet()) {
            String str2 = (String) entry.getKey();
            h2 h2Var = (h2) entry.getValue();
            Object obj2 = linkedHashMap.get(str2);
            Map map = obj2 instanceof h2 ? (h2) obj2 : 0;
            if (map != 0) {
                for (Map.Entry entry2 : h2Var.ICustomTabsCallback_Parcel.entrySet()) {
                    map.put(entry2.getKey(), entry2.getValue());
                }
                linkedHashMap.put(str2, map);
            } else {
                linkedHashMap.put(str2, h2Var);
                Unit unit = Unit.INSTANCE;
            }
        }
        String json = new Gson().toJson(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "");
        return new k0(json);
    }

    public m0(v vVar, List list) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(vVar, "");
        this.ColorUtils = list;
        this.IsEnabledMessageCompanion = vVar;
    }
}
