package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Landroidx/compose/ui/focus/FocusRestorerNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/FocusRequester;", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/focus/FocusProperties;", "", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusProperties;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusRestorerNode extends Modifier.Node implements FocusPropertiesModifierNode, FocusRequesterModifierNode {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Function0<FocusRequester> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<FocusDirection, FocusRequester> IsEnabledMessage = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onExit$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ FocusRequester invoke(FocusDirection focusDirection) {
            return ColorUtilsCompanion(focusDirection.FlutterError);
        }

        public final FocusRequester ColorUtilsCompanion(int i) {
            FocusRequesterModifierNodeKt.ColorUtils(this.ColorUtilsCompanion);
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        {
            super(1);
        }
    };

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<FocusDirection, FocusRequester> ColorUtilsCompanion = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onEnter$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ FocusRequester invoke(FocusDirection focusDirection) {
            return ColorUtilsCompanion(focusDirection.FlutterError);
        }

        public final FocusRequester ColorUtilsCompanion(int i) {
            FocusRequester focusRequesterInvoke;
            if (FocusRequesterModifierNodeKt.IsEnabledMessage(this.IsEnabledMessage)) {
                FocusRequester.Companion companion = FocusRequester.INSTANCE;
                return FocusRequester.Companion.ColorUtils();
            }
            Function0<FocusRequester> function0 = this.IsEnabledMessage.FlutterError;
            if (function0 != null && (focusRequesterInvoke = function0.invoke()) != null) {
                return focusRequesterInvoke;
            }
            FocusRequester.Companion companion2 = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        {
            super(1);
        }
    };

    public FocusRestorerNode(Function0<FocusRequester> function0) {
        this.FlutterError = function0;
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void IsEnabledMessage(FocusProperties p0) {
        p0.ColorUtilsCompanion(this.ColorUtilsCompanion);
        p0.IsEnabledMessage(this.IsEnabledMessage);
    }
}
