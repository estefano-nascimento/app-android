package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.actionmodecallback.FloatingTextActionModeCallback;
import androidx.compose.ui.platform.actionmodecallback.TextActionModeCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJW\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00158\u0017@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b"}, d2 = {"Landroidx/compose/ui/platform/AndroidTextToolbar;", "Landroidx/compose/ui/platform/TextToolbar;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "", "ColorUtilsCompanion", "()V", "Landroidx/compose/ui/geometry/Rect;", "Lkotlin/Function0;", "p1", "p2", "p3", "p4", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ActionMode;", "ColorUtils", "Landroid/view/ActionMode;", "IsEnabledMessage", "Landroidx/compose/ui/platform/TextToolbarStatus;", "FlutterError", "Landroidx/compose/ui/platform/TextToolbarStatus;", "()Landroidx/compose/ui/platform/TextToolbarStatus;", "Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;", "Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;", "Landroid/view/View;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextToolbar implements TextToolbar {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActionMode IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextActionModeCallback IsEnabledMessageCompanion = new TextActionModeCallback(new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            ColorUtilsCompanion();
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion() {
            this.ColorUtils.IsEnabledMessage = null;
        }

        {
            super(0);
        }
    }, null, null, null, null, null, 62, null);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private TextToolbarStatus ColorUtilsCompanion = TextToolbarStatus.Hidden;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final View ColorUtils;

    public AndroidTextToolbar(View view) {
        this.ColorUtils = view;
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion = TextToolbarStatus.Hidden;
        ActionMode actionMode = this.IsEnabledMessage;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public final void IsEnabledMessageCompanion(Rect p0, Function0<Unit> p1, Function0<Unit> p2, Function0<Unit> p3, Function0<Unit> p4) {
        this.IsEnabledMessageCompanion.ToggleMessage = p0;
        this.IsEnabledMessageCompanion.FlutterError = p1;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion = p3;
        this.IsEnabledMessageCompanion.IsEnabledMessage = p2;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = p4;
        ActionMode actionMode = this.IsEnabledMessage;
        if (actionMode == null) {
            this.ColorUtilsCompanion = TextToolbarStatus.Shown;
            TextToolbarHelperMethods textToolbarHelperMethods = TextToolbarHelperMethods.INSTANCE;
            this.IsEnabledMessage = TextToolbarHelperMethods.IsEnabledMessageCompanion(this.ColorUtils, new FloatingTextActionModeCallback(this.IsEnabledMessageCompanion));
        } else if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextToolbarStatus getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
