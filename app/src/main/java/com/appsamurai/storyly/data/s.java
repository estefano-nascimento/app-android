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
public enum s {
    Pin("pin"),
    Star("star");

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("PinIcon", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    public static final class a implements KSerializer<s> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            s sVar = s.Pin;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "pin")) {
                return sVar;
            }
            s sVar2 = s.Star;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "star")) {
                return sVar2;
            }
            return null;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return s.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            s sVar = (s) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            if (sVar != null) {
                encoder.FlutterError(sVar.a);
            }
        }
    }

    s(String str) {
        this.a = str;
    }
}
