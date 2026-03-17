package com.appsamurai.storyly.analytics;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.appsamurai.storyly.BaseInit;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.q0;
import com.google.common.net.HttpHeaders;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final Context a;
    public final Function4<StorylyEvent, StoryGroup, Story, StoryComponent, Unit> b;
    public Function5<? super StorylyEvent, ? super Function1<? super STRCart, Unit>, ? super Function1<? super STRCartEventResult, Unit>, ? super STRCart, ? super STRCartItem, Unit> c;
    public final RequestQueue d;
    public BaseInit e;
    public final Lazy f;
    public String g;
    public final Lazy h;
    public final Lazy i;

    public static final class g extends StringRequest {
        public final /* synthetic */ BaseInit a;
        public final /* synthetic */ JsonObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseInit baseInit, JsonObject jsonObject, String str, Response.Listener<String> listener, Response.ErrorListener errorListener) {
            super(1, str, listener, errorListener);
            this.a = baseInit;
            this.b = jsonObject;
        }

        @Override // com.android.volley.Request
        public final byte[] getBody() {
            byte[] bytes = this.b.toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            return bytes;
        }

        @Override // com.android.volley.Request
        public final Map<String, String> getHeaders() {
            return MapsKt.mutableMapOf(TuplesKt.to("Content-Type", "application/json"), TuplesKt.to("Accept", "application/json"), TuplesKt.to(HttpHeaders.AUTHORIZATION, this.a.getStorylyId()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, Function4<? super StorylyEvent, ? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function4, Function5<? super StorylyEvent, ? super Function1<? super STRCart, Unit>, ? super Function1<? super STRCartEventResult, Unit>, ? super STRCart, ? super STRCartItem, Unit> function5) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(function4, "");
        Intrinsics.checkNotNullParameter(function5, "");
        this.a = context;
        this.b = function4;
        this.c = function5;
        RequestQueue requestQueueIsEnabledMessageCompanion = Volley.IsEnabledMessageCompanion(context);
        Intrinsics.checkNotNullExpressionValue(requestQueueIsEnabledMessageCompanion, "");
        this.d = requestQueueIsEnabledMessageCompanion;
        this.f = LazyKt.lazy(e.a);
        this.h = LazyKt.lazy(c.a);
        this.i = LazyKt.lazy(b.a);
    }

    public final JsonPrimitive a(i0 i0Var) {
        if (i0Var == null) {
            return null;
        }
        return JsonElementKt.IsEnabledMessage(StringsKt.toIntOrNull(i0Var.a));
    }

    public final void b(final com.appsamurai.storyly.analytics.a aVar, final i0 i0Var, final m0 m0Var, final q0 q0Var, final StoryComponent storyComponent, final JsonObject jsonObject, final Function1<? super Boolean, Unit> function1, final Function1<? super STRCart, Unit> function12, final Function1<? super STRCartEventResult, Unit> function13, final STRCart sTRCart, final STRCartItem sTRCartItem) {
        Intrinsics.checkNotNullParameter(aVar, "");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.analytics.f$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                f.a(this.f$0, aVar, i0Var, m0Var, q0Var, storyComponent, jsonObject, function1, function12, function13, sTRCart, sTRCartItem);
            }
        });
    }

    public final JsonPrimitive a(m0 m0Var) {
        if (m0Var == null) {
            return null;
        }
        return JsonElementKt.IsEnabledMessage(StringsKt.toIntOrNull(m0Var.a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(f fVar, com.appsamurai.storyly.analytics.a aVar, i0 i0Var, m0 m0Var, q0 q0Var, StoryComponent storyComponent, JsonObject jsonObject, Function1 function1, Function1 function12, Function1 function13, STRCart sTRCart, STRCartItem sTRCartItem, int i) {
        fVar.a(aVar, i0Var, m0Var, (i & 8) != 0 ? null : q0Var, (i & 16) != 0 ? null : storyComponent, (i & 32) != 0 ? null : jsonObject, (i & 64) != 0 ? null : function1, (i & 128) != 0 ? null : function12, (i & 256) != 0 ? null : function13, (i & 512) != 0 ? null : sTRCart, (i & 1024) != 0 ? null : sTRCartItem);
    }

    public final void a(com.appsamurai.storyly.analytics.a aVar, i0 i0Var, m0 m0Var, q0 q0Var, StoryComponent storyComponent, JsonObject jsonObject, final Function1<? super Boolean, Unit> function1, Function1<? super STRCart, Unit> function12, Function1<? super STRCartEventResult, Unit> function13, STRCart sTRCart, STRCartItem sTRCartItem) {
        Integer numValueOf;
        StoryComponent storyComponentA;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        StoryGroupType storyGroupType;
        List<m0> list;
        Intrinsics.checkNotNullParameter(aVar, "");
        BaseInit baseInit = this.e;
        if (baseInit == null || StringsKt.isBlank(baseInit.getStorylyId())) {
            return;
        }
        if (this.g == null && ((List) this.h.getValue()).contains(aVar)) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            this.g = upperCase;
        }
        String strReplace$default = StringsKt.replace$default(baseInit.getConfig().getNetwork().getAnalyticUrl$storyly_release(), "{token}", baseInit.getStorylyId(), false, 4, (Object) null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "event_type", aVar.name());
        JsonPrimitive jsonPrimitiveA = a(i0Var);
        if (jsonPrimitiveA == null) {
            jsonPrimitiveA = JsonNull.INSTANCE;
        }
        Intrinsics.checkNotNullParameter("story_group_id", "");
        Intrinsics.checkNotNullParameter(jsonPrimitiveA, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put("story_group_id", jsonPrimitiveA);
        JsonPrimitive jsonPrimitiveA2 = a(m0Var);
        if (jsonPrimitiveA2 == null) {
            jsonPrimitiveA2 = JsonNull.INSTANCE;
        }
        Intrinsics.checkNotNullParameter("story_id", "");
        Intrinsics.checkNotNullParameter(jsonPrimitiveA2, "");
        jsonObjectBuilder.IsEnabledMessageCompanion.put("story_id", jsonPrimitiveA2);
        JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "story_ids", new C0143f(m0Var));
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "story_group_index", i0Var == null ? null : i0Var.f44x);
        if (m0Var == null || i0Var == null || (list = i0Var.f) == null) {
            numValueOf = null;
        } else {
            Iterator<m0> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(m0Var.a, it.next().a)) {
                    break;
                } else {
                    i++;
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "story_index", numValueOf);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "story_group_type", (i0Var == null || (storyGroupType = i0Var.g) == null) ? null : storyGroupType.getCustomName());
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "uid", q0Var == null ? null : q0Var.i);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "story_interactive_type", q0Var == null ? null : q0Var.a);
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "story_interactive_x", q0Var == null ? null : Float.valueOf(q0Var.b));
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "story_interactive_y", q0Var == null ? null : Float.valueOf(q0Var.c));
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "duration", m0Var == null ? null : m0Var.i);
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "watch_length", m0Var == null ? null : Long.valueOf(m0Var.s));
        if ((m0Var == null ? null : m0Var.j) == StoryType.LongVideo) {
            JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "story_session_time", Long.valueOf(m0Var.t));
        }
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "event_time", Long.valueOf(System.currentTimeMillis()));
        if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(jsonElement, "");
                jsonObjectBuilder.IsEnabledMessageCompanion.put(str, jsonElement);
            }
        }
        JsonObject jsonObject2 = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
        Context context = this.a;
        STRConfig config = baseInit.getConfig();
        String str2 = (String) this.f.getValue();
        String str3 = this.g;
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        Intrinsics.checkNotNullParameter("payload", "");
        Intrinsics.checkNotNullParameter(jsonObject2, "");
        jsonObjectBuilder2.IsEnabledMessageCompanion.put("payload", jsonObject2);
        g gVar = new g(baseInit, com.appsamurai.storyly.data.managers.network.d.a(context, config, str2, str3, new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion), null, 32), strReplace$default, new Response.Listener() { // from class: com.appsamurai.storyly.analytics.f$$ExternalSyntheticLambda0
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                f.a(function1, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.appsamurai.storyly.analytics.f$$ExternalSyntheticLambda1
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                f.a(function1, volleyError);
            }
        });
        gVar.setRetryPolicy(new DefaultRetryPolicy(10000, 3, 1.0f));
        gVar.setShouldRetryConnectionErrors(true);
        gVar.setShouldRetryServerErrors(true);
        gVar.setShouldCache(false);
        this.d.add(gVar);
        if (this.g != null && ((List) this.i.getValue()).contains(aVar)) {
            this.g = null;
        }
        List<StorylyEvent> list2 = aVar.a;
        if (list2 != null) {
            for (StorylyEvent storylyEvent : list2) {
                switch (a.$EnumSwitchMapping$0[storylyEvent.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        this.c.invoke(storylyEvent, function12, function13, sTRCart, sTRCartItem);
                        break;
                    default:
                        Function4<StorylyEvent, StoryGroup, Story, StoryComponent, Unit> function4 = this.b;
                        StoryGroup storyGroupE = i0Var == null ? null : i0Var.e();
                        Story storyB = m0Var == null ? null : m0Var.b();
                        if (storyComponent == null) {
                            storyComponentA = q0Var == null ? null : q0Var.j.a(q0Var);
                        } else {
                            storyComponentA = storyComponent;
                        }
                        function4.invoke(storylyEvent, storyGroupE, storyB, storyComponentA);
                        break;
                }
            }
        }
    }

    public static final void a(Function1 function1, String str) {
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public static final void a(Function1 function1, VolleyError volleyError) {
        com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
        StringBuilder sb = new StringBuilder("Track event sent failed:");
        sb.append(volleyError);
        sb.append(':');
        NetworkResponse networkResponse = volleyError.networkResponse;
        sb.append(networkResponse == null ? null : Integer.valueOf(networkResponse.statusCode));
        aVar.b(sb.toString());
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void a(f fVar, com.appsamurai.storyly.analytics.a aVar, i0 i0Var, m0 m0Var, q0 q0Var, StoryComponent storyComponent, JsonObject jsonObject, Function1 function1, Function1 function12, Function1 function13, STRCart sTRCart, STRCartItem sTRCartItem) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        fVar.a(aVar, i0Var, m0Var, q0Var, storyComponent, jsonObject, function1, function12, function13, sTRCart, sTRCartItem);
    }

    public final void a(com.appsamurai.storyly.analytics.a aVar, STRCartItem sTRCartItem, int i, i0 i0Var, m0 m0Var, q0 q0Var, STRCart sTRCart) {
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(sTRCartItem, "");
        Float salesPrice = sTRCartItem.getItem().hasSpecialPrice$storyly_release() ? sTRCartItem.getItem().getSalesPrice() : Float.valueOf(sTRCartItem.getItem().getPrice());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new d(sTRCartItem, this, salesPrice, i));
        Unit unit = Unit.INSTANCE;
        a(this, aVar, i0Var, m0Var, q0Var, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, sTRCart, null, 1488);
    }

    public static final class b extends Lambda implements Function0<List<? extends com.appsamurai.storyly.analytics.a>> {
        public static final b a = new b();

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends com.appsamurai.storyly.analytics.a> invoke() {
            return CollectionsKt.listOf((Object[]) new com.appsamurai.storyly.analytics.a[]{com.appsamurai.storyly.analytics.a.i, com.appsamurai.storyly.analytics.a.f});
        }

        public b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<List<? extends com.appsamurai.storyly.analytics.a>> {
        public static final c a = new c();

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends com.appsamurai.storyly.analytics.a> invoke() {
            return CollectionsKt.listOf((Object[]) new com.appsamurai.storyly.analytics.a[]{com.appsamurai.storyly.analytics.a.b, com.appsamurai.storyly.analytics.a.d, com.appsamurai.storyly.analytics.a.c});
        }

        public c() {
            super(0);
        }
    }

    public static final class e extends Lambda implements Function0<String> {
        public static final e a = new e();

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            return upperCase;
        }

        public e() {
            super(0);
        }
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StorylyEvent.values().length];
            iArr[StorylyEvent.StoryProductCartAdded.ordinal()] = 1;
            iArr[StorylyEvent.StoryProductCartAddFailed.ordinal()] = 2;
            iArr[StorylyEvent.StoryProductAdded.ordinal()] = 3;
            iArr[StorylyEvent.StoryProductUpdated.ordinal()] = 4;
            iArr[StorylyEvent.StoryProductRemoved.ordinal()] = 5;
            iArr[StorylyEvent.StoryCheckoutButtonClicked.ordinal()] = 6;
            iArr[StorylyEvent.StoryProductSelected.ordinal()] = 7;
            iArr[StorylyEvent.StoryCartButtonClicked.ordinal()] = 8;
            iArr[StorylyEvent.StoryCartViewClicked.ordinal()] = 9;
            iArr[StorylyEvent.StoryProductSheetOpened.ordinal()] = 10;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class d extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ STRCartItem a;
        public final /* synthetic */ f b;
        public final /* synthetic */ Float c;
        public final /* synthetic */ int d;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            STRConfig config;
            STRConfig config2;
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            STRCartItem sTRCartItem = this.a;
            f fVar = this.b;
            Float f = this.c;
            int i = this.d;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            STRProductItem item = sTRCartItem.getItem();
            BaseInit baseInit = fVar.e;
            String country = (baseInit == null || (config2 = baseInit.getConfig()) == null) ? null : config2.getCountry();
            BaseInit baseInit2 = fVar.e;
            item.serialize$storyly_release(jsonObjectBuilder, (baseInit2 == null || (config = baseInit2.getConfig()) == null) ? null : config.getLanguage(), country, Integer.valueOf(i), f == null ? null : Float.valueOf(f.floatValue() * i));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullParameter(jsonObject, "");
            jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(STRCartItem sTRCartItem, f fVar, Float f, int i) {
            super(1);
            this.a = sTRCartItem;
            this.b = fVar;
            this.c = f;
            this.d = i;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.analytics.f$f */
    public static final class C0143f extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ m0 b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            JsonPrimitive jsonPrimitiveA = f.this.a(this.b);
            if (jsonPrimitiveA == null) {
                jsonPrimitiveA = JsonNull.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(jsonPrimitiveA, "");
            jsonArrayBuilder2.IsEnabledMessage.add(jsonPrimitiveA);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0143f(m0 m0Var) {
            super(1);
            this.b = m0Var;
        }
    }

    public final void a(BaseInit baseInit) {
        Intrinsics.checkNotNullParameter(baseInit, "");
        this.e = baseInit;
    }
}
