package androidx.compose.material;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\u000f"}, d2 = {"Landroidx/compose/material/ScaffoldState;", "", "Landroidx/compose/material/DrawerState;", "p0", "Landroidx/compose/material/SnackbarHostState;", "p1", "<init>", "(Landroidx/compose/material/DrawerState;Landroidx/compose/material/SnackbarHostState;)V", "IsEnabledMessage", "Landroidx/compose/material/DrawerState;", "IsEnabledMessageCompanion", "()Landroidx/compose/material/DrawerState;", "FlutterError", "ColorUtilsCompanion", "Landroidx/compose/material/SnackbarHostState;", "()Landroidx/compose/material/SnackbarHostState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScaffoldState {
    private final SnackbarHostState ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DrawerState FlutterError;

    public ScaffoldState(DrawerState drawerState, SnackbarHostState snackbarHostState) {
        this.FlutterError = drawerState;
        this.ColorUtilsCompanion = snackbarHostState;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final SnackbarHostState getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final DrawerState getFlutterError() {
        return this.FlutterError;
    }
}
