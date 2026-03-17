package com.appsamurai.storyly.data.managers.ad;

import com.appsamurai.storyly.ad.StorylyAdView;
import com.appsamurai.storyly.data.b0;
import com.appsamurai.storyly.data.p0;
import com.appsamurai.storyly.data.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static final Lazy a = LazyKt.lazy(a.a);
    public static final Regex b = new Regex("@\\{ad_(.+?)\\}");

    public static final List<q0> a(StorylyAdView storylyAdView, com.appsamurai.storyly.data.a aVar, Map<String, String> map) {
        JsonArray jsonArray;
        q0 q0Var;
        Intrinsics.checkNotNullParameter(storylyAdView, "");
        Intrinsics.checkNotNullParameter(map, "");
        ArrayList arrayList = new ArrayList();
        if (aVar != null && (jsonArray = aVar.d) != null) {
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                String string = it.next().toString();
                MatchResult matchResultFind$default = Regex.find$default(b, string, 0, 2, null);
                if (matchResultFind$default == null) {
                    q0Var = null;
                } else {
                    String str = map.get(matchResultFind$default.getValue());
                    if (str == null) {
                        q0Var = null;
                    } else {
                        string = StringsKt.replace$default(string, matchResultFind$default.getValue(), str, false, 4, (Object) null);
                        q0Var = (q0) ((Json) a.getValue()).IsEnabledMessageCompanion(q0.q, string);
                    }
                    if (q0Var != null) {
                    }
                }
                if (q0Var == null) {
                    q0Var = (q0) ((Json) a.getValue()).IsEnabledMessageCompanion(q0.q, string);
                }
                p0 p0Var = q0Var == null ? null : q0Var.j;
                b0 b0Var = p0Var instanceof b0 ? (b0) p0Var : null;
                if (b0Var != null) {
                    b0Var.a = storylyAdView;
                }
                if (q0Var != null) {
                    arrayList.add(q0Var);
                }
            }
        }
        return arrayList;
    }

    public static final class a extends Lambda implements Function0<Json> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final Json invoke() {
            return JsonKt.IsEnabledMessageCompanion(com.appsamurai.storyly.data.managers.ad.a.a);
        }

        public a() {
            super(0);
        }
    }
}
