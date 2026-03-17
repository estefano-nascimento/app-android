package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R;
import androidx.view.BackEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\b \u0018\u0000 \"2\u00020\u0001:\u0004\"#$%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000e\u001a\u00020\u00072\u0011\u0010\u0003\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u000b0\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0010\u001a\u00020\u00072\u0011\u0010\u0003\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u000b0\nH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0014¢\u0006\u0004\b\b\u0010\u0018J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0019J\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0010\u0010\u001bJ\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\b\u0010\u001bJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0019J\"\u0010\b\u001a\u00020\u00072\u0011\u0010\u0003\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u000b0\nH\u0002¢\u0006\u0004\b\b\u0010\u0011J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u0010\u0010\u001eR\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController;", "", "Landroid/view/ViewGroup;", "p0", "<init>", "(Landroid/view/ViewGroup;)V", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "", "ColorUtilsCompanion", "(Landroidx/fragment/app/SpecialEffectsController$Operation;)V", "", "Lkotlin/jvm/JvmSuppressWildcards;", "", "p1", "FlutterError", "(Ljava/util/List;Z)V", "IsEnabledMessage", "(Ljava/util/List;)V", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "Landroidx/fragment/app/FragmentStateManager;", "p2", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/FragmentStateManager;)V", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/FragmentStateManager;)V", "()V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/SpecialEffectsController$Operation;", "ColorUtils", "Landroid/view/ViewGroup;", "()Landroid/view/ViewGroup;", "Z", "", "Ljava/util/List;", "Companion", "Effect", "FragmentStateManagerOperation", "Operation"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class SpecialEffectsController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final List<Operation> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final List<Operation> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final ViewGroup IsEnabledMessage;

    public abstract void FlutterError(List<Operation> p0, boolean p1);

    public SpecialEffectsController(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        this.IsEnabledMessage = viewGroup;
        this.ColorUtilsCompanion = new ArrayList();
        this.ColorUtils = new ArrayList();
    }

    final Operation IsEnabledMessage(Fragment p0) {
        Object next;
        Iterator<T> it = this.ColorUtilsCompanion.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.areEqual(operation.getIsEnabledMessage(), p0) && !operation.Messages_gKt) {
                break;
            }
        }
        return (Operation) next;
    }

    final Operation ColorUtilsCompanion(Fragment p0) {
        Object next;
        Iterator<T> it = this.ColorUtils.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.areEqual(operation.getIsEnabledMessage(), p0) && !operation.Messages_gKt) {
                break;
            }
        }
        return (Operation) next;
    }

    public final void ColorUtilsCompanion(Operation.State p0, FragmentStateManager p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (FragmentManager.FlutterError(2)) {
            Fragment fragment = p1.ColorUtils;
        }
        IsEnabledMessageCompanion(p0, Operation.LifecycleImpact.ADDING, p1);
    }

    final void IsEnabledMessageCompanion(Operation.State p0, Operation.LifecycleImpact p1, FragmentStateManager p2) {
        synchronized (this.ColorUtilsCompanion) {
            Fragment fragment = p2.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(fragment, "");
            Operation operationIsEnabledMessage = IsEnabledMessage(fragment);
            if (operationIsEnabledMessage == null) {
                if (p2.ColorUtils.mTransitioning) {
                    Fragment fragment2 = p2.ColorUtils;
                    Intrinsics.checkNotNullExpressionValue(fragment2, "");
                    operationIsEnabledMessage = ColorUtilsCompanion(fragment2);
                } else {
                    operationIsEnabledMessage = null;
                }
            }
            if (operationIsEnabledMessage != null) {
                operationIsEnabledMessage.ColorUtils(p0, p1);
                return;
            }
            final FragmentStateManagerOperation fragmentStateManagerOperation = new FragmentStateManagerOperation(p0, p1, p2);
            this.ColorUtilsCompanion.add(fragmentStateManagerOperation);
            Runnable runnable = new Runnable() { // from class: androidx.fragment.app.SpecialEffectsController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController.IsEnabledMessage(this.FlutterError, fragmentStateManagerOperation);
                }
            };
            Intrinsics.checkNotNullParameter(runnable, "");
            fragmentStateManagerOperation.ColorUtilsCompanion.add(runnable);
            Runnable runnable2 = new Runnable() { // from class: androidx.fragment.app.SpecialEffectsController$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SpecialEffectsController.FlutterError(this.IsEnabledMessage, fragmentStateManagerOperation);
                }
            };
            Intrinsics.checkNotNullParameter(runnable2, "");
            fragmentStateManagerOperation.ColorUtilsCompanion.add(runnable2);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void ColorUtils() {
        Operation operationPrevious;
        synchronized (this.ColorUtilsCompanion) {
            ColorUtilsCompanion();
            List<Operation> list = this.ColorUtilsCompanion;
            ListIterator<Operation> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    operationPrevious = null;
                    break;
                }
                operationPrevious = listIterator.previous();
                Operation operation = operationPrevious;
                Operation.State.Companion companion = Operation.State.INSTANCE;
                View view = operation.getIsEnabledMessage().mView;
                Intrinsics.checkNotNullExpressionValue(view, "");
                Operation.State stateIsEnabledMessage = Operation.State.Companion.IsEnabledMessage(view);
                if (operation.ColorUtils == Operation.State.VISIBLE && stateIsEnabledMessage != Operation.State.VISIBLE) {
                    break;
                }
            }
            Operation operation2 = operationPrevious;
            Fragment isEnabledMessage = operation2 != null ? operation2.getIsEnabledMessage() : null;
            this.IsEnabledMessageCompanion = isEnabledMessage != null ? isEnabledMessage.isPostponed() : false;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion() {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.SpecialEffectsController.IsEnabledMessageCompanion():void");
    }

    public final void FlutterError() {
        FragmentManager.FlutterError(2);
        this.IsEnabledMessage.isAttachedToWindow();
        synchronized (this.ColorUtilsCompanion) {
            ColorUtilsCompanion();
            ColorUtilsCompanion(this.ColorUtilsCompanion);
            for (Operation operation : CollectionsKt.toMutableList((Collection) this.ColorUtils)) {
                FragmentManager.FlutterError(2);
                operation.ColorUtilsCompanion(this.IsEnabledMessage);
            }
            for (Operation operation2 : CollectionsKt.toMutableList((Collection) this.ColorUtilsCompanion)) {
                FragmentManager.FlutterError(2);
                operation2.ColorUtilsCompanion(this.IsEnabledMessage);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void ColorUtilsCompanion() {
        for (Operation operation : this.ColorUtilsCompanion) {
            if (operation.WakelockPlusApiCompanionExternalSyntheticLambda1 == Operation.LifecycleImpact.ADDING) {
                View viewRequireView = operation.getIsEnabledMessage().requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "");
                Operation.State.Companion companion = Operation.State.INSTANCE;
                operation.ColorUtils(Operation.State.Companion.FlutterError(viewRequireView.getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    public final void IsEnabledMessage(List<Operation> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        List<Operation> list = p0;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Operation) it.next()).ColorUtilsCompanion());
        }
        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            ((Effect) list2.get(i)).FlutterError(this.IsEnabledMessage);
        }
        int size2 = p0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ColorUtilsCompanion(p0.get(i2));
        }
        List list3 = CollectionsKt.toList(list);
        int size3 = list3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Operation operation = (Operation) list3.get(i3);
            if (operation.ColorUtilsCompanion().isEmpty()) {
                operation.IsEnabledMessage();
            }
        }
    }

    final void ColorUtilsCompanion(List<Operation> p0) {
        int size = p0.size();
        for (int i = 0; i < size; i++) {
            p0.get(i).FlutterError();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Operation) it.next()).ColorUtilsCompanion());
        }
        List list = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Effect effect = (Effect) list.get(i2);
            ViewGroup viewGroup = this.IsEnabledMessage;
            Intrinsics.checkNotNullParameter(viewGroup, "");
            if (!effect.IsEnabledMessage) {
                effect.ColorUtils(viewGroup);
            }
            effect.IsEnabledMessage = true;
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0010\u0018\u00002\u00020\u0001:\u0002,-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\f\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\f\u0010\u001eR\u0016\u0010\u0012\u001a\u00020\u00028\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0012\u0010\"R\u0016\u0010 \u001a\u00020#8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\f\u0010$R\u001e\u0010%\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020#8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u001e\u0010&\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020#8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010$R\u001e\u0010\u001d\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020#8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b'\u0010$R$\u0010'\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020#8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b\u001a\u0010)R\u0016\u0010+\u001a\u00020\u00048\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b&\u0010*"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation;", "", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "p0", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "p1", "Landroidx/fragment/app/Fragment;", "p2", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/Fragment;)V", "Landroid/view/ViewGroup;", "", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)V", "IsEnabledMessage", "()V", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "(Landroidx/fragment/app/SpecialEffectsController$Effect;)V", "ColorUtils", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;)V", "FlutterError", "", "toString", "()Ljava/lang/String;", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "Ljava/lang/Runnable;", "", "ToggleMessageCompanion", "()Ljava/util/List;", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "ToggleMessage", "Landroidx/fragment/app/Fragment;", "()Landroidx/fragment/app/Fragment;", "", "Z", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Z", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "LifecycleImpact", "State"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Operation {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final List<Runnable> ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        boolean ToggleMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean Messages_gKt;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final List<Effect> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        State ColorUtils;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        boolean WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final Fragment IsEnabledMessage;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final List<Effect> FlutterError;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        boolean ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        LifecycleImpact WakelockPlusApiCompanionExternalSyntheticLambda1;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        private boolean WakelockPlusApi;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        public Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment) {
            Intrinsics.checkNotNullParameter(state, "");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "");
            Intrinsics.checkNotNullParameter(fragment, "");
            this.ColorUtils = state;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = lifecycleImpact;
            this.IsEnabledMessage = fragment;
            this.ColorUtilsCompanion = new ArrayList();
            this.ToggleMessage = true;
            ArrayList arrayList = new ArrayList();
            this.IsEnabledMessageCompanion = arrayList;
            this.FlutterError = arrayList;
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\tj\u0002\b\u000e"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "p0", "Landroid/view/ViewGroup;", "p1", "", "IsEnabledMessageCompanion", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Companion", "FlutterError", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            public final void IsEnabledMessageCompanion(View p0, ViewGroup p1) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
                if (i == 1) {
                    ViewParent parent = p0.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        FragmentManager.FlutterError(2);
                        viewGroup.removeView(p0);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    FragmentManager.FlutterError(2);
                    ViewParent parent2 = p0.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        FragmentManager.FlutterError(2);
                        p1.addView(p0);
                    }
                    p0.setVisibility(0);
                    return;
                }
                if (i == 3) {
                    FragmentManager.FlutterError(2);
                    p0.setVisibility(8);
                } else if (i == 4) {
                    FragmentManager.FlutterError(2);
                    p0.setVisibility(4);
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u00020\u0006*\u00020\t¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State$Companion;", "", "<init>", "()V", "", "p0", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "FlutterError", "(I)Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "Landroid/view/View;", "IsEnabledMessage", "(Landroid/view/View;)Landroidx/fragment/app/SpecialEffectsController$Operation$State;"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public static State IsEnabledMessage(View view) {
                    Intrinsics.checkNotNullParameter(view, "");
                    if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                        return State.INVISIBLE;
                    }
                    return FlutterError(view.getVisibility());
                }

                @JvmStatic
                public static State FlutterError(int p0) {
                    if (p0 == 0) {
                        return State.VISIBLE;
                    }
                    if (p0 == 4) {
                        return State.INVISIBLE;
                    }
                    if (p0 == 8) {
                        return State.GONE;
                    }
                    StringBuilder sb = new StringBuilder("Unknown visibility ");
                    sb.append(p0);
                    throw new IllegalArgumentException(sb.toString());
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @JvmStatic
            public static final State FlutterError(int i) {
                return Companion.FlutterError(i);
            }
        }

        public String toString() {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            StringBuilder sb = new StringBuilder("Operation {");
            sb.append(hexString);
            sb.append("} {finalState = ");
            sb.append(this.ColorUtils);
            sb.append(" lifecycleImpact = ");
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            sb.append(" fragment = ");
            sb.append(this.IsEnabledMessage);
            sb.append('}');
            return sb.toString();
        }

        public final void ColorUtilsCompanion(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApi = false;
            if (this.Messages_gKt) {
                return;
            }
            this.Messages_gKt = true;
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                IsEnabledMessage();
                return;
            }
            for (Effect effect : CollectionsKt.toList(this.FlutterError)) {
                Intrinsics.checkNotNullParameter(p0, "");
                if (!effect.FlutterError) {
                    effect.IsEnabledMessage(p0);
                }
                effect.FlutterError = true;
            }
        }

        public final void ColorUtils(State p0, LifecycleImpact p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            int i = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
            if (i == 1) {
                if (this.ColorUtils == State.REMOVED) {
                    FragmentManager.FlutterError(2);
                    this.ColorUtils = State.VISIBLE;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LifecycleImpact.ADDING;
                    this.ToggleMessage = true;
                    return;
                }
                return;
            }
            if (i == 2) {
                FragmentManager.FlutterError(2);
                this.ColorUtils = State.REMOVED;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LifecycleImpact.REMOVING;
                this.ToggleMessage = true;
                return;
            }
            if (i != 3 || this.ColorUtils == State.REMOVED) {
                return;
            }
            FragmentManager.FlutterError(2);
            this.ColorUtils = p0;
        }

        public final void ColorUtilsCompanion(Effect p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (this.IsEnabledMessageCompanion.remove(p0) && this.IsEnabledMessageCompanion.isEmpty()) {
                IsEnabledMessage();
            }
        }

        public void IsEnabledMessage() {
            this.WakelockPlusApi = false;
            if (this.WakelockPlusApiCompanion) {
                return;
            }
            FragmentManager.FlutterError(2);
            this.WakelockPlusApiCompanion = true;
            Iterator<T> it = this.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public void FlutterError() {
            this.WakelockPlusApi = true;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final boolean getWakelockPlusApi() {
            return this.WakelockPlusApi;
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final Fragment getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public final List<Effect> ColorUtilsCompanion() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "p0", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "p1", "Landroidx/fragment/app/FragmentStateManager;", "p2", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/FragmentStateManager;)V", "", "IsEnabledMessage", "()V", "FlutterError", "ToggleMessageCompanion", "Landroidx/fragment/app/FragmentStateManager;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class FragmentStateManagerOperation extends Operation {

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final FragmentStateManager ColorUtils;

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void FlutterError() {
            if (getWakelockPlusApi()) {
                return;
            }
            super.FlutterError();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != Operation.LifecycleImpact.ADDING) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragment = this.ColorUtils.ColorUtils;
                    Intrinsics.checkNotNullExpressionValue(fragment, "");
                    View viewRequireView = fragment.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView, "");
                    if (FragmentManager.FlutterError(2)) {
                        viewRequireView.findFocus();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragment2 = this.ColorUtils.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(fragment2, "");
            View viewFindFocus = fragment2.mView.findFocus();
            if (viewFindFocus != null) {
                fragment2.setFocusedView(viewFindFocus);
                FragmentManager.FlutterError(2);
            }
            View viewRequireView2 = getIsEnabledMessage().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "");
            if (viewRequireView2.getParent() == null) {
                this.ColorUtils.ColorUtilsCompanion();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragment2.getPostOnViewCreatedAlpha());
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void IsEnabledMessage() {
            super.IsEnabledMessage();
            getIsEnabledMessage().mTransitioning = false;
            this.ColorUtils.ColorUtils();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public FragmentStateManagerOperation(Operation.State state, Operation.LifecycleImpact lifecycleImpact, FragmentStateManager fragmentStateManager) {
            Intrinsics.checkNotNullParameter(state, "");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "");
            Fragment fragment = fragmentStateManager.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(fragment, "");
            super(state, lifecycleImpact, fragment);
            this.ColorUtils = fragmentStateManager;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "Landroidx/fragment/app/SpecialEffectsControllerFactory;", "p1", "Landroidx/fragment/app/SpecialEffectsController;", "ColorUtils", "(Landroid/view/ViewGroup;Landroidx/fragment/app/SpecialEffectsControllerFactory;)Landroidx/fragment/app/SpecialEffectsController;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static SpecialEffectsController ColorUtils(ViewGroup p0, SpecialEffectsControllerFactory p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object tag = p0.getTag(R.id.ColorUtils);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController specialEffectsControllerFlutterError = p1.FlutterError(p0);
            Intrinsics.checkNotNullExpressionValue(specialEffectsControllerFlutterError, "");
            p0.setTag(R.id.ColorUtils, specialEffectsControllerFlutterError);
            return specialEffectsControllerFlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void FlutterError(SpecialEffectsController specialEffectsController, FragmentStateManagerOperation fragmentStateManagerOperation) {
        Intrinsics.checkNotNullParameter(specialEffectsController, "");
        Intrinsics.checkNotNullParameter(fragmentStateManagerOperation, "");
        specialEffectsController.ColorUtilsCompanion.remove(fragmentStateManagerOperation);
        specialEffectsController.ColorUtils.remove(fragmentStateManagerOperation);
    }

    public static /* synthetic */ void IsEnabledMessage(SpecialEffectsController specialEffectsController, FragmentStateManagerOperation fragmentStateManagerOperation) {
        Intrinsics.checkNotNullParameter(specialEffectsController, "");
        Intrinsics.checkNotNullParameter(fragmentStateManagerOperation, "");
        if (specialEffectsController.ColorUtilsCompanion.contains(fragmentStateManagerOperation)) {
            Operation.State state = fragmentStateManagerOperation.ColorUtils;
            View view = fragmentStateManagerOperation.getIsEnabledMessage().mView;
            Intrinsics.checkNotNullExpressionValue(view, "");
            state.IsEnabledMessageCompanion(view, specialEffectsController.IsEnabledMessage);
        }
    }

    @JvmStatic
    public static final SpecialEffectsController IsEnabledMessage(ViewGroup viewGroup, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        SpecialEffectsControllerFactory specialEffectsControllerFactoryICustomTabsCallbackStub = fragmentManager.ICustomTabsCallbackStub();
        Intrinsics.checkNotNullExpressionValue(specialEffectsControllerFactoryICustomTabsCallbackStub, "");
        return Companion.ColorUtils(viewGroup, specialEffectsControllerFactoryICustomTabsCallbackStub);
    }

    public final void ColorUtilsCompanion(Operation p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.ToggleMessage) {
            Operation.State state = p0.ColorUtils;
            View viewRequireView = p0.getIsEnabledMessage().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "");
            state.IsEnabledMessageCompanion(viewRequireView, this.IsEnabledMessage);
            p0.ToggleMessage = false;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bR\u0016\u0010\t\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000f\u001a\u00020\u000e8\u0017X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Effect;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "IsEnabledMessage", "(Landroid/view/ViewGroup;)V", "FlutterError", "Landroidx/activity/BackEventCompat;", "p1", "(Landroidx/activity/BackEventCompat;Landroid/view/ViewGroup;)V", "ColorUtils", "", "IsEnabledMessageCompanion", "Z", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Effect {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final boolean IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        boolean FlutterError;

        public void ColorUtils(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
        }

        public void FlutterError(BackEventCompat p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
        }

        public void FlutterError(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
        }

        public void IsEnabledMessage(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public boolean getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ViewGroup getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final SpecialEffectsController ColorUtilsCompanion(ViewGroup viewGroup, SpecialEffectsControllerFactory specialEffectsControllerFactory) {
        return Companion.ColorUtils(viewGroup, specialEffectsControllerFactory);
    }
}
