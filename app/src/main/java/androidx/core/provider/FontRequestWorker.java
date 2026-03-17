package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Consumer;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
class FontRequestWorker {
    static final LruCache<String, Typeface> IsEnabledMessageCompanion = new LruCache<>(16);
    private static final ExecutorService IsEnabledMessage = RequestExecutor.ColorUtilsCompanion("fonts-androidx");
    static final Object ColorUtilsCompanion = new Object();
    static final SimpleArrayMap<String, ArrayList<Consumer<TypefaceResult>>> ColorUtils = new SimpleArrayMap<>();

    private FontRequestWorker() {
    }

    static Typeface IsEnabledMessageCompanion(final Context context, final FontRequest fontRequest, CallbackWithHandler callbackWithHandler, final int i, int i2) {
        final String strColorUtilsCompanion = ColorUtilsCompanion(fontRequest, i);
        Typeface typeface = IsEnabledMessageCompanion.get(strColorUtilsCompanion);
        if (typeface != null) {
            callbackWithHandler.FlutterError(new TypefaceResult(typeface));
            return typeface;
        }
        if (i2 == -1) {
            TypefaceResult typefaceResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(strColorUtilsCompanion, context, fontRequest, i);
            callbackWithHandler.FlutterError(typefaceResultIsEnabledMessageCompanion);
            return typefaceResultIsEnabledMessageCompanion.ColorUtilsCompanion;
        }
        try {
            TypefaceResult typefaceResult = (TypefaceResult) RequestExecutor.ColorUtilsCompanion(IsEnabledMessage, new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.1
                @Override // java.util.concurrent.Callable
                public /* synthetic */ TypefaceResult call() throws Exception {
                    return FontRequestWorker.IsEnabledMessageCompanion(strColorUtilsCompanion, context, fontRequest, i);
                }
            }, i2);
            callbackWithHandler.FlutterError(typefaceResult);
            return typefaceResult.ColorUtilsCompanion;
        } catch (InterruptedException unused) {
            callbackWithHandler.FlutterError(new TypefaceResult(-3));
            return null;
        }
    }

    static Typeface IsEnabledMessage(final Context context, final FontRequest fontRequest, final int i, final CallbackWithHandler callbackWithHandler) {
        final String strColorUtilsCompanion = ColorUtilsCompanion(fontRequest, i);
        Typeface typeface = IsEnabledMessageCompanion.get(strColorUtilsCompanion);
        if (typeface != null) {
            callbackWithHandler.FlutterError(new TypefaceResult(typeface));
            return typeface;
        }
        Consumer<TypefaceResult> consumer = new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.2
            @Override // androidx.core.util.Consumer
            public /* synthetic */ void accept(TypefaceResult typefaceResult) {
                TypefaceResult typefaceResult2 = typefaceResult;
                if (typefaceResult2 == null) {
                    typefaceResult2 = new TypefaceResult(-3);
                }
                callbackWithHandler.FlutterError(typefaceResult2);
            }
        };
        synchronized (ColorUtilsCompanion) {
            SimpleArrayMap<String, ArrayList<Consumer<TypefaceResult>>> simpleArrayMap = ColorUtils;
            ArrayList<Consumer<TypefaceResult>> arrayList = simpleArrayMap.get(strColorUtilsCompanion);
            if (arrayList != null) {
                arrayList.add(consumer);
                return null;
            }
            ArrayList<Consumer<TypefaceResult>> arrayList2 = new ArrayList<>();
            arrayList2.add(consumer);
            simpleArrayMap.put(strColorUtilsCompanion, arrayList2);
            RequestExecutor.IsEnabledMessageCompanion(IsEnabledMessage, new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.3
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public TypefaceResult call() {
                    try {
                        return FontRequestWorker.IsEnabledMessageCompanion(strColorUtilsCompanion, context, fontRequest, i);
                    } catch (Throwable unused) {
                        return new TypefaceResult(-3);
                    }
                }
            }, new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.4
                @Override // androidx.core.util.Consumer
                public /* synthetic */ void accept(TypefaceResult typefaceResult) {
                    TypefaceResult typefaceResult2 = typefaceResult;
                    synchronized (FontRequestWorker.ColorUtilsCompanion) {
                        ArrayList<Consumer<TypefaceResult>> arrayList3 = FontRequestWorker.ColorUtils.get(strColorUtilsCompanion);
                        if (arrayList3 == null) {
                            return;
                        }
                        FontRequestWorker.ColorUtils.remove(strColorUtilsCompanion);
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            arrayList3.get(i2).accept(typefaceResult2);
                        }
                    }
                }
            });
            return null;
        }
    }

    private static String ColorUtilsCompanion(FontRequest fontRequest, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(fontRequest.ColorUtilsCompanion);
        sb.append(Global.HYPHEN);
        sb.append(i);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.core.provider.FontRequestWorker.TypefaceResult IsEnabledMessageCompanion(java.lang.String r8, android.content.Context r9, androidx.core.provider.FontRequest r10, int r11) {
        /*
            androidx.collection.LruCache<java.lang.String, android.graphics.Typeface> r0 = androidx.core.provider.FontRequestWorker.IsEnabledMessageCompanion
            java.lang.Object r1 = r0.get(r8)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L10
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult
            r8.<init>(r1)
            return r8
        L10:
            r1 = 0
            androidx.core.provider.FontsContractCompat$FontFamilyResult r10 = androidx.core.provider.FontProvider.ColorUtilsCompanion(r9, r10, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            int r2 = r10.ColorUtils()
            r3 = -3
            r4 = 1
            if (r2 == 0) goto L27
            int r2 = r10.ColorUtils()
            if (r2 == r4) goto L25
        L23:
            r2 = r3
            goto L48
        L25:
            r2 = -2
            goto L48
        L27:
            androidx.core.provider.FontsContractCompat$FontInfo[] r2 = r10.IsEnabledMessage()
            if (r2 == 0) goto L47
            int r5 = r2.length
            if (r5 != 0) goto L31
            goto L47
        L31:
            int r4 = r2.length
            r5 = 0
            r6 = r5
        L34:
            if (r6 >= r4) goto L46
            r7 = r2[r6]
            int r7 = r7.ColorUtils()
            if (r7 == 0) goto L43
            if (r7 >= 0) goto L41
            goto L23
        L41:
            r2 = r7
            goto L48
        L43:
            int r6 = r6 + 1
            goto L34
        L46:
            r4 = r5
        L47:
            r2 = r4
        L48:
            if (r2 == 0) goto L50
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult
            r8.<init>(r2)
            return r8
        L50:
            androidx.core.provider.FontsContractCompat$FontInfo[] r10 = r10.IsEnabledMessage()
            android.graphics.Typeface r9 = androidx.core.graphics.TypefaceCompat.IsEnabledMessage(r9, r1, r10, r11)
            if (r9 == 0) goto L63
            r0.put(r8, r9)
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult
            r8.<init>(r9)
            return r8
        L63:
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult
            r8.<init>(r3)
            return r8
        L69:
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult
            r9 = -1
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontRequestWorker.IsEnabledMessageCompanion(java.lang.String, android.content.Context, androidx.core.provider.FontRequest, int):androidx.core.provider.FontRequestWorker$TypefaceResult");
    }

    static final class TypefaceResult {
        final Typeface ColorUtilsCompanion;
        final int IsEnabledMessage;

        TypefaceResult(int i) {
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessage = i;
        }

        TypefaceResult(Typeface typeface) {
            this.ColorUtilsCompanion = typeface;
            this.IsEnabledMessage = 0;
        }
    }
}
