package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\b\u001a\u0004\u0018\u00010\f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0006*\u00020\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFontLoader;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Landroidx/compose/ui/text/font/Font;", "Landroid/graphics/Typeface;", "FlutterError", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "(Landroidx/compose/ui/text/font/Font;)Landroid/graphics/Typeface;", "", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "ColorUtils", "Landroid/content/Context;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidFontLoader implements PlatformFontLoader {
    private final Context ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object FlutterError;

    public AndroidFontLoader(Context context) {
        this.ColorUtils = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public android.graphics.Typeface ColorUtils(Font p0) {
        Object objM1872constructorimpl;
        android.graphics.Typeface typefaceColorUtils;
        if (p0 instanceof AndroidFont) {
            AndroidFont androidFont = (AndroidFont) p0;
            return androidFont.getIsEnabledMessage().FlutterError(this.ColorUtils, androidFont);
        }
        if (!(p0 instanceof ResourceFont)) {
            return null;
        }
        int colorUtils = p0.getColorUtils();
        FontLoadingStrategy.Companion companion = FontLoadingStrategy.INSTANCE;
        if (FontLoadingStrategy.ColorUtilsCompanion(colorUtils, FontLoadingStrategy.Companion.ColorUtilsCompanion())) {
            typefaceColorUtils = AndroidFontLoader_androidKt.ColorUtils((ResourceFont) p0, this.ColorUtils);
        } else {
            FontLoadingStrategy.Companion companion2 = FontLoadingStrategy.INSTANCE;
            if (!FontLoadingStrategy.ColorUtilsCompanion(colorUtils, FontLoadingStrategy.Companion.IsEnabledMessageCompanion())) {
                FontLoadingStrategy.Companion companion3 = FontLoadingStrategy.INSTANCE;
                if (FontLoadingStrategy.ColorUtilsCompanion(colorUtils, FontLoadingStrategy.Companion.IsEnabledMessage())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                StringBuilder sb = new StringBuilder("Unknown loading type ");
                sb.append((Object) FontLoadingStrategy.FlutterError(p0.getColorUtils()));
                throw new IllegalArgumentException(sb.toString());
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                AndroidFontLoader androidFontLoader = this;
                objM1872constructorimpl = Result.m1872constructorimpl(AndroidFontLoader_androidKt.ColorUtils((ResourceFont) p0, this.ColorUtils));
            } catch (Throwable th) {
                Result.Companion companion5 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            typefaceColorUtils = (android.graphics.Typeface) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
        }
        return PlatformTypefaces_androidKt.ColorUtilsCompanion(typefaceColorUtils, ((ResourceFont) p0).getIsEnabledMessage(), this.ColorUtils);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(androidx.compose.ui.text.font.Font r6, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r0 = (androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.IsEnabledMessageCompanion
            int r7 = r7 + r2
            r0.IsEnabledMessageCompanion = r7
            goto L19
        L14:
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r0 = new androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.ColorUtils
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            java.lang.Object r0 = r0.ColorUtilsCompanion
            androidx.compose.ui.text.font.AndroidFontLoader r0 = (androidx.compose.ui.text.font.AndroidFontLoader) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6f
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r7 == 0) goto L58
            androidx.compose.ui.text.font.AndroidFont r6 = (androidx.compose.ui.text.font.AndroidFont) r6
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r6 = r6.getIsEnabledMessage()
            r0.IsEnabledMessageCompanion = r4
            java.lang.Object r7 = r6.FlutterError()
            if (r7 != r1) goto L57
            return r1
        L57:
            return r7
        L58:
            boolean r7 = r6 instanceof androidx.compose.ui.text.font.ResourceFont
            if (r7 == 0) goto L7e
            r7 = r6
            androidx.compose.ui.text.font.ResourceFont r7 = (androidx.compose.ui.text.font.ResourceFont) r7
            android.content.Context r2 = r5.ColorUtils
            r0.ColorUtilsCompanion = r5
            r0.ColorUtils = r6
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r7 = androidx.compose.ui.text.font.AndroidFontLoader_androidKt.FlutterError(r7, r2, r0)
            if (r7 != r1) goto L6e
            return r1
        L6e:
            r0 = r5
        L6f:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            androidx.compose.ui.text.font.ResourceFont r6 = (androidx.compose.ui.text.font.ResourceFont) r6
            androidx.compose.ui.text.font.FontVariation$Settings r6 = r6.getIsEnabledMessage()
            android.content.Context r0 = r0.ColorUtils
            android.graphics.Typeface r6 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.ColorUtilsCompanion(r7, r6, r0)
            return r6
        L7e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown font type: "
            r7.<init>(r0)
            r7.append(r6)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AndroidFontLoader.FlutterError(androidx.compose.ui.text.font.Font, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Object getFlutterError() {
        return this.FlutterError;
    }
}
