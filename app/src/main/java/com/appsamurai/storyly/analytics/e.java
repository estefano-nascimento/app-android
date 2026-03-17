package com.appsamurai.storyly.analytics;

import com.appsamurai.storyly.data.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final f a;
    public Set<String> b;
    public Function0<Boolean> c;
    public final Lazy d;

    public e(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a = fVar;
        this.b = new LinkedHashSet();
        this.d = LazyKt.lazy(a.a);
    }

    public final void a(List<i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default((CoroutineScope) this.d.getValue(), null, null, new b(list, null), 3, null);
    }

    public static final class a extends Lambda implements Function0<CoroutineScope> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineScope invoke() {
            return CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion().plus(new CoroutineName("bar_view_thread")));
        }

        public a() {
            super(0);
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StoryGroupImpressionManager.kt", FlutterError = "com.appsamurai.storyly.analytics.StoryGroupImpressionManager$trackRenderedStoryGroups$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<i0> b;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return e.this.new b(this.b, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            Function0<Boolean> function0 = e.this.c;
            if (function0 == null || !Intrinsics.areEqual(function0.invoke(), Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            List<i0> list = this.b;
            e eVar = e.this;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!eVar.b.contains(((i0) obj2).a)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                f fVar = e.this.a;
                com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.Q;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "sg_ids", new a(arrayList));
                Unit unit = Unit.INSTANCE;
                fVar.b(aVar, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
                Set<String> set = e.this.b;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((i0) it.next()).a);
                }
                set.addAll(arrayList2);
            }
            return Unit.INSTANCE;
        }

        public static final class a extends Lambda implements Function1<JsonArrayBuilder, Unit> {
            public final /* synthetic */ List<i0> a;

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
                JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
                Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
                List<i0> list = this.a;
                Intrinsics.checkNotNullParameter(list, "");
                JsonArrayBuilder jsonArrayBuilder3 = new JsonArrayBuilder();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Integer intOrNull = StringsKt.toIntOrNull(((i0) it.next()).a);
                    if (intOrNull != null) {
                        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonArrayBuilder3, intOrNull);
                    }
                }
                for (JsonElement jsonElement : new JsonArray(jsonArrayBuilder3.IsEnabledMessage)) {
                    Intrinsics.checkNotNullParameter(jsonElement, "");
                    jsonArrayBuilder2.IsEnabledMessage.add(jsonElement);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<i0> list) {
                super(1);
                this.a = list;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(this.b, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<i0> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = list;
        }
    }
}
