package com.appsamurai.storyly.data;

import android.graphics.Typeface;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.data.i;
import com.appsamurai.storyly.data.s;
import com.appsamurai.storyly.data.t;
import com.appsamurai.storyly.data.w;
import com.appsamurai.storyly.util.font.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public final class b1 {
    public static final a V = new a();
    public static final SerialDescriptor W = SerialDescriptorsKt.ColorUtils("StorylyStyle", PrimitiveKind.STRING.INSTANCE);
    public final List<Integer> A;
    public final List<Integer> B;
    public final Integer C;
    public final Integer D;
    public final Boolean E;
    public final s F;
    public final Integer G;
    public final Integer H;
    public final Float I;
    public final Float J;
    public final t K;
    public final Float L;
    public final t M;
    public final StoryGroupAnimation N;
    public final Integer O;
    public final Integer P;
    public final Boolean Q;
    public final Boolean R;
    public final Boolean S;
    public final Boolean T;
    public Typeface U;
    public final Float a;
    public final Float b;
    public final Float c;
    public final Float d;
    public final Integer e;
    public final StoryGroupListOrientation f;
    public final Float g;
    public final Float h;
    public final Integer i;
    public final Float j;
    public final Float k;
    public final Float l;
    public final Float m;
    public final i n;

    /* JADX INFO: renamed from: o */
    public final Float f38o;
    public final Float p;
    public final Integer q;
    public final Float r;
    public final Float s;
    public final Float t;
    public final Float u;
    public final Boolean v;
    public final com.appsamurai.storyly.util.font.g w;

    /* JADX INFO: renamed from: x */
    public final Float f39x;
    public final Integer y;
    public final w z;

    public static final class a implements KSerializer<b1> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            StoryGroupListOrientation storyGroupListOrientation;
            Integer numValueOf;
            i iVar;
            i iVar2;
            Integer numValueOf2;
            Integer num;
            com.appsamurai.storyly.util.font.g gVar;
            Float f;
            com.appsamurai.storyly.util.font.g gVar2;
            w wVar;
            w wVar2;
            Float f2;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Integer numValueOf3;
            Integer num2;
            Integer numValueOf4;
            Integer num3;
            s sVar;
            s sVar2;
            Integer numValueOf5;
            Integer num4;
            Integer numValueOf6;
            Integer num5;
            t tVar;
            t tVar2;
            t tVar3;
            StoryGroupAnimation storyGroupAnimation;
            t tVar4;
            Integer numValueOf7;
            Integer numValueOf8;
            JsonPrimitive jsonPrimitiveC;
            JsonPrimitive jsonPrimitiveC2;
            JsonPrimitive jsonPrimitiveC3;
            JsonPrimitive jsonPrimitiveC4;
            JsonPrimitive jsonPrimitiveC5;
            JsonPrimitive jsonPrimitiveC6;
            JsonPrimitive jsonPrimitiveC7;
            Boolean boolFlutterError;
            JsonPrimitive jsonPrimitiveC8;
            JsonPrimitive jsonPrimitiveC9;
            JsonPrimitive jsonPrimitiveC10;
            JsonPrimitive jsonPrimitiveC11;
            JsonPrimitive jsonPrimitiveC12;
            JsonPrimitive jsonPrimitiveC13;
            JsonPrimitive jsonPrimitiveC14;
            JsonPrimitive jsonPrimitiveC15;
            JsonPrimitive jsonPrimitiveC16;
            JsonPrimitive jsonPrimitiveC17;
            JsonPrimitive jsonPrimitiveC18;
            JsonArray jsonArrayA;
            JsonArray jsonArrayA2;
            JsonPrimitive jsonPrimitiveC19;
            JsonPrimitive jsonPrimitiveC20;
            JsonPrimitive jsonPrimitiveC21;
            JsonObject jsonObjectB;
            JsonPrimitive jsonPrimitiveC22;
            JsonPrimitive jsonPrimitiveC23;
            JsonPrimitive jsonPrimitiveC24;
            JsonPrimitive jsonPrimitiveC25;
            JsonPrimitive jsonPrimitiveC26;
            JsonPrimitive jsonPrimitiveC27;
            JsonPrimitive jsonPrimitiveC28;
            JsonPrimitive jsonPrimitiveC29;
            JsonObject jsonObjectB2;
            JsonPrimitive jsonPrimitiveC30;
            JsonPrimitive jsonPrimitiveC31;
            JsonPrimitive jsonPrimitiveC32;
            JsonPrimitive jsonPrimitiveC33;
            JsonPrimitive jsonPrimitiveC34;
            JsonPrimitive jsonPrimitiveC35;
            JsonPrimitive jsonPrimitiveC36;
            JsonPrimitive jsonPrimitiveC37;
            JsonPrimitive jsonPrimitiveC38;
            JsonPrimitive jsonPrimitiveC39;
            JsonPrimitive jsonPrimitiveC40;
            JsonPrimitive jsonPrimitiveC41;
            JsonPrimitive jsonPrimitiveC42;
            Intrinsics.checkNotNullParameter(decoder, "");
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("StorylyStyle Deserialize Exception: No JsonDecoder found");
            }
            JsonObject jsonObjectB3 = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB3 == null) {
                return null;
            }
            JsonElement jsonElement = (JsonElement) jsonObjectB3.get("d_w");
            Float fWakelockPlusApi = (jsonElement == null || (jsonPrimitiveC42 = com.appsamurai.storyly.util.serialization.a.c(jsonElement)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC42);
            JsonElement jsonElement2 = (JsonElement) jsonObjectB3.get("d_h");
            Float fWakelockPlusApi2 = (jsonElement2 == null || (jsonPrimitiveC41 = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC41);
            JsonElement jsonElement3 = (JsonElement) jsonObjectB3.get("p_w");
            Float fWakelockPlusApi3 = (jsonElement3 == null || (jsonPrimitiveC40 = com.appsamurai.storyly.util.serialization.a.c(jsonElement3)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC40);
            JsonElement jsonElement4 = (JsonElement) jsonObjectB3.get("p_h");
            Float fWakelockPlusApi4 = (jsonElement4 == null || (jsonPrimitiveC39 = com.appsamurai.storyly.util.serialization.a.c(jsonElement4)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC39);
            JsonElement jsonElement5 = (JsonElement) jsonObjectB3.get("b_s");
            Integer numToggleMessageCompanion = (jsonElement5 == null || (jsonPrimitiveC38 = com.appsamurai.storyly.util.serialization.a.c(jsonElement5)) == null) ? null : JsonElementKt.ToggleMessageCompanion(jsonPrimitiveC38);
            JsonElement jsonElement6 = (JsonElement) jsonObjectB3.get("b_o");
            if (jsonElement6 == null || (jsonPrimitiveC37 = com.appsamurai.storyly.util.serialization.a.c(jsonElement6)) == null) {
                storyGroupListOrientation = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec2 = ((JsonDecoder) decoder).getFlutterError();
                KSerializer<StoryGroupListOrientation> kSerializerSerializer = StoryGroupListOrientation.INSTANCE.serializer();
                Intrinsics.checkNotNullParameter(kSerializerSerializer, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC37, "");
                storyGroupListOrientation = (StoryGroupListOrientation) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec2, jsonPrimitiveC37, kSerializerSerializer);
            }
            JsonElement jsonElement7 = (JsonElement) jsonObjectB3.get("b_sg_h_space");
            Float fWakelockPlusApi5 = (jsonElement7 == null || (jsonPrimitiveC36 = com.appsamurai.storyly.util.serialization.a.c(jsonElement7)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC36);
            JsonElement jsonElement8 = (JsonElement) jsonObjectB3.get("b_sg_v_space");
            Float fWakelockPlusApi6 = (jsonElement8 == null || (jsonPrimitiveC35 = com.appsamurai.storyly.util.serialization.a.c(jsonElement8)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC35);
            JsonElement jsonElement9 = (JsonElement) jsonObjectB3.get("b_bg");
            if (jsonElement9 == null || (jsonPrimitiveC34 = com.appsamurai.storyly.util.serialization.a.c(jsonElement9)) == null) {
                numValueOf = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec22 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar = f.b;
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC34, "");
                numValueOf = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec22, jsonPrimitiveC34, aVar)).a);
            }
            JsonElement jsonElement10 = (JsonElement) jsonObjectB3.get("b_m_t");
            Float fWakelockPlusApi7 = (jsonElement10 == null || (jsonPrimitiveC33 = com.appsamurai.storyly.util.serialization.a.c(jsonElement10)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC33);
            JsonElement jsonElement11 = (JsonElement) jsonObjectB3.get("b_m_b");
            Float fWakelockPlusApi8 = (jsonElement11 == null || (jsonPrimitiveC32 = com.appsamurai.storyly.util.serialization.a.c(jsonElement11)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC32);
            JsonElement jsonElement12 = (JsonElement) jsonObjectB3.get("b_m_s");
            Float fWakelockPlusApi9 = (jsonElement12 == null || (jsonPrimitiveC31 = com.appsamurai.storyly.util.serialization.a.c(jsonElement12)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC31);
            JsonElement jsonElement13 = (JsonElement) jsonObjectB3.get("b_m_e");
            Float fWakelockPlusApi10 = (jsonElement13 == null || (jsonPrimitiveC30 = com.appsamurai.storyly.util.serialization.a.c(jsonElement13)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC30);
            JsonElement jsonElement14 = (JsonElement) jsonObjectB3.get("energized");
            if (jsonElement14 == null || (jsonObjectB2 = com.appsamurai.storyly.util.serialization.a.b(jsonElement14)) == null) {
                iVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec23 = ((JsonDecoder) decoder).getFlutterError();
                i.a aVar2 = i.f;
                Intrinsics.checkNotNullParameter(aVar2, "");
                Intrinsics.checkNotNullParameter(jsonObjectB2, "");
                iVar = (i) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec23, jsonObjectB2, aVar2);
            }
            JsonElement jsonElement15 = (JsonElement) jsonObjectB3.get("sg_c_w");
            Float fWakelockPlusApi11 = (jsonElement15 == null || (jsonPrimitiveC29 = com.appsamurai.storyly.util.serialization.a.c(jsonElement15)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC29);
            JsonElement jsonElement16 = (JsonElement) jsonObjectB3.get("sg_c_h");
            Float fWakelockPlusApi12 = (jsonElement16 == null || (jsonPrimitiveC28 = com.appsamurai.storyly.util.serialization.a.c(jsonElement16)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC28);
            JsonElement jsonElement17 = (JsonElement) jsonObjectB3.get("sg_c_bg");
            if (jsonElement17 == null || (jsonPrimitiveC27 = com.appsamurai.storyly.util.serialization.a.c(jsonElement17)) == null) {
                iVar2 = iVar;
                numValueOf2 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec24 = ((JsonDecoder) decoder).getFlutterError();
                iVar2 = iVar;
                f.a aVar3 = f.b;
                Intrinsics.checkNotNullParameter(aVar3, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC27, "");
                numValueOf2 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec24, jsonPrimitiveC27, aVar3)).a);
            }
            JsonElement jsonElement18 = (JsonElement) jsonObjectB3.get("sg_b_r");
            Float fWakelockPlusApi13 = (jsonElement18 == null || (jsonPrimitiveC26 = com.appsamurai.storyly.util.serialization.a.c(jsonElement18)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC26);
            JsonElement jsonElement19 = (JsonElement) jsonObjectB3.get("sg_b_t");
            Float fWakelockPlusApi14 = (jsonElement19 == null || (jsonPrimitiveC25 = com.appsamurai.storyly.util.serialization.a.c(jsonElement19)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC25);
            JsonElement jsonElement20 = (JsonElement) jsonObjectB3.get("sg_b_s");
            Float fWakelockPlusApi15 = (jsonElement20 == null || (jsonPrimitiveC24 = com.appsamurai.storyly.util.serialization.a.c(jsonElement20)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC24);
            JsonElement jsonElement21 = (JsonElement) jsonObjectB3.get("sg_t_space");
            Float fWakelockPlusApi16 = (jsonElement21 == null || (jsonPrimitiveC23 = com.appsamurai.storyly.util.serialization.a.c(jsonElement21)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC23);
            JsonElement jsonElement22 = (JsonElement) jsonObjectB3.get("sg_t_visible");
            Boolean boolFlutterError2 = (jsonElement22 == null || (jsonPrimitiveC22 = com.appsamurai.storyly.util.serialization.a.c(jsonElement22)) == null) ? null : JsonElementKt.FlutterError(jsonPrimitiveC22);
            JsonElement jsonElement23 = (JsonElement) jsonObjectB3.get("sg_t_f");
            if (jsonElement23 == null || (jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonElement23)) == null) {
                num = numValueOf2;
                gVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec25 = ((JsonDecoder) decoder).getFlutterError();
                num = numValueOf2;
                g.a aVar4 = g.a.a;
                Intrinsics.checkNotNullParameter(aVar4, "");
                Intrinsics.checkNotNullParameter(jsonObjectB, "");
                gVar = (com.appsamurai.storyly.util.font.g) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec25, jsonObjectB, aVar4);
            }
            if (gVar == null) {
                f = null;
                gVar = new com.appsamurai.storyly.util.font.g(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
            } else {
                f = null;
            }
            JsonElement jsonElement24 = (JsonElement) jsonObjectB3.get("sg_t_s");
            Float fWakelockPlusApi17 = (jsonElement24 == null || (jsonPrimitiveC21 = com.appsamurai.storyly.util.serialization.a.c(jsonElement24)) == null) ? f : JsonElementKt.WakelockPlusApi(jsonPrimitiveC21);
            JsonElement jsonElement25 = (JsonElement) jsonObjectB3.get("sg_t_lc");
            Integer numToggleMessageCompanion2 = (jsonElement25 == null || (jsonPrimitiveC20 = com.appsamurai.storyly.util.serialization.a.c(jsonElement25)) == null) ? f : JsonElementKt.ToggleMessageCompanion(jsonPrimitiveC20);
            JsonElement jsonElement26 = (JsonElement) jsonObjectB3.get("sg_t_a");
            if (jsonElement26 == null || (jsonPrimitiveC19 = com.appsamurai.storyly.util.serialization.a.c(jsonElement26)) == null) {
                gVar2 = gVar;
                wVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec26 = ((JsonDecoder) decoder).getFlutterError();
                gVar2 = gVar;
                w.a aVar5 = w.b;
                Intrinsics.checkNotNullParameter(aVar5, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC19, "");
                wVar = (w) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec26, jsonPrimitiveC19, aVar5);
            }
            JsonElement jsonElement27 = (JsonElement) jsonObjectB3.get("sg_border_unseen");
            if (jsonElement27 == null || (jsonArrayA2 = com.appsamurai.storyly.util.serialization.a.a(jsonElement27)) == null) {
                wVar2 = wVar;
                f2 = fWakelockPlusApi7;
                arrayList = null;
            } else {
                wVar2 = wVar;
                f2 = fWakelockPlusApi7;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArrayA2, 10));
                Iterator<JsonElement> it = jsonArrayA2.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    Json jsonWakelockPlusApiCompanioncodec27 = ((JsonDecoder) decoder).getFlutterError();
                    Iterator<JsonElement> it2 = it;
                    f.a aVar6 = f.b;
                    Intrinsics.checkNotNullParameter(aVar6, "");
                    Intrinsics.checkNotNullParameter(next, "");
                    arrayList.add(Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec27, next, aVar6)).a));
                    it = it2;
                }
            }
            JsonElement jsonElement28 = (JsonElement) jsonObjectB3.get("sg_border_seen");
            if (jsonElement28 == null || (jsonArrayA = com.appsamurai.storyly.util.serialization.a.a(jsonElement28)) == null) {
                arrayList2 = arrayList;
                arrayList3 = null;
            } else {
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArrayA, 10));
                Iterator<JsonElement> it3 = jsonArrayA.iterator();
                while (it3.hasNext()) {
                    JsonElement next2 = it3.next();
                    Iterator<JsonElement> it4 = it3;
                    Json jsonWakelockPlusApiCompanioncodec28 = ((JsonDecoder) decoder).getFlutterError();
                    ArrayList arrayList5 = arrayList;
                    f.a aVar7 = f.b;
                    Intrinsics.checkNotNullParameter(aVar7, "");
                    Intrinsics.checkNotNullParameter(next2, "");
                    arrayList4.add(Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec28, next2, aVar7)).a));
                    arrayList = arrayList5;
                    it3 = it4;
                }
                arrayList2 = arrayList;
                arrayList3 = arrayList4;
            }
            JsonElement jsonElement29 = (JsonElement) jsonObjectB3.get("sg_text_unseen");
            if (jsonElement29 == null || (jsonPrimitiveC18 = com.appsamurai.storyly.util.serialization.a.c(jsonElement29)) == null) {
                numValueOf3 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec29 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar8 = f.b;
                Intrinsics.checkNotNullParameter(aVar8, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC18, "");
                numValueOf3 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec29, jsonPrimitiveC18, aVar8)).a);
            }
            JsonElement jsonElement30 = (JsonElement) jsonObjectB3.get("sg_text_seen");
            if (jsonElement30 == null || (jsonPrimitiveC17 = com.appsamurai.storyly.util.serialization.a.c(jsonElement30)) == null) {
                num2 = numValueOf3;
                numValueOf4 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec210 = ((JsonDecoder) decoder).getFlutterError();
                num2 = numValueOf3;
                f.a aVar9 = f.b;
                Intrinsics.checkNotNullParameter(aVar9, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC17, "");
                numValueOf4 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec210, jsonPrimitiveC17, aVar9)).a);
            }
            JsonElement jsonElement31 = (JsonElement) jsonObjectB3.get("pin_visible");
            Boolean boolFlutterError3 = (jsonElement31 == null || (jsonPrimitiveC16 = com.appsamurai.storyly.util.serialization.a.c(jsonElement31)) == null) ? null : JsonElementKt.FlutterError(jsonPrimitiveC16);
            JsonElement jsonElement32 = (JsonElement) jsonObjectB3.get("pin_i");
            if (jsonElement32 == null || (jsonPrimitiveC15 = com.appsamurai.storyly.util.serialization.a.c(jsonElement32)) == null) {
                num3 = numValueOf4;
                sVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec211 = ((JsonDecoder) decoder).getFlutterError();
                num3 = numValueOf4;
                s.a aVar10 = s.b;
                Intrinsics.checkNotNullParameter(aVar10, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC15, "");
                sVar = (s) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec211, jsonPrimitiveC15, aVar10);
            }
            JsonElement jsonElement33 = (JsonElement) jsonObjectB3.get("pin_bg");
            if (jsonElement33 == null || (jsonPrimitiveC14 = com.appsamurai.storyly.util.serialization.a.c(jsonElement33)) == null) {
                sVar2 = sVar;
                numValueOf5 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec212 = ((JsonDecoder) decoder).getFlutterError();
                sVar2 = sVar;
                f.a aVar11 = f.b;
                Intrinsics.checkNotNullParameter(aVar11, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC14, "");
                numValueOf5 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec212, jsonPrimitiveC14, aVar11)).a);
            }
            JsonElement jsonElement34 = (JsonElement) jsonObjectB3.get("pin_i_c");
            if (jsonElement34 == null || (jsonPrimitiveC13 = com.appsamurai.storyly.util.serialization.a.c(jsonElement34)) == null) {
                num4 = numValueOf5;
                numValueOf6 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec213 = ((JsonDecoder) decoder).getFlutterError();
                num4 = numValueOf5;
                f.a aVar12 = f.b;
                Intrinsics.checkNotNullParameter(aVar12, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC13, "");
                numValueOf6 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec213, jsonPrimitiveC13, aVar12)).a);
            }
            JsonElement jsonElement35 = (JsonElement) jsonObjectB3.get("pin_s");
            Float fWakelockPlusApi18 = (jsonElement35 == null || (jsonPrimitiveC12 = com.appsamurai.storyly.util.serialization.a.c(jsonElement35)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC12);
            JsonElement jsonElement36 = (JsonElement) jsonObjectB3.get("pin_r");
            Float fWakelockPlusApi19 = (jsonElement36 == null || (jsonPrimitiveC11 = com.appsamurai.storyly.util.serialization.a.c(jsonElement36)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC11);
            JsonElement jsonElement37 = (JsonElement) jsonObjectB3.get("pin_p");
            if (jsonElement37 == null || (jsonPrimitiveC10 = com.appsamurai.storyly.util.serialization.a.c(jsonElement37)) == null) {
                num5 = numValueOf6;
                tVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec214 = ((JsonDecoder) decoder).getFlutterError();
                num5 = numValueOf6;
                t.a aVar13 = t.b;
                Intrinsics.checkNotNullParameter(aVar13, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC10, "");
                tVar = (t) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec214, jsonPrimitiveC10, aVar13);
            }
            JsonElement jsonElement38 = (JsonElement) jsonObjectB3.get("badge_t_s");
            Float fWakelockPlusApi20 = (jsonElement38 == null || (jsonPrimitiveC9 = com.appsamurai.storyly.util.serialization.a.c(jsonElement38)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC9);
            JsonElement jsonElement39 = (JsonElement) jsonObjectB3.get("badge_p");
            if (jsonElement39 == null || (jsonPrimitiveC8 = com.appsamurai.storyly.util.serialization.a.c(jsonElement39)) == null) {
                tVar2 = tVar;
                tVar3 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec215 = ((JsonDecoder) decoder).getFlutterError();
                tVar2 = tVar;
                t.a aVar14 = t.b;
                Intrinsics.checkNotNullParameter(aVar14, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC8, "");
                tVar3 = (t) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec215, jsonPrimitiveC8, aVar14);
            }
            JsonElement jsonElement40 = (JsonElement) jsonObjectB3.get("animation");
            if (jsonElement40 == null || (jsonPrimitiveC7 = com.appsamurai.storyly.util.serialization.a.c(jsonElement40)) == null || (boolFlutterError = JsonElementKt.FlutterError(jsonPrimitiveC7)) == null) {
                storyGroupAnimation = null;
            } else {
                storyGroupAnimation = boolFlutterError.booleanValue() ? StoryGroupAnimation.BorderRotation : StoryGroupAnimation.Disabled;
            }
            JsonElement jsonElement41 = (JsonElement) jsonObjectB3.get("progress_bg");
            if (jsonElement41 == null || (jsonPrimitiveC6 = com.appsamurai.storyly.util.serialization.a.c(jsonElement41)) == null) {
                tVar4 = tVar3;
                numValueOf7 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec216 = ((JsonDecoder) decoder).getFlutterError();
                tVar4 = tVar3;
                f.a aVar15 = f.b;
                Intrinsics.checkNotNullParameter(aVar15, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC6, "");
                numValueOf7 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec216, jsonPrimitiveC6, aVar15)).a);
            }
            JsonElement jsonElement42 = (JsonElement) jsonObjectB3.get("progress_fill");
            if (jsonElement42 == null || (jsonPrimitiveC5 = com.appsamurai.storyly.util.serialization.a.c(jsonElement42)) == null) {
                numValueOf8 = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec217 = ((JsonDecoder) decoder).getFlutterError();
                f.a aVar16 = f.b;
                Intrinsics.checkNotNullParameter(aVar16, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC5, "");
                numValueOf8 = Integer.valueOf(((f) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec217, jsonPrimitiveC5, aVar16)).a);
            }
            JsonElement jsonElement43 = (JsonElement) jsonObjectB3.get("story_title_visible");
            Boolean boolFlutterError4 = (jsonElement43 == null || (jsonPrimitiveC4 = com.appsamurai.storyly.util.serialization.a.c(jsonElement43)) == null) ? null : JsonElementKt.FlutterError(jsonPrimitiveC4);
            JsonElement jsonElement44 = (JsonElement) jsonObjectB3.get("story_cover_visible");
            Boolean boolFlutterError5 = (jsonElement44 == null || (jsonPrimitiveC3 = com.appsamurai.storyly.util.serialization.a.c(jsonElement44)) == null) ? null : JsonElementKt.FlutterError(jsonPrimitiveC3);
            JsonElement jsonElement45 = (JsonElement) jsonObjectB3.get("story_close_visible");
            Boolean boolFlutterError6 = (jsonElement45 == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement45)) == null) ? null : JsonElementKt.FlutterError(jsonPrimitiveC2);
            JsonElement jsonElement46 = (JsonElement) jsonObjectB3.get("s_h_s_visible");
            return new b1(fWakelockPlusApi, fWakelockPlusApi2, fWakelockPlusApi3, fWakelockPlusApi4, numToggleMessageCompanion, storyGroupListOrientation, fWakelockPlusApi5, fWakelockPlusApi6, numValueOf, f2, fWakelockPlusApi8, fWakelockPlusApi9, fWakelockPlusApi10, iVar2, fWakelockPlusApi11, fWakelockPlusApi12, num, fWakelockPlusApi13, fWakelockPlusApi14, fWakelockPlusApi15, fWakelockPlusApi16, boolFlutterError2, gVar2, fWakelockPlusApi17, numToggleMessageCompanion2, wVar2, arrayList2, arrayList3, num2, num3, boolFlutterError3, sVar2, num4, num5, fWakelockPlusApi18, fWakelockPlusApi19, tVar2, fWakelockPlusApi20, tVar4, storyGroupAnimation, numValueOf7, numValueOf8, boolFlutterError4, boolFlutterError5, boolFlutterError6, (jsonElement46 == null || (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement46)) == null) ? null : JsonElementKt.FlutterError(jsonPrimitiveC));
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtilsCompanion() {
            return b1.W;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
        }
    }

    public b1(Float f, Float f2, Float f3, Float f4, Integer num, StoryGroupListOrientation storyGroupListOrientation, Float f5, Float f6, Integer num2, Float f7, Float f8, Float f9, Float f10, i iVar, Float f11, Float f12, Integer num3, Float f13, Float f14, Float f15, Float f16, Boolean bool, com.appsamurai.storyly.util.font.g gVar, Float f17, Integer num4, w wVar, List<Integer> list, List<Integer> list2, Integer num5, Integer num6, Boolean bool2, s sVar, Integer num7, Integer num8, Float f18, Float f19, t tVar, Float f20, t tVar2, StoryGroupAnimation storyGroupAnimation, Integer num9, Integer num10, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = num;
        this.f = storyGroupListOrientation;
        this.g = f5;
        this.h = f6;
        this.i = num2;
        this.j = f7;
        this.k = f8;
        this.l = f9;
        this.m = f10;
        this.n = iVar;
        this.f38o = f11;
        this.p = f12;
        this.q = num3;
        this.r = f13;
        this.s = f14;
        this.t = f15;
        this.u = f16;
        this.v = bool;
        this.w = gVar;
        this.f39x = f17;
        this.y = num4;
        this.z = wVar;
        this.A = list;
        this.B = list2;
        this.C = num5;
        this.D = num6;
        this.E = bool2;
        this.F = sVar;
        this.G = num7;
        this.H = num8;
        this.I = f18;
        this.J = f19;
        this.K = tVar;
        this.L = f20;
        this.M = tVar2;
        this.N = storyGroupAnimation;
        this.O = num9;
        this.P = num10;
        this.Q = bool3;
        this.R = bool4;
        this.S = bool5;
        this.T = bool6;
    }

    public /* synthetic */ b1(Float f, Float f2, Float f3, Float f4, Integer num, StoryGroupListOrientation storyGroupListOrientation, Float f5, Float f6, Integer num2, Float f7, Float f8, Float f9, Float f10, i iVar, Float f11, Float f12, Integer num3, Float f13, Float f14, Float f15, Float f16, Boolean bool, com.appsamurai.storyly.util.font.g gVar, Float f17, Integer num4, w wVar, List list, List list2, Integer num5, Integer num6, Boolean bool2, s sVar, Integer num7, Integer num8, Float f18, Float f19, t tVar, Float f20, t tVar2, StoryGroupAnimation storyGroupAnimation, Integer num9, Integer num10, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, int i, int i2) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyStyle(deviceWidth=");
        sb.append(this.a);
        sb.append(", deviceHeight=");
        sb.append(this.b);
        sb.append(", previewWidth=");
        sb.append(this.c);
        sb.append(", previewHeight=");
        sb.append(this.d);
        sb.append(", barSections=");
        sb.append(this.e);
        sb.append(", barOrientation=");
        sb.append(this.f);
        sb.append(", barCoverHorizontalSpace=");
        sb.append(this.g);
        sb.append(", barCoverVerticalSpace=");
        sb.append(this.h);
        sb.append(", barBackgroundColor=");
        sb.append(this.i);
        sb.append(", barMarginTop=");
        sb.append(this.j);
        sb.append(", barMarginBottom=");
        sb.append(this.k);
        sb.append(", barMarginStart=");
        sb.append(this.l);
        sb.append(", barMarginEnd=");
        sb.append(this.m);
        sb.append(", energizedStyle=");
        sb.append(this.n);
        sb.append(", coverWidth=");
        sb.append(this.f38o);
        sb.append(", coverHeight=");
        sb.append(this.p);
        sb.append(", coverBackgroundColor=");
        sb.append(this.q);
        sb.append(", borderRadius=");
        sb.append(this.r);
        sb.append(", borderWidth=");
        sb.append(this.s);
        sb.append(", borderSpace=");
        sb.append(this.t);
        sb.append(", coverTitleSpace=");
        sb.append(this.u);
        sb.append(", textVisible=");
        sb.append(this.v);
        sb.append(", fontData=");
        sb.append(this.w);
        sb.append(", fontSize=");
        sb.append(this.f39x);
        sb.append(", textLineCount=");
        sb.append(this.y);
        sb.append(", textAlignment=");
        sb.append(this.z);
        sb.append(", borderUnseenColors=");
        sb.append(this.A);
        sb.append(", borderSeenColors=");
        sb.append(this.B);
        sb.append(", textUnseenColor=");
        sb.append(this.C);
        sb.append(", textSeenColor=");
        sb.append(this.D);
        sb.append(", pinVisible=");
        sb.append(this.E);
        sb.append(", pinIcon=");
        sb.append(this.F);
        sb.append(", pinBackgroundColor=");
        sb.append(this.G);
        sb.append(", pinColor=");
        sb.append(this.H);
        sb.append(", pinSize=");
        sb.append(this.I);
        sb.append(", pinRadius=");
        sb.append(this.J);
        sb.append(", pinPosition=");
        sb.append(this.K);
        sb.append(", badgeTextSize=");
        sb.append(this.L);
        sb.append(", badgePosition=");
        sb.append(this.M);
        sb.append(", animation=");
        sb.append(this.N);
        sb.append(", progressBackgroundColor=");
        sb.append(this.O);
        sb.append(", progressFillColor=");
        sb.append(this.P);
        sb.append(", storyTitleIsVisible=");
        sb.append(this.Q);
        sb.append(", storyCoverIsVisible=");
        sb.append(this.R);
        sb.append(", storyCloseIsVisible=");
        sb.append(this.S);
        sb.append(", storyHeaderShadowVisible=");
        sb.append(this.T);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Float f = this.a;
        int iHashCode = f == null ? 0 : f.hashCode();
        Float f2 = this.b;
        int iHashCode2 = f2 == null ? 0 : f2.hashCode();
        Float f3 = this.c;
        int iHashCode3 = f3 == null ? 0 : f3.hashCode();
        Float f4 = this.d;
        int iHashCode4 = f4 == null ? 0 : f4.hashCode();
        Integer num = this.e;
        int iHashCode5 = num == null ? 0 : num.hashCode();
        StoryGroupListOrientation storyGroupListOrientation = this.f;
        int iHashCode6 = storyGroupListOrientation == null ? 0 : storyGroupListOrientation.hashCode();
        Float f5 = this.g;
        int iHashCode7 = f5 == null ? 0 : f5.hashCode();
        Float f6 = this.h;
        int iHashCode8 = f6 == null ? 0 : f6.hashCode();
        Integer num2 = this.i;
        int iHashCode9 = num2 == null ? 0 : num2.hashCode();
        Float f7 = this.j;
        int iHashCode10 = f7 == null ? 0 : f7.hashCode();
        Float f8 = this.k;
        int iHashCode11 = f8 == null ? 0 : f8.hashCode();
        Float f9 = this.l;
        int iHashCode12 = f9 == null ? 0 : f9.hashCode();
        Float f10 = this.m;
        int iHashCode13 = f10 == null ? 0 : f10.hashCode();
        i iVar = this.n;
        int iHashCode14 = iVar == null ? 0 : iVar.hashCode();
        Float f11 = this.f38o;
        int iHashCode15 = f11 == null ? 0 : f11.hashCode();
        Float f12 = this.p;
        int iHashCode16 = f12 == null ? 0 : f12.hashCode();
        Integer num3 = this.q;
        int iHashCode17 = num3 == null ? 0 : num3.hashCode();
        Float f13 = this.r;
        int iHashCode18 = f13 == null ? 0 : f13.hashCode();
        Float f14 = this.s;
        int iHashCode19 = f14 == null ? 0 : f14.hashCode();
        Float f15 = this.t;
        int iHashCode20 = f15 == null ? 0 : f15.hashCode();
        Float f16 = this.u;
        int iHashCode21 = f16 == null ? 0 : f16.hashCode();
        Boolean bool = this.v;
        int iHashCode22 = bool == null ? 0 : bool.hashCode();
        com.appsamurai.storyly.util.font.g gVar = this.w;
        int iHashCode23 = gVar == null ? 0 : gVar.hashCode();
        Float f17 = this.f39x;
        int iHashCode24 = f17 == null ? 0 : f17.hashCode();
        Integer num4 = this.y;
        int iHashCode25 = num4 == null ? 0 : num4.hashCode();
        w wVar = this.z;
        int iHashCode26 = wVar == null ? 0 : wVar.hashCode();
        List<Integer> list = this.A;
        int iHashCode27 = list == null ? 0 : list.hashCode();
        List<Integer> list2 = this.B;
        int iHashCode28 = list2 == null ? 0 : list2.hashCode();
        Integer num5 = this.C;
        int iHashCode29 = num5 == null ? 0 : num5.hashCode();
        Integer num6 = this.D;
        int iHashCode30 = num6 == null ? 0 : num6.hashCode();
        Boolean bool2 = this.E;
        int iHashCode31 = bool2 == null ? 0 : bool2.hashCode();
        s sVar = this.F;
        int iHashCode32 = sVar == null ? 0 : sVar.hashCode();
        Integer num7 = this.G;
        int iHashCode33 = num7 == null ? 0 : num7.hashCode();
        Integer num8 = this.H;
        int iHashCode34 = num8 == null ? 0 : num8.hashCode();
        Float f18 = this.I;
        int iHashCode35 = f18 == null ? 0 : f18.hashCode();
        Float f19 = this.J;
        int iHashCode36 = f19 == null ? 0 : f19.hashCode();
        t tVar = this.K;
        int iHashCode37 = tVar == null ? 0 : tVar.hashCode();
        Float f20 = this.L;
        int iHashCode38 = f20 == null ? 0 : f20.hashCode();
        t tVar2 = this.M;
        int iHashCode39 = tVar2 == null ? 0 : tVar2.hashCode();
        StoryGroupAnimation storyGroupAnimation = this.N;
        int iHashCode40 = storyGroupAnimation == null ? 0 : storyGroupAnimation.hashCode();
        Integer num9 = this.O;
        int iHashCode41 = num9 == null ? 0 : num9.hashCode();
        Integer num10 = this.P;
        int iHashCode42 = num10 == null ? 0 : num10.hashCode();
        Boolean bool3 = this.Q;
        int iHashCode43 = bool3 == null ? 0 : bool3.hashCode();
        Boolean bool4 = this.R;
        int iHashCode44 = bool4 == null ? 0 : bool4.hashCode();
        Boolean bool5 = this.S;
        int iHashCode45 = bool5 == null ? 0 : bool5.hashCode();
        Boolean bool6 = this.T;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + iHashCode27) * 31) + iHashCode28) * 31) + iHashCode29) * 31) + iHashCode30) * 31) + iHashCode31) * 31) + iHashCode32) * 31) + iHashCode33) * 31) + iHashCode34) * 31) + iHashCode35) * 31) + iHashCode36) * 31) + iHashCode37) * 31) + iHashCode38) * 31) + iHashCode39) * 31) + iHashCode40) * 31) + iHashCode41) * 31) + iHashCode42) * 31) + iHashCode43) * 31) + iHashCode44) * 31) + iHashCode45) * 31) + (bool6 != null ? bool6.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.areEqual((Object) this.a, (Object) b1Var.a) && Intrinsics.areEqual((Object) this.b, (Object) b1Var.b) && Intrinsics.areEqual((Object) this.c, (Object) b1Var.c) && Intrinsics.areEqual((Object) this.d, (Object) b1Var.d) && Intrinsics.areEqual(this.e, b1Var.e) && this.f == b1Var.f && Intrinsics.areEqual((Object) this.g, (Object) b1Var.g) && Intrinsics.areEqual((Object) this.h, (Object) b1Var.h) && Intrinsics.areEqual(this.i, b1Var.i) && Intrinsics.areEqual((Object) this.j, (Object) b1Var.j) && Intrinsics.areEqual((Object) this.k, (Object) b1Var.k) && Intrinsics.areEqual((Object) this.l, (Object) b1Var.l) && Intrinsics.areEqual((Object) this.m, (Object) b1Var.m) && Intrinsics.areEqual(this.n, b1Var.n) && Intrinsics.areEqual((Object) this.f38o, (Object) b1Var.f38o) && Intrinsics.areEqual((Object) this.p, (Object) b1Var.p) && Intrinsics.areEqual(this.q, b1Var.q) && Intrinsics.areEqual((Object) this.r, (Object) b1Var.r) && Intrinsics.areEqual((Object) this.s, (Object) b1Var.s) && Intrinsics.areEqual((Object) this.t, (Object) b1Var.t) && Intrinsics.areEqual((Object) this.u, (Object) b1Var.u) && Intrinsics.areEqual(this.v, b1Var.v) && Intrinsics.areEqual(this.w, b1Var.w) && Intrinsics.areEqual((Object) this.f39x, (Object) b1Var.f39x) && Intrinsics.areEqual(this.y, b1Var.y) && this.z == b1Var.z && Intrinsics.areEqual(this.A, b1Var.A) && Intrinsics.areEqual(this.B, b1Var.B) && Intrinsics.areEqual(this.C, b1Var.C) && Intrinsics.areEqual(this.D, b1Var.D) && Intrinsics.areEqual(this.E, b1Var.E) && this.F == b1Var.F && Intrinsics.areEqual(this.G, b1Var.G) && Intrinsics.areEqual(this.H, b1Var.H) && Intrinsics.areEqual((Object) this.I, (Object) b1Var.I) && Intrinsics.areEqual((Object) this.J, (Object) b1Var.J) && this.K == b1Var.K && Intrinsics.areEqual((Object) this.L, (Object) b1Var.L) && this.M == b1Var.M && this.N == b1Var.N && Intrinsics.areEqual(this.O, b1Var.O) && Intrinsics.areEqual(this.P, b1Var.P) && Intrinsics.areEqual(this.Q, b1Var.Q) && Intrinsics.areEqual(this.R, b1Var.R) && Intrinsics.areEqual(this.S, b1Var.S) && Intrinsics.areEqual(this.T, b1Var.T);
    }

    public final Boolean d() {
        return this.Q;
    }

    public final Boolean c() {
        return this.T;
    }

    public final Boolean b() {
        return this.R;
    }

    public final Boolean a() {
        return this.S;
    }

    public b1() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 16383);
    }
}
