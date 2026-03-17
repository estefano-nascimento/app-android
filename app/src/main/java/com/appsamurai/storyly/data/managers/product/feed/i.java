package com.appsamurai.storyly.data.managers.product.feed;

import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.config.StorylyProductConfig;
import com.appsamurai.storyly.data.f0;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public final Lazy a = LazyKt.lazy(a.a);
    public final Lazy b = LazyKt.lazy(b.a);

    public final void a(f0 f0Var, StorylyProductConfig storylyProductConfig, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(f0Var, "");
        Intrinsics.checkNotNullParameter(storylyProductConfig, "");
        Intrinsics.checkNotNullParameter(function0, "");
        List<i0> list = f0Var.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((i0) obj).g == StoryGroupType.AUTOMATED_SHOPPABLE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((i0) it.next()).f.iterator();
            while (it2.hasNext()) {
                ((m0) it2.next()).v = true;
            }
        }
        Map<String, List<STRProductItem>> feed$storyly_release = storylyProductConfig.getFeed$storyly_release();
        if (feed$storyly_release == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String str = ((i0) it3.next()).l;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        Set setIntersect = CollectionsKt.intersect(arrayList2, feed$storyly_release.keySet());
        if ((setIntersect instanceof Collection) && setIntersect.isEmpty()) {
            return;
        }
        Iterator it4 = setIntersect.iterator();
        while (it4.hasNext()) {
            if (feed$storyly_release.get((String) it4.next()) != null && (!r0.isEmpty())) {
                function0.invoke();
                return;
            }
        }
    }

    public final List<i0> a(StorylyProductConfig storylyProductConfig, JSONArray jSONArray) {
        List<STRProductItem> list;
        com.appsamurai.storyly.data.managers.product.feed.b bVar;
        Intrinsics.checkNotNullParameter(storylyProductConfig, "");
        Intrinsics.checkNotNullParameter(jSONArray, "");
        Map<String, List<STRProductItem>> feed$storyly_release = storylyProductConfig.getFeed$storyly_release();
        if (feed$storyly_release == null || feed$storyly_release.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        e eVar = new e(storylyProductConfig);
        JSONArray jSONArray2 = new JSONArray();
        Iterator<JSONObject> itA = com.appsamurai.storyly.util.j.a(jSONArray);
        while (itA.hasNext()) {
            JSONObject next = itA.next();
            if (Intrinsics.areEqual(next.get("type"), StoryGroupType.AUTOMATED_SHOPPABLE.getCustomName())) {
                Map<String, List<STRProductItem>> feed$storyly_release2 = storylyProductConfig.getFeed$storyly_release();
                if (feed$storyly_release2 == null || (list = feed$storyly_release2.get(next.getString("name"))) == null || !(!list.isEmpty())) {
                    list = null;
                }
                if (list == null) {
                    JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
                    Unit unit = Unit.INSTANCE;
                    next.put("stories", new JsonArray(jsonArrayBuilder.IsEnabledMessage));
                } else {
                    int i = 10;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (STRProductItem sTRProductItem : list) {
                        arrayList.add(sTRProductItem.copy((4095 & 1) != 0 ? sTRProductItem.productId : null, (4095 & 2) != 0 ? sTRProductItem.productGroupId : null, (4095 & 4) != 0 ? sTRProductItem.title : null, (4095 & 8) != 0 ? sTRProductItem.url : null, (4095 & 16) != 0 ? sTRProductItem.desc : null, (4095 & 32) != 0 ? sTRProductItem.price : 0.0f, (4095 & 64) != 0 ? sTRProductItem.salesPrice : null, (4095 & 128) != 0 ? sTRProductItem.currency : null, (4095 & 256) != 0 ? sTRProductItem.imageUrls : null, (4095 & 512) != 0 ? sTRProductItem.variants : null, (4095 & 1024) != 0 ? sTRProductItem.ctaText : null, (4095 & 2048) != 0 ? sTRProductItem.wishlist : null));
                    }
                    List<STRProductItem> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                    Object obj = next.get("stories");
                    if (obj != null) {
                        JSONArray jSONArray3 = (JSONArray) obj;
                        Intrinsics.checkNotNullParameter(jSONArray3, "");
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<JSONObject> itA2 = com.appsamurai.storyly.util.j.a(jSONArray3);
                        while (itA2.hasNext()) {
                            arrayList2.add(itA2.next());
                        }
                        List<JSONObject> listShuffled = CollectionsKt.shuffled(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (JSONObject jSONObject : listShuffled) {
                            List list2 = CollectionsKt.toList(((d) this.a.getValue()).a(jSONObject).values());
                            if (list2.isEmpty()) {
                                bVar = null;
                            } else {
                                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    arrayList4.add(new g((List) it.next(), new LinkedHashSet()));
                                }
                                bVar = new com.appsamurai.storyly.data.managers.product.feed.b(arrayList4, jSONObject);
                            }
                            if (bVar != null) {
                                arrayList3.add(bVar);
                            }
                            i = 10;
                        }
                        JSONArray jSONArray4 = new JSONArray();
                        int size = mutableList.size();
                        Iterator it2 = ((ArrayList) eVar.a(arrayList3, mutableList)).iterator();
                        while (it2.hasNext()) {
                            jSONArray4.put((JSONObject) it2.next());
                        }
                        while (size != mutableList.size() && (!mutableList.isEmpty())) {
                            size = mutableList.size();
                            Iterator it3 = ((ArrayList) eVar.a(CollectionsKt.shuffled(arrayList3), mutableList)).iterator();
                            while (it3.hasNext()) {
                                jSONArray4.put((JSONObject) it3.next());
                            }
                        }
                        next.put("stories", jSONArray4);
                        jSONArray2.put(next);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                    }
                }
            }
        }
        if (jSONArray2.length() > 0) {
            ArrayList arrayList5 = new ArrayList();
            Iterator<JSONObject> itA3 = com.appsamurai.storyly.util.j.a(jSONArray2);
            while (itA3.hasNext()) {
                JSONObject next2 = itA3.next();
                try {
                    Json json = (Json) this.b.getValue();
                    i0.a aVar = i0.C;
                    String string = next2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    arrayList5.add((i0) json.IsEnabledMessageCompanion(aVar, string));
                } catch (Exception unused) {
                }
            }
            return CollectionsKt.toList(arrayList5);
        }
        return CollectionsKt.emptyList();
    }

    public static final class a extends Lambda implements Function0<d> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d();
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<Json> {
        public static final b a = new b();

        @Override // kotlin.jvm.functions.Function0
        public final Json invoke() {
            return JsonKt.IsEnabledMessageCompanion(j.a);
        }

        public b() {
            super(0);
        }
    }
}
