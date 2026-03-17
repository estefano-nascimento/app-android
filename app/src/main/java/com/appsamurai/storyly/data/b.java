package com.appsamurai.storyly.data;

import io.flutter.plugins.firebase.crashlytics.Constants;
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
    Box("box"),
    Line(Constants.LINE),
    Word("word"),
    Letter("letter");

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("AnimatedBy", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<b> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            b bVar = b.Word;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "word")) {
                return bVar;
            }
            b bVar2 = b.Line;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, Constants.LINE)) {
                return bVar2;
            }
            return !Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "letter") ? b.Box : b.Letter;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public final SerialDescriptor getDescriptor() {
            return b.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            encoder.FlutterError(bVar.a);
        }
    }

    b(String str) {
        this.a = str;
    }
}
