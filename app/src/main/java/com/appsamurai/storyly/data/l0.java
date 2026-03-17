package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryImageQuizComponent;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.common.C;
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
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class l0 extends p0 {
    public final List<String> a;
    public final String b;
    public final List<String> c;
    public final List<String> d;
    public final Integer e;
    public final List<Integer> f;
    public f g;
    public final f h;
    public final f i;
    public final f j;
    public final f k;
    public final f l;
    public final f m;
    public final f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f45o;
    public final boolean p;
    public final boolean q;
    public final Boolean r;
    public final List<String> s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ l0(int i, @SerialName @Required List list, @SerialName String str, @SerialName List list2, @SerialName List list3, @SerialName Integer num, @SerialName List list4, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName f fVar6, @SerialName f fVar7, @SerialName f fVar8, @SerialName boolean z, @SerialName boolean z2, @SerialName boolean z3, @SerialName Boolean bool, List list5, SerializationConstructorMarker serializationConstructorMarker) {
        List list6;
        super(i);
        if (1 != (i & 1)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 1, a.a.getIsEnabledMessageCompanion());
        }
        this.a = list;
        this.b = (i & 2) == 0 ? "" : str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = fVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = fVar2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = fVar3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = fVar5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = fVar6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = fVar7;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = fVar8;
        }
        this.f45o = (i & 16384) != 0 ? z : true;
        if ((32768 & i) == 0) {
            this.p = false;
        } else {
            this.p = z2;
        }
        if ((65536 & i) == 0) {
            this.q = false;
        } else {
            this.q = z3;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = bool;
        }
        if ((i & 262144) == 0) {
            List<String> list7 = this.c;
            list6 = (list7 == null || list7.isEmpty()) ? list : this.c;
        } else {
            list6 = list5;
        }
        this.s = list6;
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryImageQuizComponent(q0Var.i, this.b, this.s, this.e, -1, q0Var.f50o);
    }

    public final f b() {
        f fVar = this.j;
        return fVar == null ? com.appsamurai.storyly.config.styling.a.COLOR_51C41A.b() : fVar;
    }

    public final f c() {
        f fVar = this.l;
        return fVar == null ? com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0.b() : fVar;
    }

    public final f d() {
        f fVar = this.k;
        return fVar == null ? com.appsamurai.storyly.config.styling.a.COLOR_FF4D50.b() : fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [int] */
    /* JADX WARN: Type inference failed for: r18v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        String str = this.b;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        List<String> list = this.c;
        int iHashCode3 = list == null ? 0 : list.hashCode();
        List<String> list2 = this.d;
        int iHashCode4 = list2 == null ? 0 : list2.hashCode();
        Integer num = this.e;
        int iHashCode5 = num == null ? 0 : num.hashCode();
        List<Integer> list3 = this.f;
        int iHashCode6 = list3 == null ? 0 : list3.hashCode();
        f fVar = this.g;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.h;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.i;
        int i3 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.j;
        int i4 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.k;
        int i5 = fVar5 == null ? 0 : fVar5.a;
        f fVar6 = this.l;
        int i6 = fVar6 == null ? 0 : fVar6.a;
        f fVar7 = this.m;
        int i7 = fVar7 == null ? 0 : fVar7.a;
        f fVar8 = this.n;
        int i8 = fVar8 == null ? 0 : fVar8.a;
        boolean z = this.f45o;
        ?? r17 = z ? 1 : z;
        boolean z2 = this.p;
        ?? r18 = z2 ? 1 : z2;
        boolean z3 = this.q;
        ?? r16 = z3 ? 1 : z3;
        Boolean bool = this.r;
        return (((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + r17) * 31) + r18) * 31) + r16) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var, int i) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryImageQuizComponent(q0Var.i, this.b, this.s, this.e, i, q0Var.f50o);
    }

    public final boolean a() {
        Boolean bool = this.r;
        if (bool == null) {
            return this.e == null;
        }
        return bool.booleanValue();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<l0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyImageQuizLayer", aVar, 19);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_images", false);
            pluginGeneratedSerialDescriptor.ColorUtils("q_title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_texts", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_alt_texts", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_answer", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_o_votes", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_title_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("q_title_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("c_o_b_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("w_o_i_b_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_b_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_b_s_b_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("i_q_b_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_result", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_p_v", true);
            pluginGeneratedSerialDescriptor.ColorUtils("options", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{new ArrayListSerializer(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(StringSerializer.INSTANCE)), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(StringSerializer.INSTANCE)), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(IntSerializer.INSTANCE)), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer, booleanSerializer, BuiltinSerializersKt.FlutterError(booleanSerializer), new ArrayListSerializer(StringSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object obj;
            Object obj2;
            Object obj3;
            boolean z;
            int i;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            Object objColorUtilsCompanion7;
            Object obj4;
            Object objColorUtilsCompanion8;
            Object objIsEnabledMessage;
            Object objColorUtilsCompanion9;
            boolean z2;
            Object objColorUtilsCompanion10;
            Object objColorUtilsCompanion11;
            boolean z3;
            Object obj5;
            Object obj6;
            Object objColorUtilsCompanion12;
            Object obj7;
            Object objColorUtilsCompanion13;
            int i2;
            Object obj8;
            Object obj9;
            int i3;
            Object obj10;
            Object obj11;
            int i4;
            Object objColorUtilsCompanion14;
            int i5;
            int i6;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                Object objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 0, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                Object objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                Object objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, new ArrayListSerializer(IntSerializer.INSTANCE), null);
                f.a aVar = f.b;
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, aVar, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, aVar, null);
                Object objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, aVar, null);
                objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, aVar, null);
                Object objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, aVar, null);
                Object objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, aVar, null);
                boolean zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                boolean zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 15);
                obj3 = objColorUtilsCompanion19;
                boolean zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 16);
                objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, BooleanSerializer.INSTANCE, null);
                z3 = zIsEnabledMessage2;
                objColorUtilsCompanion2 = objColorUtilsCompanion17;
                z2 = zIsEnabledMessage;
                obj4 = objColorUtilsCompanion15;
                z = zIsEnabledMessage3;
                obj = objColorUtilsCompanion16;
                objColorUtilsCompanion = objColorUtilsCompanion18;
                i = 524287;
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 18, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                obj2 = objIsEnabledMessage2;
            } else {
                int i7 = 18;
                boolean z4 = true;
                Object objColorUtilsCompanion20 = null;
                Object objIsEnabledMessage3 = null;
                Object objColorUtilsCompanion21 = null;
                Object objColorUtilsCompanion22 = null;
                Object objColorUtilsCompanion23 = null;
                Object objColorUtilsCompanion24 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion25 = null;
                Object objColorUtilsCompanion26 = null;
                Object objColorUtilsCompanion27 = null;
                Object obj12 = null;
                Object obj13 = null;
                Object objColorUtilsCompanion28 = null;
                Object obj14 = null;
                Object objIsEnabledMessage4 = null;
                int i8 = 0;
                boolean zIsEnabledMessage4 = false;
                boolean zIsEnabledMessage5 = false;
                boolean zIsEnabledMessage6 = false;
                objColorUtilsCompanion2 = null;
                while (z4) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z4 = false;
                            objIsEnabledMessage3 = objIsEnabledMessage3;
                            objColorUtilsCompanion20 = objColorUtilsCompanion20;
                            obj14 = obj14;
                            objColorUtilsCompanion26 = objColorUtilsCompanion26;
                            break;
                        case 0:
                            obj5 = objIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 0, new ArrayListSerializer(StringSerializer.INSTANCE), objIsEnabledMessage4);
                            objColorUtilsCompanion13 = obj12;
                            objColorUtilsCompanion20 = objColorUtilsCompanion20;
                            obj14 = obj14;
                            objColorUtilsCompanion26 = objColorUtilsCompanion26;
                            i2 = 1;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 1:
                            obj5 = objIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = objColorUtilsCompanion20;
                            obj14 = obj14;
                            i2 = 2;
                            objColorUtilsCompanion26 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, objColorUtilsCompanion26);
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 2:
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, new ArrayListSerializer(StringSerializer.INSTANCE), obj12);
                            objColorUtilsCompanion20 = objColorUtilsCompanion20;
                            obj14 = obj14;
                            i2 = 4;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 3:
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion12 = obj13;
                            obj8 = obj14;
                            obj9 = objColorUtilsCompanion20;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion27 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, new ArrayListSerializer(StringSerializer.INSTANCE), objColorUtilsCompanion27);
                            i3 = 8;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion20 = obj9;
                            obj14 = obj8;
                            i2 = i3;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 4:
                            obj5 = objIsEnabledMessage3;
                            obj8 = obj14;
                            obj9 = objColorUtilsCompanion20;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, IntSerializer.INSTANCE, obj13);
                            i3 = 16;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion20 = obj9;
                            obj14 = obj8;
                            i2 = i3;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 5:
                            obj10 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion28 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, new ArrayListSerializer(IntSerializer.INSTANCE), objColorUtilsCompanion28);
                            i4 = 32;
                            Object obj15 = obj10;
                            i2 = i4;
                            objColorUtilsCompanion14 = obj15;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 6:
                            obj10 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            objColorUtilsCompanion25 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, f.b, objColorUtilsCompanion25);
                            i4 = 64;
                            obj5 = objIsEnabledMessage3;
                            Object obj152 = obj10;
                            i2 = i4;
                            objColorUtilsCompanion14 = obj152;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 7:
                            obj8 = obj14;
                            obj9 = objColorUtilsCompanion20;
                            objColorUtilsCompanion24 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, f.b, objColorUtilsCompanion24);
                            i3 = 128;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion20 = obj9;
                            obj14 = obj8;
                            i2 = i3;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 8:
                            Object obj16 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, f.b, obj16);
                            i2 = 256;
                            obj5 = objIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 9:
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, f.b, objColorUtilsCompanion2);
                            i5 = 512;
                            i2 = i5;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion14 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 10:
                            objColorUtilsCompanion23 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, f.b, objColorUtilsCompanion23);
                            i5 = 1024;
                            i2 = i5;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion14 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 11:
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, f.b, objColorUtilsCompanion21);
                            i5 = 2048;
                            i2 = i5;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion14 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 12:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, f.b, objColorUtilsCompanion);
                            i5 = 4096;
                            i2 = i5;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion14 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 13:
                            objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, f.b, objColorUtilsCompanion22);
                            i5 = 8192;
                            i2 = i5;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion14 = obj14;
                            obj11 = objColorUtilsCompanion20;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            objColorUtilsCompanion20 = obj11;
                            obj14 = objColorUtilsCompanion14;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 14:
                            zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                            i6 = 16384;
                            i3 = i6;
                            obj8 = obj14;
                            obj9 = objColorUtilsCompanion20;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion20 = obj9;
                            obj14 = obj8;
                            i2 = i3;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 15:
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 15);
                            i6 = 32768;
                            i3 = i6;
                            obj8 = obj14;
                            obj9 = objColorUtilsCompanion20;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion20 = obj9;
                            obj14 = obj8;
                            i2 = i3;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 16:
                            zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 16);
                            i6 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            i3 = i6;
                            obj8 = obj14;
                            obj9 = objColorUtilsCompanion20;
                            obj5 = objIsEnabledMessage3;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion20 = obj9;
                            obj14 = obj8;
                            i2 = i3;
                            objColorUtilsCompanion13 = obj12;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 17:
                            objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, BooleanSerializer.INSTANCE, objColorUtilsCompanion20);
                            i2 = 131072;
                            obj5 = objIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion27;
                            objColorUtilsCompanion13 = obj12;
                            objColorUtilsCompanion12 = obj13;
                            obj7 = objColorUtilsCompanion28;
                            i8 |= i2;
                            obj12 = objColorUtilsCompanion13;
                            obj13 = objColorUtilsCompanion12;
                            objColorUtilsCompanion27 = obj6;
                            objColorUtilsCompanion28 = obj7;
                            objIsEnabledMessage3 = obj5;
                            i7 = 18;
                            break;
                        case 18:
                            objIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i7, new ArrayListSerializer(StringSerializer.INSTANCE), objIsEnabledMessage3);
                            i8 |= 262144;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                Object obj17 = objIsEnabledMessage3;
                obj = obj13;
                Object obj18 = obj14;
                Object obj19 = objColorUtilsCompanion20;
                obj2 = objIsEnabledMessage4;
                obj3 = objColorUtilsCompanion22;
                z = zIsEnabledMessage6;
                i = i8;
                objColorUtilsCompanion3 = obj18;
                objColorUtilsCompanion4 = objColorUtilsCompanion23;
                objColorUtilsCompanion5 = objColorUtilsCompanion24;
                objColorUtilsCompanion6 = objColorUtilsCompanion25;
                objColorUtilsCompanion7 = objColorUtilsCompanion26;
                obj4 = objColorUtilsCompanion27;
                objColorUtilsCompanion8 = objColorUtilsCompanion28;
                objIsEnabledMessage = obj17;
                objColorUtilsCompanion9 = obj19;
                z2 = zIsEnabledMessage5;
                objColorUtilsCompanion10 = objColorUtilsCompanion21;
                objColorUtilsCompanion11 = obj12;
                z3 = zIsEnabledMessage4;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new l0(i, (List) obj2, (String) objColorUtilsCompanion7, (List) objColorUtilsCompanion11, (List) obj4, (Integer) obj, (List) objColorUtilsCompanion8, (f) objColorUtilsCompanion6, (f) objColorUtilsCompanion5, (f) objColorUtilsCompanion3, (f) objColorUtilsCompanion2, (f) objColorUtilsCompanion4, (f) objColorUtilsCompanion10, (f) objColorUtilsCompanion, (f) obj3, z2, z3, z, (Boolean) objColorUtilsCompanion9, (List) objIsEnabledMessage, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
        @Override // kotlinx.serialization.SerializationStrategy
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void serialize(kotlinx.serialization.encoding.Encoder r6, java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.l0.a.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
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
        StringBuilder sb = new StringBuilder("StorylyImageQuizLayer(imageUrlList=");
        sb.append(this.a);
        sb.append(", quizTitle=");
        sb.append((Object) this.b);
        sb.append(", optionTextList=");
        sb.append(this.c);
        sb.append(", altTextList=");
        sb.append(this.d);
        sb.append(", quizAnswer=");
        sb.append(this.e);
        sb.append(", quizOptionVoteCounts=");
        sb.append(this.f);
        sb.append(", quizBgColor=");
        sb.append(this.g);
        sb.append(", quizTitleColor=");
        sb.append(this.h);
        sb.append(", quizTitleBgColor=");
        sb.append(this.i);
        sb.append(", correctOptionBorderColor=");
        sb.append(this.j);
        sb.append(", wrongOptionBorderColor=");
        sb.append(this.k);
        sb.append(", pollBarBorderColor=");
        sb.append(this.l);
        sb.append(", pollBarSelectionBorderColor=");
        sb.append(this.m);
        sb.append(", imageQuizBorderColor=");
        sb.append(this.n);
        sb.append(", isBold=");
        sb.append(this.f45o);
        sb.append(", isItalic=");
        sb.append(this.p);
        sb.append(", isResult=");
        sb.append(this.q);
        sb.append(", _percentVisible=");
        sb.append(this.r);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Intrinsics.areEqual(this.a, l0Var.a) && Intrinsics.areEqual(this.b, l0Var.b) && Intrinsics.areEqual(this.c, l0Var.c) && Intrinsics.areEqual(this.d, l0Var.d) && Intrinsics.areEqual(this.e, l0Var.e) && Intrinsics.areEqual(this.f, l0Var.f) && Intrinsics.areEqual(this.g, l0Var.g) && Intrinsics.areEqual(this.h, l0Var.h) && Intrinsics.areEqual(this.i, l0Var.i) && Intrinsics.areEqual(this.j, l0Var.j) && Intrinsics.areEqual(this.k, l0Var.k) && Intrinsics.areEqual(this.l, l0Var.l) && Intrinsics.areEqual(this.m, l0Var.m) && Intrinsics.areEqual(this.n, l0Var.n) && this.f45o == l0Var.f45o && this.p == l0Var.p && this.q == l0Var.q && Intrinsics.areEqual(this.r, l0Var.r);
    }
}
