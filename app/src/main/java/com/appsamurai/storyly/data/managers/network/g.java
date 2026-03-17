package com.appsamurai.storyly.data.managers.network;

import android.content.Context;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static int ColorUtilsCompanion;
    public static int IsEnabledMessageCompanion;
    public final CoroutineDispatcher a;
    public final RequestQueue b;
    public Function1<? super String, Unit> c;
    public Function1<? super e, Unit> d;

    public static final class a extends com.appsamurai.storyly.data.managers.network.a {
        public final /* synthetic */ com.appsamurai.storyly.data.managers.network.c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.appsamurai.storyly.data.managers.network.c cVar, int i, String str, Response.Listener<com.appsamurai.storyly.data.managers.network.b> listener, Response.ErrorListener errorListener) {
            super(i, str, null, listener, errorListener);
            this.a = cVar;
        }

        @Override // com.android.volley.toolbox.JsonRequest, com.android.volley.Request
        public final byte[] getBody() {
            byte[] bytes = this.a.a().toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            return bytes;
        }

        @Override // com.android.volley.Request
        public final Map<String, String> getHeaders() {
            Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("Content-Type", "application/json"), TuplesKt.to("Accept", "application/json"));
            mapMutableMapOf.putAll(this.a.c());
            return mapMutableMapOf;
        }
    }

    public g(Context context, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
        this.a = coroutineDispatcher;
        RequestQueue requestQueueIsEnabledMessageCompanion = Volley.IsEnabledMessageCompanion(context);
        Intrinsics.checkNotNullExpressionValue(requestQueueIsEnabledMessageCompanion, "");
        this.b = requestQueueIsEnabledMessageCompanion;
    }

    public final void a(final com.appsamurai.storyly.data.managers.network.c cVar) {
        com.appsamurai.storyly.data.managers.processing.a aVarD = cVar.d();
        if (aVarD != null) {
            com.appsamurai.storyly.log.a.a.a("Network cache is still valid, will use local data");
            com.appsamurai.storyly.data.managers.processing.a aVar = new com.appsamurai.storyly.data.managers.processing.a(aVarD.a, f.Cache, aVarD.c, aVarD.d);
            Function1<? super e, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(new e(cVar.e, aVar));
                return;
            }
            return;
        }
        com.appsamurai.storyly.log.a.a.a("Network cache is not valid, will send a network request...");
        a aVar2 = new a(cVar, cVar.c, cVar.d, new Response.Listener() { // from class: com.appsamurai.storyly.data.managers.network.g$$ExternalSyntheticLambda0
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                g.a(this.f$0, cVar, (b) obj);
            }
        }, new Response.ErrorListener() { // from class: com.appsamurai.storyly.data.managers.network.g$$ExternalSyntheticLambda1
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                g.a(this.f$0, cVar, volleyError);
            }
        });
        aVar2.setRetryPolicy(new DefaultRetryPolicy(10000, 1, 1.0f));
        aVar2.setShouldRetryConnectionErrors(true);
        aVar2.setShouldRetryServerErrors(true);
        aVar2.setShouldCache(false);
        this.b.add(aVar2);
    }

    public final void b(com.appsamurai.storyly.data.managers.network.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "");
        String str = cVar instanceof h ? "storyly data" : "product fallback";
        com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
        StringBuilder sb = new StringBuilder("Starting network request for ");
        sb.append(str);
        sb.append("...");
        aVar.a(sb.toString());
        a(cVar);
    }

    public static final void a(g gVar, com.appsamurai.storyly.data.managers.network.c cVar, com.appsamurai.storyly.data.managers.network.b bVar) {
        Intrinsics.checkNotNullParameter(gVar, "");
        Intrinsics.checkNotNullParameter(cVar, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(gVar.a), null, null, new b(bVar, cVar, gVar, null), 3, null);
    }

    public static final void a(g gVar, com.appsamurai.storyly.data.managers.network.c cVar, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(gVar, "");
        Intrinsics.checkNotNullParameter(cVar, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(gVar.a), null, null, new c(cVar, volleyError, gVar, null), 3, null);
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyNetworkManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.network.StorylyNetworkManager$fetchData$jsonObjectRequest$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object a;
        public final /* synthetic */ com.appsamurai.storyly.data.managers.network.b b;
        public final /* synthetic */ com.appsamurai.storyly.data.managers.network.c c;
        public final /* synthetic */ g d;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            b bVar = new b(this.b, this.c, this.d, continuation);
            bVar.a = coroutineScope;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            com.appsamurai.storyly.log.a.a.a(Intrinsics.stringPlus("Network response is ready with code: ", Boxing.boxInt(this.b.c)));
            if (this.b.c == 304) {
                com.appsamurai.storyly.data.managers.processing.a aVar = this.c.f;
                String str = aVar == null ? null : aVar.a;
                if (str == null) {
                    Function1<? super String, Unit> function1 = this.d.c;
                    if (function1 != null) {
                        function1.invoke("API data load failed: Local cache not found: 304}");
                    }
                    return Unit.INSTANCE;
                }
                triple = new Triple(str, f.ETag, Boxing.boxBoolean(aVar.d));
            } else {
                triple = new Triple(this.b.a, f.Network, Boxing.boxBoolean(false));
            }
            String str2 = (String) triple.component1();
            f fVar = (f) triple.component2();
            boolean zBooleanValue = ((Boolean) triple.component3()).booleanValue();
            Map<String, String> map = this.b.b;
            String str3 = map != null ? map.get(NetworkingConstants.Headers.ETAG) : null;
            Long l = this.b.d;
            long jLongValue = l == null ? 180000L : l.longValue();
            if (str2 == null) {
                str2 = "";
            }
            com.appsamurai.storyly.data.managers.processing.a aVar2 = new com.appsamurai.storyly.data.managers.processing.a(str2, fVar, new com.appsamurai.storyly.data.managers.processing.b(str3, Boxing.boxLong(System.currentTimeMillis() + jLongValue), this.c.b(), "4.15.0"), zBooleanValue);
            Function1<? super e, Unit> function12 = this.d.d;
            if (function12 != null) {
                function12.invoke(new e(this.c.e, aVar2));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.b, this.c, this.d, continuation);
            bVar.a = obj;
            return bVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.appsamurai.storyly.data.managers.network.b bVar, com.appsamurai.storyly.data.managers.network.c cVar, g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = cVar;
            this.d = gVar;
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyNetworkManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.network.StorylyNetworkManager$fetchData$jsonObjectRequest$3$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ com.appsamurai.storyly.data.managers.network.c a;
        public final /* synthetic */ VolleyError b;
        public final /* synthetic */ g c;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return new c(this.a, this.b, this.c, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            String str = this.a instanceof h ? "storyly data" : "product fallback";
            StringBuilder sb = new StringBuilder("API data load failed for ");
            sb.append(str);
            sb.append(": ");
            sb.append(this.b);
            sb.append(':');
            NetworkResponse networkResponse = this.b.networkResponse;
            sb.append(networkResponse == null ? null : Boxing.boxInt(networkResponse.statusCode));
            String string = sb.toString();
            Function1<? super String, Unit> function1 = this.c.c;
            if (function1 != null) {
                function1.invoke(string);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.a, this.b, this.c, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.appsamurai.storyly.data.managers.network.c cVar, VolleyError volleyError, g gVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.a = cVar;
            this.b = volleyError;
            this.c = gVar;
        }
    }

    public static int IsEnabledMessageCompanion() {
        int i = ColorUtilsCompanion;
        int i2 = i % 9420263;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
        IsEnabledMessageCompanion = i3;
        return i3;
    }
}
