package com.appsamurai.storyly.data.managers.network;

import android.content.Context;
import com.appsamurai.storyly.BaseInit;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.p;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends c {
    public final List<p> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, BaseInit baseInit, List<p> list) {
        super(context, baseInit, 1, StringsKt.replace$default(baseInit.getConfig().getNetwork().getProductUrl$storyly_release(), "{token}", baseInit.getStorylyId(), false, 4, (Object) null), com.appsamurai.storyly.data.managers.processing.f.ProductFallbackUpdate, null, 32);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(baseInit, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.g = list;
    }

    @Override // com.appsamurai.storyly.data.managers.network.c
    public final Map<String, Object> a() {
        List<p> list = this.g;
        STRConfig config = this.b.getConfig();
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(config, "");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (p pVar : list) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, "id", pVar.a);
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, "product_id", pVar.b);
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, "product_group_id", pVar.c);
            arrayList.add(new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion));
        }
        JsonArray jsonArray = new JsonArray(arrayList);
        Intrinsics.checkNotNullParameter("products", "");
        Intrinsics.checkNotNullParameter(jsonArray, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put("products", jsonArray);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "country", config.getCountry());
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "language", config.getLanguage());
        JsonObject jsonObjectA = d.a(config);
        if (jsonObjectA != null) {
            Intrinsics.checkNotNullParameter("network", "");
            Intrinsics.checkNotNullParameter(jsonObjectA, "");
            jsonObjectBuilder.IsEnabledMessageCompanion.put("network", jsonObjectA);
        }
        return new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
    }

    @Override // com.appsamurai.storyly.data.managers.network.c
    public final Map<String, String> c() {
        return MapsKt.mapOf(TuplesKt.to(HttpHeaders.AUTHORIZATION, this.b.getStorylyId()));
    }
}
