package com.appsamurai.storyly.data.managers.processing;

import com.appsamurai.storyly.BaseInit;
import com.appsamurai.storyly.data.f0;
import com.appsamurai.storyly.data.i0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: loaded from: classes4.dex */
public final class y {
    public final Lazy a = LazyKt.lazy(a.a);
    public final Regex b = new Regex("@\\{(.+?)\\}");

    public final f0 a(BaseInit baseInit, String str) {
        StringBuilder sb;
        String str2;
        Intrinsics.checkNotNullParameter(baseInit, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            if (!baseInit.getConfig().getUserData().keySet().isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                int last = 0;
                for (MatchResult matchResult : this.b.findAll(str, 0)) {
                    String str3 = (String) CollectionsKt.lastOrNull((List) matchResult.getGroupValues());
                    if (str3 != null) {
                        String strSubstring = str.substring(last, matchResult.getRange().getFirst());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                        sb2.append(strSubstring);
                        String str4 = baseInit.getConfig().getUserData().get(str3);
                        if (str4 == null) {
                            sb = null;
                        } else {
                            sb2.append(str4);
                            sb = sb2;
                        }
                        if (sb == null && (str2 = (String) CollectionsKt.firstOrNull((List) matchResult.getGroupValues())) != null) {
                            sb2.append(str2);
                        }
                        last = matchResult.getRange().getLast() + 1;
                    }
                }
                String strSubstring2 = str.substring(last, str.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                sb2.append(strSubstring2);
                str = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(str, "");
            }
            f0 f0Var = (f0) ((Json) this.a.getValue()).IsEnabledMessageCompanion(f0.h, str);
            for (i0 i0Var : f0Var.a) {
                List<String> list = i0Var.n;
                if (list != null && !list.isEmpty()) {
                    Set<String> setKeySet = baseInit.getConfig().getUserData().keySet();
                    i0Var.z = setKeySet.isEmpty() || !setKeySet.containsAll(list);
                    Map<String, String> userData = baseInit.getConfig().getUserData();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : userData.entrySet()) {
                        if (list.contains(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    i0Var.y = linkedHashMap;
                }
            }
            return f0Var;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final class a extends Lambda implements Function0<Json> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final Json invoke() {
            return JsonKt.IsEnabledMessageCompanion(x.a);
        }

        public a() {
            super(0);
        }
    }
}
