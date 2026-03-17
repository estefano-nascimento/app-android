package androidx.compose.ui.platform;

import android.view.ViewGroup;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionKt;
import androidx.compose.runtime.ReusableComposition;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.UiApplier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a.\u0010\f\u001a\u00020\u000b*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00022\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "p0", "Landroidx/compose/runtime/CompositionContext;", "p1", "Landroidx/compose/runtime/ReusableComposition;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/runtime/CompositionContext;)Landroidx/compose/runtime/ReusableComposition;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/Composition;", "IsEnabledMessage", "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/Composition;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Wrapper_androidKt {
    private static final ViewGroup.LayoutParams IsEnabledMessageCompanion = new ViewGroup.LayoutParams(-2, -2);

    public static final ReusableComposition IsEnabledMessageCompanion(LayoutNode layoutNode, CompositionContext compositionContext) {
        return CompositionKt.ColorUtils(new UiApplier(layoutNode), compositionContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.runtime.Composition IsEnabledMessage(androidx.compose.ui.platform.AbstractComposeView r4, androidx.compose.runtime.CompositionContext r5, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
        /*
            androidx.compose.ui.platform.GlobalSnapshotManager r0 = androidx.compose.ui.platform.GlobalSnapshotManager.INSTANCE
            androidx.compose.ui.platform.GlobalSnapshotManager.IsEnabledMessageCompanion()
            int r0 = r4.getChildCount()
            r1 = 0
            if (r0 <= 0) goto L18
            r0 = 0
            android.view.View r0 = r4.getChildAt(r0)
            boolean r2 = r0 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r2 == 0) goto L1b
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            goto L1c
        L18:
            r4.removeAllViews()
        L1b:
            r0 = r1
        L1c:
            if (r0 != 0) goto L33
            androidx.compose.ui.platform.AndroidComposeView r0 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r2 = r4.getContext()
            kotlin.coroutines.CoroutineContext r3 = r5.getICustomTabsServiceDefault()
            r0.<init>(r2, r3)
            r2 = r0
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r3 = androidx.compose.ui.platform.Wrapper_androidKt.IsEnabledMessageCompanion
            r4.addView(r2, r3)
        L33:
            boolean r4 = androidx.compose.ui.platform.InspectableValueKt.ColorUtils()
            if (r4 == 0) goto L51
            int r4 = androidx.compose.ui.R.id.IPostMessageServiceStub
            java.lang.Object r4 = r0.getTag(r4)
            if (r4 != 0) goto L51
            int r4 = androidx.compose.ui.R.id.IPostMessageServiceStub
            java.util.WeakHashMap r2 = new java.util.WeakHashMap
            r2.<init>()
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r2 = java.util.Collections.newSetFromMap(r2)
            r0.setTag(r4, r2)
        L51:
            androidx.compose.ui.node.UiApplier r4 = new androidx.compose.ui.node.UiApplier
            androidx.compose.ui.node.LayoutNode r2 = r0.getINotificationSideChannel_Parcel()
            r4.<init>(r2)
            androidx.compose.runtime.Applier r4 = (androidx.compose.runtime.Applier) r4
            androidx.compose.runtime.Composition r4 = androidx.compose.runtime.CompositionKt.IsEnabledMessageCompanion(r4, r5)
            r5 = r0
            android.view.View r5 = (android.view.View) r5
            int r2 = androidx.compose.ui.R.id.IPostMessageServiceStubProxy
            java.lang.Object r2 = r5.getTag(r2)
            boolean r3 = r2 instanceof androidx.compose.ui.platform.WrappedComposition
            if (r3 == 0) goto L70
            r1 = r2
            androidx.compose.ui.platform.WrappedComposition r1 = (androidx.compose.ui.platform.WrappedComposition) r1
        L70:
            if (r1 != 0) goto L7c
            androidx.compose.ui.platform.WrappedComposition r1 = new androidx.compose.ui.platform.WrappedComposition
            r1.<init>(r0, r4)
            int r4 = androidx.compose.ui.R.id.IPostMessageServiceStubProxy
            r5.setTag(r4, r1)
        L7c:
            androidx.compose.ui.platform.AndroidComposeView r4 = r1.WakelockPlusApi
            androidx.compose.ui.platform.WrappedComposition$setContent$1 r5 = new androidx.compose.ui.platform.WrappedComposition$setContent$1
            r5.<init>(r1, r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r4.setOnViewTreeOwnersAvailable(r5)
            androidx.compose.runtime.Composition r1 = (androidx.compose.runtime.Composition) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.Wrapper_androidKt.IsEnabledMessage(androidx.compose.ui.platform.AbstractComposeView, androidx.compose.runtime.CompositionContext, kotlin.jvm.functions.Function2):androidx.compose.runtime.Composition");
    }
}
