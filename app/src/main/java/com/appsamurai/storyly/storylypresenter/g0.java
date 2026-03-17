package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends Lambda implements Function1<JsonArrayBuilder, Unit> {
    public final /* synthetic */ STRProductItem a;
    public final /* synthetic */ m b;
    public final /* synthetic */ int c;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
        JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
        Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
        STRProductItem sTRProductItem = this.a;
        m mVar = this.b;
        int i = this.c;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        sTRProductItem.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : mVar.b.getLanguage(), (24 & 4) != 0 ? null : mVar.b.getCountry(), (24 & 8) != 0 ? null : Integer.valueOf(i), (24 & 16) != 0 ? null : null);
        Unit unit = Unit.INSTANCE;
        JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter(jsonObject, "");
        jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(STRProductItem sTRProductItem, m mVar, int i) {
        super(1);
        this.a = sTRProductItem;
        this.b = mVar;
        this.c = i;
    }
}
