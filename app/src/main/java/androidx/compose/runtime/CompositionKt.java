package androidx.compose.runtime;

import androidx.compose.runtime.collection.IdentityArrayMap;
import androidx.compose.runtime.collection.IdentityArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a!\u0010\u0005\u001a\u00020\u00042\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00072\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u0005\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010\"\u0015\u0010\b\u001a\u00020\u0012*\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0013"}, d2 = {"Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/CompositionContext;", "p1", "Landroidx/compose/runtime/Composition;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/CompositionContext;)Landroidx/compose/runtime/Composition;", "Landroidx/compose/runtime/ReusableComposition;", "ColorUtils", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/CompositionContext;)Landroidx/compose/runtime/ReusableComposition;", "Landroidx/compose/runtime/CompositionServiceKey;", "Landroidx/compose/runtime/CompositionImpl;", "IsEnabledMessage", "Landroidx/compose/runtime/CompositionServiceKey;", "ColorUtilsCompanion", "", "Ljava/lang/Object;", "Landroidx/compose/runtime/ControlledComposition;", "Lkotlin/coroutines/CoroutineContext;", "(Landroidx/compose/runtime/ControlledComposition;)Lkotlin/coroutines/CoroutineContext;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CompositionKt {
    private static final Object ColorUtils = new Object();
    private static final CompositionServiceKey<CompositionImpl> IsEnabledMessage = new CompositionServiceKey<CompositionImpl>() { // from class: androidx.compose.runtime.CompositionKt$CompositionImplServiceKey$1
    };

    public static final CoroutineContext IsEnabledMessageCompanion(ControlledComposition controlledComposition) {
        CompositionImpl compositionImpl = controlledComposition instanceof CompositionImpl ? (CompositionImpl) controlledComposition : null;
        if (compositionImpl != null) {
            CoroutineContext coroutineContextWakelockPlusApiCompanion = compositionImpl.ColorUtils;
            if (coroutineContextWakelockPlusApiCompanion == null) {
                coroutineContextWakelockPlusApiCompanion = compositionImpl.ICustomTabsService.WakelockPlusApiCompanion();
            }
            if (coroutineContextWakelockPlusApiCompanion != null) {
                return coroutineContextWakelockPlusApiCompanion;
            }
        }
        return EmptyCoroutineContext.INSTANCE;
    }

    public static final Composition IsEnabledMessageCompanion(Applier<?> applier, CompositionContext compositionContext) {
        return new CompositionImpl(compositionContext, applier, null, 4, null);
    }

    public static final ReusableComposition ColorUtils(Applier<?> applier, CompositionContext compositionContext) {
        return new CompositionImpl(compositionContext, applier, null, 4, null);
    }

    public static final /* synthetic */ void IsEnabledMessage(IdentityArrayMap identityArrayMap, Object obj, Object obj2) {
        if (identityArrayMap.ColorUtilsCompanion(obj) < 0) {
            IdentityArraySet identityArraySet = new IdentityArraySet();
            identityArraySet.add(obj2);
            Unit unit = Unit.INSTANCE;
            identityArrayMap.IsEnabledMessageCompanion(obj, identityArraySet);
            return;
        }
        int iColorUtilsCompanion = identityArrayMap.ColorUtilsCompanion(obj);
        IdentityArraySet identityArraySet2 = (IdentityArraySet) (iColorUtilsCompanion >= 0 ? identityArrayMap.FlutterError[iColorUtilsCompanion] : null);
        if (identityArraySet2 != null) {
            identityArraySet2.add(obj2);
        }
    }
}
