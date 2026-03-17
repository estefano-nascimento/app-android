package androidx.compose.foundation.text2.input.internal;

import android.os.Build;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "p0", "Landroidx/compose/foundation/text2/input/internal/ComposeInputMethodManager;", "ColorUtils", "(Landroid/view/View;)Landroidx/compose/foundation/text2/input/internal/ComposeInputMethodManager;", "Lkotlin/Function1;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ComposeInputMethodManager_androidKt {
    private static Function1<? super View, ? extends ComposeInputMethodManager> FlutterError = new Function1<View, ComposeInputMethodManager>() { // from class: androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager_androidKt$ComposeInputMethodManagerFactory$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final ComposeInputMethodManager invoke(View view) {
            if (Build.VERSION.SDK_INT >= 24) {
                return new ComposeInputMethodManagerImplApi24(view);
            }
            return new ComposeInputMethodManagerImplApi21(view);
        }
    };

    public static final ComposeInputMethodManager ColorUtils(View view) {
        return FlutterError.invoke(view);
    }
}
