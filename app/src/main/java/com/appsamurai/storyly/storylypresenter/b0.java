package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends Lambda implements Function1<JsonArrayBuilder, Unit> {
    public final /* synthetic */ STRCartItem a;
    public final /* synthetic */ m b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
        STRProductItem item;
        JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
        Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
        STRCartItem sTRCartItem = this.a;
        m mVar = this.b;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (sTRCartItem != null && (item = sTRCartItem.getItem()) != null) {
            item.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : mVar.b.getLanguage(), (24 & 4) != 0 ? null : mVar.b.getCountry(), (24 & 8) != 0 ? null : Integer.valueOf(sTRCartItem.getQuantity()), (24 & 16) != 0 ? null : null);
        }
        Unit unit = Unit.INSTANCE;
        JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullParameter(jsonObject, "");
        jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(STRCartItem sTRCartItem, m mVar) {
        super(1);
        this.a = sTRCartItem;
        this.b = mVar;
    }
}
