package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BP\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R%\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u00020\u00038\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0019\u0010 \u001a\u00020\u00038\u0006@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/PaddingNode;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "", "p4", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "p5", "<init>", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "IsEnabledMessageCompanion", "WakelockPlusApi", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Z", "ColorUtils", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaddingElement extends ModifierNodeElement<PaddingNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public float Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public float ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float ColorUtilsCompanion;
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function1<InspectorInfo, Unit> FlutterError;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        PaddingNode paddingNode = (PaddingNode) node;
        paddingNode.ColorUtils = this.ColorUtils;
        paddingNode.IsEnabledMessage = this.Messages_gKt;
        paddingNode.IsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
        paddingNode.ColorUtilsCompanion = this.ColorUtilsCompanion;
        paddingNode.FlutterError = this.IsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private PaddingElement(float r1, float r2, float r3, float r4, boolean r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r6) {
        /*
            r0 = this;
            r0.<init>()
            r0.ColorUtils = r1
            r0.Messages_gKt = r2
            r0.IsEnabledMessageCompanion = r3
            r0.ColorUtilsCompanion = r4
            r0.IsEnabledMessage = r5
            r0.FlutterError = r6
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L20
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.INSTANCE
            float r3 = androidx.compose.ui.unit.Dp.Companion.ColorUtils()
            boolean r1 = androidx.compose.ui.unit.Dp.ColorUtils(r1, r3)
            if (r1 == 0) goto L57
        L20:
            float r1 = r0.Messages_gKt
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L32
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.INSTANCE
            float r3 = androidx.compose.ui.unit.Dp.Companion.ColorUtils()
            boolean r1 = androidx.compose.ui.unit.Dp.ColorUtils(r1, r3)
            if (r1 == 0) goto L57
        L32:
            float r1 = r0.IsEnabledMessageCompanion
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L44
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.INSTANCE
            float r3 = androidx.compose.ui.unit.Dp.Companion.ColorUtils()
            boolean r1 = androidx.compose.ui.unit.Dp.ColorUtils(r1, r3)
            if (r1 == 0) goto L57
        L44:
            float r1 = r0.ColorUtilsCompanion
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L63
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.INSTANCE
            float r2 = androidx.compose.ui.unit.Dp.Companion.ColorUtils()
            boolean r1 = androidx.compose.ui.unit.Dp.ColorUtils(r1, r2)
            if (r1 == 0) goto L57
            goto L63
        L57:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Padding must be non-negative"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.PaddingElement.<init>(float, float, float, float, boolean, kotlin.jvm.functions.Function1):void");
    }

    public final int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.ColorUtils);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.Messages_gKt);
        int iIsEnabledMessage3 = Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
        return (((((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + iIsEnabledMessage3) * 31) + Dp.IsEnabledMessage(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final boolean equals(Object p0) {
        PaddingElement paddingElement = p0 instanceof PaddingElement ? (PaddingElement) p0 : null;
        return paddingElement != null && Dp.ColorUtils(this.ColorUtils, paddingElement.ColorUtils) && Dp.ColorUtils(this.Messages_gKt, paddingElement.Messages_gKt) && Dp.ColorUtils(this.IsEnabledMessageCompanion, paddingElement.IsEnabledMessageCompanion) && Dp.ColorUtils(this.ColorUtilsCompanion, paddingElement.ColorUtilsCompanion) && this.IsEnabledMessage == paddingElement.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new PaddingNode(this.ColorUtils, this.Messages_gKt, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, null);
    }

    public /* synthetic */ PaddingElement(float f, float f2, float f3, float f4, boolean z, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, z, function1);
    }
}
