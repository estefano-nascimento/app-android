package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import com.qualtrics.digital.EmbeddedFeedbackUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\r\u001a\u00060\nR\u00020\u00008\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/ui/platform/InspectableModifier;", "Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/platform/InspectableModifier$End;", "FlutterError", "Landroidx/compose/ui/platform/InspectableModifier$End;", "ColorUtils", "()Landroidx/compose/ui/platform/InspectableModifier$End;", EmbeddedFeedbackUtils.END_QUESTIONS_TAG}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InspectableModifier extends InspectorValueInfo implements Modifier.Element {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final End ColorUtils;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectableModifier$End;", "Landroidx/compose/ui/Modifier$Element;", "<init>", "(Landroidx/compose/ui/platform/InspectableModifier;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class End implements Modifier.Element {
        public End() {
        }

        @Override // androidx.compose.ui.Modifier
        public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
            return Modifier.CC.FlutterError(this, modifier);
        }

        @Override // androidx.compose.ui.Modifier
        public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
            return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
        }

        @Override // androidx.compose.ui.Modifier
        public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
            return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
        }
    }

    public InspectableModifier(Function1<? super InspectorInfo, Unit> function1) {
        super(function1);
        this.ColorUtils = new End();
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final End getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}
