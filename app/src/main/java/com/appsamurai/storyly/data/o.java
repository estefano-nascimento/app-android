package com.appsamurai.storyly.data;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class o {
    public final Float a;
    public final Float b;
    public final Float c;
    public final Float d;
    public final Float e;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ o(int i, @SerialName Float f, @SerialName Float f2, @SerialName Float f3, @SerialName Float f4, @SerialName Float f5) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = f;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = f2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = f3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = f4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = f5;
        }
    }

    public o(Float f, Float f2, Float f3, Float f4, Float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }

    public /* synthetic */ o(Float f, Float f2, Float f3, Float f4, Float f5, int i) {
        this(null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyFrameScheme(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", rotation=");
        sb.append(this.c);
        sb.append(", opacity=");
        sb.append(this.d);
        sb.append(", scale=");
        sb.append(this.e);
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
        Float f5 = this.e;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (f5 != null ? f5.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<o> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.KeyFrameScheme", aVar, 5);
            pluginGeneratedSerialDescriptor.ColorUtils("x", true);
            pluginGeneratedSerialDescriptor.ColorUtils("y", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r", true);
            pluginGeneratedSerialDescriptor.ColorUtils("o", true);
            pluginGeneratedSerialDescriptor.ColorUtils("s", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            int i;
            Object objColorUtilsCompanion5;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion6 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, FloatSerializer.INSTANCE, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, FloatSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, FloatSerializer.INSTANCE, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, FloatSerializer.INSTANCE, null);
                i = 31;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion7 = null;
                Object objColorUtilsCompanion8 = null;
                Object objColorUtilsCompanion9 = null;
                Object objColorUtilsCompanion10 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, FloatSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, FloatSerializer.INSTANCE, objColorUtilsCompanion7);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, objColorUtilsCompanion8);
                        i2 |= 4;
                    } else if (iWakelockPlusApiCompanion == 3) {
                        objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, FloatSerializer.INSTANCE, objColorUtilsCompanion9);
                        i2 |= 8;
                    } else {
                        if (iWakelockPlusApiCompanion != 4) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, FloatSerializer.INSTANCE, objColorUtilsCompanion10);
                        i2 |= 16;
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion7;
                objColorUtilsCompanion2 = objColorUtilsCompanion8;
                objColorUtilsCompanion3 = objColorUtilsCompanion9;
                objColorUtilsCompanion4 = objColorUtilsCompanion10;
                Object obj = objColorUtilsCompanion6;
                i = i2;
                objColorUtilsCompanion5 = obj;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new o(i, (Float) objColorUtilsCompanion5, (Float) objColorUtilsCompanion, (Float) objColorUtilsCompanion2, (Float) objColorUtilsCompanion3, (Float) objColorUtilsCompanion4);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            o oVar = (o) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(oVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(oVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || oVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, FloatSerializer.INSTANCE, oVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || oVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, FloatSerializer.INSTANCE, oVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || oVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, FloatSerializer.INSTANCE, oVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || oVar.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, FloatSerializer.INSTANCE, oVar.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || oVar.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, FloatSerializer.INSTANCE, oVar.e);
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual((Object) this.a, (Object) oVar.a) && Intrinsics.areEqual((Object) this.b, (Object) oVar.b) && Intrinsics.areEqual((Object) this.c, (Object) oVar.c) && Intrinsics.areEqual((Object) this.d, (Object) oVar.d) && Intrinsics.areEqual((Object) this.e, (Object) oVar.e);
    }

    public o() {
        this((Float) null, (Float) null, (Float) null, (Float) null, (Float) null, 31);
    }
}
