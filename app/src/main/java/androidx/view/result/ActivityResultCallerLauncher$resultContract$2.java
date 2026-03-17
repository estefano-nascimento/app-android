package androidx.view.result;

import android.content.Context;
import android.content.Intent;
import androidx.view.result.contract.ActivityResultContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"I", "O", "Landroidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1;", "ColorUtils", "()Landroidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ActivityResultCallerLauncher$resultContract$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ ActivityResultCallerLauncher<I, O> FlutterError;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1] */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final AnonymousClass1 invoke() {
        final ActivityResultCallerLauncher<I, O> activityResultCallerLauncher = this.FlutterError;
        return new ActivityResultContract<Unit, O>() { // from class: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2.1
            @Override // androidx.view.result.contract.ActivityResultContract
            public final /* synthetic */ Intent ColorUtilsCompanion(Context context, Unit unit) {
                Intrinsics.checkNotNullParameter(context, "");
                Intrinsics.checkNotNullParameter(unit, "");
                return activityResultCallerLauncher.IsEnabledMessage().ColorUtilsCompanion(context, activityResultCallerLauncher.FlutterError());
            }

            @Override // androidx.view.result.contract.ActivityResultContract
            public final O ColorUtils(int p0, Intent p1) {
                return (O) activityResultCallerLauncher.IsEnabledMessage().ColorUtils(p0, p1);
            }
        };
    }
}
