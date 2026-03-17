package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryPromoCodeComponent;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class y0 extends p0 {
    public String a;
    public final String b;
    public final Float c;
    public final f d;
    public final f e;
    public f f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ y0(int i, @SerialName @Required String str, @SerialName @Required String str2, @SerialName Float f, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName boolean z, @SerialName boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if (3 != (i & 3)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 3, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = f;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = fVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = fVar2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = fVar3;
        }
        if ((i & 64) == 0) {
            this.g = true;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z2;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryPromoCodeComponent(q0Var.i, this.a, q0Var.f50o);
    }

    public final f b() {
        f fVar = this.f;
        if (fVar == null) {
            return (Intrinsics.areEqual(this.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_757575 : com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0).b();
        }
        return fVar;
    }

    public final f c() {
        f fVar = this.e;
        return fVar == null ? Intrinsics.areEqual(this.b, "Dark") ? new f(-1) : com.appsamurai.storyly.config.styling.a.COLOR_212121.b() : fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        Float f = this.c;
        int iHashCode3 = f == null ? 0 : f.hashCode();
        f fVar = this.d;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.e;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.f;
        int i3 = fVar3 != null ? fVar3.a : 0;
        boolean z = this.g;
        ?? r6 = z;
        if (z) {
            r6 = 1;
        }
        boolean z2 = this.h;
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + i2) * 31) + i3) * 31) + r6) * 31) + (z2 ? 1 : z2);
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var, int i) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryPromoCodeComponent(q0Var.i, this.a, q0Var.f50o);
    }

    public final f a() {
        f fVar = this.d;
        return fVar == null ? Intrinsics.areEqual(this.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_212121.b() : new f(-1) : fVar;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<y0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyPromoCodeLayer", aVar, 8);
            pluginGeneratedSerialDescriptor.ColorUtils("text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", false);
            pluginGeneratedSerialDescriptor.ColorUtils("l_h", true);
            pluginGeneratedSerialDescriptor.ColorUtils("b_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            boolean zIsEnabledMessage;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            boolean z;
            int i;
            String str;
            String str2;
            Object objColorUtilsCompanion4;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 7;
            int i3 = 6;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, null);
                f.a aVar = f.b;
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, aVar, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, aVar, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, aVar, null);
                boolean zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 6);
                i = 255;
                str = strToggleMessageCompanion;
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                z = zIsEnabledMessage2;
                str2 = strToggleMessageCompanion2;
            } else {
                boolean z2 = true;
                boolean zIsEnabledMessage3 = false;
                int i4 = 0;
                Object objColorUtilsCompanion5 = null;
                String strToggleMessageCompanion3 = null;
                String strToggleMessageCompanion4 = null;
                Object objColorUtilsCompanion6 = null;
                Object objColorUtilsCompanion7 = null;
                Object objColorUtilsCompanion8 = null;
                boolean zIsEnabledMessage4 = false;
                while (z2) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z2 = false;
                            i2 = 7;
                            break;
                        case 0:
                            i4 |= 1;
                            strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 1:
                            c = 2;
                            strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                            i4 |= 2;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 2:
                            c = 2;
                            i4 |= 4;
                            objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, objColorUtilsCompanion7);
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 3:
                            objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, f.b, objColorUtilsCompanion6);
                            i4 |= 8;
                            break;
                        case 4:
                            objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, objColorUtilsCompanion8);
                            i4 |= 16;
                            break;
                        case 5:
                            objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, f.b, objColorUtilsCompanion5);
                            i4 |= 32;
                            break;
                        case 6:
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i3);
                            i4 |= 64;
                            break;
                        case 7:
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i2);
                            i4 |= 128;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                zIsEnabledMessage = zIsEnabledMessage3;
                objColorUtilsCompanion = objColorUtilsCompanion7;
                objColorUtilsCompanion2 = objColorUtilsCompanion5;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                z = zIsEnabledMessage4;
                i = i4;
                str = strToggleMessageCompanion3;
                str2 = strToggleMessageCompanion4;
                objColorUtilsCompanion4 = objColorUtilsCompanion6;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new y0(i, str, str2, (Float) objColorUtilsCompanion, (f) objColorUtilsCompanion4, (f) objColorUtilsCompanion3, (f) objColorUtilsCompanion2, z, zIsEnabledMessage, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            y0 y0Var = (y0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(y0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(y0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(y0Var, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, y0Var.a);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, y0Var.b);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || y0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, FloatSerializer.INSTANCE, y0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || y0Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, f.b, y0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || y0Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, f.b, y0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || y0Var.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, f.b, y0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !y0Var.g) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 6, y0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || y0Var.h) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 7, y0Var.h);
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
        StringBuilder sb = new StringBuilder("StorylyPromoCodeLayer(promoCode=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", lineHeight=");
        sb.append(this.c);
        sb.append(", backgroundColor=");
        sb.append(this.d);
        sb.append(", textColor=");
        sb.append(this.e);
        sb.append(", borderColor=");
        sb.append(this.f);
        sb.append(", isBold=");
        sb.append(this.g);
        sb.append(", isItalic=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Intrinsics.areEqual(this.a, y0Var.a) && Intrinsics.areEqual(this.b, y0Var.b) && Intrinsics.areEqual((Object) this.c, (Object) y0Var.c) && Intrinsics.areEqual(this.d, y0Var.d) && Intrinsics.areEqual(this.e, y0Var.e) && Intrinsics.areEqual(this.f, y0Var.f) && this.g == y0Var.g && this.h == y0Var.h;
    }
}
