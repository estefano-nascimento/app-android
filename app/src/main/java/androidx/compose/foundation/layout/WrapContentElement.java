package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/WrapContentNode;", "Landroidx/compose/foundation/layout/Direction;", "p0", "", "p1", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntOffset;", "p2", "", "p3", "", "p4", "<init>", "(Landroidx/compose/foundation/layout/Direction;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "Ljava/lang/Object;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/layout/Direction;", "Ljava/lang/String;", "ColorUtilsCompanion", "Z", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WrapContentElement extends ModifierNodeElement<WrapContentNode> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function2<IntSize, LayoutDirection, IntOffset> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;
    private final Direction IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        WrapContentNode wrapContentNode = (WrapContentNode) node;
        wrapContentNode.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
        wrapContentNode.IsEnabledMessage = this.FlutterError;
        wrapContentNode.IsEnabledMessageCompanion = this.IsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(Direction direction, boolean z, Function2<? super IntSize, ? super LayoutDirection, IntOffset> function2, Object obj, String str) {
        this.IsEnabledMessageCompanion = direction;
        this.FlutterError = z;
        this.IsEnabledMessage = function2;
        this.ColorUtils = obj;
        this.ColorUtilsCompanion = str;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) p0;
        return this.IsEnabledMessageCompanion == wrapContentElement.IsEnabledMessageCompanion && this.FlutterError == wrapContentElement.FlutterError && Intrinsics.areEqual(this.ColorUtils, wrapContentElement.ColorUtils);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + this.ColorUtils.hashCode();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/Alignment$Vertical;", "p0", "", "p1", "Landroidx/compose/foundation/layout/WrapContentElement;", "ColorUtils", "(Landroidx/compose/ui/Alignment$Vertical;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/Alignment;", "FlutterError", "(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/Alignment$Horizontal;", "IsEnabledMessage", "(Landroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/foundation/layout/WrapContentElement;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static WrapContentElement IsEnabledMessage(final Alignment.Horizontal horizontal) {
            return new WrapContentElement(Direction.Horizontal, false, new Function2<IntSize, LayoutDirection, IntOffset>() { // from class: androidx.compose.foundation.layout.WrapContentElement$Companion$width$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ IntOffset invoke(IntSize intSize, LayoutDirection layoutDirection) {
                    return IntOffset.IsEnabledMessage(ColorUtilsCompanion(intSize.ColorUtils, layoutDirection));
                }

                public final long ColorUtilsCompanion(long j, LayoutDirection layoutDirection) {
                    return IntOffsetKt.ColorUtilsCompanion(horizontal.IsEnabledMessage(0, IntSize.ColorUtilsCompanion(j), layoutDirection), 0);
                }

                {
                    super(2);
                }
            }, horizontal, "wrapContentWidth");
        }

        public static WrapContentElement ColorUtils(final Alignment.Vertical p0, boolean p1) {
            return new WrapContentElement(Direction.Vertical, false, new Function2<IntSize, LayoutDirection, IntOffset>() { // from class: androidx.compose.foundation.layout.WrapContentElement$Companion$height$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ IntOffset invoke(IntSize intSize, LayoutDirection layoutDirection) {
                    return IntOffset.IsEnabledMessage(FlutterError(intSize.ColorUtils, layoutDirection));
                }

                public final long FlutterError(long j, LayoutDirection layoutDirection) {
                    return IntOffsetKt.ColorUtilsCompanion(0, p0.FlutterError(0, IntSize.IsEnabledMessageCompanion(j)));
                }

                {
                    super(2);
                }
            }, p0, "wrapContentHeight");
        }

        public static WrapContentElement FlutterError(final Alignment p0, boolean p1) {
            return new WrapContentElement(Direction.Both, false, new Function2<IntSize, LayoutDirection, IntOffset>() { // from class: androidx.compose.foundation.layout.WrapContentElement$Companion$size$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ IntOffset invoke(IntSize intSize, LayoutDirection layoutDirection) {
                    return IntOffset.IsEnabledMessage(IsEnabledMessageCompanion(intSize.ColorUtils, layoutDirection));
                }

                public final long IsEnabledMessageCompanion(long j, LayoutDirection layoutDirection) {
                    Alignment alignment = p0;
                    IntSize.Companion companion = IntSize.INSTANCE;
                    return alignment.FlutterError(IntSize.Companion.IsEnabledMessage(), j, layoutDirection);
                }

                {
                    super(2);
                }
            }, p0, "wrapContentSize");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new WrapContentNode(this.IsEnabledMessageCompanion, this.FlutterError, this.IsEnabledMessage);
    }
}
