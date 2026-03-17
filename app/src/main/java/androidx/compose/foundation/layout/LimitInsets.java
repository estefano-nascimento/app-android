package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u00038\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/LimitInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "p1", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Density;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)I", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I", "IsEnabledMessage", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/foundation/layout/WindowInsets;", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LimitInsets implements WindowInsets {
    private final int ColorUtilsCompanion;
    private final WindowInsets FlutterError;

    private LimitInsets(WindowInsets windowInsets, int i) {
        this.FlutterError = windowInsets;
        this.ColorUtilsCompanion = i;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int ColorUtilsCompanion(Density p0, LayoutDirection p1) {
        int iIsEnabledMessageCompanion;
        if (p1 == LayoutDirection.Ltr) {
            WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
            iIsEnabledMessageCompanion = WindowInsetsSides.Companion.FlutterError();
        } else {
            WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
            iIsEnabledMessageCompanion = WindowInsetsSides.Companion.IsEnabledMessageCompanion();
        }
        if (WindowInsetsSides.ColorUtilsCompanion(this.ColorUtilsCompanion, iIsEnabledMessageCompanion)) {
            return this.FlutterError.ColorUtilsCompanion(p0, p1);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessage(Density p0) {
        int i = this.ColorUtilsCompanion;
        WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
        if (WindowInsetsSides.ColorUtilsCompanion(i, WindowInsetsSides.Companion.ArtificialStackFrames())) {
            return this.FlutterError.IsEnabledMessage(p0);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0, LayoutDirection p1) {
        int iColorUtils;
        if (p1 == LayoutDirection.Ltr) {
            WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
            iColorUtils = WindowInsetsSides.Companion.IsEnabledMessage();
        } else {
            WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
            iColorUtils = WindowInsetsSides.Companion.ColorUtils();
        }
        if (WindowInsetsSides.ColorUtilsCompanion(this.ColorUtilsCompanion, iColorUtils)) {
            return this.FlutterError.IsEnabledMessageCompanion(p0, p1);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0) {
        int i = this.ColorUtilsCompanion;
        WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
        if (WindowInsetsSides.ColorUtilsCompanion(i, WindowInsetsSides.Companion.ColorUtilsCompanion())) {
            return this.FlutterError.IsEnabledMessageCompanion(p0);
        }
        return 0;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof LimitInsets)) {
            return false;
        }
        LimitInsets limitInsets = (LimitInsets) p0;
        return Intrinsics.areEqual(this.FlutterError, limitInsets.FlutterError) && WindowInsetsSides.IsEnabledMessageCompanion(this.ColorUtilsCompanion, limitInsets.ColorUtilsCompanion);
    }

    public final int hashCode() {
        return (this.FlutterError.hashCode() * 31) + WindowInsetsSides.IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.FlutterError);
        sb.append(" only ");
        sb.append((Object) WindowInsetsSides.FlutterError(this.ColorUtilsCompanion));
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ LimitInsets(WindowInsets windowInsets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowInsets, i);
    }
}
