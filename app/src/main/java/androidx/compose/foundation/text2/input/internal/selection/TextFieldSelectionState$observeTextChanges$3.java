package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class TextFieldSelectionState$observeTextChanges$3 extends FunctionReferenceImpl implements Function2<TextFieldCharSequence, CharSequence, Boolean> {
    public static final TextFieldSelectionState$observeTextChanges$3 FlutterError = new TextFieldSelectionState$observeTextChanges$3();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(TextFieldCharSequence textFieldCharSequence, CharSequence charSequence) {
        return Boolean.valueOf(textFieldCharSequence.ColorUtilsCompanion(charSequence));
    }

    TextFieldSelectionState$observeTextChanges$3() {
        super(2, TextFieldCharSequence.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Ljava/lang/CharSequence;)Z", 0);
    }
}
