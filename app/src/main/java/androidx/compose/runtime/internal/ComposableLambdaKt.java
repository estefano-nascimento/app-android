package androidx.compose.runtime.internal;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposeCompilerApi;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u001d\u0010\u000b\u001a\u00020\u0004*\u0004\u0018\u00010\u000f2\u0006\u0010\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u000b\u0010\u0010"}, d2 = {"Landroidx/compose/runtime/Composer;", "p0", "", "p1", "", "p2", "", "p3", "Landroidx/compose/runtime/internal/ComposableLambda;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;ILjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;", "FlutterError", "(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;", "(I)I", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/RecomposeScope;", "(Landroidx/compose/runtime/RecomposeScope;Landroidx/compose/runtime/RecomposeScope;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ComposableLambdaKt {
    public static final boolean FlutterError(RecomposeScope recomposeScope, RecomposeScope recomposeScope2) {
        Anchor anchor;
        if (recomposeScope != null) {
            if ((recomposeScope instanceof RecomposeScopeImpl) && (recomposeScope2 instanceof RecomposeScopeImpl)) {
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) recomposeScope;
                if (recomposeScopeImpl.Messages_gKt == null || (anchor = recomposeScopeImpl.IsEnabledMessage) == null || anchor.ColorUtilsCompanion == Integer.MIN_VALUE || Intrinsics.areEqual(recomposeScope, recomposeScope2) || Intrinsics.areEqual(recomposeScopeImpl.IsEnabledMessage, ((RecomposeScopeImpl) recomposeScope2).IsEnabledMessage)) {
                }
            }
            return false;
        }
        return true;
    }

    @ComposeCompilerApi
    public static final ComposableLambda FlutterError(int i, boolean z, Object obj) {
        return new ComposableLambdaImpl(i, z, obj);
    }

    @ComposeCompilerApi
    public static final ComposableLambda ColorUtilsCompanion(Composer composer, int i, Object obj) {
        ComposableLambdaImpl composableLambdaImpl;
        composer.IsEnabledMessage(Integer.rotateLeft(i, 1));
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            composableLambdaImpl = new ComposableLambdaImpl(i, true, obj);
            composer.FlutterError(composableLambdaImpl);
        } else {
            Intrinsics.checkNotNull(objICustomTabsCallback_Parcel, "");
            composableLambdaImpl = (ComposableLambdaImpl) objICustomTabsCallback_Parcel;
            if (!Intrinsics.areEqual(composableLambdaImpl.ColorUtilsCompanion, obj)) {
                boolean z = composableLambdaImpl.ColorUtilsCompanion == null;
                composableLambdaImpl.ColorUtilsCompanion = obj;
                if (!z && composableLambdaImpl.IsEnabledMessage) {
                    RecomposeScope recomposeScope = composableLambdaImpl.FlutterError;
                    if (recomposeScope != null) {
                        recomposeScope.ColorUtilsCompanion();
                        composableLambdaImpl.FlutterError = null;
                    }
                    List<RecomposeScope> list = composableLambdaImpl.ColorUtils;
                    if (list != null) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            list.get(i2).ColorUtilsCompanion();
                        }
                        list.clear();
                    }
                }
            }
        }
        composer.Messages_gKt();
        return composableLambdaImpl;
    }

    public static final int ColorUtilsCompanion(int i) {
        return 2 << (((i % 10) * 3) + 1);
    }

    public static final int IsEnabledMessageCompanion(int i) {
        return 1 << (((i % 10) * 3) + 1);
    }
}
