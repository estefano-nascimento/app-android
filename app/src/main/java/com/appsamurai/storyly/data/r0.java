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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class r0 {
    public final Integer a;
    public final Integer b;
    public final Integer c;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ r0(int i, @SerialName Integer num, @SerialName Integer num2, @SerialName Integer num3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num3;
        }
    }

    public r0(Integer num, Integer num2, Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = num3;
    }

    public /* synthetic */ r0(Integer num, Integer num2, Integer num3, int i) {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyNudgeSettings(frequency=");
        sb.append(this.a);
        sb.append(", max=");
        sb.append(this.b);
        sb.append(", start=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.b;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        Integer num3 = this.c;
        return (((iHashCode * 31) + iHashCode2) * 31) + (num3 != null ? num3.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<r0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyNudgeSettings", aVar, 3);
            pluginGeneratedSerialDescriptor.ColorUtils("frequency", true);
            pluginGeneratedSerialDescriptor.ColorUtils("max", true);
            pluginGeneratedSerialDescriptor.ColorUtils("start", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE)};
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
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, IntSerializer.INSTANCE, null);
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
                        objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, IntSerializer.INSTANCE, objColorUtilsCompanion4);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, IntSerializer.INSTANCE, objColorUtilsCompanion5);
                        i2 |= 2;
                    } else {
                        if (iWakelockPlusApiCompanion != 2) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, IntSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 4;
                    }
                }
                i = i2;
                objColorUtilsCompanion = objColorUtilsCompanion4;
                objColorUtilsCompanion2 = objColorUtilsCompanion5;
                objColorUtilsCompanion3 = objColorUtilsCompanion6;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new r0(i, (Integer) objColorUtilsCompanion, (Integer) objColorUtilsCompanion2, (Integer) objColorUtilsCompanion3);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            r0 r0Var = (r0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(r0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(r0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || r0Var.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, IntSerializer.INSTANCE, r0Var.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || r0Var.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, IntSerializer.INSTANCE, r0Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || r0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, IntSerializer.INSTANCE, r0Var.c);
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
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Intrinsics.areEqual(this.a, r0Var.a) && Intrinsics.areEqual(this.b, r0Var.b) && Intrinsics.areEqual(this.c, r0Var.c);
    }

    public r0() {
        this((Integer) null, (Integer) null, (Integer) null, 7);
    }
}
