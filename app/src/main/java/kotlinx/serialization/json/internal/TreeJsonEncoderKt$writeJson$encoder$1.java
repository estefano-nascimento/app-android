package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/serialization/json/JsonElement;", "p0", "", "ColorUtils", "(Lkotlinx/serialization/json/JsonElement;)V"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class TreeJsonEncoderKt$writeJson$encoder$1 extends Lambda implements Function1<JsonElement, Unit> {
    final /* synthetic */ Ref.ObjectRef<JsonElement> $IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public final void ColorUtils(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        this.$IsEnabledMessageCompanion.element = jsonElement;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(JsonElement jsonElement) {
        ColorUtils(jsonElement);
        return Unit.INSTANCE;
    }
}
