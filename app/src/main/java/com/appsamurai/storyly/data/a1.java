package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryRatingComponent;
import com.appsamurai.storyly.data.f;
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
public final class a1 extends p0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final float f;
    public final boolean g;
    public final f h;
    public final f i;
    public final f j;
    public final f k;
    public final f l;
    public final boolean m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f37o;
    public final boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ a1(int i, @SerialName @Required String str, @SerialName @Required String str2, @SerialName @Required String str3, @SerialName int i2, @SerialName int i3, @SerialName float f, @SerialName boolean z, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName boolean z2, @SerialName boolean z3, @SerialName boolean z4, @SerialName boolean z5, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if (7 != (i & 7)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 7, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i3;
        }
        this.f = (i & 32) == 0 ? 0.0f : f;
        if ((i & 64) == 0) {
            this.g = true;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = fVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = fVar2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = fVar4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = fVar5;
        }
        if ((i & 4096) == 0) {
            this.m = true;
        } else {
            this.m = z2;
        }
        if ((i & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z3;
        }
        if ((i & 16384) == 0) {
            this.f37o = false;
        } else {
            this.f37o = z4;
        }
        if ((i & 32768) == 0) {
            this.p = true;
        } else {
            this.p = z5;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryRatingComponent(q0Var.i, this.c, -1, q0Var.f50o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        int iHashCode3 = this.c.hashCode();
        int i = this.d;
        int i2 = this.e;
        int iFloatToIntBits = Float.floatToIntBits(this.f);
        boolean z = this.g;
        ?? r7 = z;
        if (z) {
            r7 = 1;
        }
        f fVar = this.h;
        int i3 = fVar == null ? 0 : fVar.a;
        f fVar2 = this.i;
        int i4 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.j;
        int i5 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.k;
        int i6 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.l;
        int i7 = fVar5 != null ? fVar5.a : 0;
        boolean z2 = this.m;
        ?? r14 = z2;
        if (z2) {
            r14 = 1;
        }
        boolean z3 = this.n;
        ?? r15 = z3;
        if (z3) {
            r15 = 1;
        }
        boolean z4 = this.f37o;
        ?? r16 = z4 ? 1 : z4;
        boolean z5 = this.p;
        ?? r8 = z5;
        if (z5) {
            r8 = 1;
        }
        return (((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + i2) * 31) + iFloatToIntBits) * 31) + r7) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + r14) * 31) + r15) * 31) + r16) * 31) + r8;
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var, int i) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryRatingComponent(q0Var.i, this.c, i, q0Var.f50o);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<a1> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyRatingLayer", aVar, 16);
            pluginGeneratedSerialDescriptor.ColorUtils("title", false);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", false);
            pluginGeneratedSerialDescriptor.ColorUtils("emoji_code", false);
            pluginGeneratedSerialDescriptor.ColorUtils("average_answer", true);
            pluginGeneratedSerialDescriptor.ColorUtils("answer_count", true);
            pluginGeneratedSerialDescriptor.ColorUtils("sdk_scale", true);
            pluginGeneratedSerialDescriptor.ColorUtils("has_title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("s_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("s_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_result", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_p_v", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            IntSerializer intSerializer = IntSerializer.INSTANCE;
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, intSerializer, intSerializer, FloatSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            int i;
            String str;
            String str2;
            String str3;
            boolean z;
            boolean z2;
            int i2;
            boolean z3;
            boolean zIsEnabledMessage;
            int i3;
            boolean zIsEnabledMessage2;
            float f;
            Object objColorUtilsCompanion5;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 3);
                int iWakelockPlusApiCompanion2 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 4);
                float fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 5);
                boolean zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 6);
                f.a aVar = f.b;
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, aVar, null);
                Object objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, aVar, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, aVar, null);
                boolean zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 12);
                boolean zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 13);
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 15);
                z = zIsEnabledMessage4;
                z2 = zIsEnabledMessage3;
                f = fColorUtils;
                z3 = zIsEnabledMessage5;
                str2 = strToggleMessageCompanion2;
                objColorUtilsCompanion = objColorUtilsCompanion6;
                str = strToggleMessageCompanion;
                i = iWakelockPlusApiCompanion;
                str3 = strToggleMessageCompanion3;
                i2 = iWakelockPlusApiCompanion2;
                i3 = 65535;
            } else {
                int i4 = 15;
                int i5 = 0;
                int iWakelockPlusApiCompanion3 = 0;
                boolean zIsEnabledMessage6 = false;
                boolean zIsEnabledMessage7 = false;
                int iWakelockPlusApiCompanion4 = 0;
                boolean zIsEnabledMessage8 = false;
                boolean z4 = true;
                Object objColorUtilsCompanion7 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion8 = null;
                Object objColorUtilsCompanion9 = null;
                String strToggleMessageCompanion4 = null;
                String strToggleMessageCompanion5 = null;
                String strToggleMessageCompanion6 = null;
                float fColorUtils2 = 0.0f;
                boolean zIsEnabledMessage9 = false;
                Object objColorUtilsCompanion10 = null;
                boolean zIsEnabledMessage10 = false;
                while (z4) {
                    int iWakelockPlusApiCompanion5 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion5) {
                        case -1:
                            z4 = false;
                            i4 = 15;
                            break;
                        case 0:
                            strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i5 |= 1;
                            i4 = 15;
                            break;
                        case 1:
                            strToggleMessageCompanion5 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                            i5 |= 2;
                            i4 = 15;
                            break;
                        case 2:
                            strToggleMessageCompanion6 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                            i5 |= 4;
                            i4 = 15;
                            break;
                        case 3:
                            iWakelockPlusApiCompanion3 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 3);
                            i5 |= 8;
                            i4 = 15;
                            break;
                        case 4:
                            iWakelockPlusApiCompanion4 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 4);
                            i5 |= 16;
                            i4 = 15;
                            break;
                        case 5:
                            fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 5);
                            i5 |= 32;
                            i4 = 15;
                            break;
                        case 6:
                            zIsEnabledMessage7 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 6);
                            i5 |= 64;
                            i4 = 15;
                            break;
                        case 7:
                            objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, f.b, objColorUtilsCompanion9);
                            i5 |= 128;
                            i4 = 15;
                            break;
                        case 8:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, f.b, objColorUtilsCompanion);
                            i5 |= 256;
                            i4 = 15;
                            break;
                        case 9:
                            objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, f.b, objColorUtilsCompanion8);
                            i5 |= 512;
                            i4 = 15;
                            break;
                        case 10:
                            objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, f.b, objColorUtilsCompanion7);
                            i5 |= 1024;
                            i4 = 15;
                            break;
                        case 11:
                            objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, f.b, objColorUtilsCompanion10);
                            i5 |= 2048;
                            i4 = 15;
                            break;
                        case 12:
                            zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 12);
                            i5 |= 4096;
                            i4 = 15;
                            break;
                        case 13:
                            zIsEnabledMessage8 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 13);
                            i5 |= 8192;
                            i4 = 15;
                            break;
                        case 14:
                            zIsEnabledMessage10 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                            i5 |= 16384;
                            break;
                        case 15:
                            zIsEnabledMessage9 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i4);
                            i5 |= 32768;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion5);
                    }
                }
                objColorUtilsCompanion2 = objColorUtilsCompanion7;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                objColorUtilsCompanion4 = objColorUtilsCompanion9;
                i = iWakelockPlusApiCompanion3;
                str = strToggleMessageCompanion4;
                str2 = strToggleMessageCompanion5;
                str3 = strToggleMessageCompanion6;
                z = zIsEnabledMessage6;
                z2 = zIsEnabledMessage7;
                i2 = iWakelockPlusApiCompanion4;
                z3 = zIsEnabledMessage8;
                zIsEnabledMessage = zIsEnabledMessage10;
                i3 = i5;
                zIsEnabledMessage2 = zIsEnabledMessage9;
                f = fColorUtils2;
                objColorUtilsCompanion5 = objColorUtilsCompanion10;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new a1(i3, str, str2, str3, i, i2, f, z2, (f) objColorUtilsCompanion4, (f) objColorUtilsCompanion, (f) objColorUtilsCompanion3, (f) objColorUtilsCompanion2, (f) objColorUtilsCompanion5, z, z3, zIsEnabledMessage, zIsEnabledMessage2, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            a1 a1Var = (a1) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(a1Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(a1Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(a1Var, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, a1Var.a);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, a1Var.b);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, a1Var.c);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.d != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 3, a1Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.e != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 4, a1Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual((Object) Float.valueOf(a1Var.f), (Object) Float.valueOf(0.0f))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, a1Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !a1Var.g) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 6, a1Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.h != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 7, f.b, a1Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, f.b, a1Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, f.b, a1Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.k != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, f.b, a1Var.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.l != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 11, f.b, a1Var.l);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !a1Var.m) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 12, a1Var.m);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.n) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 13, a1Var.n);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || a1Var.f37o) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 14, a1Var.f37o);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !a1Var.p) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 15, a1Var.p);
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
        StringBuilder sb = new StringBuilder("StorylyRatingLayer(title=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", emojiCode=");
        sb.append(this.c);
        sb.append(", average=");
        sb.append(this.d);
        sb.append(", answerCount=");
        sb.append(this.e);
        sb.append(", sdkScale=");
        sb.append(this.f);
        sb.append(", hasTitle=");
        sb.append(this.g);
        sb.append(", backgroundColor=");
        sb.append(this.h);
        sb.append(", ratingTitleColor=");
        sb.append(this.i);
        sb.append(", sliderColor=");
        sb.append(this.j);
        sb.append(", sliderBackgroundColor=");
        sb.append(this.k);
        sb.append(", ratingBorderColor=");
        sb.append(this.l);
        sb.append(", isBold=");
        sb.append(this.m);
        sb.append(", isItalic=");
        sb.append(this.n);
        sb.append(", isResult=");
        sb.append(this.f37o);
        sb.append(", percentVisible=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.areEqual(this.a, a1Var.a) && Intrinsics.areEqual(this.b, a1Var.b) && Intrinsics.areEqual(this.c, a1Var.c) && this.d == a1Var.d && this.e == a1Var.e && Intrinsics.areEqual((Object) Float.valueOf(this.f), (Object) Float.valueOf(a1Var.f)) && this.g == a1Var.g && Intrinsics.areEqual(this.h, a1Var.h) && Intrinsics.areEqual(this.i, a1Var.i) && Intrinsics.areEqual(this.j, a1Var.j) && Intrinsics.areEqual(this.k, a1Var.k) && Intrinsics.areEqual(this.l, a1Var.l) && this.m == a1Var.m && this.n == a1Var.n && this.f37o == a1Var.f37o && this.p == a1Var.p;
    }
}
