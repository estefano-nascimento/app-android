package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/text/input/PasswordVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "", "p0", "<init>", "(C)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/input/TransformedText;", "IsEnabledMessage", "(Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/text/input/TransformedText;", "", "hashCode", "()I", "FlutterError", CoreConstants.Wrapper.Type.CORDOVA}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PasswordVisualTransformation implements VisualTransformation {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final char IsEnabledMessage;

    private PasswordVisualTransformation(char c) {
        this.IsEnabledMessage = c;
    }

    public /* synthetic */ PasswordVisualTransformation(char c, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Typography.bullet : c);
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public final TransformedText IsEnabledMessage(AnnotatedString p0) {
        AnnotatedString annotatedString = new AnnotatedString(StringsKt.repeat(String.valueOf(this.IsEnabledMessage), p0.getColorUtils().length()), null, null, 6, null);
        OffsetMapping.Companion companion = OffsetMapping.INSTANCE;
        return new TransformedText(annotatedString, OffsetMapping.Companion.FlutterError());
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof PasswordVisualTransformation) && this.IsEnabledMessage == ((PasswordVisualTransformation) p0).IsEnabledMessage;
    }

    public final int hashCode() {
        return this.IsEnabledMessage;
    }

    public PasswordVisualTransformation() {
        this((char) 0, 1, null);
    }
}
