package com.appsamurai.storyly;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lcom/appsamurai/storyly/StoryGroupType;", "", "", "customName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCustomName", "()Ljava/lang/String;", "StoryGroupTypeDeserializer", "Default", "Ad", "Live", "Redirect", "AUTOMATED_SHOPPABLE"}, k = 1, mv = {1, 5, 1})
@Serializable(FlutterError = Companion.class)
public enum StoryGroupType {
    Default("default"),
    Ad("ad"),
    Live("live"),
    Redirect("redirect"),
    AUTOMATED_SHOPPABLE("sdk_automated_shoppable");


    /* JADX INFO: renamed from: StoryGroupTypeDeserializer, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.ColorUtils("StoryGroupType", PrimitiveKind.STRING.INSTANCE);
    private final String customName;

    /* JADX INFO: renamed from: com.appsamurai.storyly.StoryGroupType$StoryGroupTypeDeserializer, reason: from kotlin metadata */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/appsamurai/storyly/StoryGroupType$StoryGroupTypeDeserializer;", "Lkotlinx/serialization/KSerializer;", "Lcom/appsamurai/storyly/StoryGroupType;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/appsamurai/storyly/StoryGroupType;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/appsamurai/storyly/StoryGroupType;)V", "serializer", "()Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;"}, k = 1, mv = {1, 5, 1})
    public static final class Companion implements KSerializer<StoryGroupType> {
        private Companion() {
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public final SerialDescriptor getDescriptor() {
            return StoryGroupType.descriptor;
        }

        public final KSerializer<StoryGroupType> serializer() {
            return StoryGroupType.INSTANCE;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final StoryGroupType deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
            StoryGroupType storyGroupType = StoryGroupType.Ad;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, storyGroupType.getCustomName())) {
                return storyGroupType;
            }
            StoryGroupType storyGroupType2 = StoryGroupType.Live;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, storyGroupType2.getCustomName())) {
                return storyGroupType2;
            }
            StoryGroupType storyGroupType3 = StoryGroupType.AUTOMATED_SHOPPABLE;
            if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, storyGroupType3.getCustomName())) {
                return storyGroupType3;
            }
            StoryGroupType storyGroupType4 = StoryGroupType.Redirect;
            return !Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, storyGroupType4.getCustomName()) ? StoryGroupType.Default : storyGroupType4;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, StoryGroupType value) {
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(value, "");
            encoder.FlutterError(value.getCustomName());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    StoryGroupType(String str) {
        this.customName = str;
    }

    public final String getCustomName() {
        return this.customName;
    }
}
