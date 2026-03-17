package androidx.compose.ui.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorValueInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0002\b\u00108\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalConsumerImpl;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/modifier/ModifierLocalReadScope;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ModifierLocalConsumerImpl extends InspectorValueInfo implements ModifierLocalConsumer {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<ModifierLocalReadScope, Unit> ColorUtils;

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public final void ColorUtilsCompanion(ModifierLocalReadScope p0) {
        this.ColorUtils.invoke(p0);
    }

    public final boolean equals(Object p0) {
        return (p0 instanceof ModifierLocalConsumerImpl) && Intrinsics.areEqual(((ModifierLocalConsumerImpl) p0).ColorUtils, this.ColorUtils);
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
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
