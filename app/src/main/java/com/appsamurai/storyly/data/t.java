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

/* JADX INFO: loaded from: classes2.dex */
@Serializable(FlutterError = a.class)
public enum t {
    TopLeft("top_left"),
    TopCenter("top_center"),
    TopRight("top_right"),
    Left(TtmlNode.LEFT),
    Center(TtmlNode.CENTER),
    Right(TtmlNode.RIGHT),
    BottomLeft("bottom_left"),
    BottomCenter("bottom_center"),
    BottomRight("bottom_right");

    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("Position", PrimitiveKind.STRING.INSTANCE);
    public final String a;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<t> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            t tVar = t.TopLeft;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "top_left")) {
                return tVar;
            }
            t tVar2 = t.TopCenter;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "top_center")) {
                return tVar2;
            }
            t tVar3 = t.TopRight;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "top_right")) {
                return tVar3;
            }
            t tVar4 = t.Left;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, TtmlNode.LEFT)) {
                return tVar4;
            }
            t tVar5 = t.Center;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, TtmlNode.CENTER)) {
                return tVar5;
            }
            t tVar6 = t.Right;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, TtmlNode.RIGHT)) {
                return tVar6;
            }
            t tVar7 = t.BottomLeft;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "bottom_left")) {
                return tVar7;
            }
            t tVar8 = t.BottomCenter;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "bottom_center")) {
                return tVar8;
            }
            t tVar9 = t.BottomRight;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "bottom_right")) {
                return tVar9;
            }
            return null;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return t.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            t tVar = (t) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            if (tVar != null) {
                encoder.FlutterError(tVar.a);
            }
        }
    }

    t(String str) {
        this.a = str;
    }
}
