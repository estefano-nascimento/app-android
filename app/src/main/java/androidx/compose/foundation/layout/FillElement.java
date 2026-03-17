package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/FillNode;", "Landroidx/compose/foundation/layout/Direction;", "p0", "", "p1", "", "p2", "<init>", "(Landroidx/compose/foundation/layout/Direction;FLjava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/layout/Direction;", "ColorUtils", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FillElement extends ModifierNodeElement<FillNode> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float FlutterError;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Direction ColorUtils;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        FillNode fillNode = (FillNode) node;
        fillNode.FlutterError = this.ColorUtils;
        fillNode.IsEnabledMessage = this.FlutterError;
    }

    public FillElement(Direction direction, float f, String str) {
        this.ColorUtils = direction;
        this.FlutterError = f;
        this.IsEnabledMessage = str;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) p0;
        return this.ColorUtils == fillElement.ColorUtils && this.FlutterError == fillElement.FlutterError;
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + Float.floatToIntBits(this.FlutterError);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\b"}, d2 = {"Landroidx/compose/foundation/layout/FillElement$Companion;", "", "<init>", "()V", "", "p0", "Landroidx/compose/foundation/layout/FillElement;", "FlutterError", "(F)Landroidx/compose/foundation/layout/FillElement;", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static FillElement ColorUtils(float p0) {
            return new FillElement(Direction.Horizontal, 1.0f, "fillMaxWidth");
        }

        public static FillElement FlutterError(float p0) {
            return new FillElement(Direction.Vertical, 1.0f, "fillMaxHeight");
        }

        public static FillElement ColorUtilsCompanion(float p0) {
            return new FillElement(Direction.Both, 1.0f, "fillMaxSize");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new FillNode(this.ColorUtils, this.FlutterError);
    }
}
