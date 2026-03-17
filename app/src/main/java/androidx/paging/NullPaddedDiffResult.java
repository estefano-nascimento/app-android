package androidx.paging;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/paging/NullPaddedDiffResult;", "", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "p0", "", "p1", "<init>", "(Landroidx/recyclerview/widget/DiffUtil$DiffResult;Z)V", "ColorUtils", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "IsEnabledMessageCompanion", "()Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "FlutterError", "Z", "IsEnabledMessage", "()Z"}, k = 1, mv = {1, 4, 2})
public final class NullPaddedDiffResult {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DiffUtil.DiffResult FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    public NullPaddedDiffResult(DiffUtil.DiffResult diffResult, boolean z) {
        Intrinsics.checkNotNullParameter(diffResult, "");
        this.FlutterError = diffResult;
        this.IsEnabledMessage = z;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final DiffUtil.DiffResult getFlutterError() {
        return this.FlutterError;
    }
}
