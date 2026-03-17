package com.appsamurai.storyly.data;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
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
public enum x {
    Top("top"),
    Center(TtmlNode.CENTER),
    Bottom("bottom");

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("VerticalPosition", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    public static final class a implements KSerializer<x> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            x xVar = x.Top;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "top")) {
                return xVar;
            }
            x xVar2 = x.Center;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, TtmlNode.CENTER)) {
                return xVar2;
            }
            x xVar3 = x.Bottom;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "bottom")) {
                return xVar3;
            }
            return null;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtilsCompanion() {
            return x.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            x xVar = (x) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            if (xVar != null) {
                encoder.FlutterError(xVar.a);
            }
        }
    }

    x(String str) {
        this.a = str;
    }
}
