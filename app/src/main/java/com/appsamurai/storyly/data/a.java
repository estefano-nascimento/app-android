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
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArraySerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class a {
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final JsonArray d;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ a(int i, @SerialName Integer num, @SerialName Integer num2, @SerialName Integer num3, @SerialName JsonArray jsonArray) {
        this.a = (i & 1) == 0 ? 1 : num;
        if ((i & 2) == 0) {
            this.b = 1;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = Integer.MAX_VALUE;
        } else {
            this.c = num3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = jsonArray;
        }
    }

    public a(Integer num, Integer num2, Integer num3, JsonArray jsonArray) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = jsonArray;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(Integer num, Integer num2, Integer num3, JsonArray jsonArray, int i) {
        this((i & 1) != 0 ? num : null, (i & 2) == 0 ? null : 1, (i & 4) != 0 ? Integer.MAX_VALUE : null, null);
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.data.a$a */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class C0145a implements GeneratedSerializer<a> {
        public static final C0145a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            C0145a c0145a = new C0145a();
            a = c0145a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.AdData", c0145a, 4);
            pluginGeneratedSerialDescriptor.ColorUtils("ad_first", true);
            pluginGeneratedSerialDescriptor.ColorUtils("ad_frequency", true);
            pluginGeneratedSerialDescriptor.ColorUtils("ad_cap", true);
            pluginGeneratedSerialDescriptor.ColorUtils("ad_template", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(JsonArraySerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            int i;
            Object objColorUtilsCompanion4;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion5 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, JsonArraySerializer.INSTANCE, null);
                i = 15;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion6 = null;
                Object objColorUtilsCompanion7 = null;
                Object objColorUtilsCompanion8 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, IntSerializer.INSTANCE, objColorUtilsCompanion5);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, IntSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, IntSerializer.INSTANCE, objColorUtilsCompanion7);
                        i2 |= 4;
                    } else {
                        if (iWakelockPlusApiCompanion != 3) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, JsonArraySerializer.INSTANCE, objColorUtilsCompanion8);
                        i2 |= 8;
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion6;
                objColorUtilsCompanion2 = objColorUtilsCompanion7;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                Object obj = objColorUtilsCompanion5;
                i = i2;
                objColorUtilsCompanion4 = obj;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new a(i, (Integer) objColorUtilsCompanion4, (Integer) objColorUtilsCompanion, (Integer) objColorUtilsCompanion2, (JsonArray) objColorUtilsCompanion3);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Integer num;
            Integer num2;
            Integer num3;
            a aVar = (a) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || (num3 = aVar.a) == null || num3.intValue() != 1) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, IntSerializer.INSTANCE, aVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || (num2 = aVar.b) == null || num2.intValue() != 1) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, IntSerializer.INSTANCE, aVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || (num = aVar.c) == null || num.intValue() != Integer.MAX_VALUE) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, IntSerializer.INSTANCE, aVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || aVar.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, JsonArraySerializer.INSTANCE, aVar.d);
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

    public a() {
        this((Integer) null, (Integer) null, (Integer) null, (JsonArray) null, 15);
    }
}
