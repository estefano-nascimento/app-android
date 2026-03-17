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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class p {
    public final String a;
    public final String b;
    public final String c;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ p(int i, @SerialName String str, @SerialName String str2, @SerialName String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(p.class, obj.getClass())) {
            return false;
        }
        p pVar = obj instanceof p ? (p) obj : null;
        if (Intrinsics.areEqual(this.c, pVar == null ? null : pVar.c)) {
            if (Intrinsics.areEqual(this.b, pVar != null ? pVar.b : null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.c;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public p(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public /* synthetic */ p(String str, String str2, String str3, int i) {
        this(null, null, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<p> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.ProductInformation", aVar, 3);
            pluginGeneratedSerialDescriptor.ColorUtils("id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("product_id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("product_group_id", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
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
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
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
                        objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, objColorUtilsCompanion4);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, objColorUtilsCompanion5);
                        i2 |= 2;
                    } else {
                        if (iWakelockPlusApiCompanion != 2) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 4;
                    }
                }
                i = i2;
                objColorUtilsCompanion = objColorUtilsCompanion4;
                objColorUtilsCompanion2 = objColorUtilsCompanion5;
                objColorUtilsCompanion3 = objColorUtilsCompanion6;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new p(i, (String) objColorUtilsCompanion, (String) objColorUtilsCompanion2, (String) objColorUtilsCompanion3);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            p pVar = (p) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(pVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(pVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || pVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, pVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || pVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, StringSerializer.INSTANCE, pVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || pVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, pVar.c);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtilsCompanion() {
            return b;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProductInformation(id=");
        sb.append((Object) this.a);
        sb.append(", productId=");
        sb.append((Object) this.b);
        sb.append(", productGroupId=");
        sb.append((Object) this.c);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p() {
        String str = null;
        this(str, str, str, 7);
    }
}
