package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 &2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0002:\u0001&B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0004\u001a\u00020\u00102\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011¢\u0006\u0002\b\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\u00020\u0007*\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0007*\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u0017\u001a\u00020\u0007*\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001eR\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0014\u0010%\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/layout/BeyondBoundsLayout;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "p0", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "p1", "", "p2", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "Landroidx/compose/foundation/gestures/Orientation;", "p4", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;)V", "T", "Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "IsEnabledMessageCompanion", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "FlutterError", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;I)Z", "ColorUtilsCompanion", "(I)Z", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "ColorUtils", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "IsEnabledMessage", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/foundation/gestures/Orientation;", "Z", "ToggleMessageCompanion", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "ToggleMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutBeyondBoundsModifierLocal implements ModifierLocalProvider<BeyondBoundsLayout>, BeyondBoundsLayout {
    private static final LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1 IsEnabledMessageCompanion = new BeyondBoundsLayout.BeyondBoundsScope() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ColorUtils;

        @Override // androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final boolean getColorUtils() {
            return this.ColorUtils;
        }
    };

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LayoutDirection ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LazyLayoutBeyondBoundsInfo ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Orientation IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LazyLayoutBeyondBoundsState ToggleMessage;

    public LazyLayoutBeyondBoundsModifierLocal(LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z, LayoutDirection layoutDirection, Orientation orientation) {
        this.ToggleMessage = lazyLayoutBeyondBoundsState;
        this.ColorUtils = lazyLayoutBeyondBoundsInfo;
        this.FlutterError = z;
        this.ColorUtilsCompanion = layoutDirection;
        this.IsEnabledMessageCompanion = orientation;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final ProvidableModifierLocal<BeyondBoundsLayout> ColorUtilsCompanion() {
        return BeyondBoundsLayoutKt.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.layout.BeyondBoundsLayout
    public final <T> T IsEnabledMessageCompanion(final int p0, Function1<? super BeyondBoundsLayout.BeyondBoundsScope, ? extends T> p1) {
        int iIsEnabledMessageCompanion;
        if (this.ToggleMessage.ColorUtilsCompanion() <= 0 || !this.ToggleMessage.ColorUtils()) {
            return p1.invoke(IsEnabledMessageCompanion);
        }
        if (ColorUtilsCompanion(p0)) {
            iIsEnabledMessageCompanion = this.ToggleMessage.FlutterError();
        } else {
            iIsEnabledMessageCompanion = this.ToggleMessage.IsEnabledMessageCompanion();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = this.ColorUtils;
        T t = (T) new LazyLayoutBeyondBoundsInfo.Interval(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion);
        lazyLayoutBeyondBoundsInfo.FlutterError.FlutterError(t);
        objectRef.element = t;
        T tInvoke = null;
        while (tInvoke == null && FlutterError((LazyLayoutBeyondBoundsInfo.Interval) objectRef.element, p0)) {
            LazyLayoutBeyondBoundsInfo.Interval interval = (LazyLayoutBeyondBoundsInfo.Interval) objectRef.element;
            int isEnabledMessageCompanion = interval.getIsEnabledMessageCompanion();
            int colorUtilsCompanion = interval.getColorUtilsCompanion();
            if (ColorUtilsCompanion(p0)) {
                colorUtilsCompanion++;
            } else {
                isEnabledMessageCompanion--;
            }
            LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo2 = this.ColorUtils;
            T t2 = (T) new LazyLayoutBeyondBoundsInfo.Interval(isEnabledMessageCompanion, colorUtilsCompanion);
            lazyLayoutBeyondBoundsInfo2.FlutterError.FlutterError(t2);
            LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo3 = this.ColorUtils;
            LazyLayoutBeyondBoundsInfo.Interval interval2 = (LazyLayoutBeyondBoundsInfo.Interval) objectRef.element;
            MutableVector<LazyLayoutBeyondBoundsInfo.Interval> mutableVector = lazyLayoutBeyondBoundsInfo3.FlutterError;
            int iIsEnabledMessage = mutableVector.IsEnabledMessage(interval2);
            if (iIsEnabledMessage >= 0) {
                mutableVector.IsEnabledMessage(iIsEnabledMessage);
            }
            objectRef.element = t2;
            this.ToggleMessage.IsEnabledMessage();
            tInvoke = p1.invoke(new BeyondBoundsLayout.BeyondBoundsScope() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$layout$2
                @Override // androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope
                /* JADX INFO: renamed from: IsEnabledMessage */
                public final boolean getColorUtils() {
                    return this.IsEnabledMessage.FlutterError(objectRef.element, p0);
                }
            });
        }
        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo4 = this.ColorUtils;
        LazyLayoutBeyondBoundsInfo.Interval interval3 = (LazyLayoutBeyondBoundsInfo.Interval) objectRef.element;
        MutableVector<LazyLayoutBeyondBoundsInfo.Interval> mutableVector2 = lazyLayoutBeyondBoundsInfo4.FlutterError;
        int iIsEnabledMessage2 = mutableVector2.IsEnabledMessage(interval3);
        if (iIsEnabledMessage2 >= 0) {
            mutableVector2.IsEnabledMessage(iIsEnabledMessage2);
        }
        this.ToggleMessage.IsEnabledMessage();
        return tInvoke;
    }

    private final boolean ColorUtilsCompanion(int i) {
        BeyondBoundsLayout.LayoutDirection.Companion companion = BeyondBoundsLayout.LayoutDirection.INSTANCE;
        if (!BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(i, BeyondBoundsLayout.LayoutDirection.Companion.IsEnabledMessage())) {
            BeyondBoundsLayout.LayoutDirection.Companion companion2 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
            if (BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(i, BeyondBoundsLayout.LayoutDirection.Companion.ColorUtilsCompanion())) {
                return true;
            }
            BeyondBoundsLayout.LayoutDirection.Companion companion3 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
            if (BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(i, BeyondBoundsLayout.LayoutDirection.Companion.ColorUtils())) {
                return this.FlutterError;
            }
            BeyondBoundsLayout.LayoutDirection.Companion companion4 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
            if (!BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(i, BeyondBoundsLayout.LayoutDirection.Companion.IsEnabledMessageCompanion())) {
                BeyondBoundsLayout.LayoutDirection.Companion companion5 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                if (BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(i, BeyondBoundsLayout.LayoutDirection.Companion.FlutterError())) {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[this.ColorUtilsCompanion.ordinal()];
                    if (i2 == 1) {
                        return this.FlutterError;
                    }
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!this.FlutterError) {
                        return true;
                    }
                } else {
                    BeyondBoundsLayout.LayoutDirection.Companion companion6 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                    if (!BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(i, BeyondBoundsLayout.LayoutDirection.Companion.Messages_gKt())) {
                        LazyLayoutBeyondBoundsModifierLocalKt.FlutterError();
                        throw new KotlinNothingValueException();
                    }
                    int i3 = WhenMappings.$EnumSwitchMapping$0[this.ColorUtilsCompanion.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            return this.FlutterError;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!this.FlutterError) {
                        return true;
                    }
                }
            } else if (!this.FlutterError) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean FlutterError(LazyLayoutBeyondBoundsInfo.Interval interval, int i) {
        if (FlutterError(i)) {
            return false;
        }
        if (ColorUtilsCompanion(i)) {
            if (interval.getColorUtilsCompanion() >= this.ToggleMessage.ColorUtilsCompanion() - 1) {
                return false;
            }
        } else if (interval.getIsEnabledMessageCompanion() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean FlutterError(int r2) {
        /*
            r1 = this;
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE
            int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion.ColorUtils()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(r2, r0)
            if (r0 != 0) goto L5b
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE
            int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion.IsEnabledMessageCompanion()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(r2, r0)
            if (r0 == 0) goto L19
            goto L5b
        L19:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE
            int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(r2, r0)
            if (r0 != 0) goto L54
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE
            int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion.Messages_gKt()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(r2, r0)
            if (r0 == 0) goto L32
            goto L54
        L32:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE
            int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion.IsEnabledMessage()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(r2, r0)
            if (r0 != 0) goto L61
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.INSTANCE
            int r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion.ColorUtilsCompanion()
            boolean r2 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.IsEnabledMessageCompanion(r2, r0)
            if (r2 == 0) goto L4b
            goto L61
        L4b:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.FlutterError()
            kotlin.KotlinNothingValueException r2 = new kotlin.KotlinNothingValueException
            r2.<init>()
            throw r2
        L54:
            androidx.compose.foundation.gestures.Orientation r2 = r1.IsEnabledMessageCompanion
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r2 != r0) goto L61
            goto L63
        L5b:
            androidx.compose.foundation.gestures.Orientation r2 = r1.IsEnabledMessageCompanion
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r2 == r0) goto L63
        L61:
            r2 = 0
            goto L64
        L63:
            r2 = 1
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.FlutterError(int):boolean");
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final /* bridge */ /* synthetic */ BeyondBoundsLayout IsEnabledMessage() {
        return this;
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}
