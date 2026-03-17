package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryPollComponent;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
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
public final class s0 extends p0 {
    public final f A;
    public int a;
    public int b;
    public final String c;
    public final String d;
    public final String e;
    public final float f;
    public final String g;
    public final int h;
    public final boolean i;
    public final f j;
    public final f k;
    public f l;
    public f m;
    public final f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f51o;
    public final f p;
    public final f q;
    public final f r;
    public final f s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f52x;
    public final boolean y;
    public final f z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ s0(int i, @SerialName @Required int i2, @SerialName @Required int i3, @SerialName @Required String str, @SerialName @Required String str2, @SerialName @Required String str3, @SerialName @Required float f, @SerialName String str4, @SerialName int i4, @SerialName boolean z, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName f fVar6, @SerialName f fVar7, @SerialName f fVar8, @SerialName f fVar9, @SerialName f fVar10, @SerialName boolean z2, @SerialName boolean z3, @SerialName boolean z4, @SerialName boolean z5, @SerialName boolean z6, @SerialName boolean z7, f fVar11, f fVar12, SerializationConstructorMarker serializationConstructorMarker) {
        f fVarB;
        super(i);
        if (63 != (i & 63)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 63, a.a.getIsEnabledMessageCompanion());
        }
        this.a = i2;
        this.b = i3;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = f;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        this.h = (i & 128) == 0 ? 2 : i4;
        if ((i & 256) == 0) {
            this.i = true;
        } else {
            this.i = z;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = fVar2;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = fVar3;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = fVar4;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = fVar5;
        }
        if ((i & 16384) == 0) {
            this.f51o = null;
        } else {
            this.f51o = fVar6;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = fVar7;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = fVar8;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = fVar9;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = fVar10;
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
            this.v = true;
        } else {
            this.v = z4;
        }
        if ((4194304 & i) == 0) {
            this.w = false;
        } else {
            this.w = z5;
        }
        if ((8388608 & i) == 0) {
            this.f52x = false;
        } else {
            this.f52x = z6;
        }
        if ((16777216 & i) == 0) {
            this.y = true;
        } else {
            this.y = z7;
        }
        this.z = (33554432 & i) == 0 ? Intrinsics.areEqual(this.g, "Dark") ? new f(-16777216) : new f(-1) : fVar11;
        if ((i & 67108864) == 0) {
            fVarB = (Intrinsics.areEqual(this.g, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_CCFFFFFF : com.appsamurai.storyly.config.styling.a.COLOR_CC000000).b();
        } else {
            fVarB = fVar12;
        }
        this.A = fVarB;
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryPollComponent(q0Var.i, this.e, CollectionsKt.listOf((Object[]) new String[]{this.c, this.d}), -1, q0Var.f50o);
    }

    public final f b() {
        f fVar = this.m;
        return fVar == null ? new f(com.appsamurai.storyly.util.g.a(d().a, 0.166f)) : fVar;
    }

    public final f c() {
        f fVar = this.q;
        return fVar == null ? d() : fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [int] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [int] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [int] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    public final int hashCode() {
        int i = this.a;
        int i2 = this.b;
        int iHashCode = this.c.hashCode();
        int iHashCode2 = this.d.hashCode();
        int iHashCode3 = this.e.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.f);
        String str = this.g;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        int i3 = this.h;
        boolean z = this.i;
        ?? r10 = z;
        if (z) {
            r10 = 1;
        }
        f fVar = this.j;
        int i4 = fVar == null ? 0 : fVar.a;
        f fVar2 = this.k;
        int i5 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.l;
        int i6 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.m;
        int i7 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.n;
        int i8 = fVar5 == null ? 0 : fVar5.a;
        f fVar6 = this.f51o;
        int i9 = fVar6 == null ? 0 : fVar6.a;
        f fVar7 = this.p;
        int i10 = fVar7 == null ? 0 : fVar7.a;
        f fVar8 = this.q;
        int i11 = fVar8 == null ? 0 : fVar8.a;
        f fVar9 = this.r;
        int i12 = fVar9 == null ? 0 : fVar9.a;
        f fVar10 = this.s;
        int i13 = fVar10 != null ? fVar10.a : 0;
        boolean z2 = this.t;
        ?? r21 = z2 ? 1 : z2;
        boolean z3 = this.u;
        ?? r22 = z3 ? 1 : z3;
        boolean z4 = this.v;
        ?? r23 = z4 ? 1 : z4;
        boolean z5 = this.w;
        ?? r24 = z5 ? 1 : z5;
        boolean z6 = this.f52x;
        ?? r25 = z6 ? 1 : z6;
        boolean z7 = this.y;
        ?? r11 = z7;
        if (z7) {
            r11 = 1;
        }
        return (((((((((((((((((((((((((((((((((((((((((((((((i * 31) + i2) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iFloatToIntBits) * 31) + iHashCode4) * 31) + i3) * 31) + r10) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + i9) * 31) + i10) * 31) + i11) * 31) + i12) * 31) + i13) * 31) + r21) * 31) + r22) * 31) + r23) * 31) + r24) * 31) + r25) * 31) + r11;
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var, int i) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryPollComponent(q0Var.i, this.e, CollectionsKt.listOf((Object[]) new String[]{this.c, this.d}), i, q0Var.f50o);
    }

    public final f a() {
        f fVar = this.p;
        return fVar == null ? d() : fVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyPollLayer(leftOptionVoteCount=");
        sb.append(this.a);
        sb.append(", rightOptionVoteCount=");
        sb.append(this.b);
        sb.append(", leftOptionText=");
        sb.append(this.c);
        sb.append(", rightOptionText=");
        sb.append(this.d);
        sb.append(", pollText=");
        sb.append(this.e);
        sb.append(", optionsButtonHeight=");
        sb.append(this.f);
        sb.append(", theme=");
        sb.append((Object) this.g);
        sb.append(", scale=");
        sb.append(this.h);
        sb.append(", hasTitle=");
        sb.append(this.i);
        sb.append(", primaryColor=");
        sb.append(this.j);
        sb.append(", secondaryColor=");
        sb.append(this.k);
        sb.append(", pollBorderColor=");
        sb.append(this.l);
        sb.append(", pollMiddleColor=");
        sb.append(this.m);
        sb.append(", pollTextColor=");
        sb.append(this.n);
        sb.append(", pollTextShadowColor=");
        sb.append(this.f51o);
        sb.append(", leftOptionTextColor=");
        sb.append(this.p);
        sb.append(", rightOptionTextColor=");
        sb.append(this.q);
        sb.append(", optionPercentageColor=");
        sb.append(this.r);
        sb.append(", optionsButtonColor=");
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
        sb.append(this.f52x);
        sb.append(", percentVisible=");
        sb.append(this.y);
        sb.append(')');
        return sb.toString();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<s0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyPollLayer", aVar, 27);
            pluginGeneratedSerialDescriptor.ColorUtils("l_o_vote_count", false);
            pluginGeneratedSerialDescriptor.ColorUtils("r_o_vote_count", false);
            pluginGeneratedSerialDescriptor.ColorUtils("l_o_text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("r_o_text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("p_text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("o_h", false);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", true);
            pluginGeneratedSerialDescriptor.ColorUtils("scale", true);
            pluginGeneratedSerialDescriptor.ColorUtils("has_title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("primary_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("secondary_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_middle_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_text_shadow_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("l_o_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_o_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("o_percentage_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("o_button_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_option_is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_option_is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_result", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_p_v", true);
            pluginGeneratedSerialDescriptor.ColorUtils("defaultPrimaryColor", true);
            pluginGeneratedSerialDescriptor.ColorUtils("defaultSecondaryColor", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            IntSerializer intSerializer = IntSerializer.INSTANCE;
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{intSerializer, intSerializer, stringSerializer, stringSerializer, stringSerializer, FloatSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, aVar, aVar};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            boolean zIsEnabledMessage;
            boolean zIsEnabledMessage2;
            int iWakelockPlusApiCompanion;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objIsEnabledMessage;
            String strToggleMessageCompanion;
            boolean z;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object obj;
            Object objColorUtilsCompanion6;
            Object objColorUtilsCompanion7;
            Object obj2;
            boolean z2;
            boolean z3;
            int i;
            float f;
            boolean z4;
            int i2;
            int i3;
            String str;
            String str2;
            Object objColorUtilsCompanion8;
            boolean z5;
            Object obj3;
            Object obj4;
            Object obj5;
            boolean zIsEnabledMessage3;
            Object obj6;
            Object obj7;
            int iWakelockPlusApiCompanion2;
            int i4;
            int i5;
            int i6;
            boolean z6;
            int i7;
            float f2;
            Object obj8;
            Object obj9;
            Object obj10;
            Object obj11;
            int i8;
            int i9;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                int iWakelockPlusApiCompanion3 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 0);
                int iWakelockPlusApiCompanion4 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 1);
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 3);
                String strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 4);
                float fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 5);
                Object objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, null);
                int iWakelockPlusApiCompanion5 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 7);
                boolean zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8);
                f.a aVar = f.b;
                Object objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                Object objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, aVar, null);
                Object objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, aVar, null);
                objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, aVar, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, aVar, null);
                Object objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, aVar, null);
                objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, aVar, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, aVar, null);
                Object objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, aVar, null);
                boolean zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 19);
                obj3 = objColorUtilsCompanion14;
                boolean zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 20);
                boolean zIsEnabledMessage7 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 21);
                boolean zIsEnabledMessage8 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 22);
                boolean zIsEnabledMessage9 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 23);
                boolean zIsEnabledMessage10 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 24);
                Object objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 25, aVar, null);
                Object objIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 26, aVar, null);
                z3 = zIsEnabledMessage6;
                strToggleMessageCompanion = strToggleMessageCompanion4;
                z4 = zIsEnabledMessage4;
                str2 = strToggleMessageCompanion2;
                i2 = iWakelockPlusApiCompanion4;
                zIsEnabledMessage = zIsEnabledMessage5;
                objColorUtilsCompanion2 = objColorUtilsCompanion11;
                objColorUtilsCompanion3 = objColorUtilsCompanion10;
                iWakelockPlusApiCompanion = iWakelockPlusApiCompanion5;
                z2 = zIsEnabledMessage7;
                i = iWakelockPlusApiCompanion3;
                objIsEnabledMessage = objIsEnabledMessage2;
                z5 = zIsEnabledMessage8;
                z = zIsEnabledMessage9;
                zIsEnabledMessage2 = zIsEnabledMessage10;
                f = fColorUtils;
                str = strToggleMessageCompanion3;
                i3 = 134217727;
                objColorUtilsCompanion = objColorUtilsCompanion13;
                obj = objColorUtilsCompanion9;
                obj4 = objIsEnabledMessage3;
                obj2 = objColorUtilsCompanion12;
            } else {
                Object objColorUtilsCompanion15 = null;
                boolean zIsEnabledMessage11 = false;
                boolean zIsEnabledMessage12 = false;
                boolean zIsEnabledMessage13 = false;
                int iWakelockPlusApiCompanion6 = 0;
                boolean zIsEnabledMessage14 = false;
                int i10 = 0;
                int i11 = 0;
                zIsEnabledMessage = false;
                zIsEnabledMessage2 = false;
                iWakelockPlusApiCompanion = 0;
                boolean z7 = true;
                Object objColorUtilsCompanion16 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion17 = null;
                Object objIsEnabledMessage4 = null;
                objColorUtilsCompanion2 = null;
                objColorUtilsCompanion3 = null;
                Object objColorUtilsCompanion18 = null;
                Object objColorUtilsCompanion19 = null;
                Object objColorUtilsCompanion20 = null;
                objIsEnabledMessage = null;
                String strToggleMessageCompanion5 = null;
                strToggleMessageCompanion = null;
                String strToggleMessageCompanion6 = null;
                Object obj12 = null;
                float fColorUtils2 = 0.0f;
                boolean z8 = false;
                Object objColorUtilsCompanion21 = null;
                while (z7) {
                    int iWakelockPlusApiCompanion7 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion7) {
                        case -1:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj13 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            z7 = false;
                            obj7 = obj13;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 0:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj14 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            iWakelockPlusApiCompanion6 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 0);
                            obj7 = obj14;
                            iWakelockPlusApiCompanion2 = i10;
                            i4 = 1;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i12 = iWakelockPlusApiCompanion6;
                            boolean z9 = zIsEnabledMessage13;
                            boolean z10 = zIsEnabledMessage12;
                            boolean z11 = zIsEnabledMessage11;
                            Object obj15 = objIsEnabledMessage;
                            Object obj16 = objColorUtilsCompanion20;
                            Object obj17 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17;
                            objColorUtilsCompanion20 = obj16;
                            objIsEnabledMessage = obj15;
                            zIsEnabledMessage11 = z11;
                            zIsEnabledMessage12 = z10;
                            zIsEnabledMessage13 = z9;
                            iWakelockPlusApiCompanion6 = i12;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 1:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj18 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            obj7 = obj18;
                            iWakelockPlusApiCompanion2 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 1);
                            i4 = 2;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i122 = iWakelockPlusApiCompanion6;
                            boolean z92 = zIsEnabledMessage13;
                            boolean z102 = zIsEnabledMessage12;
                            boolean z112 = zIsEnabledMessage11;
                            Object obj152 = objIsEnabledMessage;
                            Object obj162 = objColorUtilsCompanion20;
                            Object obj172 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172;
                            objColorUtilsCompanion20 = obj162;
                            objIsEnabledMessage = obj152;
                            zIsEnabledMessage11 = z112;
                            zIsEnabledMessage12 = z102;
                            zIsEnabledMessage13 = z92;
                            iWakelockPlusApiCompanion6 = i122;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 2:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj19 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            strToggleMessageCompanion6 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                            obj7 = obj19;
                            iWakelockPlusApiCompanion2 = i10;
                            i4 = 4;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i1222 = iWakelockPlusApiCompanion6;
                            boolean z922 = zIsEnabledMessage13;
                            boolean z1022 = zIsEnabledMessage12;
                            boolean z1122 = zIsEnabledMessage11;
                            Object obj1522 = objIsEnabledMessage;
                            Object obj1622 = objColorUtilsCompanion20;
                            Object obj1722 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722;
                            objColorUtilsCompanion20 = obj1622;
                            objIsEnabledMessage = obj1522;
                            zIsEnabledMessage11 = z1122;
                            zIsEnabledMessage12 = z1022;
                            zIsEnabledMessage13 = z922;
                            iWakelockPlusApiCompanion6 = i1222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 3:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj20 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            strToggleMessageCompanion5 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 3);
                            obj7 = obj20;
                            iWakelockPlusApiCompanion2 = i10;
                            i4 = 8;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i12222 = iWakelockPlusApiCompanion6;
                            boolean z9222 = zIsEnabledMessage13;
                            boolean z10222 = zIsEnabledMessage12;
                            boolean z11222 = zIsEnabledMessage11;
                            Object obj15222 = objIsEnabledMessage;
                            Object obj16222 = objColorUtilsCompanion20;
                            Object obj17222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222;
                            objColorUtilsCompanion20 = obj16222;
                            objIsEnabledMessage = obj15222;
                            zIsEnabledMessage11 = z11222;
                            zIsEnabledMessage12 = z10222;
                            zIsEnabledMessage13 = z9222;
                            iWakelockPlusApiCompanion6 = i12222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 4:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj21 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 4);
                            obj7 = obj21;
                            iWakelockPlusApiCompanion2 = i10;
                            i4 = 16;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i122222 = iWakelockPlusApiCompanion6;
                            boolean z92222 = zIsEnabledMessage13;
                            boolean z102222 = zIsEnabledMessage12;
                            boolean z112222 = zIsEnabledMessage11;
                            Object obj152222 = objIsEnabledMessage;
                            Object obj162222 = objColorUtilsCompanion20;
                            Object obj172222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222;
                            objColorUtilsCompanion20 = obj162222;
                            objIsEnabledMessage = obj152222;
                            zIsEnabledMessage11 = z112222;
                            zIsEnabledMessage12 = z102222;
                            zIsEnabledMessage13 = z92222;
                            iWakelockPlusApiCompanion6 = i122222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 5:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj22 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 5);
                            obj7 = obj22;
                            i4 = 32;
                            iWakelockPlusApiCompanion2 = i10;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i1222222 = iWakelockPlusApiCompanion6;
                            boolean z922222 = zIsEnabledMessage13;
                            boolean z1022222 = zIsEnabledMessage12;
                            boolean z1122222 = zIsEnabledMessage11;
                            Object obj1522222 = objIsEnabledMessage;
                            Object obj1622222 = objColorUtilsCompanion20;
                            Object obj1722222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222;
                            objColorUtilsCompanion20 = obj1622222;
                            objIsEnabledMessage = obj1522222;
                            zIsEnabledMessage11 = z1122222;
                            zIsEnabledMessage12 = z1022222;
                            zIsEnabledMessage13 = z922222;
                            iWakelockPlusApiCompanion6 = i1222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 6:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            Object obj23 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            Object objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, obj23);
                            i4 = 64;
                            obj7 = objColorUtilsCompanion22;
                            iWakelockPlusApiCompanion2 = i10;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i12222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222 = zIsEnabledMessage13;
                            boolean z10222222 = zIsEnabledMessage12;
                            boolean z11222222 = zIsEnabledMessage11;
                            Object obj15222222 = objIsEnabledMessage;
                            Object obj16222222 = objColorUtilsCompanion20;
                            Object obj17222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222;
                            objColorUtilsCompanion20 = obj16222222;
                            objIsEnabledMessage = obj15222222;
                            zIsEnabledMessage11 = z11222222;
                            zIsEnabledMessage12 = z10222222;
                            zIsEnabledMessage13 = z9222222;
                            iWakelockPlusApiCompanion6 = i12222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 7:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 7);
                            i5 = 128;
                            obj7 = obj12;
                            i4 = i5;
                            obj6 = objColorUtilsCompanion21;
                            iWakelockPlusApiCompanion2 = i10;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i122222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222 = zIsEnabledMessage13;
                            boolean z102222222 = zIsEnabledMessage12;
                            boolean z112222222 = zIsEnabledMessage11;
                            Object obj152222222 = objIsEnabledMessage;
                            Object obj162222222 = objColorUtilsCompanion20;
                            Object obj172222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222;
                            objColorUtilsCompanion20 = obj162222222;
                            objIsEnabledMessage = obj152222222;
                            zIsEnabledMessage11 = z112222222;
                            zIsEnabledMessage12 = z102222222;
                            zIsEnabledMessage13 = z92222222;
                            iWakelockPlusApiCompanion6 = i122222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 8:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage14 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8);
                            i5 = 256;
                            obj7 = obj12;
                            i4 = i5;
                            obj6 = objColorUtilsCompanion21;
                            iWakelockPlusApiCompanion2 = i10;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i1222222222 = iWakelockPlusApiCompanion6;
                            boolean z922222222 = zIsEnabledMessage13;
                            boolean z1022222222 = zIsEnabledMessage12;
                            boolean z1122222222 = zIsEnabledMessage11;
                            Object obj1522222222 = objIsEnabledMessage;
                            Object obj1622222222 = objColorUtilsCompanion20;
                            Object obj1722222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222222;
                            objColorUtilsCompanion20 = obj1622222222;
                            objIsEnabledMessage = obj1522222222;
                            zIsEnabledMessage11 = z1122222222;
                            zIsEnabledMessage12 = z1022222222;
                            zIsEnabledMessage13 = z922222222;
                            iWakelockPlusApiCompanion6 = i1222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 9:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, f.b, objColorUtilsCompanion3);
                            i6 = 512;
                            i5 = i6;
                            obj7 = obj12;
                            i4 = i5;
                            obj6 = objColorUtilsCompanion21;
                            iWakelockPlusApiCompanion2 = i10;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i12222222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222222 = zIsEnabledMessage13;
                            boolean z10222222222 = zIsEnabledMessage12;
                            boolean z11222222222 = zIsEnabledMessage11;
                            Object obj15222222222 = objIsEnabledMessage;
                            Object obj16222222222 = objColorUtilsCompanion20;
                            Object obj17222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222222;
                            objColorUtilsCompanion20 = obj16222222222;
                            objIsEnabledMessage = obj15222222222;
                            zIsEnabledMessage11 = z11222222222;
                            zIsEnabledMessage12 = z10222222222;
                            zIsEnabledMessage13 = z9222222222;
                            iWakelockPlusApiCompanion6 = i12222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 10:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, f.b, objColorUtilsCompanion2);
                            i6 = 1024;
                            i5 = i6;
                            obj7 = obj12;
                            i4 = i5;
                            obj6 = objColorUtilsCompanion21;
                            iWakelockPlusApiCompanion2 = i10;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i122222222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222222 = zIsEnabledMessage13;
                            boolean z102222222222 = zIsEnabledMessage12;
                            boolean z112222222222 = zIsEnabledMessage11;
                            Object obj152222222222 = objIsEnabledMessage;
                            Object obj162222222222 = objColorUtilsCompanion20;
                            Object obj172222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222222;
                            objColorUtilsCompanion20 = obj162222222222;
                            objIsEnabledMessage = obj152222222222;
                            zIsEnabledMessage11 = z112222222222;
                            zIsEnabledMessage12 = z102222222222;
                            zIsEnabledMessage13 = z92222222222;
                            iWakelockPlusApiCompanion6 = i122222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 11:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, f.b, objColorUtilsCompanion15);
                            i4 = 2048;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i1222222222222 = iWakelockPlusApiCompanion6;
                            boolean z922222222222 = zIsEnabledMessage13;
                            boolean z1022222222222 = zIsEnabledMessage12;
                            boolean z1122222222222 = zIsEnabledMessage11;
                            Object obj1522222222222 = objIsEnabledMessage;
                            Object obj1622222222222 = objColorUtilsCompanion20;
                            Object obj1722222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222222222;
                            objColorUtilsCompanion20 = obj1622222222222;
                            objIsEnabledMessage = obj1522222222222;
                            zIsEnabledMessage11 = z1122222222222;
                            zIsEnabledMessage12 = z1022222222222;
                            zIsEnabledMessage13 = z922222222222;
                            iWakelockPlusApiCompanion6 = i1222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 12:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, f.b, objColorUtilsCompanion20);
                            i7 = 4096;
                            Object obj24 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj24;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i12222222222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222222222 = zIsEnabledMessage13;
                            boolean z10222222222222 = zIsEnabledMessage12;
                            boolean z11222222222222 = zIsEnabledMessage11;
                            Object obj15222222222222 = objIsEnabledMessage;
                            Object obj16222222222222 = objColorUtilsCompanion20;
                            Object obj17222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222222222;
                            objColorUtilsCompanion20 = obj16222222222222;
                            objIsEnabledMessage = obj15222222222222;
                            zIsEnabledMessage11 = z11222222222222;
                            zIsEnabledMessage12 = z10222222222222;
                            zIsEnabledMessage13 = z9222222222222;
                            iWakelockPlusApiCompanion6 = i12222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 13:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, f.b, objColorUtilsCompanion19);
                            i4 = 8192;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i122222222222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222222222 = zIsEnabledMessage13;
                            boolean z102222222222222 = zIsEnabledMessage12;
                            boolean z112222222222222 = zIsEnabledMessage11;
                            Object obj152222222222222 = objIsEnabledMessage;
                            Object obj162222222222222 = objColorUtilsCompanion20;
                            Object obj172222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222222222;
                            objColorUtilsCompanion20 = obj162222222222222;
                            objIsEnabledMessage = obj152222222222222;
                            zIsEnabledMessage11 = z112222222222222;
                            zIsEnabledMessage12 = z102222222222222;
                            zIsEnabledMessage13 = z92222222222222;
                            iWakelockPlusApiCompanion6 = i122222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 14:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, f.b, objColorUtilsCompanion18);
                            i4 = 16384;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = objColorUtilsCompanion21;
                            z6 = zIsEnabledMessage14;
                            f2 = fColorUtils2;
                            int i1222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z922222222222222 = zIsEnabledMessage13;
                            boolean z1022222222222222 = zIsEnabledMessage12;
                            boolean z1122222222222222 = zIsEnabledMessage11;
                            Object obj1522222222222222 = objIsEnabledMessage;
                            Object obj1622222222222222 = objColorUtilsCompanion20;
                            Object obj1722222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222222222222;
                            objColorUtilsCompanion20 = obj1622222222222222;
                            objIsEnabledMessage = obj1522222222222222;
                            zIsEnabledMessage11 = z1122222222222222;
                            zIsEnabledMessage12 = z1022222222222222;
                            zIsEnabledMessage13 = z922222222222222;
                            iWakelockPlusApiCompanion6 = i1222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 15:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, f.b, objColorUtilsCompanion);
                            i7 = 32768;
                            Object obj242 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj242;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i12222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222222222222 = zIsEnabledMessage13;
                            boolean z10222222222222222 = zIsEnabledMessage12;
                            boolean z11222222222222222 = zIsEnabledMessage11;
                            Object obj15222222222222222 = objIsEnabledMessage;
                            Object obj16222222222222222 = objColorUtilsCompanion20;
                            Object obj17222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222222222222;
                            objColorUtilsCompanion20 = obj16222222222222222;
                            objIsEnabledMessage = obj15222222222222222;
                            zIsEnabledMessage11 = z11222222222222222;
                            zIsEnabledMessage12 = z10222222222222222;
                            zIsEnabledMessage13 = z9222222222222222;
                            iWakelockPlusApiCompanion6 = i12222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 16:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, f.b, objColorUtilsCompanion21);
                            i7 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            Object obj2422 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj2422;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i122222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222222222222 = zIsEnabledMessage13;
                            boolean z102222222222222222 = zIsEnabledMessage12;
                            boolean z112222222222222222 = zIsEnabledMessage11;
                            Object obj152222222222222222 = objIsEnabledMessage;
                            Object obj162222222222222222 = objColorUtilsCompanion20;
                            Object obj172222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222222222222;
                            objColorUtilsCompanion20 = obj162222222222222222;
                            objIsEnabledMessage = obj152222222222222222;
                            zIsEnabledMessage11 = z112222222222222222;
                            zIsEnabledMessage12 = z102222222222222222;
                            zIsEnabledMessage13 = z92222222222222222;
                            iWakelockPlusApiCompanion6 = i122222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 17:
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, f.b, objColorUtilsCompanion17);
                            i7 = 131072;
                            Object obj24222 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj24222;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i1222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z922222222222222222 = zIsEnabledMessage13;
                            boolean z1022222222222222222 = zIsEnabledMessage12;
                            boolean z1122222222222222222 = zIsEnabledMessage11;
                            Object obj1522222222222222222 = objIsEnabledMessage;
                            Object obj1622222222222222222 = objColorUtilsCompanion20;
                            Object obj1722222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222222222222222;
                            objColorUtilsCompanion20 = obj1622222222222222222;
                            objIsEnabledMessage = obj1522222222222222222;
                            zIsEnabledMessage11 = z1122222222222222222;
                            zIsEnabledMessage12 = z1022222222222222222;
                            zIsEnabledMessage13 = z922222222222222222;
                            iWakelockPlusApiCompanion6 = i1222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 18:
                            zIsEnabledMessage3 = z8;
                            obj5 = objIsEnabledMessage4;
                            objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, f.b, objColorUtilsCompanion16);
                            i7 = 262144;
                            Object obj242222 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj242222;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i12222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222222222222222 = zIsEnabledMessage13;
                            boolean z10222222222222222222 = zIsEnabledMessage12;
                            boolean z11222222222222222222 = zIsEnabledMessage11;
                            Object obj15222222222222222222 = objIsEnabledMessage;
                            Object obj16222222222222222222 = objColorUtilsCompanion20;
                            Object obj17222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222222222222222;
                            objColorUtilsCompanion20 = obj16222222222222222222;
                            objIsEnabledMessage = obj15222222222222222222;
                            zIsEnabledMessage11 = z11222222222222222222;
                            zIsEnabledMessage12 = z10222222222222222222;
                            zIsEnabledMessage13 = z9222222222222222222;
                            iWakelockPlusApiCompanion6 = i12222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 19:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 19);
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = 524288;
                            obj5 = objIsEnabledMessage4;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i122222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222222222222222 = zIsEnabledMessage13;
                            boolean z102222222222222222222 = zIsEnabledMessage12;
                            boolean z112222222222222222222 = zIsEnabledMessage11;
                            Object obj152222222222222222222 = objIsEnabledMessage;
                            Object obj162222222222222222222 = objColorUtilsCompanion20;
                            Object obj172222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222222222222222;
                            objColorUtilsCompanion20 = obj162222222222222222222;
                            objIsEnabledMessage = obj152222222222222222222;
                            zIsEnabledMessage11 = z112222222222222222222;
                            zIsEnabledMessage12 = z102222222222222222222;
                            zIsEnabledMessage13 = z92222222222222222222;
                            iWakelockPlusApiCompanion6 = i122222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 20:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage13 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 20);
                            i9 = 1048576;
                            obj8 = objColorUtilsCompanion17;
                            obj5 = objIsEnabledMessage4;
                            obj9 = objColorUtilsCompanion;
                            obj10 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i9;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i1222222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z922222222222222222222 = zIsEnabledMessage13;
                            boolean z1022222222222222222222 = zIsEnabledMessage12;
                            boolean z1122222222222222222222 = zIsEnabledMessage11;
                            Object obj1522222222222222222222 = objIsEnabledMessage;
                            Object obj1622222222222222222222 = objColorUtilsCompanion20;
                            Object obj1722222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222222222222222222;
                            objColorUtilsCompanion20 = obj1622222222222222222222;
                            objIsEnabledMessage = obj1522222222222222222222;
                            zIsEnabledMessage11 = z1122222222222222222222;
                            zIsEnabledMessage12 = z1022222222222222222222;
                            zIsEnabledMessage13 = z922222222222222222222;
                            iWakelockPlusApiCompanion6 = i1222222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 21:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage12 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 21);
                            i7 = 2097152;
                            obj5 = objIsEnabledMessage4;
                            Object obj2422222 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj2422222;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i12222222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222222222222222222 = zIsEnabledMessage13;
                            boolean z10222222222222222222222 = zIsEnabledMessage12;
                            boolean z11222222222222222222222 = zIsEnabledMessage11;
                            Object obj15222222222222222222222 = objIsEnabledMessage;
                            Object obj16222222222222222222222 = objColorUtilsCompanion20;
                            Object obj17222222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222222222222222222;
                            objColorUtilsCompanion20 = obj16222222222222222222222;
                            objIsEnabledMessage = obj15222222222222222222222;
                            zIsEnabledMessage11 = z11222222222222222222222;
                            zIsEnabledMessage12 = z10222222222222222222222;
                            zIsEnabledMessage13 = z9222222222222222222222;
                            iWakelockPlusApiCompanion6 = i12222222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 22:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage11 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 22);
                            i7 = ErrorCode.YT_SDK_VERIFY_ERROR;
                            obj5 = objIsEnabledMessage4;
                            Object obj24222222 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj24222222;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i122222222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222222222222222222 = zIsEnabledMessage13;
                            boolean z102222222222222222222222 = zIsEnabledMessage12;
                            boolean z112222222222222222222222 = zIsEnabledMessage11;
                            Object obj152222222222222222222222 = objIsEnabledMessage;
                            Object obj162222222222222222222222 = objColorUtilsCompanion20;
                            Object obj172222222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222222222222222222;
                            objColorUtilsCompanion20 = obj162222222222222222222222;
                            objIsEnabledMessage = obj152222222222222222222222;
                            zIsEnabledMessage11 = z112222222222222222222222;
                            zIsEnabledMessage12 = z102222222222222222222222;
                            zIsEnabledMessage13 = z92222222222222222222222;
                            iWakelockPlusApiCompanion6 = i122222222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 23:
                            i9 = 8388608;
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 23);
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i9;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i1222222222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z922222222222222222222222 = zIsEnabledMessage13;
                            boolean z1022222222222222222222222 = zIsEnabledMessage12;
                            boolean z1122222222222222222222222 = zIsEnabledMessage11;
                            Object obj1522222222222222222222222 = objIsEnabledMessage;
                            Object obj1622222222222222222222222 = objColorUtilsCompanion20;
                            Object obj1722222222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj1722222222222222222222222;
                            objColorUtilsCompanion20 = obj1622222222222222222222222;
                            objIsEnabledMessage = obj1522222222222222222222222;
                            zIsEnabledMessage11 = z1122222222222222222222222;
                            zIsEnabledMessage12 = z1022222222222222222222222;
                            zIsEnabledMessage13 = z922222222222222222222222;
                            iWakelockPlusApiCompanion6 = i1222222222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 24:
                            zIsEnabledMessage3 = z8;
                            i9 = 16777216;
                            obj5 = objIsEnabledMessage4;
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 24);
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i9;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i12222222222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z9222222222222222222222222 = zIsEnabledMessage13;
                            boolean z10222222222222222222222222 = zIsEnabledMessage12;
                            boolean z11222222222222222222222222 = zIsEnabledMessage11;
                            Object obj15222222222222222222222222 = objIsEnabledMessage;
                            Object obj16222222222222222222222222 = objColorUtilsCompanion20;
                            Object obj17222222222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj17222222222222222222222222;
                            objColorUtilsCompanion20 = obj16222222222222222222222222;
                            objIsEnabledMessage = obj15222222222222222222222222;
                            zIsEnabledMessage11 = z11222222222222222222222222;
                            zIsEnabledMessage12 = z10222222222222222222222222;
                            zIsEnabledMessage13 = z9222222222222222222222222;
                            iWakelockPlusApiCompanion6 = i12222222222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 25:
                            zIsEnabledMessage3 = z8;
                            objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 25, f.b, objIsEnabledMessage);
                            i7 = 33554432;
                            obj5 = objIsEnabledMessage4;
                            Object obj242222222 = objColorUtilsCompanion16;
                            obj11 = objColorUtilsCompanion21;
                            i8 = i7;
                            obj8 = objColorUtilsCompanion17;
                            obj9 = objColorUtilsCompanion;
                            obj10 = obj242222222;
                            iWakelockPlusApiCompanion2 = i10;
                            obj7 = obj12;
                            obj6 = obj11;
                            objColorUtilsCompanion16 = obj10;
                            objColorUtilsCompanion = obj9;
                            objColorUtilsCompanion17 = obj8;
                            z6 = zIsEnabledMessage14;
                            i4 = i8;
                            f2 = fColorUtils2;
                            int i122222222222222222222222222 = iWakelockPlusApiCompanion6;
                            boolean z92222222222222222222222222 = zIsEnabledMessage13;
                            boolean z102222222222222222222222222 = zIsEnabledMessage12;
                            boolean z112222222222222222222222222 = zIsEnabledMessage11;
                            Object obj152222222222222222222222222 = objIsEnabledMessage;
                            Object obj162222222222222222222222222 = objColorUtilsCompanion20;
                            Object obj172222222222222222222222222 = objColorUtilsCompanion19;
                            i11 |= i4;
                            zIsEnabledMessage2 = zIsEnabledMessage2;
                            objColorUtilsCompanion15 = objColorUtilsCompanion15;
                            objColorUtilsCompanion18 = objColorUtilsCompanion18;
                            objColorUtilsCompanion19 = obj172222222222222222222222222;
                            objColorUtilsCompanion20 = obj162222222222222222222222222;
                            objIsEnabledMessage = obj152222222222222222222222222;
                            zIsEnabledMessage11 = z112222222222222222222222222;
                            zIsEnabledMessage12 = z102222222222222222222222222;
                            zIsEnabledMessage13 = z92222222222222222222222222;
                            iWakelockPlusApiCompanion6 = i122222222222222222222222222;
                            fColorUtils2 = f2;
                            zIsEnabledMessage14 = z6;
                            i10 = iWakelockPlusApiCompanion2;
                            z8 = zIsEnabledMessage3;
                            objIsEnabledMessage4 = obj5;
                            objColorUtilsCompanion21 = obj6;
                            obj12 = obj7;
                            break;
                        case 26:
                            objIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 26, f.b, objIsEnabledMessage4);
                            i11 |= 67108864;
                            z8 = z8;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion7);
                    }
                }
                Object obj25 = objIsEnabledMessage4;
                z = z8;
                Object obj26 = obj12;
                Object obj27 = objColorUtilsCompanion21;
                objColorUtilsCompanion4 = objColorUtilsCompanion17;
                objColorUtilsCompanion5 = objColorUtilsCompanion15;
                obj = obj26;
                objColorUtilsCompanion6 = objColorUtilsCompanion18;
                objColorUtilsCompanion7 = objColorUtilsCompanion19;
                obj2 = objColorUtilsCompanion20;
                z2 = zIsEnabledMessage12;
                z3 = zIsEnabledMessage13;
                i = iWakelockPlusApiCompanion6;
                f = fColorUtils2;
                z4 = zIsEnabledMessage14;
                i2 = i10;
                i3 = i11;
                str = strToggleMessageCompanion5;
                str2 = strToggleMessageCompanion6;
                objColorUtilsCompanion8 = obj27;
                z5 = zIsEnabledMessage11;
                obj3 = objColorUtilsCompanion16;
                obj4 = obj25;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new s0(i3, i, i2, str2, str, strToggleMessageCompanion, f, (String) obj, iWakelockPlusApiCompanion, z4, (f) objColorUtilsCompanion3, (f) objColorUtilsCompanion2, (f) objColorUtilsCompanion5, (f) obj2, (f) objColorUtilsCompanion7, (f) objColorUtilsCompanion6, (f) objColorUtilsCompanion, (f) objColorUtilsCompanion8, (f) objColorUtilsCompanion4, (f) obj3, zIsEnabledMessage, z3, z2, z5, z, zIsEnabledMessage2, (f) objIsEnabledMessage, (f) obj4, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:105:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x01e5  */
        @Override // kotlinx.serialization.SerializationStrategy
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void serialize(kotlinx.serialization.encoding.Encoder r7, java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 498
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.s0.a.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.a == s0Var.a && this.b == s0Var.b && Intrinsics.areEqual(this.c, s0Var.c) && Intrinsics.areEqual(this.d, s0Var.d) && Intrinsics.areEqual(this.e, s0Var.e) && Intrinsics.areEqual((Object) Float.valueOf(this.f), (Object) Float.valueOf(s0Var.f)) && Intrinsics.areEqual(this.g, s0Var.g) && this.h == s0Var.h && this.i == s0Var.i && Intrinsics.areEqual(this.j, s0Var.j) && Intrinsics.areEqual(this.k, s0Var.k) && Intrinsics.areEqual(this.l, s0Var.l) && Intrinsics.areEqual(this.m, s0Var.m) && Intrinsics.areEqual(this.n, s0Var.n) && Intrinsics.areEqual(this.f51o, s0Var.f51o) && Intrinsics.areEqual(this.p, s0Var.p) && Intrinsics.areEqual(this.q, s0Var.q) && Intrinsics.areEqual(this.r, s0Var.r) && Intrinsics.areEqual(this.s, s0Var.s) && this.t == s0Var.t && this.u == s0Var.u && this.v == s0Var.v && this.w == s0Var.w && this.f52x == s0Var.f52x && this.y == s0Var.y;
    }

    public final f d() {
        f fVar = this.k;
        return fVar == null ? this.A : fVar;
    }
}
