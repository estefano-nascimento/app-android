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
public final class m {
    public final Float a;
    public final Float b;
    public final Float c;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ m(int i, @SerialName Float f, @SerialName Float f2, @SerialName Float f3) {
        int i2 = i & 1;
        Float fValueOf = Float.valueOf(50.0f);
        this.a = i2 == 0 ? fValueOf : f;
        if ((i & 2) == 0) {
            this.b = fValueOf;
        } else {
            this.b = f2;
        }
        if ((i & 4) == 0) {
            this.c = Float.valueOf(1.0f);
        } else {
            this.c = f3;
        }
    }

    public m(Float f, Float f2, Float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m(Float f, Float f2, Float f3, int i) {
        Float fValueOf = Float.valueOf(50.0f);
        this((i & 1) != 0 ? fValueOf : null, (i & 2) == 0 ? null : fValueOf, (i & 4) != 0 ? Float.valueOf(1.0f) : null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FocalData(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", z=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Float f = this.a;
        int iHashCode = f == null ? 0 : f.hashCode();
        Float f2 = this.b;
        int iHashCode2 = f2 == null ? 0 : f2.hashCode();
        Float f3 = this.c;
        return (((iHashCode * 31) + iHashCode2) * 31) + (f3 != null ? f3.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<m> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.FocalData", aVar, 3);
            pluginGeneratedSerialDescriptor.ColorUtils("x", true);
            pluginGeneratedSerialDescriptor.ColorUtils("y", true);
            pluginGeneratedSerialDescriptor.ColorUtils("z", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion4 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, FloatSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, FloatSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, null);
                i = 7;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion5 = null;
                Object objColorUtilsCompanion6 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, FloatSerializer.INSTANCE, objColorUtilsCompanion4);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, FloatSerializer.INSTANCE, objColorUtilsCompanion5);
                        i2 |= 2;
                    } else {
                        if (iWakelockPlusApiCompanion != 2) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 4;
                    }
                }
                i = i2;
                objColorUtilsCompanion = objColorUtilsCompanion4;
                objColorUtilsCompanion2 = objColorUtilsCompanion5;
                objColorUtilsCompanion3 = objColorUtilsCompanion6;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new m(i, (Float) objColorUtilsCompanion, (Float) objColorUtilsCompanion2, (Float) objColorUtilsCompanion3);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            m mVar = (m) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(mVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(mVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            boolean zIsEnabledMessage = compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor);
            Float fValueOf = Float.valueOf(50.0f);
            if (zIsEnabledMessage || !Intrinsics.areEqual((Object) mVar.a, (Object) fValueOf)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, FloatSerializer.INSTANCE, mVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual((Object) mVar.b, (Object) fValueOf)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, FloatSerializer.INSTANCE, mVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual((Object) mVar.c, (Object) Float.valueOf(1.0f))) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, FloatSerializer.INSTANCE, mVar.c);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return b;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual((Object) this.a, (Object) mVar.a) && Intrinsics.areEqual((Object) this.b, (Object) mVar.b) && Intrinsics.areEqual((Object) this.c, (Object) mVar.c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m() {
        Float f = null;
        this(f, f, f, 7);
    }
}
