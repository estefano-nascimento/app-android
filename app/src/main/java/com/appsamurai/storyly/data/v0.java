package com.appsamurai.storyly.data;

import com.appsamurai.storyly.R;
import com.appsamurai.storyly.data.e;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: loaded from: classes2.dex */
@Serializable(FlutterError = a.class)
public final class v0 {
    public static final a D = new a();
    public static final SerialDescriptor E = SerialDescriptorsKt.ColorUtils("StorylyProductLayer", PrimitiveKind.STRING.INSTANCE);
    public final String A;
    public final String B;
    public final String C;
    public final Map<p, List<STRProductItem>> a;
    public final e b;
    public final String c;
    public final f d;
    public final f e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final int l;
    public final String m;
    public final String n;

    /* JADX INFO: renamed from: o */
    public final String f54o;
    public final String p;
    public final boolean q;
    public final f r;
    public final f s;
    public final boolean t;
    public final String u;
    public final f v;
    public final f w;

    /* JADX INFO: renamed from: x */
    public final String f55x;
    public final String y;
    public final Boolean z;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<v0> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            u uVar;
            Map<p, List<STRProductItem>> map;
            e eVar;
            String strColorUtils;
            f fVar;
            f fVar2;
            String strColorUtils2;
            String strColorUtils3;
            String strColorUtils4;
            String strColorUtils5;
            String strColorUtils6;
            f fVar3;
            f fVar4;
            f fVar5;
            f fVar6;
            String strColorUtils7;
            String strColorUtils8;
            String strColorUtils9;
            String strColorUtils10;
            String strColorUtils11;
            JsonPrimitive jsonPrimitiveC;
            JsonPrimitive jsonPrimitiveC2;
            JsonPrimitive jsonPrimitiveC3;
            JsonPrimitive jsonPrimitiveC4;
            Boolean boolFlutterError;
            JsonPrimitive jsonPrimitiveC5;
            JsonPrimitive jsonPrimitiveC6;
            JsonPrimitive jsonPrimitiveC7;
            JsonPrimitive jsonPrimitiveC8;
            JsonPrimitive jsonPrimitiveC9;
            String strColorUtils12;
            JsonPrimitive jsonPrimitiveC10;
            Boolean boolFlutterError2;
            JsonPrimitive jsonPrimitiveC11;
            JsonPrimitive jsonPrimitiveC12;
            JsonPrimitive jsonPrimitiveC13;
            Boolean boolFlutterError3;
            JsonPrimitive jsonPrimitiveC14;
            JsonPrimitive jsonPrimitiveC15;
            JsonPrimitive jsonPrimitiveC16;
            JsonPrimitive jsonPrimitiveC17;
            JsonPrimitive jsonPrimitiveC18;
            Integer numToggleMessageCompanion;
            JsonPrimitive jsonPrimitiveC19;
            Boolean boolFlutterError4;
            JsonPrimitive jsonPrimitiveC20;
            Boolean boolFlutterError5;
            JsonPrimitive jsonPrimitiveC21;
            Boolean boolFlutterError6;
            JsonPrimitive jsonPrimitiveC22;
            Boolean boolFlutterError7;
            JsonPrimitive jsonPrimitiveC23;
            JsonPrimitive jsonPrimitiveC24;
            Boolean boolFlutterError8;
            JsonPrimitive jsonPrimitiveC25;
            JsonPrimitive jsonPrimitiveC26;
            JsonPrimitive jsonPrimitiveC27;
            JsonPrimitive jsonPrimitiveC28;
            JsonArray jsonArrayA;
            Intrinsics.checkNotNullParameter(decoder, "");
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("StorylyProductLayer Deserialize Exception: No JsonDecoder found");
            }
            JsonObject jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB == null) {
                throw new Exception("StorylyProductLayer Deserialize Exception: No jsonObject found");
            }
            JsonElement jsonElement = (JsonElement) jsonObjectB.get("products");
            if (jsonElement == null || (jsonArrayA = com.appsamurai.storyly.util.serialization.a.a(jsonElement)) == null) {
                uVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec2 = ((JsonDecoder) decoder).getFlutterError();
                u.a aVar = u.b;
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(jsonArrayA, "");
                uVar = (u) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec2, jsonArrayA, aVar);
            }
            if (uVar == null || (map = uVar.a) == null || map.isEmpty()) {
                return null;
            }
            JsonElement jsonElement2 = (JsonElement) jsonObjectB.get("cta_t");
            if (jsonElement2 == null || (jsonPrimitiveC28 = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) == null) {
                eVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec22 = ((JsonDecoder) decoder).getFlutterError();
                e.a aVar2 = e.b;
                Intrinsics.checkNotNullParameter(aVar2, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC28, "");
                eVar = (e) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec22, jsonPrimitiveC28, aVar2);
            }
            if (eVar == null) {
                eVar = e.Sheet;
            }
            e eVar2 = eVar;
            JsonElement jsonElement3 = (JsonElement) jsonObjectB.get("p_b_text");
            if (jsonElement3 == null || (jsonPrimitiveC27 = com.appsamurai.storyly.util.serialization.a.c(jsonElement3)) == null || (strColorUtils = JsonElementKt.ColorUtils(jsonPrimitiveC27)) == null) {
                strColorUtils = "Add to Cart";
            }
            String str = strColorUtils;
            JsonElement jsonElement4 = (JsonElement) jsonObjectB.get("p_b_bg_color");
            if (jsonElement4 == null || (jsonPrimitiveC26 = com.appsamurai.storyly.util.serialization.a.c(jsonElement4)) == null) {
                fVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec23 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar3 = f.b;
                Intrinsics.checkNotNullParameter(aVar3, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC26, "");
                fVar = (f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec23, jsonPrimitiveC26, aVar3);
            }
            if (fVar == null) {
                fVar = new f(-16777216);
            }
            f fVar7 = fVar;
            JsonElement jsonElement5 = (JsonElement) jsonObjectB.get("p_b_text_color");
            if (jsonElement5 == null || (jsonPrimitiveC25 = com.appsamurai.storyly.util.serialization.a.c(jsonElement5)) == null) {
                fVar2 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec24 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar4 = f.b;
                Intrinsics.checkNotNullParameter(aVar4, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC25, "");
                fVar2 = (f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec24, jsonPrimitiveC25, aVar4);
            }
            if (fVar2 == null) {
                fVar2 = new f(-1);
            }
            f fVar8 = fVar2;
            JsonElement jsonElement6 = (JsonElement) jsonObjectB.get("p_b_icon_v");
            boolean zBooleanValue = (jsonElement6 == null || (jsonPrimitiveC24 = com.appsamurai.storyly.util.serialization.a.c(jsonElement6)) == null || (boolFlutterError8 = JsonElementKt.FlutterError(jsonPrimitiveC24)) == null) ? true : boolFlutterError8.booleanValue();
            JsonElement jsonElement7 = (JsonElement) jsonObjectB.get("p_b_icon");
            if (jsonElement7 == null || (jsonPrimitiveC23 = com.appsamurai.storyly.util.serialization.a.c(jsonElement7)) == null || (strColorUtils2 = JsonElementKt.ColorUtils(jsonPrimitiveC23)) == null) {
                strColorUtils2 = "bag";
            }
            JsonElement jsonElement8 = (JsonElement) jsonObjectB.get("p_q_v");
            boolean zBooleanValue2 = (jsonElement8 == null || (jsonPrimitiveC22 = com.appsamurai.storyly.util.serialization.a.c(jsonElement8)) == null || (boolFlutterError7 = JsonElementKt.FlutterError(jsonPrimitiveC22)) == null) ? true : boolFlutterError7.booleanValue();
            JsonElement jsonElement9 = (JsonElement) jsonObjectB.get("p_d_v");
            boolean zBooleanValue3 = (jsonElement9 == null || (jsonPrimitiveC21 = com.appsamurai.storyly.util.serialization.a.c(jsonElement9)) == null || (boolFlutterError6 = JsonElementKt.FlutterError(jsonPrimitiveC21)) == null) ? true : boolFlutterError6.booleanValue();
            JsonElement jsonElement10 = (JsonElement) jsonObjectB.get("p_sp_v");
            boolean zBooleanValue4 = (jsonElement10 == null || (jsonPrimitiveC20 = com.appsamurai.storyly.util.serialization.a.c(jsonElement10)) == null || (boolFlutterError5 = JsonElementKt.FlutterError(jsonPrimitiveC20)) == null) ? true : boolFlutterError5.booleanValue();
            JsonElement jsonElement11 = (JsonElement) jsonObjectB.get("p_p_v");
            boolean zBooleanValue5 = (jsonElement11 == null || (jsonPrimitiveC19 = com.appsamurai.storyly.util.serialization.a.c(jsonElement11)) == null || (boolFlutterError4 = JsonElementKt.FlutterError(jsonPrimitiveC19)) == null) ? true : boolFlutterError4.booleanValue();
            JsonElement jsonElement12 = (JsonElement) jsonObjectB.get("max_v");
            int iIntValue = (jsonElement12 == null || (jsonPrimitiveC18 = com.appsamurai.storyly.util.serialization.a.c(jsonElement12)) == null || (numToggleMessageCompanion = JsonElementKt.ToggleMessageCompanion(jsonPrimitiveC18)) == null) ? 4 : numToggleMessageCompanion.intValue();
            JsonElement jsonElement13 = (JsonElement) jsonObjectB.get("p_d_title");
            if (jsonElement13 == null || (jsonPrimitiveC17 = com.appsamurai.storyly.util.serialization.a.c(jsonElement13)) == null || (strColorUtils3 = JsonElementKt.ColorUtils(jsonPrimitiveC17)) == null) {
                strColorUtils3 = "description";
            }
            String str2 = strColorUtils3;
            JsonElement jsonElement14 = (JsonElement) jsonObjectB.get("s_b_cart_text");
            if (jsonElement14 == null || (jsonPrimitiveC16 = com.appsamurai.storyly.util.serialization.a.c(jsonElement14)) == null || (strColorUtils4 = JsonElementKt.ColorUtils(jsonPrimitiveC16)) == null) {
                strColorUtils4 = "Go to Cart";
            }
            String str3 = strColorUtils4;
            JsonElement jsonElement15 = (JsonElement) jsonObjectB.get("s_b_back_text");
            if (jsonElement15 == null || (jsonPrimitiveC15 = com.appsamurai.storyly.util.serialization.a.c(jsonElement15)) == null || (strColorUtils5 = JsonElementKt.ColorUtils(jsonPrimitiveC15)) == null) {
                strColorUtils5 = "Continue with Stories";
            }
            String str4 = strColorUtils5;
            JsonElement jsonElement16 = (JsonElement) jsonObjectB.get("s_message");
            if (jsonElement16 == null || (jsonPrimitiveC14 = com.appsamurai.storyly.util.serialization.a.c(jsonElement16)) == null || (strColorUtils6 = JsonElementKt.ColorUtils(jsonPrimitiveC14)) == null) {
                strColorUtils6 = "Added to your Cart successfully";
            }
            String str5 = strColorUtils6;
            JsonElement jsonElement17 = (JsonElement) jsonObjectB.get("s_icon_v");
            boolean zBooleanValue6 = (jsonElement17 == null || (jsonPrimitiveC13 = com.appsamurai.storyly.util.serialization.a.c(jsonElement17)) == null || (boolFlutterError3 = JsonElementKt.FlutterError(jsonPrimitiveC13)) == null) ? true : boolFlutterError3.booleanValue();
            JsonElement jsonElement18 = (JsonElement) jsonObjectB.get("s_b_cart_bg_color");
            if (jsonElement18 == null || (jsonPrimitiveC12 = com.appsamurai.storyly.util.serialization.a.c(jsonElement18)) == null) {
                fVar3 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec25 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar5 = f.b;
                Intrinsics.checkNotNullParameter(aVar5, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC12, "");
                fVar3 = (f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec25, jsonPrimitiveC12, aVar5);
            }
            if (fVar3 == null) {
                fVar3 = new f(-16777216);
            }
            f fVar9 = fVar3;
            JsonElement jsonElement19 = (JsonElement) jsonObjectB.get("s_b_cart_text_color");
            if (jsonElement19 == null || (jsonPrimitiveC11 = com.appsamurai.storyly.util.serialization.a.c(jsonElement19)) == null) {
                fVar4 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec26 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar6 = f.b;
                Intrinsics.checkNotNullParameter(aVar6, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC11, "");
                fVar4 = (f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec26, jsonPrimitiveC11, aVar6);
            }
            if (fVar4 == null) {
                fVar4 = new f(-1);
            }
            f fVar10 = fVar4;
            JsonElement jsonElement20 = (JsonElement) jsonObjectB.get("s_b_cart_icon_v");
            boolean zBooleanValue7 = (jsonElement20 == null || (jsonPrimitiveC10 = com.appsamurai.storyly.util.serialization.a.c(jsonElement20)) == null || (boolFlutterError2 = JsonElementKt.FlutterError(jsonPrimitiveC10)) == null) ? true : boolFlutterError2.booleanValue();
            JsonElement jsonElement21 = (JsonElement) jsonObjectB.get("s_b_cart_icon");
            String str6 = (jsonElement21 == null || (jsonPrimitiveC9 = com.appsamurai.storyly.util.serialization.a.c(jsonElement21)) == null || (strColorUtils12 = JsonElementKt.ColorUtils(jsonPrimitiveC9)) == null) ? "bag" : strColorUtils12;
            JsonElement jsonElement22 = (JsonElement) jsonObjectB.get("s_b_back_text_color");
            if (jsonElement22 == null || (jsonPrimitiveC8 = com.appsamurai.storyly.util.serialization.a.c(jsonElement22)) == null) {
                fVar5 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec27 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar7 = f.b;
                Intrinsics.checkNotNullParameter(aVar7, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC8, "");
                fVar5 = (f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec27, jsonPrimitiveC8, aVar7);
            }
            if (fVar5 == null) {
                fVar5 = new f(-16777216);
            }
            f fVar11 = fVar5;
            JsonElement jsonElement23 = (JsonElement) jsonObjectB.get("s_b_back_bg_color");
            if (jsonElement23 == null || (jsonPrimitiveC7 = com.appsamurai.storyly.util.serialization.a.c(jsonElement23)) == null) {
                fVar6 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec28 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar8 = f.b;
                Intrinsics.checkNotNullParameter(aVar8, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC7, "");
                fVar6 = (f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec28, jsonPrimitiveC7, aVar8);
            }
            f fVar12 = fVar6 == null ? new f(-1) : fVar6;
            JsonElement jsonElement24 = (JsonElement) jsonObjectB.get("checkout_b_text");
            if (jsonElement24 == null || (jsonPrimitiveC6 = com.appsamurai.storyly.util.serialization.a.c(jsonElement24)) == null || (strColorUtils7 = JsonElementKt.ColorUtils(jsonPrimitiveC6)) == null) {
                strColorUtils7 = "Go to Checkout";
            }
            JsonElement jsonElement25 = (JsonElement) jsonObjectB.get("t_text");
            if (jsonElement25 == null || (jsonPrimitiveC5 = com.appsamurai.storyly.util.serialization.a.c(jsonElement25)) == null || (strColorUtils8 = JsonElementKt.ColorUtils(jsonPrimitiveC5)) == null) {
                strColorUtils8 = "Total";
            }
            String str7 = strColorUtils8;
            JsonElement jsonElement26 = (JsonElement) jsonObjectB.get("w_v");
            boolean zBooleanValue8 = (jsonElement26 == null || (jsonPrimitiveC4 = com.appsamurai.storyly.util.serialization.a.c(jsonElement26)) == null || (boolFlutterError = JsonElementKt.FlutterError(jsonPrimitiveC4)) == null) ? false : boolFlutterError.booleanValue();
            JsonElement jsonElement27 = (JsonElement) jsonObjectB.get("w_a_m");
            if (jsonElement27 == null || (jsonPrimitiveC3 = com.appsamurai.storyly.util.serialization.a.c(jsonElement27)) == null || (strColorUtils9 = JsonElementKt.ColorUtils(jsonPrimitiveC3)) == null) {
                strColorUtils9 = "Added to your wishlist successfully";
            }
            String str8 = strColorUtils9;
            JsonElement jsonElement28 = (JsonElement) jsonObjectB.get("w_r_m");
            if (jsonElement28 == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement28)) == null || (strColorUtils10 = JsonElementKt.ColorUtils(jsonPrimitiveC2)) == null) {
                strColorUtils10 = "Removed from your wishlist successfully";
            }
            String str9 = strColorUtils10;
            JsonElement jsonElement29 = (JsonElement) jsonObjectB.get("w_i");
            if (jsonElement29 == null || (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement29)) == null || (strColorUtils11 = JsonElementKt.ColorUtils(jsonPrimitiveC)) == null) {
                strColorUtils11 = "heart";
            }
            return new v0(uVar.a, eVar2, str, fVar7, fVar8, zBooleanValue, strColorUtils2, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, iIntValue, str2, str3, str4, str5, zBooleanValue6, fVar9, fVar10, zBooleanValue7, str6, fVar11, fVar12, strColorUtils7, str7, Boolean.valueOf(zBooleanValue8), str9, str8, strColorUtils11);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getFlutterError() {
            return v0.E;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
        }
    }

    public v0(Map<p, List<STRProductItem>> map, e eVar, String str, f fVar, f fVar2, boolean z, String str2, boolean z2, boolean z3, boolean z4, boolean z5, int i, String str3, String str4, String str5, String str6, boolean z6, f fVar3, f fVar4, boolean z7, String str7, f fVar5, f fVar6, String str8, String str9, Boolean bool, String str10, String str11, String str12) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(eVar, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(fVar2, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(fVar3, "");
        Intrinsics.checkNotNullParameter(fVar4, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(fVar5, "");
        Intrinsics.checkNotNullParameter(fVar6, "");
        Intrinsics.checkNotNullParameter(str8, "");
        Intrinsics.checkNotNullParameter(str9, "");
        this.a = map;
        this.b = eVar;
        this.c = str;
        this.d = fVar;
        this.e = fVar2;
        this.f = z;
        this.g = str2;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = i;
        this.m = str3;
        this.n = str4;
        this.f54o = str5;
        this.p = str6;
        this.q = z6;
        this.r = fVar3;
        this.s = fVar4;
        this.t = z7;
        this.u = str7;
        this.v = fVar5;
        this.w = fVar6;
        this.f55x = str8;
        this.y = str9;
        this.z = bool;
        this.A = str10;
        this.B = str11;
        this.C = str12;
    }

    public final void a(Map<String, ? extends List<STRProductItem>> map, List<String> list) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(list, "");
        for (p pVar : this.a.keySet()) {
            List<STRProductItem> list2 = map.get(pVar.c);
            List<STRProductItem> mutableList = list2 == null ? null : CollectionsKt.toMutableList((Collection) list2);
            if (mutableList != null) {
                for (STRProductItem sTRProductItem : mutableList) {
                    sTRProductItem.setWishlist(Boolean.valueOf(list.contains(sTRProductItem.getProductId())));
                }
                Iterator<STRProductItem> it = mutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (Intrinsics.areEqual(it.next().getProductId(), pVar.b)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    mutableList.add(0, mutableList.remove(i));
                }
                this.a.put(pVar, mutableList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [int] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        int iHashCode3 = this.c.hashCode();
        int i = this.d.a;
        int i2 = this.e.a;
        boolean z = this.f;
        ?? r6 = z;
        if (z) {
            r6 = 1;
        }
        int iHashCode4 = this.g.hashCode();
        boolean z2 = this.h;
        ?? r9 = z2;
        if (z2) {
            r9 = 1;
        }
        boolean z3 = this.i;
        ?? r10 = z3;
        if (z3) {
            r10 = 1;
        }
        boolean z4 = this.j;
        ?? r11 = z4;
        if (z4) {
            r11 = 1;
        }
        boolean z5 = this.k;
        ?? r12 = z5;
        if (z5) {
            r12 = 1;
        }
        int i3 = this.l;
        int iHashCode5 = this.m.hashCode();
        int iHashCode6 = this.n.hashCode();
        int iHashCode7 = this.f54o.hashCode();
        int iHashCode8 = this.p.hashCode();
        boolean z6 = this.q;
        ?? r19 = z6 ? 1 : z6;
        int i4 = this.r.a;
        int i5 = this.s.a;
        boolean z7 = this.t;
        ?? r16 = !z7 ? z7 : 1;
        int iHashCode9 = this.u.hashCode();
        int i6 = this.v.a;
        int i7 = this.w.a;
        int iHashCode10 = this.f55x.hashCode();
        int iHashCode11 = this.y.hashCode();
        Boolean bool = this.z;
        int iHashCode12 = bool == null ? 0 : bool.hashCode();
        String str = this.A;
        int iHashCode13 = str == null ? 0 : str.hashCode();
        String str2 = this.B;
        int iHashCode14 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.C;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + i2) * 31) + r6) * 31) + iHashCode4) * 31) + r9) * 31) + r10) * 31) + r11) * 31) + r12) * 31) + i3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + r19) * 31) + i4) * 31) + i5) * 31) + r16) * 31) + iHashCode9) * 31) + i6) * 31) + i7) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    public final h1 c() {
        String str = this.C;
        return Intrinsics.areEqual(str, "bookmark") ? new h1(R.drawable.st_wishlist_bookmark, R.drawable.st_wishlist_bookmark_filled) : Intrinsics.areEqual(str, "star") ? new h1(R.drawable.st_wishlist_star, R.drawable.st_wishlist_star_filled) : new h1(R.drawable.st_wishlist_heart, R.drawable.st_wishlist_heart_filled);
    }

    public final List<List<STRProductItem>> b() {
        Map<p, List<STRProductItem>> map = this.a;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<p, List<STRProductItem>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            List<STRProductItem> value = it.next().getValue();
            if (value != null) {
                arrayList.add(value);
            }
        }
        List list = CollectionsKt.toList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((List) obj).isEmpty()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<STRProductItem> a() {
        Object next;
        Iterator<T> it = this.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((List) next).isEmpty()) {
                break;
            }
        }
        return (List) next;
    }

    public final int a(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return Intrinsics.areEqual(str, "cart") ? R.drawable.st_product_icon_shopping_cart : Intrinsics.areEqual(str, "purse") ? R.drawable.st_product_icon_purse_icon : R.drawable.st_product_icon_shopping_bag;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyProductLayerItem(products=");
        sb.append(this.a);
        sb.append(", ctaType=");
        sb.append(this.b);
        sb.append(", bottomSheetPurchaseButtonText=");
        sb.append(this.c);
        sb.append(", bottomSheetPurchaseButtonBgColor=");
        sb.append(this.d);
        sb.append(", bottomSheetPurchaseButtonTextColor=");
        sb.append(this.e);
        sb.append(", isBottomSheetPurchaseButtonIconVisible=");
        sb.append(this.f);
        sb.append(", bottomSheetPurchaseButtonIcon=");
        sb.append(this.g);
        sb.append(", isBottomSheetQuantityVisible=");
        sb.append(this.h);
        sb.append(", isBottomSheetDescriptionVisible=");
        sb.append(this.i);
        sb.append(", isBottomSheetSalesPriceVisible=");
        sb.append(this.j);
        sb.append(", isBottomSheetPriceVisible=");
        sb.append(this.k);
        sb.append(", bottomSheetMaxVariantCount=");
        sb.append(this.l);
        sb.append(", bottomSheetDescriptionTitle=");
        sb.append(this.m);
        sb.append(", successButtonCartText=");
        sb.append(this.n);
        sb.append(", successButtonBackText=");
        sb.append(this.f54o);
        sb.append(", successMessage=");
        sb.append(this.p);
        sb.append(", isSuccessIconVisible=");
        sb.append(this.q);
        sb.append(", successCartButtonBgColor=");
        sb.append(this.r);
        sb.append(", successCartButtonTextColor=");
        sb.append(this.s);
        sb.append(", isSuccessCartButtonIconVisible=");
        sb.append(this.t);
        sb.append(", successCartButtonIcon=");
        sb.append(this.u);
        sb.append(", successBackButtonTextColor=");
        sb.append(this.v);
        sb.append(", successBackButtonBgColor=");
        sb.append(this.w);
        sb.append(", checkoutButtonText=");
        sb.append(this.f55x);
        sb.append(", totalText=");
        sb.append(this.y);
        sb.append(", isWishlistIconVisible=");
        sb.append(this.z);
        sb.append(", wishlistRemovedMessage=");
        sb.append((Object) this.A);
        sb.append(", wishlistAddedMessage=");
        sb.append((Object) this.B);
        sb.append(", wishlistIcon=");
        sb.append((Object) this.C);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.areEqual(this.a, v0Var.a) && this.b == v0Var.b && Intrinsics.areEqual(this.c, v0Var.c) && Intrinsics.areEqual(this.d, v0Var.d) && Intrinsics.areEqual(this.e, v0Var.e) && this.f == v0Var.f && Intrinsics.areEqual(this.g, v0Var.g) && this.h == v0Var.h && this.i == v0Var.i && this.j == v0Var.j && this.k == v0Var.k && this.l == v0Var.l && Intrinsics.areEqual(this.m, v0Var.m) && Intrinsics.areEqual(this.n, v0Var.n) && Intrinsics.areEqual(this.f54o, v0Var.f54o) && Intrinsics.areEqual(this.p, v0Var.p) && this.q == v0Var.q && Intrinsics.areEqual(this.r, v0Var.r) && Intrinsics.areEqual(this.s, v0Var.s) && this.t == v0Var.t && Intrinsics.areEqual(this.u, v0Var.u) && Intrinsics.areEqual(this.v, v0Var.v) && Intrinsics.areEqual(this.w, v0Var.w) && Intrinsics.areEqual(this.f55x, v0Var.f55x) && Intrinsics.areEqual(this.y, v0Var.y) && Intrinsics.areEqual(this.z, v0Var.z) && Intrinsics.areEqual(this.A, v0Var.A) && Intrinsics.areEqual(this.B, v0Var.B) && Intrinsics.areEqual(this.C, v0Var.C);
    }
}
