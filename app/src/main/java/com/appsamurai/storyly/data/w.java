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
public enum w {
    Start("start"),
    Center(TtmlNode.CENTER),
    End(TtmlNode.END);

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("TextAlignment", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    public static final class a implements KSerializer<w> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            w wVar = w.Start;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "start")) {
                return wVar;
            }
            w wVar2 = w.Center;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, TtmlNode.CENTER)) {
                return wVar2;
            }
            w wVar3 = w.End;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, TtmlNode.END)) {
                return wVar3;
            }
            return null;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return w.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            w wVar = (w) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            if (wVar != null) {
                encoder.FlutterError(wVar.a);
            }
        }
    }

    w(String str) {
        this.a = str;
    }
}
