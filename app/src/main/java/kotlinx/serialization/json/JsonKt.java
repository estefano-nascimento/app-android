package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class JsonKt {
    public static /* synthetic */ Json IsEnabledMessageCompanion(Function1 function1) {
        Json.Companion companion = Json.INSTANCE;
        Intrinsics.checkNotNullParameter(companion, "");
        Intrinsics.checkNotNullParameter(function1, "");
        JsonBuilder jsonBuilder = new JsonBuilder(companion);
        function1.invoke(jsonBuilder);
        if (jsonBuilder.WakelockPlusApiCompanioncodec2 && !Intrinsics.areEqual(jsonBuilder.FlutterError, "type")) {
            throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
        }
        if (!jsonBuilder.WakelockPlusApi) {
            if (!Intrinsics.areEqual(jsonBuilder.WakelockPlusApiCompanion, "    ")) {
                throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
            }
        } else if (!Intrinsics.areEqual(jsonBuilder.WakelockPlusApiCompanion, "    ")) {
            String str = jsonBuilder.WakelockPlusApiCompanion;
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                    StringBuilder sb = new StringBuilder("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ");
                    sb.append(jsonBuilder.WakelockPlusApiCompanion);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }
        return new JsonImpl(new JsonConfiguration(jsonBuilder.IsEnabledMessageCompanion, jsonBuilder.Messages_gKt, jsonBuilder.ToggleMessageCompanion, jsonBuilder.ColorUtils, jsonBuilder.WakelockPlusApi, jsonBuilder.ToggleMessage, jsonBuilder.WakelockPlusApiCompanion, jsonBuilder.ColorUtilsCompanion, jsonBuilder.WakelockPlusApiCompanioncodec2, jsonBuilder.FlutterError, jsonBuilder.IsEnabledMessage, jsonBuilder.ArtificialStackFrames), jsonBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }
}
