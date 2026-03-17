package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.core.content.res.ResourcesCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidFontLoader_androidKt {
    public static final /* synthetic */ android.graphics.Typeface ColorUtils(ResourceFont resourceFont, Context context) {
        android.graphics.Typeface typefaceColorUtils = ResourcesCompat.ColorUtils(context, resourceFont.getFlutterError());
        Intrinsics.checkNotNull(typefaceColorUtils);
        return typefaceColorUtils;
    }

    public static final /* synthetic */ Object FlutterError(final ResourceFont resourceFont, Context context, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        ResourcesCompat.FlutterError(context, resourceFont.getFlutterError(), new ResourcesCompat.FontCallback() { // from class: androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2$1
            @Override // androidx.core.content.res.ResourcesCompat.FontCallback
            /* JADX INFO: renamed from: onFontRetrieved */
            public final void m10x46c88379(android.graphics.Typeface p0) {
                CancellableContinuation<android.graphics.Typeface> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(p0));
            }

            @Override // androidx.core.content.res.ResourcesCompat.FontCallback
            /* JADX INFO: renamed from: onFontRetrievalFailed */
            public final void m9xb24343b7(int p0) {
                CancellableContinuation<android.graphics.Typeface> cancellableContinuation = cancellableContinuationImpl2;
                StringBuilder sb = new StringBuilder("Unable to load font ");
                sb.append(resourceFont);
                sb.append(" (reason=");
                sb.append(p0);
                sb.append(')');
                cancellableContinuation.IsEnabledMessageCompanion(new IllegalStateException(sb.toString()));
            }
        }, null);
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion;
    }
}
