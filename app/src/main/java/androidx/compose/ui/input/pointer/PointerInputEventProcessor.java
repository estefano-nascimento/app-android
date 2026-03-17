package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "p1", "", "p2", "Landroidx/compose/ui/input/pointer/ProcessResult;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/pointer/PointerInputEvent;Landroidx/compose/ui/input/pointer/PositionCalculator;Z)I", "", "ColorUtilsCompanion", "()V", "Landroidx/compose/ui/input/pointer/HitPathTracker;", "Landroidx/compose/ui/input/pointer/HitPathTracker;", "Landroidx/compose/ui/node/HitTestResult;", "FlutterError", "Landroidx/compose/ui/node/HitTestResult;", "ColorUtils", "Z", "Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "IsEnabledMessage", "Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "Landroidx/compose/ui/node/LayoutNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerInputEventProcessor {
    private boolean ColorUtils;
    private final HitPathTracker ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LayoutNode IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PointerInputChangeEventProducer FlutterError = new PointerInputChangeEventProducer();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final HitTestResult IsEnabledMessageCompanion = new HitTestResult();

    public PointerInputEventProcessor(LayoutNode layoutNode) {
        this.IsEnabledMessage = layoutNode;
        this.ColorUtilsCompanion = new HitPathTracker(layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0127 A[Catch: all -> 0x023b, TRY_ENTER, TryCatch #1 {all -> 0x023b, blocks: (B:124:0x000f, B:138:0x00d7, B:149:0x0106, B:151:0x0111, B:181:0x01c9, B:157:0x0127, B:159:0x014b, B:161:0x015f, B:163:0x0167, B:165:0x016f, B:166:0x0173, B:168:0x0185, B:173:0x0191, B:175:0x0197, B:179:0x01bd, B:178:0x01a8, B:180:0x01c3, B:182:0x01cf, B:189:0x0200, B:204:0x0233, B:192:0x0205, B:194:0x0210, B:196:0x0220, B:198:0x0226, B:202:0x022f, B:185:0x01e9), top: B:213:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0197 A[Catch: all -> 0x023b, TryCatch #1 {all -> 0x023b, blocks: (B:124:0x000f, B:138:0x00d7, B:149:0x0106, B:151:0x0111, B:181:0x01c9, B:157:0x0127, B:159:0x014b, B:161:0x015f, B:163:0x0167, B:165:0x016f, B:166:0x0173, B:168:0x0185, B:173:0x0191, B:175:0x0197, B:179:0x01bd, B:178:0x01a8, B:180:0x01c3, B:182:0x01cf, B:189:0x0200, B:204:0x0233, B:192:0x0205, B:194:0x0210, B:196:0x0220, B:198:0x0226, B:202:0x022f, B:185:0x01e9), top: B:213:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01e7  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessageCompanion(androidx.compose.ui.input.pointer.PointerInputEvent r39, androidx.compose.ui.input.pointer.PositionCalculator r40, boolean r41) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.PointerInputEventProcessor.IsEnabledMessageCompanion(androidx.compose.ui.input.pointer.PointerInputEvent, androidx.compose.ui.input.pointer.PositionCalculator, boolean):int");
    }

    public final void ColorUtilsCompanion() {
        if (this.ColorUtils) {
            return;
        }
        this.FlutterError.IsEnabledMessage.FlutterError();
        HitPathTracker hitPathTracker = this.ColorUtilsCompanion;
        hitPathTracker.ColorUtils.IsEnabledMessage();
        hitPathTracker.ColorUtils.IsEnabledMessage.FlutterError();
    }
}
