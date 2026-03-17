package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.ViewRootForInspector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004BK\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012BI\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\b\b\u0002\u0010\f\u001a\u00020\u0013\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aRB\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u00072\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u00078\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#RB\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u00072\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u0004\u0018\u00010\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010,\u001a\u00028\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u00103RB\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u00072\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001f\u001a\u0004\b5\u0010!\"\u0004\b6\u0010#"}, d2 = {"Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Landroid/view/View;", "T", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "Landroid/content/Context;", "p0", "Lkotlin/Function1;", "p1", "Landroidx/compose/runtime/CompositionContext;", "p2", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "p3", "", "p4", "Landroidx/compose/ui/node/Owner;", "p5", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/saveable/SaveableStateRegistry;ILandroidx/compose/ui/node/Owner;)V", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "p6", "(Landroid/content/Context;Landroidx/compose/runtime/CompositionContext;Landroid/view/View;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;Landroidx/compose/runtime/saveable/SaveableStateRegistry;ILandroidx/compose/ui/node/Owner;)V", "WakelockPlusApiCompanion", "I", "ColorUtils", "ToggleMessageCompanion", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "ColorUtilsCompanion", "", "value", "releaseBlock", "Lkotlin/jvm/functions/Function1;", "getReleaseBlock", "()Lkotlin/jvm/functions/Function1;", "setReleaseBlock", "(Lkotlin/jvm/functions/Function1;)V", "resetBlock", "getResetBlock", "setResetBlock", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "WakelockPlusApi", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "FlutterError", "", "ToggleMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "WakelockPlusApiCodec", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/view/View;", "updateBlock", "getUpdateBlock", "setUpdateBlock"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder implements ViewRootForInspector {

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final NestedScrollDispatcher ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SaveableStateRegistry.Entry FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final SaveableStateRegistry IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final T ToggleMessage;
    private Function1<? super T, Unit> releaseBlock;
    private Function1<? super T, Unit> resetBlock;
    private Function1<? super T, Unit> updateBlock;

    /* synthetic */ ViewFactoryHolder(Context context, CompositionContext compositionContext, View view, NestedScrollDispatcher nestedScrollDispatcher, SaveableStateRegistry saveableStateRegistry, int i, Owner owner, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : compositionContext, view, (i2 & 8) != 0 ? new NestedScrollDispatcher() : nestedScrollDispatcher, saveableStateRegistry, i, owner);
    }

    private ViewFactoryHolder(Context context, CompositionContext compositionContext, T t, NestedScrollDispatcher nestedScrollDispatcher, SaveableStateRegistry saveableStateRegistry, int i, Owner owner) {
        super(context, compositionContext, i, nestedScrollDispatcher, t, owner);
        this.ToggleMessage = t;
        this.ColorUtilsCompanion = nestedScrollDispatcher;
        this.IsEnabledMessage = saveableStateRegistry;
        this.ColorUtils = i;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        this.IsEnabledMessageCompanion = strValueOf;
        Object objColorUtils = saveableStateRegistry != null ? saveableStateRegistry.ColorUtils(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objColorUtils instanceof SparseArray ? (SparseArray) objColorUtils : null;
        if (sparseArray != null) {
            t.restoreHierarchyState(sparseArray);
        }
        if (saveableStateRegistry != null) {
            SaveableStateRegistry.Entry entryColorUtilsCompanion = saveableStateRegistry.ColorUtilsCompanion(strValueOf, new Function0<Object>(this) { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$registerSaveStateProvider$1
                final /* synthetic */ ViewFactoryHolder<T> IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
                    ((ViewFactoryHolder) this.IsEnabledMessageCompanion).ToggleMessage.saveHierarchyState(sparseArray2);
                    return sparseArray2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.IsEnabledMessageCompanion = this;
                }
            });
            SaveableStateRegistry.Entry entry = this.FlutterError;
            if (entry != null) {
                entry.ColorUtils();
            }
            this.FlutterError = entryColorUtilsCompanion;
        }
        this.updateBlock = AndroidView_androidKt.FlutterError();
        this.resetBlock = AndroidView_androidKt.FlutterError();
        this.releaseBlock = AndroidView_androidKt.FlutterError();
    }

    public ViewFactoryHolder(Context context, Function1<? super Context, ? extends T> function1, CompositionContext compositionContext, SaveableStateRegistry saveableStateRegistry, int i, Owner owner) {
        this(context, compositionContext, function1.invoke(context), null, saveableStateRegistry, i, owner, 8, null);
    }

    public final void setUpdateBlock(Function1<? super T, Unit> function1) {
        this.updateBlock = function1;
        IsEnabledMessageCompanion(new Function0<Unit>(this) { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$updateBlock$1
            final /* synthetic */ ViewFactoryHolder<T> ColorUtils;

            public final void IsEnabledMessageCompanion() {
                this.ColorUtils.getUpdateBlock().invoke(((ViewFactoryHolder) this.ColorUtils).ToggleMessage);
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ColorUtils = this;
            }
        });
    }

    public final void setResetBlock(Function1<? super T, Unit> function1) {
        this.resetBlock = function1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Function0<Unit>(this) { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$resetBlock$1
            final /* synthetic */ ViewFactoryHolder<T> IsEnabledMessageCompanion;

            public final void IsEnabledMessageCompanion() {
                this.IsEnabledMessageCompanion.getResetBlock().invoke(((ViewFactoryHolder) this.IsEnabledMessageCompanion).ToggleMessage);
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.IsEnabledMessageCompanion = this;
            }
        };
    }

    public final void setReleaseBlock(Function1<? super T, Unit> function1) {
        this.releaseBlock = function1;
        this.WakelockPlusApiCompanioncodec2 = new Function0<Unit>(this) { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$releaseBlock$1
            final /* synthetic */ ViewFactoryHolder<T> ColorUtils;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                this.ColorUtils.getReleaseBlock().invoke(((ViewFactoryHolder) this.ColorUtils).ToggleMessage);
                ViewFactoryHolder.IsEnabledMessageCompanion((ViewFactoryHolder) this.ColorUtils);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ColorUtils = this;
            }
        };
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(ViewFactoryHolder viewFactoryHolder) {
        SaveableStateRegistry.Entry entry = viewFactoryHolder.FlutterError;
        if (entry != null) {
            entry.ColorUtils();
        }
        viewFactoryHolder.FlutterError = null;
    }

    public final Function1<T, Unit> getUpdateBlock() {
        return this.updateBlock;
    }

    public final Function1<T, Unit> getResetBlock() {
        return this.resetBlock;
    }

    public final Function1<T, Unit> getReleaseBlock() {
        return this.releaseBlock;
    }
}
