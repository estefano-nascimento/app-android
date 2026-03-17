package com.appsamurai.storyly.data.managers.processing;

import com.google.firebase.messaging.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        String str2 = str;
        g gVar = this.a;
        KProperty<Object>[] kPropertyArr = g.z;
        c cVar = gVar.e().b;
        if ((cVar == null ? null : cVar.b) == f.StorylyData) {
            com.appsamurai.storyly.analytics.f fVar = this.a.b;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.P;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("NetworkFailed:", str2));
            Unit unit = Unit.INSTANCE;
            fVar.b(aVar, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
        }
        this.a.a(str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g gVar) {
        super(1);
        this.a = gVar;
    }
}
