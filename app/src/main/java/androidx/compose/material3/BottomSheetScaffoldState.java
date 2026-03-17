package androidx.compose.material3;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/material3/BottomSheetScaffoldState;", "", "Landroidx/compose/material3/SheetState;", "p0", "Landroidx/compose/material3/SnackbarHostState;", "p1", "<init>", "(Landroidx/compose/material3/SheetState;Landroidx/compose/material3/SnackbarHostState;)V", "ColorUtils", "Landroidx/compose/material3/SheetState;", "()Landroidx/compose/material3/SheetState;", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/material3/SnackbarHostState;", "ColorUtilsCompanion", "()Landroidx/compose/material3/SnackbarHostState;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomSheetScaffoldState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SheetState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SnackbarHostState IsEnabledMessage;

    public BottomSheetScaffoldState(SheetState sheetState, SnackbarHostState snackbarHostState) {
        this.IsEnabledMessageCompanion = sheetState;
        this.IsEnabledMessage = snackbarHostState;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final SnackbarHostState getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final SheetState getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
