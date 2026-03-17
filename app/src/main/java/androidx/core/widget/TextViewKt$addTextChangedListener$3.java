package androidx.core.widget;

import android.text.Editable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/text/Editable;", "p0", "", "IsEnabledMessage", "(Landroid/text/Editable;)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class TextViewKt$addTextChangedListener$3 extends Lambda implements Function1<Editable, Unit> {
    public static final TextViewKt$addTextChangedListener$3 ColorUtils = new TextViewKt$addTextChangedListener$3();

    public final void IsEnabledMessage(Editable editable) {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Editable editable) {
        IsEnabledMessage(editable);
        return Unit.INSTANCE;
    }

    public TextViewKt$addTextChangedListener$3() {
        super(1);
    }
}
