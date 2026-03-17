package com.appsamurai.storyly.config.styling;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes2.dex */
@Serializable(FlutterError = a.class)
public enum b {
    SHARP("sharp"),
    SOFT("soft"),
    ROUND("round"),
    RETRO("retro");

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("StorylyTextBackgroundType", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<b> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            b bVar = b.SHARP;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "sharp")) {
                return bVar;
            }
            b bVar2 = b.SOFT;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "soft")) {
                return bVar2;
            }
            b bVar3 = b.ROUND;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "round")) {
                return bVar3;
            }
            b bVar4 = b.RETRO;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "retro")) {
                return bVar4;
            }
            return null;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return b.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            encoder.FlutterError(bVar == null ? "none" : bVar.a);
        }
    }

    b(String str) {
        this.a = str;
    }
}
