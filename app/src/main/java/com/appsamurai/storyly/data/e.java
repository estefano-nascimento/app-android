package com.appsamurai.storyly.data;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public enum e {
    CTA("cta"),
    Sheet("sheet");

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("CTAType", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    public static final class a implements KSerializer<e> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            return !Intrinsics.areEqual(decoder.WakelockPlusApiCompanionExternalSyntheticLambda0(), "cta") ? e.Sheet : e.CTA;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return e.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            e eVar = (e) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(eVar, "");
            encoder.FlutterError(eVar.a);
        }
    }

    e(String str) {
        this.a = str;
    }
}
