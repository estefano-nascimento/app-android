package com.appsamurai.storyly.data.managers.network;

import android.content.Context;
import com.appsamurai.storyly.BaseInit;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.util.k;
import com.dynatrace.android.agent.Global;
import com.google.common.net.HttpHeaders;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {
    public final Lazy g;
    public final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, BaseInit baseInit, com.appsamurai.storyly.data.managers.processing.a aVar) {
        List listSorted;
        super(context, baseInit, 1, StringsKt.replace$default(baseInit.getConfig().getNetwork().getListUrl$storyly_release(), "{token}", baseInit.getStorylyId(), false, 4, (Object) null), com.appsamurai.storyly.data.managers.processing.f.StorylyData, aVar);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(baseInit, "");
        this.g = LazyKt.lazy(new a(context));
        Set<String> labels = baseInit.getConfig().getLabels();
        String string = (labels == null || (listSorted = CollectionsKt.sorted(labels)) == null || (string = listSorted.toString()) == null) ? "" : string;
        String customParameter = baseInit.getConfig().getCustomParameter();
        this.h = k.a(k.a(Intrinsics.stringPlus(string, customParameter != null ? customParameter : "")));
    }

    @Override // com.appsamurai.storyly.data.managers.network.c
    public final Map<String, Object> a() {
        Context context = this.a;
        STRConfig config = this.b.getConfig();
        com.appsamurai.storyly.data.managers.storage.a aVar = (com.appsamurai.storyly.data.managers.storage.a) this.g.getValue();
        String storylyId = this.b.getStorylyId();
        Intrinsics.checkNotNullParameter(storylyId, "");
        Object objA = aVar.a(storylyId);
        String str = objA instanceof String ? (String) objA : null;
        List listSplit$default = str != null ? StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listSplit$default != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) it.next(), new String[]{Global.HYPHEN}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() == 2) {
                    linkedHashMap.put(listSplit$default2.get(0), listSplit$default2.get(1));
                }
            }
        }
        return d.a(context, config, null, null, null, linkedHashMap, 28);
    }

    @Override // com.appsamurai.storyly.data.managers.network.c
    public final com.appsamurai.storyly.data.managers.processing.a d() {
        com.appsamurai.storyly.data.managers.processing.a aVar;
        com.appsamurai.storyly.data.managers.processing.b bVar;
        if (this.b.getConfig().getIsTestMode() || (aVar = this.f) == null || (bVar = aVar.c) == null) {
            return null;
        }
        String str = this.h;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = bVar.b;
        if (jCurrentTimeMillis >= (l == null ? 0L : l.longValue()) || !Intrinsics.areEqual(str, bVar.c)) {
            return null;
        }
        return aVar;
    }

    @Override // com.appsamurai.storyly.data.managers.network.c
    public final Map<String, String> c() {
        String str;
        com.appsamurai.storyly.data.managers.processing.b bVar;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(HttpHeaders.AUTHORIZATION, this.b.getStorylyId());
        com.appsamurai.storyly.data.managers.processing.a aVar = this.f;
        if (aVar == null || (bVar = aVar.c) == null || (str = bVar.a) == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("If-None-Match", str);
        return MapsKt.mapOf(pairArr);
    }

    public static final class a extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.a> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.a invoke() {
            return new com.appsamurai.storyly.data.managers.storage.a(this.a, "stryly-ab-sets");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    @Override // com.appsamurai.storyly.data.managers.network.c
    public final String b() {
        return this.h;
    }
}
