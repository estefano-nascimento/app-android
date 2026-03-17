package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryProductTagComponent;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class x0 extends u0 {
    public String a;
    public final String b;
    public String c;
    public final g1 d;
    public final f e;
    public final f f;
    public final f g;
    public f h;
    public final f i;
    public final f j;
    public final String k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f56o;
    public final boolean p;
    public final boolean q;
    public final f r;
    public final String s;
    public final f t;
    public final f u;
    public final String v;
    public final f w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f f57x;
    public final f y;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ x0(int i, @SerialName @Required String str, @SerialName @Required String str2, @SerialName String str3, @SerialName g1 g1Var, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName f fVar6, @SerialName String str4, @SerialName boolean z, @SerialName boolean z2, @SerialName boolean z3, @SerialName boolean z4, @SerialName boolean z5, @SerialName boolean z6, @SerialName f fVar7, @SerialName String str5, @SerialName f fVar8, @SerialName f fVar9, @SerialName String str6, @SerialName f fVar10, @SerialName f fVar11, @SerialName f fVar12) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 3, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        this.d = (i & 8) == 0 ? g1.UpMiddle : g1Var;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = fVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = fVar2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = fVar3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = fVar4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = fVar5;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar6;
        }
        this.k = (i & 1024) == 0 ? "" : str4;
        this.l = (i & 2048) == 0 ? true : z;
        if ((i & 4096) == 0) {
            this.m = false;
        } else {
            this.m = z2;
        }
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z3;
        }
        if ((i & 16384) == 0) {
            this.f56o = false;
        } else {
            this.f56o = z4;
        }
        if ((32768 & i) == 0) {
            this.p = false;
        } else {
            this.p = z5;
        }
        if ((65536 & i) == 0) {
            this.q = false;
        } else {
            this.q = z6;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = fVar7;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str5;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = fVar8;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = fVar9;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = str6;
        }
        if ((4194304 & i) == 0) {
            this.w = null;
        } else {
            this.w = fVar10;
        }
        if ((8388608 & i) == 0) {
            this.f57x = null;
        } else {
            this.f57x = fVar11;
        }
        if ((i & 16777216) == 0) {
            this.y = null;
        } else {
            this.y = fVar12;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        String str = q0Var.i;
        String str2 = this.c;
        v0 v0Var = q0Var.k;
        return new StoryProductTagComponent(str, str2, v0Var == null ? null : CollectionsKt.flatten(v0Var.b()), q0Var.f50o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [int] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [int] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [int] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        String str = this.c;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        int iHashCode4 = this.d.hashCode();
        f fVar = this.e;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.f;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.g;
        int i3 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.h;
        int i4 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.i;
        int i5 = fVar5 == null ? 0 : fVar5.a;
        f fVar6 = this.j;
        int i6 = fVar6 == null ? 0 : fVar6.a;
        int iHashCode5 = this.k.hashCode();
        boolean z = this.l;
        ?? r13 = z;
        if (z) {
            r13 = 1;
        }
        boolean z2 = this.m;
        ?? r15 = z2;
        if (z2) {
            r15 = 1;
        }
        boolean z3 = this.n;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        boolean z4 = this.f56o;
        ?? r18 = z4 ? 1 : z4;
        boolean z5 = this.p;
        ?? r19 = z5 ? 1 : z5;
        boolean z6 = this.q;
        ?? r17 = !z6 ? z6 : 1;
        f fVar7 = this.r;
        int i7 = fVar7 == null ? 0 : fVar7.a;
        String str2 = this.s;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        f fVar8 = this.t;
        int i8 = fVar8 == null ? 0 : fVar8.a;
        f fVar9 = this.u;
        int i9 = fVar9 == null ? 0 : fVar9.a;
        String str3 = this.v;
        int iHashCode7 = str3 == null ? 0 : str3.hashCode();
        f fVar10 = this.w;
        int i10 = fVar10 == null ? 0 : fVar10.a;
        f fVar11 = this.f57x;
        int i11 = fVar11 == null ? 0 : fVar11.a;
        f fVar12 = this.y;
        return (((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + iHashCode5) * 31) + r13) * 31) + r15) * 31) + r4) * 31) + r18) * 31) + r19) * 31) + r17) * 31) + i7) * 31) + iHashCode6) * 31) + i8) * 31) + i9) * 31) + iHashCode7) * 31) + i10) * 31) + i11) * 31) + (fVar12 != null ? fVar12.a : 0);
    }

    public final f b() {
        f fVar = this.f;
        return fVar == null ? Intrinsics.areEqual(this.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_212121.b() : new f(-1) : fVar;
    }

    public final f a() {
        f fVar = this.e;
        return fVar == null ? Intrinsics.areEqual(this.b, "Dark") ? new f(-1) : com.appsamurai.storyly.config.styling.a.COLOR_212121.b() : fVar;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<x0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyProductTagLayer", aVar, 25);
            pluginGeneratedSerialDescriptor.ColorUtils("title", false);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", false);
            pluginGeneratedSerialDescriptor.ColorUtils("outlink", true);
            pluginGeneratedSerialDescriptor.ColorUtils("tooltip_placement", true);
            pluginGeneratedSerialDescriptor.ColorUtils("primary_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("secondary_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils(FirebaseAnalytics.Param.PRICE, true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("price_is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("price_is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("price_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("chevron_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_type", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_border_color", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, BuiltinSerializersKt.FlutterError(stringSerializer), g1.a, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), StringSerializer.INSTANCE, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            boolean zIsEnabledMessage;
            boolean zIsEnabledMessage2;
            Object obj;
            Object obj2;
            boolean z;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            Object obj7;
            int i;
            String str;
            String str2;
            boolean z2;
            Object obj8;
            Object obj9;
            Object obj10;
            Object obj11;
            Object objColorUtilsCompanion4;
            Object obj12;
            String str3;
            boolean z3;
            boolean z4;
            boolean z5;
            Object objIsEnabledMessage;
            Object obj13;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            int i2;
            Object obj14;
            boolean z6;
            Object obj15;
            Object obj16;
            int i3;
            int i4;
            boolean zIsEnabledMessage3;
            int i5;
            int i6;
            int i7;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
                Object objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 3, g1.a, null);
                f.a aVar = f.b;
                Object objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, aVar, null);
                Object objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, aVar, null);
                Object objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, aVar, null);
                Object objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, aVar, null);
                Object objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, aVar, null);
                Object objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 10);
                boolean zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 11);
                boolean zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 12);
                boolean zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 13);
                boolean zIsEnabledMessage7 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                boolean zIsEnabledMessage8 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 15);
                boolean zIsEnabledMessage9 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 16);
                Object objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, aVar, null);
                Object objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 19, aVar, null);
                Object objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 20, aVar, null);
                Object objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 21, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 22, aVar, null);
                obj9 = objColorUtilsCompanion18;
                Object objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 23, aVar, null);
                obj = objIsEnabledMessage2;
                zIsEnabledMessage = zIsEnabledMessage5;
                zIsEnabledMessage2 = zIsEnabledMessage4;
                obj2 = objColorUtilsCompanion11;
                z = zIsEnabledMessage8;
                str3 = strToggleMessageCompanion;
                obj3 = objColorUtilsCompanion9;
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 24, aVar, null);
                obj10 = objColorUtilsCompanion8;
                str2 = strToggleMessageCompanion3;
                obj6 = objColorUtilsCompanion13;
                z3 = zIsEnabledMessage7;
                obj5 = objColorUtilsCompanion14;
                objColorUtilsCompanion = objColorUtilsCompanion20;
                obj8 = objColorUtilsCompanion12;
                obj11 = objColorUtilsCompanion7;
                i = 33554431;
                objColorUtilsCompanion3 = objColorUtilsCompanion16;
                z2 = zIsEnabledMessage9;
                z4 = zIsEnabledMessage6;
                objColorUtilsCompanion2 = objColorUtilsCompanion17;
                obj7 = objColorUtilsCompanion19;
                obj4 = objColorUtilsCompanion10;
                obj12 = objColorUtilsCompanion15;
                str = strToggleMessageCompanion2;
            } else {
                boolean z7 = true;
                Object obj17 = null;
                Object objColorUtilsCompanion21 = null;
                Object objColorUtilsCompanion22 = null;
                objColorUtilsCompanion = null;
                objColorUtilsCompanion2 = null;
                objColorUtilsCompanion3 = null;
                Object objColorUtilsCompanion23 = null;
                Object objColorUtilsCompanion24 = null;
                Object objColorUtilsCompanion25 = null;
                Object objColorUtilsCompanion26 = null;
                Object objColorUtilsCompanion27 = null;
                String strToggleMessageCompanion4 = null;
                String strToggleMessageCompanion5 = null;
                String strToggleMessageCompanion6 = null;
                Object obj18 = null;
                Object objColorUtilsCompanion28 = null;
                Object obj19 = null;
                Object objColorUtilsCompanion29 = null;
                boolean z8 = false;
                boolean zIsEnabledMessage10 = false;
                boolean zIsEnabledMessage11 = false;
                int i8 = 0;
                zIsEnabledMessage = false;
                zIsEnabledMessage2 = false;
                boolean z9 = false;
                Object objColorUtilsCompanion30 = null;
                while (z7) {
                    boolean z10 = z9;
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z5 = z8;
                            z7 = false;
                            objColorUtilsCompanion22 = objColorUtilsCompanion22;
                            obj17 = obj17;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            z9 = z10;
                            z8 = z5;
                            break;
                        case 0:
                            objIsEnabledMessage = obj17;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            z8 = z8;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion22 = objColorUtilsCompanion22;
                            i2 = 1;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 1:
                            objIsEnabledMessage = obj17;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion22 = objColorUtilsCompanion22;
                            strToggleMessageCompanion5 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                            z8 = z8;
                            i2 = 2;
                            objColorUtilsCompanion5 = obj19;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 2:
                            obj13 = objColorUtilsCompanion28;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion5 = obj19;
                            objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, obj18);
                            objColorUtilsCompanion22 = objColorUtilsCompanion22;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            z8 = z8;
                            i2 = 4;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 3:
                            obj13 = objColorUtilsCompanion28;
                            objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 3, g1.a, obj17);
                            objColorUtilsCompanion5 = obj19;
                            objColorUtilsCompanion22 = objColorUtilsCompanion22;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            z8 = z8;
                            i2 = 8;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 4:
                            obj13 = objColorUtilsCompanion28;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, obj19);
                            objColorUtilsCompanion22 = objColorUtilsCompanion22;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = objColorUtilsCompanion21;
                            z8 = z8;
                            i2 = 16;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 5:
                            obj14 = objColorUtilsCompanion22;
                            z6 = z8;
                            obj15 = objColorUtilsCompanion29;
                            obj16 = objColorUtilsCompanion21;
                            objColorUtilsCompanion28 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, f.b, objColorUtilsCompanion28);
                            i3 = 32;
                            objColorUtilsCompanion29 = obj15;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 6:
                            obj14 = objColorUtilsCompanion22;
                            z6 = z8;
                            obj15 = objColorUtilsCompanion29;
                            objColorUtilsCompanion30 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, f.b, objColorUtilsCompanion30);
                            i3 = 64;
                            obj16 = objColorUtilsCompanion21;
                            objColorUtilsCompanion29 = obj15;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 7:
                            obj14 = objColorUtilsCompanion22;
                            z6 = z8;
                            obj15 = objColorUtilsCompanion29;
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, f.b, objColorUtilsCompanion21);
                            i3 = 128;
                            obj16 = objColorUtilsCompanion21;
                            objColorUtilsCompanion29 = obj15;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 8:
                            z6 = z8;
                            obj14 = objColorUtilsCompanion22;
                            objColorUtilsCompanion29 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, f.b, objColorUtilsCompanion29);
                            i3 = 256;
                            obj16 = objColorUtilsCompanion21;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 9:
                            z6 = z8;
                            objColorUtilsCompanion26 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, f.b, objColorUtilsCompanion26);
                            i4 = 512;
                            i3 = i4;
                            obj14 = objColorUtilsCompanion22;
                            obj16 = objColorUtilsCompanion21;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 10:
                            zIsEnabledMessage3 = z8;
                            i5 = 1024;
                            objIsEnabledMessage = obj17;
                            strToggleMessageCompanion6 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 10);
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 11:
                            z6 = z8;
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 11);
                            i4 = 2048;
                            i3 = i4;
                            obj14 = objColorUtilsCompanion22;
                            obj16 = objColorUtilsCompanion21;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 12:
                            z6 = z8;
                            zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 12);
                            i4 = 4096;
                            i3 = i4;
                            obj14 = objColorUtilsCompanion22;
                            obj16 = objColorUtilsCompanion21;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion22 = obj14;
                            objColorUtilsCompanion6 = obj18;
                            objColorUtilsCompanion21 = obj16;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = z6;
                            i2 = i3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 13:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage11 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 13);
                            i2 = 8192;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 14:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage10 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                            i2 = 16384;
                            objIsEnabledMessage = obj17;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 15:
                            i5 = 32768;
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 15);
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 16:
                            zIsEnabledMessage3 = z8;
                            boolean zIsEnabledMessage12 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 16);
                            i5 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            z10 = zIsEnabledMessage12;
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 17:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion24 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, f.b, objColorUtilsCompanion24);
                            i6 = 131072;
                            objIsEnabledMessage = obj17;
                            i2 = i6;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 18:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion27 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, StringSerializer.INSTANCE, objColorUtilsCompanion27);
                            i6 = 262144;
                            objIsEnabledMessage = obj17;
                            i2 = i6;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 19:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 19, f.b, objColorUtilsCompanion3);
                            i7 = 524288;
                            i5 = i7;
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 20:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 20, f.b, objColorUtilsCompanion2);
                            i7 = 1048576;
                            i5 = i7;
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 21:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion25 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 21, StringSerializer.INSTANCE, objColorUtilsCompanion25);
                            i7 = 2097152;
                            i5 = i7;
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 22:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 22, f.b, objColorUtilsCompanion22);
                            i7 = ErrorCode.YT_SDK_VERIFY_ERROR;
                            i5 = i7;
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 23:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 23, f.b, objColorUtilsCompanion);
                            i7 = 8388608;
                            i5 = i7;
                            objIsEnabledMessage = obj17;
                            i2 = i5;
                            objColorUtilsCompanion6 = obj18;
                            obj13 = objColorUtilsCompanion28;
                            objColorUtilsCompanion5 = obj19;
                            z8 = zIsEnabledMessage3;
                            i8 |= i2;
                            obj18 = objColorUtilsCompanion6;
                            obj19 = objColorUtilsCompanion5;
                            obj17 = objIsEnabledMessage;
                            objColorUtilsCompanion28 = obj13;
                            z9 = z10;
                            break;
                        case 24:
                            z5 = z8;
                            objColorUtilsCompanion23 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 24, f.b, objColorUtilsCompanion23);
                            i8 |= 16777216;
                            z9 = z10;
                            z8 = z5;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                obj = obj17;
                obj2 = objColorUtilsCompanion21;
                boolean z11 = z9;
                z = z8;
                obj3 = objColorUtilsCompanion28;
                obj4 = objColorUtilsCompanion30;
                obj5 = objColorUtilsCompanion24;
                obj6 = objColorUtilsCompanion26;
                obj7 = objColorUtilsCompanion22;
                i = i8;
                str = strToggleMessageCompanion5;
                str2 = strToggleMessageCompanion6;
                z2 = z11;
                obj8 = objColorUtilsCompanion29;
                obj9 = objColorUtilsCompanion25;
                obj10 = obj19;
                obj11 = obj18;
                objColorUtilsCompanion4 = objColorUtilsCompanion23;
                obj12 = objColorUtilsCompanion27;
                str3 = strToggleMessageCompanion4;
                boolean z12 = zIsEnabledMessage11;
                z3 = zIsEnabledMessage10;
                z4 = z12;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new x0(i, str3, str, (String) obj11, (g1) obj, (f) obj10, (f) obj3, (f) obj4, (f) obj2, (f) obj8, (f) obj6, str2, zIsEnabledMessage2, zIsEnabledMessage, z4, z3, z, z2, (f) obj5, (String) obj12, (f) objColorUtilsCompanion3, (f) objColorUtilsCompanion2, (String) obj9, (f) obj7, (f) objColorUtilsCompanion, (f) objColorUtilsCompanion4);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            x0 x0Var = (x0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(x0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(x0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, x0Var.a);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, x0Var.b);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, x0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.d != g1.UpMiddle) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, g1.a, x0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, f.b, x0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, f.b, x0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.g != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, f.b, x0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.h != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 7, f.b, x0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, f.b, x0Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, f.b, x0Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(x0Var.k, "")) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, x0Var.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !x0Var.l) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 11, x0Var.l);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.m) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 12, x0Var.m);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.n) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 13, x0Var.n);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.f56o) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 14, x0Var.f56o);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.p) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 15, x0Var.p);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.q) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 16, x0Var.q);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.r != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 17, f.b, x0Var.r);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.s != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 18, StringSerializer.INSTANCE, x0Var.s);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.t != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 19, f.b, x0Var.t);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.u != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 20, f.b, x0Var.u);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.v != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 21, StringSerializer.INSTANCE, x0Var.v);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.w != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 22, f.b, x0Var.w);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.f57x != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 23, f.b, x0Var.f57x);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || x0Var.y != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 24, f.b, x0Var.y);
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
        StringBuilder sb = new StringBuilder("StorylyProductTagLayer(title=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", actionUrl=");
        sb.append((Object) this.c);
        sb.append(", tooltipPlacement=");
        sb.append(this.d);
        sb.append(", primaryColor=");
        sb.append(this.e);
        sb.append(", secondaryColor=");
        sb.append(this.f);
        sb.append(", backgroundColor=");
        sb.append(this.g);
        sb.append(", borderColor=");
        sb.append(this.h);
        sb.append(", titleColor=");
        sb.append(this.i);
        sb.append(", priceColor=");
        sb.append(this.j);
        sb.append(", price=");
        sb.append(this.k);
        sb.append(", isBold=");
        sb.append(this.l);
        sb.append(", isItalic=");
        sb.append(this.m);
        sb.append(", priceIsBold=");
        sb.append(this.n);
        sb.append(", priceIsItalic=");
        sb.append(this.f56o);
        sb.append(", oldPriceIsBold=");
        sb.append(this.p);
        sb.append(", oldPriceIsItalic=");
        sb.append(this.q);
        sb.append(", priceBackgroundColor=");
        sb.append(this.r);
        sb.append(", oldPrice=");
        sb.append((Object) this.s);
        sb.append(", oldPriceColor=");
        sb.append(this.t);
        sb.append(", chevronColor=");
        sb.append(this.u);
        sb.append(", iconType=");
        sb.append((Object) this.v);
        sb.append(", iconColor=");
        sb.append(this.w);
        sb.append(", iconBackgroundColor=");
        sb.append(this.f57x);
        sb.append(", iconBorderColor=");
        sb.append(this.y);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.areEqual(this.a, x0Var.a) && Intrinsics.areEqual(this.b, x0Var.b) && Intrinsics.areEqual(this.c, x0Var.c) && this.d == x0Var.d && Intrinsics.areEqual(this.e, x0Var.e) && Intrinsics.areEqual(this.f, x0Var.f) && Intrinsics.areEqual(this.g, x0Var.g) && Intrinsics.areEqual(this.h, x0Var.h) && Intrinsics.areEqual(this.i, x0Var.i) && Intrinsics.areEqual(this.j, x0Var.j) && Intrinsics.areEqual(this.k, x0Var.k) && this.l == x0Var.l && this.m == x0Var.m && this.n == x0Var.n && this.f56o == x0Var.f56o && this.p == x0Var.p && this.q == x0Var.q && Intrinsics.areEqual(this.r, x0Var.r) && Intrinsics.areEqual(this.s, x0Var.s) && Intrinsics.areEqual(this.t, x0Var.t) && Intrinsics.areEqual(this.u, x0Var.u) && Intrinsics.areEqual(this.v, x0Var.v) && Intrinsics.areEqual(this.w, x0Var.w) && Intrinsics.areEqual(this.f57x, x0Var.f57x) && Intrinsics.areEqual(this.y, x0Var.y);
    }
}
