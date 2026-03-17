package com.appsamurai.storyly.data;

import android.graphics.Point;
import com.appsamurai.storyly.data.a1;
import com.appsamurai.storyly.data.b0;
import com.appsamurai.storyly.data.c0;
import com.appsamurai.storyly.data.c1;
import com.appsamurai.storyly.data.d;
import com.appsamurai.storyly.data.d0;
import com.appsamurai.storyly.data.d1;
import com.appsamurai.storyly.data.e0;
import com.appsamurai.storyly.data.f1;
import com.appsamurai.storyly.data.g0;
import com.appsamurai.storyly.data.k0;
import com.appsamurai.storyly.data.l0;
import com.appsamurai.storyly.data.s0;
import com.appsamurai.storyly.data.t0;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.data.w0;
import com.appsamurai.storyly.data.x0;
import com.appsamurai.storyly.data.y0;
import com.appsamurai.storyly.data.z0;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: loaded from: classes2.dex */
@Serializable(FlutterError = a.class)
public final class q0 {
    public static final a q = new a();
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final Float f;
    public final Float g;
    public final float h;
    public final String i;
    public final p0 j;
    public final v0 k;
    public final Long l;
    public final Long m;
    public final d n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f50o;
    public final Lazy p;

    public static final class b extends Lambda implements Function0<Point> {
        @Override // kotlin.jvm.functions.Function0
        public final Point invoke() {
            q0 q0Var = q0.this;
            Float f = q0Var.f;
            if (f != null && q0Var.g != null) {
                float fFloatValue = f.floatValue();
                q0 q0Var2 = q0.this;
                new Point((int) ((com.appsamurai.storyly.util.o.c().width() * (fFloatValue - (q0Var2.d / 2.0f))) / 100.0f), (int) ((com.appsamurai.storyly.util.o.c().height() * (q0Var2.g.floatValue() - (q0.this.e / 2.0f))) / 100.0f));
            }
            float fHeight = (com.appsamurai.storyly.util.o.c().height() * q0.this.e) / 100.0f;
            float fWidth = (com.appsamurai.storyly.util.o.c().width() * q0.this.d) / 100.0f;
            float fWidth2 = (com.appsamurai.storyly.util.o.c().width() * q0.this.b) / 100.0f;
            float fHeight2 = com.appsamurai.storyly.util.o.c().height();
            q0 q0Var3 = q0.this;
            float f2 = (fHeight2 * q0Var3.c) / 100.0f;
            float f3 = fWidth / 2.0f;
            float f4 = fHeight / 2.0f;
            double d = (((double) q0Var3.h) * 3.141592653589793d) / 180.0d;
            double d2 = (fWidth2 + f3) - fWidth2;
            double d3 = (f2 + f4) - f2;
            Pair pair = new Pair(Double.valueOf(((Math.cos(d) * d2) - (Math.sin(d) * d3)) + fWidth2), Double.valueOf((Math.sin(d) * d2) + (Math.cos(d) * d3) + ((double) f2)));
            return new Point((int) (((Number) pair.getFirst()).doubleValue() - ((double) f3)), (int) (((Number) pair.getSecond()).doubleValue() - ((double) f4)));
        }

        public b() {
            super(0);
        }
    }

    public q0(String str, float f, float f2, float f3, float f4, Float f5, Float f6, float f7, String str2, p0 p0Var, v0 v0Var, Long l, Long l2, d dVar, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(p0Var, "");
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = f7;
        this.i = str2;
        this.j = p0Var;
        this.k = v0Var;
        this.l = l;
        this.m = l2;
        this.n = dVar;
        this.f50o = str3;
        this.p = LazyKt.lazy(new b());
    }

    public final Point a() {
        return (Point) this.p.getValue();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<q0> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            JsonObject jsonObjectB;
            d dVar;
            p0 p0Var;
            JsonElement jsonElement;
            JsonPrimitive jsonPrimitiveC;
            Float fWakelockPlusApi;
            JsonElement jsonElement2;
            JsonPrimitive jsonPrimitiveC2;
            Float fWakelockPlusApi2;
            JsonPrimitive jsonPrimitiveC3;
            JsonObject jsonObjectB2;
            JsonPrimitive jsonPrimitiveC4;
            Float fWakelockPlusApi3;
            JsonPrimitive jsonPrimitiveC5;
            JsonPrimitive jsonPrimitiveC6;
            JsonPrimitive jsonPrimitiveC7;
            Float fWakelockPlusApi4;
            JsonPrimitive jsonPrimitiveC8;
            Float fWakelockPlusApi5;
            JsonPrimitive jsonPrimitiveC9;
            Float fWakelockPlusApi6;
            JsonPrimitive jsonPrimitiveC10;
            Float fWakelockPlusApi7;
            JsonPrimitive jsonPrimitiveC11;
            JsonPrimitive jsonPrimitiveC12;
            Intrinsics.checkNotNullParameter(decoder, "");
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder != null && (jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec())) != null) {
                JsonElement jsonElement3 = (JsonElement) jsonObjectB.get("type");
                String strColorUtils = (jsonElement3 == null || (jsonPrimitiveC12 = com.appsamurai.storyly.util.serialization.a.c(jsonElement3)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC12);
                String str = strColorUtils == null ? "image" : strColorUtils;
                JsonElement jsonElement4 = (JsonElement) jsonObjectB.get("uid");
                String strColorUtils2 = (jsonElement4 == null || (jsonPrimitiveC11 = com.appsamurai.storyly.util.serialization.a.c(jsonElement4)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC11);
                if (strColorUtils2 == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    Locale locale = Locale.ENGLISH;
                    Intrinsics.checkNotNullExpressionValue(locale, "");
                    strColorUtils2 = string.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(strColorUtils2, "");
                }
                String str2 = strColorUtils2;
                JsonElement jsonElement5 = (JsonElement) jsonObjectB.get("x");
                float fFloatValue = 0.0f;
                float fFloatValue2 = (jsonElement5 == null || (jsonPrimitiveC10 = com.appsamurai.storyly.util.serialization.a.c(jsonElement5)) == null || (fWakelockPlusApi7 = JsonElementKt.WakelockPlusApi(jsonPrimitiveC10)) == null) ? 0.0f : fWakelockPlusApi7.floatValue();
                JsonElement jsonElement6 = (JsonElement) jsonObjectB.get("y");
                float fFloatValue3 = (jsonElement6 == null || (jsonPrimitiveC9 = com.appsamurai.storyly.util.serialization.a.c(jsonElement6)) == null || (fWakelockPlusApi6 = JsonElementKt.WakelockPlusApi(jsonPrimitiveC9)) == null) ? 0.0f : fWakelockPlusApi6.floatValue();
                JsonElement jsonElement7 = (JsonElement) jsonObjectB.get("w");
                float fFloatValue4 = 100.0f;
                float fFloatValue5 = (jsonElement7 == null || (jsonPrimitiveC8 = com.appsamurai.storyly.util.serialization.a.c(jsonElement7)) == null || (fWakelockPlusApi5 = JsonElementKt.WakelockPlusApi(jsonPrimitiveC8)) == null) ? 100.0f : fWakelockPlusApi5.floatValue();
                JsonElement jsonElement8 = (JsonElement) jsonObjectB.get("h");
                if (jsonElement8 != null && (jsonPrimitiveC7 = com.appsamurai.storyly.util.serialization.a.c(jsonElement8)) != null && (fWakelockPlusApi4 = JsonElementKt.WakelockPlusApi(jsonPrimitiveC7)) != null) {
                    fFloatValue4 = fWakelockPlusApi4.floatValue();
                }
                float f = fFloatValue4;
                JsonElement jsonElement9 = (JsonElement) jsonObjectB.get("c_x");
                Float fWakelockPlusApi8 = (jsonElement9 == null || (jsonPrimitiveC6 = com.appsamurai.storyly.util.serialization.a.c(jsonElement9)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC6);
                JsonElement jsonElement10 = (JsonElement) jsonObjectB.get("c_y");
                Float fWakelockPlusApi9 = (jsonElement10 == null || (jsonPrimitiveC5 = com.appsamurai.storyly.util.serialization.a.c(jsonElement10)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC5);
                JsonElement jsonElement11 = (JsonElement) jsonObjectB.get("rotation");
                if (jsonElement11 != null && (jsonPrimitiveC4 = com.appsamurai.storyly.util.serialization.a.c(jsonElement11)) != null && (fWakelockPlusApi3 = JsonElementKt.WakelockPlusApi(jsonPrimitiveC4)) != null) {
                    fFloatValue = fWakelockPlusApi3.floatValue();
                }
                float f2 = fFloatValue;
                JsonElement jsonElement12 = (JsonElement) jsonObjectB.get("animation");
                if (jsonElement12 == null || (jsonObjectB2 = com.appsamurai.storyly.util.serialization.a.b(jsonElement12)) == null) {
                    dVar = null;
                } else {
                    Json jsonWakelockPlusApiCompanioncodec2 = ((JsonDecoder) decoder).getColorUtils();
                    d.a aVar = d.a.a;
                    Intrinsics.checkNotNullParameter(aVar, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB2, "");
                    dVar = (d) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec2, jsonObjectB2, aVar);
                }
                JsonElement jsonElement13 = (JsonElement) jsonObjectB.get("custom_payload");
                String strColorUtils3 = (jsonElement13 == null || (jsonPrimitiveC3 = com.appsamurai.storyly.util.serialization.a.c(jsonElement13)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC3);
                if (Intrinsics.areEqual(str, "swipe")) {
                    Json jsonWakelockPlusApiCompanioncodec22 = ((JsonDecoder) decoder).getColorUtils();
                    c1.a aVar2 = c1.a.a;
                    Intrinsics.checkNotNullParameter(aVar2, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec22, jsonObjectB, aVar2);
                } else if (Intrinsics.areEqual(str, "button")) {
                    Json jsonWakelockPlusApiCompanioncodec23 = ((JsonDecoder) decoder).getColorUtils();
                    c0.a aVar3 = c0.a.a;
                    Intrinsics.checkNotNullParameter(aVar3, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec23, jsonObjectB, aVar3);
                } else if (Intrinsics.areEqual(str, "text")) {
                    Json jsonWakelockPlusApiCompanioncodec24 = ((JsonDecoder) decoder).getColorUtils();
                    d1.a aVar4 = d1.a.a;
                    Intrinsics.checkNotNullParameter(aVar4, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec24, jsonObjectB, aVar4);
                } else if (Intrinsics.areEqual(str, "emoji")) {
                    Json jsonWakelockPlusApiCompanioncodec25 = ((JsonDecoder) decoder).getColorUtils();
                    g0.a aVar5 = g0.a.a;
                    Intrinsics.checkNotNullParameter(aVar5, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec25, jsonObjectB, aVar5);
                } else if (Intrinsics.areEqual(str, "image")) {
                    Json jsonWakelockPlusApiCompanioncodec26 = ((JsonDecoder) decoder).getColorUtils();
                    k0.a aVar6 = k0.a.a;
                    Intrinsics.checkNotNullParameter(aVar6, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec26, jsonObjectB, aVar6);
                } else if (Intrinsics.areEqual(str, "image_cta")) {
                    Json jsonWakelockPlusApiCompanioncodec27 = ((JsonDecoder) decoder).getColorUtils();
                    k0.a aVar7 = k0.a.a;
                    Intrinsics.checkNotNullParameter(aVar7, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec27, jsonObjectB, aVar7);
                } else if (Intrinsics.areEqual(str, "poll")) {
                    Json jsonWakelockPlusApiCompanioncodec28 = ((JsonDecoder) decoder).getColorUtils();
                    s0.a aVar8 = s0.a.a;
                    Intrinsics.checkNotNullParameter(aVar8, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec28, jsonObjectB, aVar8);
                } else if (Intrinsics.areEqual(str, "countdown")) {
                    Json jsonWakelockPlusApiCompanioncodec29 = ((JsonDecoder) decoder).getColorUtils();
                    e0.a aVar9 = e0.a.a;
                    Intrinsics.checkNotNullParameter(aVar9, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec29, jsonObjectB, aVar9);
                } else if (Intrinsics.areEqual(str, "quiz")) {
                    Json jsonWakelockPlusApiCompanioncodec210 = ((JsonDecoder) decoder).getColorUtils();
                    z0.a aVar10 = z0.a.a;
                    Intrinsics.checkNotNullParameter(aVar10, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec210, jsonObjectB, aVar10);
                } else if (Intrinsics.areEqual(str, "rating")) {
                    Json jsonWakelockPlusApiCompanioncodec211 = ((JsonDecoder) decoder).getColorUtils();
                    a1.a aVar11 = a1.a.a;
                    Intrinsics.checkNotNullParameter(aVar11, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec211, jsonObjectB, aVar11);
                } else if (Intrinsics.areEqual(str, "product_tag")) {
                    Json jsonWakelockPlusApiCompanioncodec212 = ((JsonDecoder) decoder).getColorUtils();
                    x0.a aVar12 = x0.a.a;
                    Intrinsics.checkNotNullParameter(aVar12, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec212, jsonObjectB, aVar12);
                } else if (Intrinsics.areEqual(str, "product_card")) {
                    Json jsonWakelockPlusApiCompanioncodec213 = ((JsonDecoder) decoder).getColorUtils();
                    t0.a aVar13 = t0.a.a;
                    Intrinsics.checkNotNullParameter(aVar13, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec213, jsonObjectB, aVar13);
                } else if (Intrinsics.areEqual(str, "product_catalog")) {
                    Json jsonWakelockPlusApiCompanioncodec214 = ((JsonDecoder) decoder).getColorUtils();
                    w0.a aVar14 = w0.a.a;
                    Intrinsics.checkNotNullParameter(aVar14, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec214, jsonObjectB, aVar14);
                } else if (Intrinsics.areEqual(str, "promo_code")) {
                    Json jsonWakelockPlusApiCompanioncodec215 = ((JsonDecoder) decoder).getColorUtils();
                    y0.a aVar15 = y0.a.a;
                    Intrinsics.checkNotNullParameter(aVar15, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec215, jsonObjectB, aVar15);
                } else if (Intrinsics.areEqual(str, "comment")) {
                    Json jsonWakelockPlusApiCompanioncodec216 = ((JsonDecoder) decoder).getColorUtils();
                    d0.a aVar16 = d0.a.a;
                    Intrinsics.checkNotNullParameter(aVar16, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec216, jsonObjectB, aVar16);
                } else if (Intrinsics.areEqual(str, MimeTypes.BASE_TYPE_VIDEO)) {
                    Json jsonWakelockPlusApiCompanioncodec217 = ((JsonDecoder) decoder).getColorUtils();
                    f1.a aVar17 = f1.a.a;
                    Intrinsics.checkNotNullParameter(aVar17, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec217, jsonObjectB, aVar17);
                } else if (Intrinsics.areEqual(str, "ad")) {
                    Json jsonWakelockPlusApiCompanioncodec218 = ((JsonDecoder) decoder).getColorUtils();
                    b0.a aVar18 = b0.a.a;
                    Intrinsics.checkNotNullParameter(aVar18, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec218, jsonObjectB, aVar18);
                } else if (Intrinsics.areEqual(str, "image_quiz")) {
                    Json jsonWakelockPlusApiCompanioncodec219 = ((JsonDecoder) decoder).getColorUtils();
                    l0.a aVar19 = l0.a.a;
                    Intrinsics.checkNotNullParameter(aVar19, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    p0Var = (p0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec219, jsonObjectB, aVar19);
                } else {
                    p0Var = null;
                }
                if (p0Var != null) {
                    Json jsonWakelockPlusApiCompanioncodec220 = ((JsonDecoder) decoder).getColorUtils();
                    v0.a aVar20 = v0.D;
                    Intrinsics.checkNotNullParameter(aVar20, "");
                    Intrinsics.checkNotNullParameter(jsonObjectB, "");
                    v0 v0Var = (v0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec220, jsonObjectB, aVar20);
                    try {
                        jsonElement2 = (JsonElement) jsonObjectB.get("start_time");
                    } catch (Exception unused) {
                    }
                    Long lValueOf = (jsonElement2 == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) == null || (fWakelockPlusApi2 = JsonElementKt.WakelockPlusApi(jsonPrimitiveC2)) == null) ? null : Long.valueOf((long) (fWakelockPlusApi2.floatValue() * 1000.0f));
                    try {
                        jsonElement = (JsonElement) jsonObjectB.get("end_time");
                    } catch (Exception unused2) {
                    }
                    Long lValueOf2 = (jsonElement == null || (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement)) == null || (fWakelockPlusApi = JsonElementKt.WakelockPlusApi(jsonPrimitiveC)) == null) ? null : Long.valueOf((long) (fWakelockPlusApi.floatValue() * 1000.0f));
                    return new q0(str, fFloatValue2, fFloatValue3, fFloatValue5, f, fWakelockPlusApi8, fWakelockPlusApi9, f2, str2, p0Var, v0Var, lValueOf, lValueOf2, dVar, strColorUtils3);
                }
            }
            return null;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return SerialDescriptorsKt.IsEnabledMessage("StorylyLayerItem", new SerialDescriptor[0], C0149a.a);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.data.q0$a$a, reason: collision with other inner class name */
        public static final class C0149a extends Lambda implements Function1<ClassSerialDescriptorBuilder, Unit> {
            public static final C0149a a = new C0149a();

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
                return Unit.INSTANCE;
            }

            public C0149a() {
                super(1);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyLayerItem(type=");
        sb.append(this.a);
        sb.append(", x=");
        sb.append(this.b);
        sb.append(", y=");
        sb.append(this.c);
        sb.append(", w=");
        sb.append(this.d);
        sb.append(", h=");
        sb.append(this.e);
        sb.append(", centerX=");
        sb.append(this.f);
        sb.append(", centerY=");
        sb.append(this.g);
        sb.append(", rotation=");
        sb.append(this.h);
        sb.append(", layerId=");
        sb.append(this.i);
        sb.append(", storylyLayer=");
        sb.append(this.j);
        sb.append(", storylyProductLayerItem=");
        sb.append(this.k);
        sb.append(", startTime=");
        sb.append(this.l);
        sb.append(", endTime=");
        sb.append(this.m);
        sb.append(", animationScheme=");
        sb.append(this.n);
        sb.append(", customPayload=");
        sb.append((Object) this.f50o);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.b);
        int iFloatToIntBits2 = Float.floatToIntBits(this.c);
        int iFloatToIntBits3 = Float.floatToIntBits(this.d);
        int iFloatToIntBits4 = Float.floatToIntBits(this.e);
        Float f = this.f;
        int iHashCode2 = f == null ? 0 : f.hashCode();
        Float f2 = this.g;
        int iHashCode3 = f2 == null ? 0 : f2.hashCode();
        int iFloatToIntBits5 = Float.floatToIntBits(this.h);
        int iHashCode4 = this.i.hashCode();
        int iHashCode5 = this.j.hashCode();
        v0 v0Var = this.k;
        int iHashCode6 = v0Var == null ? 0 : v0Var.hashCode();
        Long l = this.l;
        int iHashCode7 = l == null ? 0 : l.hashCode();
        Long l2 = this.m;
        int iHashCode8 = l2 == null ? 0 : l2.hashCode();
        d dVar = this.n;
        int iHashCode9 = dVar == null ? 0 : dVar.hashCode();
        String str = this.f50o;
        return (((((((((((((((((((((((((((iHashCode * 31) + iFloatToIntBits) * 31) + iFloatToIntBits2) * 31) + iFloatToIntBits3) * 31) + iFloatToIntBits4) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iFloatToIntBits5) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + (str != null ? str.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.areEqual(this.a, q0Var.a) && Intrinsics.areEqual((Object) Float.valueOf(this.b), (Object) Float.valueOf(q0Var.b)) && Intrinsics.areEqual((Object) Float.valueOf(this.c), (Object) Float.valueOf(q0Var.c)) && Intrinsics.areEqual((Object) Float.valueOf(this.d), (Object) Float.valueOf(q0Var.d)) && Intrinsics.areEqual((Object) Float.valueOf(this.e), (Object) Float.valueOf(q0Var.e)) && Intrinsics.areEqual((Object) this.f, (Object) q0Var.f) && Intrinsics.areEqual((Object) this.g, (Object) q0Var.g) && Intrinsics.areEqual((Object) Float.valueOf(this.h), (Object) Float.valueOf(q0Var.h)) && Intrinsics.areEqual(this.i, q0Var.i) && Intrinsics.areEqual(this.j, q0Var.j) && Intrinsics.areEqual(this.k, q0Var.k) && Intrinsics.areEqual(this.l, q0Var.l) && Intrinsics.areEqual(this.m, q0Var.m) && Intrinsics.areEqual(this.n, q0Var.n) && Intrinsics.areEqual(this.f50o, q0Var.f50o);
    }
}
