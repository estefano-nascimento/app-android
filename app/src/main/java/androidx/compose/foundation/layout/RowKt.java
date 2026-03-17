package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.CrossAxisAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasurePolicy;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0087\b¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u0015\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0016"}, d2 = {"DefaultRowMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "getDefaultRowMeasurePolicy$annotations", "()V", "getDefaultRowMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "Row", "", "modifier", "Landroidx/compose/ui/Modifier;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "rowMeasurePolicy", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RowKt {
    private static final MeasurePolicy ColorUtilsCompanion;

    static {
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        Arrangement arrangement = Arrangement.INSTANCE;
        Arrangement.Horizontal horizontalToggleMessage = Arrangement.ToggleMessage();
        Arrangement arrangement2 = Arrangement.INSTANCE;
        float isEnabledMessageCompanion = Arrangement.ToggleMessage().getIsEnabledMessageCompanion();
        CrossAxisAlignment.Companion companion = CrossAxisAlignment.INSTANCE;
        Alignment.Companion companion2 = Alignment.INSTANCE;
        Arrangement.Vertical vertical = null;
        ColorUtilsCompanion = new RowColumnMeasurePolicy(layoutOrientation, horizontalToggleMessage, vertical, isEnabledMessageCompanion, SizeMode.Wrap, CrossAxisAlignment.Companion.FlutterError(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1()), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.layout.MeasurePolicy ColorUtils(androidx.compose.foundation.layout.Arrangement.Horizontal r11, androidx.compose.ui.Alignment.Vertical r12, androidx.compose.runtime.Composer r13) {
        /*
            r0 = -837807694(0xffffffffce1011b2, float:-6.042697E8)
            r13.IsEnabledMessage(r0)
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.ToggleMessage()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L21
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.INSTANCE
            androidx.compose.ui.Alignment$Vertical r0 = androidx.compose.ui.Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 == 0) goto L21
            androidx.compose.ui.layout.MeasurePolicy r11 = androidx.compose.foundation.layout.RowKt.ColorUtilsCompanion
            goto L5a
        L21:
            r0 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r13.IsEnabledMessage(r0)
            boolean r0 = r13.IsEnabledMessageCompanion(r11)
            boolean r1 = r13.IsEnabledMessageCompanion(r12)
            java.lang.Object r2 = r13.ICustomTabsCallback_Parcel()
            r0 = r0 | r1
            if (r0 != 0) goto L3a
            java.lang.Object r0 = androidx.compose.runtime.Composer.Companion.ColorUtils
            if (r2 != r0) goto L54
        L3a:
            androidx.compose.foundation.layout.LayoutOrientation r4 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            float r7 = r11.getIsEnabledMessageCompanion()
            androidx.compose.foundation.layout.CrossAxisAlignment$Companion r0 = androidx.compose.foundation.layout.CrossAxisAlignment.INSTANCE
            androidx.compose.foundation.layout.CrossAxisAlignment r9 = androidx.compose.foundation.layout.CrossAxisAlignment.Companion.FlutterError(r12)
            androidx.compose.foundation.layout.SizeMode r8 = androidx.compose.foundation.layout.SizeMode.Wrap
            androidx.compose.foundation.layout.RowColumnMeasurePolicy r2 = new androidx.compose.foundation.layout.RowColumnMeasurePolicy
            r6 = 0
            r10 = 0
            r3 = r2
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r13.FlutterError(r2)
        L54:
            r13.Messages_gKt()
            r11 = r2
            androidx.compose.ui.layout.MeasurePolicy r11 = (androidx.compose.ui.layout.MeasurePolicy) r11
        L5a:
            r13.Messages_gKt()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.RowKt.ColorUtils(androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.ui.Alignment$Vertical, androidx.compose.runtime.Composer):androidx.compose.ui.layout.MeasurePolicy");
    }
}
