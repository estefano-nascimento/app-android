package androidx.compose.material;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\b\u0010\u000e"}, d2 = {"Landroidx/compose/material/BottomSheetScaffoldState;", "", "Landroidx/compose/material/BottomSheetState;", "p0", "Landroidx/compose/material/SnackbarHostState;", "p1", "<init>", "(Landroidx/compose/material/BottomSheetState;Landroidx/compose/material/SnackbarHostState;)V", "IsEnabledMessageCompanion", "Landroidx/compose/material/BottomSheetState;", "ColorUtils", "()Landroidx/compose/material/BottomSheetState;", "IsEnabledMessage", "Landroidx/compose/material/SnackbarHostState;", "()Landroidx/compose/material/SnackbarHostState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomSheetScaffoldState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SnackbarHostState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BottomSheetState IsEnabledMessage;

    public BottomSheetScaffoldState(BottomSheetState bottomSheetState, SnackbarHostState snackbarHostState) {
        this.IsEnabledMessage = bottomSheetState;
        this.IsEnabledMessageCompanion = snackbarHostState;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final SnackbarHostState getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final BottomSheetState getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
