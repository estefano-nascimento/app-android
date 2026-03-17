package androidx.compose.foundation.text2.input;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Landroidx/compose/foundation/text2/input/MaskCodepointTransformation;", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "", "p0", "<init>", "(C)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "p1", "IsEnabledMessage", "(II)I", CoreConstants.Wrapper.Type.CORDOVA, "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class MaskCodepointTransformation implements CodepointTransformation {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final char ColorUtilsCompanion = Typography.bullet;

    public MaskCodepointTransformation(char c) {
    }

    @Override // androidx.compose.foundation.text2.input.CodepointTransformation
    public final int IsEnabledMessage(int p0, int p1) {
        return this.ColorUtilsCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MaskCodepointTransformation(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof MaskCodepointTransformation) && this.ColorUtilsCompanion == ((MaskCodepointTransformation) p0).ColorUtilsCompanion;
    }
}
