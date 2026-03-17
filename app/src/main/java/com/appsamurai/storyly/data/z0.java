package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryQuizComponent;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Required;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class z0 extends p0 {
    public final String a;
    public final float b;
    public final String c;
    public final List<String> d;
    public final List<Integer> e;
    public final Integer f;
    public final int g;
    public final boolean h;
    public f i;
    public final f j;
    public final f k;
    public final f l;
    public final f m;
    public final f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f58o;
    public final f p;
    public final f q;
    public final f r;
    public final f s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f59x;
    public final Boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ z0(int i, @SerialName @Required String str, @SerialName @Required float f, @SerialName @Required String str2, @SerialName @Required List list, @SerialName List list2, @SerialName Integer num, @SerialName int i2, @SerialName boolean z, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName f fVar6, @SerialName f fVar7, @SerialName f fVar8, @SerialName f fVar9, @SerialName f fVar10, @SerialName f fVar11, @SerialName boolean z2, @SerialName boolean z3, @SerialName boolean z4, @SerialName boolean z5, @SerialName boolean z6, @SerialName Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if (15 != (i & 15)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 15, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = list;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        this.g = (i & 64) == 0 ? 2 : i2;
        if ((i & 128) == 0) {
            this.h = true;
        } else {
            this.h = z;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = fVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = fVar3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = fVar4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = fVar5;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = fVar6;
        }
        if ((i & 16384) == 0) {
            this.f58o = null;
        } else {
            this.f58o = fVar7;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = fVar8;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = fVar9;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = fVar10;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = fVar11;
        }
        if ((524288 & i) == 0) {
            this.t = true;
        } else {
            this.t = z2;
        }
        if ((1048576 & i) == 0) {
            this.u = false;
        } else {
            this.u = z3;
        }
        if ((2097152 & i) == 0) {
            this.v = false;
        } else {
            this.v = z4;
        }
        if ((4194304 & i) == 0) {
            this.w = false;
        } else {
            this.w = z5;
        }
        if ((8388608 & i) == 0) {
            this.f59x = false;
        } else {
            this.f59x = z6;
        }
        if ((i & 16777216) == 0) {
            this.y = null;
        } else {
            this.y = bool;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryQuizComponent(q0Var.i, this.c, this.d, this.f, -1, q0Var.f50o);
    }

    public final f b() {
        f fVar = this.q;
        if (fVar == null) {
            return (Intrinsics.areEqual(this.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_7A7A7A : com.appsamurai.storyly.config.styling.a.COLOR_F1F1F1).b();
        }
        return fVar;
    }

    public final f c() {
        f fVar = this.m;
        return fVar == null ? Intrinsics.areEqual(this.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_434343.b() : new f(-1) : fVar;
    }

    public final f d() {
        f fVar = this.n;
        if (fVar == null) {
            return (Intrinsics.areEqual(this.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_6A6A6A : com.appsamurai.storyly.config.styling.a.COLOR_EFEFEF).b();
        }
        return fVar;
    }

    public final f e() {
        f fVar = this.l;
        return fVar == null ? Intrinsics.areEqual(this.a, "Dark") ? new f(-1) : new f(-16777216) : fVar;
    }

    public final f f() {
        f fVar = this.r;
        if (fVar == null) {
            return (Intrinsics.areEqual(this.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0 : com.appsamurai.storyly.config.styling.a.COLOR_757575).b();
        }
        return fVar;
    }

    public final f g() {
        f fVar = this.p;
        return fVar == null ? com.appsamurai.storyly.config.styling.a.COLOR_51C41A.b() : fVar;
    }

    public final f h() {
        f fVar = this.f58o;
        return fVar == null ? com.appsamurai.storyly.config.styling.a.COLOR_FF4D50.b() : fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [int] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [int] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.b);
        int iHashCode2 = this.c.hashCode();
        int iHashCode3 = this.d.hashCode();
        List<Integer> list = this.e;
        int iHashCode4 = list == null ? 0 : list.hashCode();
        Integer num = this.f;
        int iHashCode5 = num == null ? 0 : num.hashCode();
        int i = this.g;
        boolean z = this.h;
        ?? r9 = z;
        if (z) {
            r9 = 1;
        }
        f fVar = this.i;
        int i2 = fVar == null ? 0 : fVar.a;
        f fVar2 = this.j;
        int i3 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.k;
        int i4 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.l;
        int i5 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.m;
        int i6 = fVar5 == null ? 0 : fVar5.a;
        f fVar6 = this.n;
        int i7 = fVar6 == null ? 0 : fVar6.a;
        f fVar7 = this.f58o;
        int i8 = fVar7 == null ? 0 : fVar7.a;
        f fVar8 = this.p;
        int i9 = fVar8 == null ? 0 : fVar8.a;
        f fVar9 = this.q;
        int i10 = fVar9 == null ? 0 : fVar9.a;
        f fVar10 = this.r;
        int i11 = fVar10 == null ? 0 : fVar10.a;
        f fVar11 = this.s;
        int i12 = fVar11 == null ? 0 : fVar11.a;
        boolean z2 = this.t;
        ?? r23 = z2 ? 1 : z2;
        boolean z3 = this.u;
        ?? r24 = z3 ? 1 : z3;
        boolean z4 = this.v;
        ?? r25 = z4 ? 1 : z4;
        boolean z5 = this.w;
        ?? r26 = z5 ? 1 : z5;
        boolean z6 = this.f59x;
        ?? r17 = !z6 ? z6 : 1;
        Boolean bool = this.y;
        return (((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iFloatToIntBits) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i) * 31) + r9) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + i9) * 31) + i10) * 31) + i11) * 31) + i12) * 31) + r23) * 31) + r24) * 31) + r25) * 31) + r26) * 31) + r17) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var, int i) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryQuizComponent(q0Var.i, this.c, this.d, this.f, i, q0Var.f50o);
    }

    public final boolean a() {
        Boolean bool = this.y;
        if (bool == null) {
            return this.f == null;
        }
        return bool.booleanValue();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<z0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyQuizLayer", aVar, 25);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", false);
            pluginGeneratedSerialDescriptor.ColorUtils("o_h", false);
            pluginGeneratedSerialDescriptor.ColorUtils("q_text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_texts", false);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_votes", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_answer", true);
            pluginGeneratedSerialDescriptor.ColorUtils("scale", true);
            pluginGeneratedSerialDescriptor.ColorUtils("has_title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_text_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("w_answer_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_answer_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("percent_bar_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_s_o_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_option_is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_option_is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_result", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_p_v", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{StringSerializer.INSTANCE, FloatSerializer.INSTANCE, StringSerializer.INSTANCE, new ArrayListSerializer(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(IntSerializer.INSTANCE)), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, BuiltinSerializersKt.FlutterError(booleanSerializer)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            boolean zIsEnabledMessage;
            boolean zIsEnabledMessage2;
            boolean zIsEnabledMessage3;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            Object obj;
            String strToggleMessageCompanion;
            Object obj2;
            Object obj3;
            boolean z;
            boolean z2;
            Object obj4;
            Object obj5;
            Object obj6;
            Object obj7;
            int i;
            float f;
            boolean z3;
            String str;
            Object objIsEnabledMessage;
            Object obj8;
            int i2;
            Object obj9;
            Object objColorUtilsCompanion7;
            Object obj10;
            boolean z4;
            Object obj11;
            int i3;
            Object obj12;
            int i4;
            boolean z5;
            int i5;
            int iWakelockPlusApiCompanion;
            int i6;
            boolean zIsEnabledMessage4;
            int i7;
            int i8;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                float fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 1);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 3, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                Object objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, new ArrayListSerializer(IntSerializer.INSTANCE), null);
                Object objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, IntSerializer.INSTANCE, null);
                int iWakelockPlusApiCompanion2 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 6);
                boolean zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                f.a aVar = f.b;
                Object objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, aVar, null);
                Object objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                Object objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, aVar, null);
                Object objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, aVar, null);
                Object objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, aVar, null);
                Object objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, aVar, null);
                Object objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, aVar, null);
                Object objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, aVar, null);
                Object objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, aVar, null);
                Object objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, aVar, null);
                Object objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, aVar, null);
                boolean zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 19);
                boolean zIsEnabledMessage7 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 20);
                boolean zIsEnabledMessage8 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 21);
                boolean zIsEnabledMessage9 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 22);
                boolean zIsEnabledMessage10 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 23);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 24, BooleanSerializer.INSTANCE, null);
                obj4 = objColorUtilsCompanion8;
                strToggleMessageCompanion = strToggleMessageCompanion3;
                z3 = zIsEnabledMessage7;
                zIsEnabledMessage2 = zIsEnabledMessage5;
                obj6 = objColorUtilsCompanion12;
                zIsEnabledMessage3 = zIsEnabledMessage6;
                obj3 = objColorUtilsCompanion13;
                z2 = zIsEnabledMessage8;
                z = zIsEnabledMessage9;
                objColorUtilsCompanion6 = objColorUtilsCompanion18;
                obj2 = objColorUtilsCompanion17;
                objColorUtilsCompanion2 = objColorUtilsCompanion16;
                objColorUtilsCompanion5 = objColorUtilsCompanion15;
                obj7 = objColorUtilsCompanion14;
                zIsEnabledMessage = zIsEnabledMessage10;
                i2 = iWakelockPlusApiCompanion2;
                i = 33554431;
                obj = objColorUtilsCompanion10;
                f = fColorUtils;
                obj5 = objColorUtilsCompanion11;
                objColorUtilsCompanion4 = objColorUtilsCompanion19;
                str = strToggleMessageCompanion2;
                obj8 = objColorUtilsCompanion9;
                objColorUtilsCompanion3 = objColorUtilsCompanion20;
            } else {
                objColorUtilsCompanion = null;
                boolean z6 = false;
                int i9 = 0;
                int i10 = 0;
                boolean zIsEnabledMessage11 = false;
                zIsEnabledMessage = false;
                zIsEnabledMessage2 = false;
                zIsEnabledMessage3 = false;
                boolean z7 = true;
                Object objColorUtilsCompanion21 = null;
                Object objColorUtilsCompanion22 = null;
                objColorUtilsCompanion2 = null;
                objColorUtilsCompanion3 = null;
                Object objColorUtilsCompanion23 = null;
                objColorUtilsCompanion4 = null;
                objColorUtilsCompanion5 = null;
                Object objColorUtilsCompanion24 = null;
                objColorUtilsCompanion6 = null;
                obj = null;
                strToggleMessageCompanion = null;
                String strToggleMessageCompanion4 = null;
                Object objColorUtilsCompanion25 = null;
                Object objIsEnabledMessage2 = null;
                Object obj13 = null;
                float fColorUtils2 = 0.0f;
                boolean z8 = false;
                Object objColorUtilsCompanion26 = null;
                while (z7) {
                    boolean z9 = z8;
                    int iWakelockPlusApiCompanion3 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion3) {
                        case -1:
                            obj9 = objColorUtilsCompanion26;
                            z7 = false;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            objColorUtilsCompanion7 = obj13;
                            obj10 = objColorUtilsCompanion25;
                            z6 = z6;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 0:
                            obj9 = objColorUtilsCompanion26;
                            z4 = z6;
                            obj11 = objColorUtilsCompanion25;
                            strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i3 = i10;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            obj12 = obj;
                            objColorUtilsCompanion7 = obj13;
                            i4 = 1;
                            obj10 = obj11;
                            z6 = z4;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 1:
                            obj9 = objColorUtilsCompanion26;
                            z4 = z6;
                            obj11 = objColorUtilsCompanion25;
                            fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 1);
                            i3 = i10;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            obj12 = obj;
                            objColorUtilsCompanion7 = obj13;
                            i4 = 2;
                            obj10 = obj11;
                            z6 = z4;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 2:
                            obj9 = objColorUtilsCompanion26;
                            z4 = z6;
                            obj11 = objColorUtilsCompanion25;
                            strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                            i3 = i10;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            obj12 = obj;
                            objColorUtilsCompanion7 = obj13;
                            i4 = 4;
                            obj10 = obj11;
                            z6 = z4;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 3:
                            obj9 = objColorUtilsCompanion26;
                            z4 = z6;
                            obj11 = objColorUtilsCompanion25;
                            objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 3, new ArrayListSerializer(StringSerializer.INSTANCE), objIsEnabledMessage2);
                            i3 = i10;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            obj12 = obj;
                            objColorUtilsCompanion7 = obj13;
                            i4 = 8;
                            obj10 = obj11;
                            z6 = z4;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 4:
                            obj9 = objColorUtilsCompanion26;
                            obj10 = objColorUtilsCompanion25;
                            i3 = i10;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            z6 = z6;
                            objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, new ArrayListSerializer(IntSerializer.INSTANCE), obj13);
                            obj12 = obj;
                            i4 = 16;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 5:
                            z5 = z6;
                            obj9 = objColorUtilsCompanion26;
                            objColorUtilsCompanion25 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, IntSerializer.INSTANCE, objColorUtilsCompanion25);
                            Object obj14 = obj;
                            i4 = 32;
                            i5 = i10;
                            obj12 = obj14;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 6:
                            z5 = z6;
                            obj12 = obj;
                            i4 = 64;
                            iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 6);
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 7:
                            z5 = z6;
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = 128;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 8:
                            z5 = z6;
                            Object objColorUtilsCompanion27 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, f.b, obj);
                            i4 = 256;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = objColorUtilsCompanion27;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 9:
                            z5 = z6;
                            objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, f.b, objColorUtilsCompanion22);
                            i6 = 512;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 10:
                            zIsEnabledMessage4 = z6;
                            objColorUtilsCompanion23 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, f.b, objColorUtilsCompanion23);
                            i7 = 1024;
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 11:
                            z5 = z6;
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, f.b, objColorUtilsCompanion21);
                            i6 = 2048;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 12:
                            zIsEnabledMessage4 = z6;
                            objColorUtilsCompanion24 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, f.b, objColorUtilsCompanion24);
                            i7 = 4096;
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 13:
                            zIsEnabledMessage4 = z6;
                            objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, f.b, objColorUtilsCompanion5);
                            i7 = 8192;
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 14:
                            z5 = z6;
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, f.b, objColorUtilsCompanion2);
                            i6 = 16384;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 15:
                            z5 = z6;
                            objColorUtilsCompanion26 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, f.b, objColorUtilsCompanion26);
                            i6 = 32768;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 16:
                            z5 = z6;
                            objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, f.b, objColorUtilsCompanion6);
                            i6 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 17:
                            z5 = z6;
                            objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, f.b, objColorUtilsCompanion4);
                            i6 = 131072;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 18:
                            z5 = z6;
                            objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, f.b, objColorUtilsCompanion3);
                            i6 = 262144;
                            iWakelockPlusApiCompanion = i10;
                            obj12 = obj;
                            i4 = i6;
                            obj9 = objColorUtilsCompanion26;
                            i5 = iWakelockPlusApiCompanion;
                            i3 = i5;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z5;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 19:
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 19);
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z6;
                            obj12 = obj;
                            i4 = 524288;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 20:
                            zIsEnabledMessage4 = z6;
                            zIsEnabledMessage11 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 20);
                            i7 = 1048576;
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 21:
                            i7 = 2097152;
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 21);
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 22:
                            zIsEnabledMessage4 = z6;
                            boolean zIsEnabledMessage12 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 22);
                            i8 = ErrorCode.YT_SDK_VERIFY_ERROR;
                            z9 = zIsEnabledMessage12;
                            i7 = i8;
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 23:
                            zIsEnabledMessage4 = z6;
                            i8 = 8388608;
                            zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 23);
                            i7 = i8;
                            obj9 = objColorUtilsCompanion26;
                            i3 = i10;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = zIsEnabledMessage4;
                            obj12 = obj;
                            i4 = i7;
                            i9 |= i4;
                            obj = obj12;
                            i10 = i3;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        case 24:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 24, BooleanSerializer.INSTANCE, objColorUtilsCompanion);
                            obj9 = objColorUtilsCompanion26;
                            i9 |= 16777216;
                            obj10 = objColorUtilsCompanion25;
                            objColorUtilsCompanion7 = obj13;
                            z6 = z6;
                            objColorUtilsCompanion25 = obj10;
                            obj13 = objColorUtilsCompanion7;
                            objColorUtilsCompanion26 = obj9;
                            z8 = z9;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion3);
                    }
                }
                obj2 = objColorUtilsCompanion26;
                obj3 = objColorUtilsCompanion21;
                z = z8;
                z2 = z6;
                obj4 = obj13;
                obj5 = objColorUtilsCompanion22;
                obj6 = objColorUtilsCompanion23;
                obj7 = objColorUtilsCompanion24;
                i = i9;
                f = fColorUtils2;
                z3 = zIsEnabledMessage11;
                str = strToggleMessageCompanion4;
                objIsEnabledMessage = objIsEnabledMessage2;
                obj8 = objColorUtilsCompanion25;
                i2 = i10;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new z0(i, str, f, strToggleMessageCompanion, (List) objIsEnabledMessage, (List) obj4, (Integer) obj8, i2, zIsEnabledMessage2, (f) obj, (f) obj5, (f) obj6, (f) obj3, (f) obj7, (f) objColorUtilsCompanion5, (f) objColorUtilsCompanion2, (f) obj2, (f) objColorUtilsCompanion6, (f) objColorUtilsCompanion4, (f) objColorUtilsCompanion3, zIsEnabledMessage3, z3, z2, z, zIsEnabledMessage, (Boolean) objColorUtilsCompanion, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            z0 z0Var = (z0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(z0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(z0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(z0Var, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, z0Var.a);
            compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, z0Var.b);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, z0Var.c);
            compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, new ArrayListSerializer(StringSerializer.INSTANCE), z0Var.d);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, new ArrayListSerializer(IntSerializer.INSTANCE), z0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, IntSerializer.INSTANCE, z0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.g != 2) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 6, z0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !z0Var.h) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 7, z0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, f.b, z0Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, f.b, z0Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.k != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, f.b, z0Var.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.l != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 11, f.b, z0Var.l);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.m != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 12, f.b, z0Var.m);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.n != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 13, f.b, z0Var.n);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.f58o != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 14, f.b, z0Var.f58o);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.p != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 15, f.b, z0Var.p);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.q != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 16, f.b, z0Var.q);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.r != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 17, f.b, z0Var.r);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.s != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 18, f.b, z0Var.s);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !z0Var.t) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 19, z0Var.t);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.u) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 20, z0Var.u);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.v) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 21, z0Var.v);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.w) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 22, z0Var.w);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.f59x) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 23, z0Var.f59x);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || z0Var.y != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 24, BooleanSerializer.INSTANCE, z0Var.y);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessageCompanion() {
            return b;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyQuizLayer(theme=");
        sb.append(this.a);
        sb.append(", optionsButtonHeight=");
        sb.append(this.b);
        sb.append(", quizText=");
        sb.append(this.c);
        sb.append(", quizOptionTexts=");
        sb.append(this.d);
        sb.append(", quizOptionVoteCounts=");
        sb.append(this.e);
        sb.append(", quizAnswer=");
        sb.append(this.f);
        sb.append(", scale=");
        sb.append(this.g);
        sb.append(", hasTitle=");
        sb.append(this.h);
        sb.append(", quizBgColor=");
        sb.append(this.i);
        sb.append(", quizTextColor=");
        sb.append(this.j);
        sb.append(", quizTextBgColor=");
        sb.append(this.k);
        sb.append(", quizOptionTextColor=");
        sb.append(this.l);
        sb.append(", quizOptionBgColor=");
        sb.append(this.m);
        sb.append(", quizOptionBorderColor=");
        sb.append(this.n);
        sb.append(", wrongAnswerColor=");
        sb.append(this.f58o);
        sb.append(", rightAnswerColor=");
        sb.append(this.p);
        sb.append(", animatedPercentBarColor=");
        sb.append(this.q);
        sb.append(", quizSelectedOptionBorderColor=");
        sb.append(this.r);
        sb.append(", quizBorderColor=");
        sb.append(this.s);
        sb.append(", isBold=");
        sb.append(this.t);
        sb.append(", isItalic=");
        sb.append(this.u);
        sb.append(", optionIsBold=");
        sb.append(this.v);
        sb.append(", optionIsItalic=");
        sb.append(this.w);
        sb.append(", isResult=");
        sb.append(this.f59x);
        sb.append(", _percentVisible=");
        sb.append(this.y);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Intrinsics.areEqual(this.a, z0Var.a) && Intrinsics.areEqual((Object) Float.valueOf(this.b), (Object) Float.valueOf(z0Var.b)) && Intrinsics.areEqual(this.c, z0Var.c) && Intrinsics.areEqual(this.d, z0Var.d) && Intrinsics.areEqual(this.e, z0Var.e) && Intrinsics.areEqual(this.f, z0Var.f) && this.g == z0Var.g && this.h == z0Var.h && Intrinsics.areEqual(this.i, z0Var.i) && Intrinsics.areEqual(this.j, z0Var.j) && Intrinsics.areEqual(this.k, z0Var.k) && Intrinsics.areEqual(this.l, z0Var.l) && Intrinsics.areEqual(this.m, z0Var.m) && Intrinsics.areEqual(this.n, z0Var.n) && Intrinsics.areEqual(this.f58o, z0Var.f58o) && Intrinsics.areEqual(this.p, z0Var.p) && Intrinsics.areEqual(this.q, z0Var.q) && Intrinsics.areEqual(this.r, z0Var.r) && Intrinsics.areEqual(this.s, z0Var.s) && this.t == z0Var.t && this.u == z0Var.u && this.v == z0Var.v && this.w == z0Var.w && this.f59x == z0Var.f59x && Intrinsics.areEqual(this.y, z0Var.y);
    }
}
