package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.tooling.RecomposeScopeObserver;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000bJ)\u0010\u000f\u001a\u00020\b2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00158\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R*\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010\u001c\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&"}, d2 = {"Landroidx/compose/runtime/RecomposeScopeImpl;", "Landroidx/compose/runtime/ScopeUpdateScope;", "Landroidx/compose/runtime/RecomposeScope;", "Landroidx/compose/runtime/RecomposeScopeOwner;", "p0", "<init>", "(Landroidx/compose/runtime/RecomposeScopeOwner;)V", "Landroidx/compose/runtime/Composer;", "", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)V", "()V", "Landroidx/compose/runtime/collection/IdentityArraySet;", "", "", "ColorUtils", "(Landroidx/compose/runtime/collection/IdentityArraySet;)Z", "IsEnabledMessage", "Lkotlin/Function2;", "", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/Anchor;", "FlutterError", "Landroidx/compose/runtime/Anchor;", "Lkotlin/jvm/functions/Function2;", "I", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/tooling/RecomposeScopeObserver;", "WakelockPlusApi", "Landroidx/compose/runtime/tooling/RecomposeScopeObserver;", "ToggleMessageCompanion", "Landroidx/compose/runtime/RecomposeScopeOwner;", "Messages_gKt", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/runtime/DerivedState;", "WakelockPlusApiCompanion", "Landroidx/collection/MutableScatterMap;", "Landroidx/collection/MutableObjectIntMap;", "Landroidx/collection/MutableObjectIntMap;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RecomposeScopeImpl implements ScopeUpdateScope, RecomposeScope {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Function2<? super Composer, ? super Integer, Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public Anchor IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    MutableObjectIntMap<Object> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public RecomposeScopeOwner Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private RecomposeScopeObserver ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    MutableScatterMap<DerivedState<?>, Object> WakelockPlusApi;

    public RecomposeScopeImpl(RecomposeScopeOwner recomposeScopeOwner) {
        this.Messages_gKt = recomposeScopeOwner;
    }

    public final void ColorUtilsCompanion(Composer p0) {
        Unit unit;
        Function2<? super Composer, ? super Integer, Unit> function2 = this.ColorUtils;
        if (this.ColorUtilsCompanion != null && function2 != null) {
            function2.invoke(p0, 1);
            return;
        }
        if (function2 != null) {
            function2.invoke(p0, 1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Invalid restart scope".toString());
        }
    }

    public final void IsEnabledMessage() {
        RecomposeScopeOwner recomposeScopeOwner = this.Messages_gKt;
        if (recomposeScopeOwner != null) {
            recomposeScopeOwner.ArtificialStackFrames();
        }
        this.Messages_gKt = null;
        this.ToggleMessageCompanion = null;
        this.WakelockPlusApi = null;
        if (this.ColorUtilsCompanion != null) {
        }
    }

    @Override // androidx.compose.runtime.RecomposeScope
    public final void ColorUtilsCompanion() {
        RecomposeScopeOwner recomposeScopeOwner = this.Messages_gKt;
        if (recomposeScopeOwner != null) {
            recomposeScopeOwner.FlutterError(this, null);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/runtime/RecomposeScopeImpl$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SlotWriter;", "p0", "", "Landroidx/compose/runtime/Anchor;", "p1", "Landroidx/compose/runtime/RecomposeScopeOwner;", "p2", "", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/SlotWriter;Ljava/util/List;Landroidx/compose/runtime/RecomposeScopeOwner;)V", "Landroidx/compose/runtime/SlotTable;", "", "IsEnabledMessage", "(Landroidx/compose/runtime/SlotTable;Ljava/util/List;)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static void IsEnabledMessageCompanion(SlotWriter p0, List<Anchor> p1, RecomposeScopeOwner p2) {
            Object obj;
            if (!p1.isEmpty()) {
                int size = p1.size();
                for (int i = 0; i < size; i++) {
                    int length = p1.get(i).ColorUtilsCompanion;
                    if (length < 0) {
                        length += (p0.ToggleMessageCompanion.length / 5) - p0.ToggleMessage;
                    }
                    int iColorUtilsCompanion = p0.ColorUtilsCompanion(p0.ToggleMessageCompanion, length >= p0.WakelockPlusApiCompanion ? p0.ToggleMessage + length : length);
                    int[] iArr = p0.ToggleMessageCompanion;
                    int i2 = length + 1;
                    if (i2 >= p0.WakelockPlusApiCompanion) {
                        i2 += p0.ToggleMessage;
                    }
                    if (iColorUtilsCompanion < p0.IsEnabledMessage(iArr, i2)) {
                        if (iColorUtilsCompanion >= p0.ICustomTabsCallback) {
                            iColorUtilsCompanion += p0._BOUNDARY;
                        }
                        obj = p0.CoroutineDebuggingKt[iColorUtilsCompanion];
                    } else {
                        obj = Composer.Companion.ColorUtils;
                    }
                    RecomposeScopeImpl recomposeScopeImpl = obj instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) obj : null;
                    if (recomposeScopeImpl != null) {
                        recomposeScopeImpl.Messages_gKt = p2;
                    }
                }
            }
        }

        public static boolean IsEnabledMessage(SlotTable p0, List<Anchor> p1) {
            Object obj;
            if (!p1.isEmpty()) {
                int size = p1.size();
                for (int i = 0; i < size; i++) {
                    Anchor anchor = p1.get(i);
                    if (p0.ColorUtilsCompanion(anchor)) {
                        int iColorUtils = p0.ColorUtils(anchor);
                        int iICustomTabsCallback = SlotTableKt.ICustomTabsCallback(p0.IsEnabledMessage, iColorUtils);
                        int i2 = iColorUtils + 1;
                        if ((i2 < p0.IsEnabledMessageCompanion ? SlotTableKt.IsEnabledMessage(p0.IsEnabledMessage, i2) : p0.ColorUtils.length) - iICustomTabsCallback > 0) {
                            obj = p0.ColorUtils[iICustomTabsCallback];
                        } else {
                            obj = Composer.Companion.ColorUtils;
                        }
                        if (obj instanceof RecomposeScopeImpl) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean ColorUtils(IdentityArraySet<Object> p0) {
        MutableScatterMap<DerivedState<?>, Object> mutableScatterMap;
        if (p0 != null && (mutableScatterMap = this.WakelockPlusApi) != null && p0.getColorUtils() > 0) {
            IdentityArraySet<Object> identityArraySet = p0;
            if ((identityArraySet instanceof Collection) && identityArraySet.isEmpty()) {
                return false;
            }
            for (Object obj : identityArraySet) {
                if (obj instanceof DerivedState) {
                    DerivedState<?> derivedState = (DerivedState) obj;
                    SnapshotMutationPolicy<?> snapshotMutationPolicyIsEnabledMessageCompanion = derivedState.IsEnabledMessageCompanion();
                    if (snapshotMutationPolicyIsEnabledMessageCompanion == null) {
                        snapshotMutationPolicyIsEnabledMessageCompanion = SnapshotStateKt.WakelockPlusApiCompanion();
                    }
                    if (snapshotMutationPolicyIsEnabledMessageCompanion.ColorUtilsCompanion(derivedState.ColorUtilsCompanion().FlutterError(), mutableScatterMap.IsEnabledMessageCompanion(derivedState))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils() {
        /*
            r17 = this;
            r1 = r17
            androidx.compose.runtime.RecomposeScopeOwner r0 = r1.Messages_gKt
            if (r0 == 0) goto L68
            androidx.collection.MutableObjectIntMap<java.lang.Object> r2 = r1.ToggleMessageCompanion
            if (r2 == 0) goto L68
            int r3 = r1.FlutterError
            r3 = r3 | 32
            r1.FlutterError = r3
            androidx.collection.ObjectIntMap r2 = (androidx.collection.ObjectIntMap) r2     // Catch: java.lang.Throwable -> L60
            java.lang.Object[] r3 = r2.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L60
            int[] r4 = r2.IsEnabledMessage     // Catch: java.lang.Throwable -> L60
            long[] r2 = r2.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L60
            int r5 = r2.length     // Catch: java.lang.Throwable -> L60
            int r5 = r5 + (-2)
            if (r5 < 0) goto L59
            r6 = 0
            r7 = r6
        L1f:
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L60
            long r10 = ~r8     // Catch: java.lang.Throwable -> L60
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L54
            int r10 = r7 - r5
            int r10 = ~r10     // Catch: java.lang.Throwable -> L60
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L39:
            if (r12 >= r10) goto L52
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4e
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]     // Catch: java.lang.Throwable -> L60
            r13 = r4[r13]     // Catch: java.lang.Throwable -> L60
            r0.FlutterError(r14)     // Catch: java.lang.Throwable -> L60
        L4e:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L39
        L52:
            if (r10 != r11) goto L59
        L54:
            if (r7 == r5) goto L59
            int r7 = r7 + 1
            goto L1f
        L59:
            int r0 = r1.FlutterError
            r0 = r0 & (-33)
            r1.FlutterError = r0
            return
        L60:
            r0 = move-exception
            int r2 = r1.FlutterError
            r2 = r2 & (-33)
            r1.FlutterError = r2
            throw r0
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.RecomposeScopeImpl.ColorUtils():void");
    }

    @Override // androidx.compose.runtime.ScopeUpdateScope
    public final void ColorUtils(Function2<? super Composer, ? super Integer, Unit> p0) {
        this.ColorUtils = p0;
    }
}
