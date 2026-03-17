package androidx.view.result;

import androidx.core.app.ActivityOptionsCompat;
import androidx.view.result.contract.ActivityResultContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010"}, d2 = {"Landroidx/activity/result/ActivityResultCallerLauncher;", "I", "O", "Landroidx/activity/result/ActivityResultLauncher;", "", "ColorUtils", "()V", "Landroidx/activity/result/contract/ActivityResultContract;", "FlutterError", "Landroidx/activity/result/contract/ActivityResultContract;", "IsEnabledMessage", "()Landroidx/activity/result/contract/ActivityResultContract;", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/activity/result/ActivityResultLauncher;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivityResultCallerLauncher<I, O> extends ActivityResultLauncher<Unit> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ActivityResultLauncher<I> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityResultContract<I, O> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final I ColorUtilsCompanion;

    @Override // androidx.view.result.ActivityResultLauncher
    public final /* synthetic */ void ColorUtils(Unit unit, ActivityOptionsCompat activityOptionsCompat) {
        Intrinsics.checkNotNullParameter(unit, "");
        this.IsEnabledMessage.ColorUtils(this.ColorUtilsCompanion, activityOptionsCompat);
    }

    @Override // androidx.view.result.ActivityResultLauncher
    public final void ColorUtils() {
        this.IsEnabledMessage.ColorUtils();
    }

    public final I FlutterError() {
        return this.ColorUtilsCompanion;
    }

    public final ActivityResultContract<I, O> IsEnabledMessage() {
        return this.ColorUtils;
    }
}
