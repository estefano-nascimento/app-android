package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryProductCardComponent;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class t0 extends u0 {
    public String a;
    public float b;
    public String c;
    public final f d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final f j;
    public final String k;
    public final boolean l;
    public final boolean m;
    public final f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f53o;
    public final f p;
    public final f q;
    public final f r;
    public final f s;
    public f t;
    public String u;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ t0(int i, @SerialName @Required String str, @SerialName float f, @SerialName String str2, @SerialName f fVar, @SerialName boolean z, @SerialName boolean z2, @SerialName String str3, @SerialName boolean z3, @SerialName boolean z4, @SerialName f fVar2, @SerialName String str4, @SerialName boolean z5, @SerialName boolean z6, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName f fVar6, @SerialName f fVar7, @SerialName f fVar8, @SerialName f fVar9, @SerialName String str5) {
        if (1048577 != (i & 1048577)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 1048577, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = (i & 2) == 0 ? 0.0f : f;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = fVar;
        }
        if ((i & 16) == 0) {
            this.e = true;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = true;
        } else {
            this.h = z3;
        }
        if ((i & 256) == 0) {
            this.i = false;
        } else {
            this.i = z4;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str4;
        }
        if ((i & 2048) == 0) {
            this.l = false;
        } else {
            this.l = z5;
        }
        if ((i & 4096) == 0) {
            this.m = false;
        } else {
            this.m = z6;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = fVar3;
        }
        if ((i & 16384) == 0) {
            this.f53o = null;
        } else {
            this.f53o = fVar4;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = fVar5;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = fVar6;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = fVar7;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = fVar8;
        }
        if ((i & 524288) == 0) {
            this.t = null;
        } else {
            this.t = fVar9;
        }
        this.u = str5;
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        String str = q0Var.i;
        String str2 = this.c;
        String str3 = this.u;
        v0 v0Var = q0Var.k;
        return new StoryProductCardComponent(str, str2, str3, v0Var == null ? null : CollectionsKt.flatten(v0Var.b()), q0Var.f50o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.b);
        String str = this.c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        f fVar = this.d;
        int i = fVar == null ? 0 : fVar.a;
        boolean z = this.e;
        ?? r6 = z;
        if (z) {
            r6 = 1;
        }
        boolean z2 = this.f;
        ?? r8 = z2;
        if (z2) {
            r8 = 1;
        }
        String str2 = this.g;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        boolean z3 = this.h;
        ?? r10 = z3;
        if (z3) {
            r10 = 1;
        }
        boolean z4 = this.i;
        ?? r11 = z4;
        if (z4) {
            r11 = 1;
        }
        f fVar2 = this.j;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        String str3 = this.k;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        boolean z5 = this.l;
        ?? r14 = z5;
        if (z5) {
            r14 = 1;
        }
        boolean z6 = this.m;
        ?? r7 = z6 ? 1 : z6;
        f fVar3 = this.n;
        int i3 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.f53o;
        int i4 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.p;
        int i5 = fVar5 == null ? 0 : fVar5.a;
        f fVar6 = this.q;
        int i6 = fVar6 == null ? 0 : fVar6.a;
        f fVar7 = this.r;
        int i7 = fVar7 == null ? 0 : fVar7.a;
        f fVar8 = this.s;
        int i8 = fVar8 == null ? 0 : fVar8.a;
        f fVar9 = this.t;
        int i9 = fVar9 == null ? 0 : fVar9.a;
        String str4 = this.u;
        return (((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iFloatToIntBits) * 31) + iHashCode2) * 31) + i) * 31) + r6) * 31) + r8) * 31) + iHashCode3) * 31) + r10) * 31) + r11) * 31) + i2) * 31) + iHashCode4) * 31) + r14) * 31) + r7) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + i9) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<t0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyProductCardLayer", aVar, 21);
            pluginGeneratedSerialDescriptor.ColorUtils("image_url", false);
            pluginGeneratedSerialDescriptor.ColorUtils("border_radius", true);
            pluginGeneratedSerialDescriptor.ColorUtils("title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils(FirebaseAnalytics.Param.PRICE, true);
            pluginGeneratedSerialDescriptor.ColorUtils("price_is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("price_is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("p_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("primary_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("secondary_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("outlink", false);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            BooleanSerializer booleanSerializer2 = BooleanSerializer.INSTANCE;
            BooleanSerializer booleanSerializer3 = BooleanSerializer.INSTANCE;
            return new KSerializer[]{StringSerializer.INSTANCE, FloatSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), booleanSerializer2, booleanSerializer2, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), booleanSerializer3, booleanSerializer3, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            boolean zIsEnabledMessage;
            boolean zIsEnabledMessage2;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object obj;
            Object obj2;
            boolean z;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            Object obj3;
            Object objColorUtilsCompanion7;
            boolean z2;
            Object obj4;
            boolean z3;
            boolean z4;
            float f;
            int i;
            String str;
            Object objColorUtilsCompanion8;
            Object obj5;
            Object obj6;
            Object obj7;
            int i2;
            int i3;
            boolean z5;
            int i4;
            boolean z6;
            int i5;
            boolean zIsEnabledMessage3;
            int i6;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                float fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 1);
                objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
                f.a aVar = f.b;
                objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, aVar, null);
                boolean zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4);
                boolean zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5);
                Object objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, null);
                boolean zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                boolean zIsEnabledMessage7 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8);
                Object objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                Object objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, StringSerializer.INSTANCE, null);
                boolean zIsEnabledMessage8 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 11);
                boolean zIsEnabledMessage9 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 12);
                Object objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, aVar, null);
                Object objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, aVar, null);
                Object objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, aVar, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, aVar, null);
                Object objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, aVar, null);
                Object objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 19, aVar, null);
                f = fColorUtils;
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 20, StringSerializer.INSTANCE, null);
                z2 = zIsEnabledMessage5;
                z4 = zIsEnabledMessage7;
                i = 2097151;
                obj4 = objColorUtilsCompanion11;
                zIsEnabledMessage = zIsEnabledMessage6;
                zIsEnabledMessage2 = zIsEnabledMessage8;
                obj3 = objColorUtilsCompanion15;
                obj2 = objColorUtilsCompanion14;
                objColorUtilsCompanion2 = objColorUtilsCompanion13;
                z = zIsEnabledMessage9;
                z3 = zIsEnabledMessage4;
                objColorUtilsCompanion3 = objColorUtilsCompanion10;
                objColorUtilsCompanion = objColorUtilsCompanion16;
                obj5 = objColorUtilsCompanion12;
                obj = objColorUtilsCompanion9;
                str = strToggleMessageCompanion;
            } else {
                boolean z7 = true;
                boolean zIsEnabledMessage10 = false;
                boolean zIsEnabledMessage11 = false;
                int i7 = 0;
                zIsEnabledMessage = false;
                zIsEnabledMessage2 = false;
                Object objColorUtilsCompanion17 = null;
                Object objColorUtilsCompanion18 = null;
                Object objColorUtilsCompanion19 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion20 = null;
                Object objColorUtilsCompanion21 = null;
                objColorUtilsCompanion2 = null;
                Object objColorUtilsCompanion22 = null;
                Object objColorUtilsCompanion23 = null;
                objColorUtilsCompanion3 = null;
                String strToggleMessageCompanion2 = null;
                Object objColorUtilsCompanion24 = null;
                Object objColorUtilsCompanion25 = null;
                float fColorUtils2 = 0.0f;
                boolean zIsEnabledMessage12 = false;
                Object objColorUtilsCompanion26 = null;
                boolean z8 = false;
                while (z7) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            obj6 = objColorUtilsCompanion18;
                            z7 = false;
                            objColorUtilsCompanion17 = objColorUtilsCompanion17;
                            z8 = z8;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 0:
                            obj7 = objColorUtilsCompanion17;
                            obj6 = objColorUtilsCompanion18;
                            strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i2 = 1;
                            z8 = z8;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 1:
                            obj7 = objColorUtilsCompanion17;
                            obj6 = objColorUtilsCompanion18;
                            fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 1);
                            i2 = 2;
                            z8 = z8;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 2:
                            obj7 = objColorUtilsCompanion17;
                            obj6 = objColorUtilsCompanion18;
                            objColorUtilsCompanion25 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, objColorUtilsCompanion25);
                            z8 = z8;
                            i2 = 4;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 3:
                            obj7 = objColorUtilsCompanion17;
                            objColorUtilsCompanion24 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, f.b, objColorUtilsCompanion24);
                            z8 = z8;
                            i3 = 8;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 4:
                            obj6 = objColorUtilsCompanion18;
                            zIsEnabledMessage10 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4);
                            z8 = z8;
                            obj7 = objColorUtilsCompanion17;
                            i2 = 16;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 5:
                            z5 = z8;
                            zIsEnabledMessage12 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5);
                            i4 = 32;
                            obj6 = objColorUtilsCompanion18;
                            z8 = z5;
                            int i8 = i4;
                            obj7 = objColorUtilsCompanion17;
                            i2 = i8;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 6:
                            z5 = z8;
                            objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, objColorUtilsCompanion17);
                            i4 = 64;
                            obj6 = objColorUtilsCompanion18;
                            z8 = z5;
                            int i82 = i4;
                            obj7 = objColorUtilsCompanion17;
                            i2 = i82;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 7:
                            z5 = z8;
                            zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                            i4 = 128;
                            obj6 = objColorUtilsCompanion18;
                            z8 = z5;
                            int i822 = i4;
                            obj7 = objColorUtilsCompanion17;
                            i2 = i822;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 8:
                            z5 = z8;
                            zIsEnabledMessage11 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8);
                            i4 = 256;
                            obj6 = objColorUtilsCompanion18;
                            z8 = z5;
                            int i8222 = i4;
                            obj7 = objColorUtilsCompanion17;
                            i2 = i8222;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 9:
                            z6 = z8;
                            objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, f.b, objColorUtilsCompanion3);
                            i5 = 512;
                            obj7 = objColorUtilsCompanion17;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i5;
                            z8 = z6;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 10:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion23 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, StringSerializer.INSTANCE, objColorUtilsCompanion23);
                            i3 = 1024;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 11:
                            zIsEnabledMessage3 = z8;
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 11);
                            i6 = 2048;
                            i3 = i6;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 12:
                            i6 = 4096;
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 12);
                            i3 = i6;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 13:
                            z6 = z8;
                            objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 13, f.b, objColorUtilsCompanion22);
                            i5 = 8192;
                            obj7 = objColorUtilsCompanion17;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i5;
                            z8 = z6;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 14:
                            z6 = z8;
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 14, f.b, objColorUtilsCompanion2);
                            i5 = 16384;
                            obj7 = objColorUtilsCompanion17;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i5;
                            z8 = z6;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 15:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 15, f.b, objColorUtilsCompanion18);
                            i3 = 32768;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 16:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 16, f.b, objColorUtilsCompanion20);
                            i3 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 17:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 17, f.b, objColorUtilsCompanion21);
                            i3 = 131072;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 18:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion26 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 18, f.b, objColorUtilsCompanion26);
                            i3 = 262144;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 19:
                            zIsEnabledMessage3 = z8;
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 19, f.b, objColorUtilsCompanion);
                            i3 = 524288;
                            obj7 = objColorUtilsCompanion17;
                            z8 = zIsEnabledMessage3;
                            obj6 = objColorUtilsCompanion18;
                            i2 = i3;
                            i7 |= i2;
                            objColorUtilsCompanion17 = obj7;
                            objColorUtilsCompanion18 = obj6;
                            break;
                        case 20:
                            objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 20, StringSerializer.INSTANCE, objColorUtilsCompanion19);
                            i7 |= 1048576;
                            z8 = z8;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                obj = objColorUtilsCompanion17;
                obj2 = objColorUtilsCompanion18;
                z = z8;
                objColorUtilsCompanion4 = objColorUtilsCompanion19;
                objColorUtilsCompanion5 = objColorUtilsCompanion20;
                objColorUtilsCompanion6 = objColorUtilsCompanion21;
                obj3 = objColorUtilsCompanion26;
                objColorUtilsCompanion7 = objColorUtilsCompanion24;
                z2 = zIsEnabledMessage12;
                obj4 = objColorUtilsCompanion23;
                z3 = zIsEnabledMessage10;
                z4 = zIsEnabledMessage11;
                f = fColorUtils2;
                i = i7;
                str = strToggleMessageCompanion2;
                objColorUtilsCompanion8 = objColorUtilsCompanion25;
                obj5 = objColorUtilsCompanion22;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new t0(i, str, f, (String) objColorUtilsCompanion8, (f) objColorUtilsCompanion7, z3, z2, (String) obj, zIsEnabledMessage, z4, (f) objColorUtilsCompanion3, (String) obj4, zIsEnabledMessage2, z, (f) obj5, (f) objColorUtilsCompanion2, (f) obj2, (f) objColorUtilsCompanion5, (f) objColorUtilsCompanion6, (f) obj3, (f) objColorUtilsCompanion, (String) objColorUtilsCompanion4);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            t0 t0Var = (t0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(t0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(t0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, t0Var.a);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual((Object) Float.valueOf(t0Var.b), (Object) Float.valueOf(0.0f))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, t0Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, t0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, f.b, t0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !t0Var.e) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 4, t0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.f) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 5, t0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.g != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, StringSerializer.INSTANCE, t0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !t0Var.h) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 7, t0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.i) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 8, t0Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, f.b, t0Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.k != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, StringSerializer.INSTANCE, t0Var.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.l) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 11, t0Var.l);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.m) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 12, t0Var.m);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.n != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 13, f.b, t0Var.n);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.f53o != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 14, f.b, t0Var.f53o);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.p != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 15, f.b, t0Var.p);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.q != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 16, f.b, t0Var.q);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.r != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 17, f.b, t0Var.r);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.s != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 18, f.b, t0Var.s);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || t0Var.t != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 19, f.b, t0Var.t);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 20, StringSerializer.INSTANCE, t0Var.u);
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
        StringBuilder sb = new StringBuilder("StorylyProductCardLayer(imageUrl=");
        sb.append(this.a);
        sb.append(", borderRadius=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append((Object) this.c);
        sb.append(", titleColor=");
        sb.append(this.d);
        sb.append(", isBold=");
        sb.append(this.e);
        sb.append(", isItalic=");
        sb.append(this.f);
        sb.append(", price=");
        sb.append((Object) this.g);
        sb.append(", priceIsBold=");
        sb.append(this.h);
        sb.append(", priceIsItalic=");
        sb.append(this.i);
        sb.append(", priceColor=");
        sb.append(this.j);
        sb.append(", oldPrice=");
        sb.append((Object) this.k);
        sb.append(", oldPriceIsBold=");
        sb.append(this.l);
        sb.append(", oldPriceIsItalic=");
        sb.append(this.m);
        sb.append(", oldPriceColor=");
        sb.append(this.n);
        sb.append(", iconColor=");
        sb.append(this.f53o);
        sb.append(", iconBackgroundColor=");
        sb.append(this.p);
        sb.append(", primaryColor=");
        sb.append(this.q);
        sb.append(", secondaryColor=");
        sb.append(this.r);
        sb.append(", backgroundColor=");
        sb.append(this.s);
        sb.append(", borderColor=");
        sb.append(this.t);
        sb.append(", actionUrl=");
        sb.append((Object) this.u);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.areEqual(this.a, t0Var.a) && Intrinsics.areEqual((Object) Float.valueOf(this.b), (Object) Float.valueOf(t0Var.b)) && Intrinsics.areEqual(this.c, t0Var.c) && Intrinsics.areEqual(this.d, t0Var.d) && this.e == t0Var.e && this.f == t0Var.f && Intrinsics.areEqual(this.g, t0Var.g) && this.h == t0Var.h && this.i == t0Var.i && Intrinsics.areEqual(this.j, t0Var.j) && Intrinsics.areEqual(this.k, t0Var.k) && this.l == t0Var.l && this.m == t0Var.m && Intrinsics.areEqual(this.n, t0Var.n) && Intrinsics.areEqual(this.f53o, t0Var.f53o) && Intrinsics.areEqual(this.p, t0Var.p) && Intrinsics.areEqual(this.q, t0Var.q) && Intrinsics.areEqual(this.r, t0Var.r) && Intrinsics.areEqual(this.s, t0Var.s) && Intrinsics.areEqual(this.t, t0Var.t) && Intrinsics.areEqual(this.u, t0Var.u);
    }
}
