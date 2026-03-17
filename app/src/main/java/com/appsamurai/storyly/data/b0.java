package com.appsamurai.storyly.data;

import com.appsamurai.storyly.ad.StorylyAdView;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class b0 extends p0 {
    public StorylyAdView a;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ b0(int i, StorylyAdView storylyAdView, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = storylyAdView;
        }
    }

    public b0() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<b0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyAdLayer", aVar, 1);
            pluginGeneratedSerialDescriptor.ColorUtils("adView", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(new ContextualSerializer(Reflection.getOrCreateKotlinClass(StorylyAdView.class), new KSerializer[0]))};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            SerializationConstructorMarker serializationConstructorMarker = null;
            int i = 1;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ContextualSerializer(Reflection.getOrCreateKotlinClass(StorylyAdView.class), new KSerializer[0]), null);
            } else {
                objColorUtilsCompanion = null;
                int i2 = 0;
                boolean z = true;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else {
                        if (iWakelockPlusApiCompanion != 0) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ContextualSerializer(Reflection.getOrCreateKotlinClass(StorylyAdView.class), new KSerializer[0]), objColorUtilsCompanion);
                        i2 = 1;
                    }
                }
                i = i2;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new b0(i, (StorylyAdView) objColorUtilsCompanion, serializationConstructorMarker);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            b0 b0Var = (b0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(b0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(b0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(b0Var, compositeEncoderFlutterError, serialDescriptor);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || b0Var.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, new ContextualSerializer(Reflection.getOrCreateKotlinClass(StorylyAdView.class), new KSerializer[0]), b0Var.a);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getFlutterError() {
            return b;
        }
    }
}
