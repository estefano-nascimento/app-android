package androidx.compose.ui;

import androidx.compose.ui.Modifier;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0002\u001a\u00028\u00002\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00018\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00018\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a"}, d2 = {"Landroidx/compose/ui/CombinedModifier;", "Landroidx/compose/ui/Modifier;", "p0", "p1", "<init>", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier$Element;", "", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Z", "", "equals", "(Ljava/lang/Object;)Z", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function2;", "ColorUtils", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/Modifier;", "FlutterError", "()Landroidx/compose/ui/Modifier;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CombinedModifier implements Modifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Modifier IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Modifier ColorUtilsCompanion;

    public CombinedModifier(Modifier modifier, Modifier modifier2) {
        this.IsEnabledMessageCompanion = modifier;
        this.ColorUtilsCompanion = modifier2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.Modifier
    public final <R> R ColorUtils(R p0, Function2<? super R, ? super Modifier.Element, ? extends R> p1) {
        return (R) this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils(p0, p1), p1);
    }

    @Override // androidx.compose.ui.Modifier
    public final boolean IsEnabledMessageCompanion(Function1<? super Modifier.Element, Boolean> p0) {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0) && this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof CombinedModifier) {
            CombinedModifier combinedModifier = (CombinedModifier) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, combinedModifier.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, combinedModifier.ColorUtilsCompanion)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode() + (this.ColorUtilsCompanion.hashCode() * 31);
    }

    /* JADX INFO: renamed from: androidx.compose.ui.CombinedModifier$toString$1 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "p0", "Landroidx/compose/ui/Modifier$Element;", "p1", "ColorUtils", "(Ljava/lang/String;Landroidx/compose/ui/Modifier$Element;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function2<String, Modifier.Element, String> {
        public static final AnonymousClass1 ColorUtils = ;

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtils */
        public final String invoke(String str, Modifier.Element element) {
            if (str.length() == 0) {
                return element.toString();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(", ");
            sb.append(element);
            return sb.toString();
        }

        AnonymousClass1() {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        AnonymousClass1 anonymousClass1 = AnonymousClass1.ColorUtils;
        sb.append((String) this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils("", anonymousClass1), anonymousClass1));
        sb.append(']');
        return sb.toString();
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Modifier getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Modifier getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
