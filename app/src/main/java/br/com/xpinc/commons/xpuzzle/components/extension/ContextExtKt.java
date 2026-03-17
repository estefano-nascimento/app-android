package br.com.xpinc.commons.xpuzzle.components.extension;

import android.content.Context;
import android.content.res.Resources;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0005"}, d2 = {"Landroid/content/Context;", "", "p0", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "FlutterError", "ColorUtils", "IsEnabledMessage"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextExtKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final Integer IsEnabledMessageCompanion(Context context, String str) {
        Integer numValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Resources resources = context.getResources();
            if (resources != null) {
                numValueOf = Integer.valueOf(resources.getIdentifier(str, "style", context.getPackageName()));
            } else {
                int i2 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                numValueOf = null;
            }
            if (numValueOf != null) {
                int i4 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 92 / 0;
                    if (numValueOf.intValue() == 0) {
                        return null;
                    }
                } else if (numValueOf.intValue() == 0) {
                    return null;
                }
            }
            return numValueOf;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[Catch: Exception -> 0x005d, PHI: r1
      0x002e: PHI (r1v5 android.content.res.Resources) = (r1v4 android.content.res.Resources), (r1v7 android.content.res.Resources) binds: [B:11:0x002c, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x005d, blocks: (B:5:0x0017, B:18:0x004b, B:22:0x0056, B:12:0x002e, B:10:0x0028), top: B:27:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Integer FlutterError(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Exception -> L5d
            r3 = 10
            int r3 = r3 / 0
            if (r1 == 0) goto L3d
            goto L2e
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Exception -> L5d
            if (r1 == 0) goto L3d
        L2e:
            java.lang.String r3 = "drawable"
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Exception -> L5d
            int r4 = r1.getIdentifier(r5, r3, r4)     // Catch: java.lang.Exception -> L5d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L5d
            goto L3e
        L3d:
            r4 = r2
        L3e:
            if (r4 == 0) goto L5c
            int r5 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessageCompanion
            int r5 = r5 + 103
            int r1 = r5 % 128
            br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L56
            int r5 = r4.intValue()     // Catch: java.lang.Exception -> L5d
            r0 = 99
            int r0 = r0 / 0
            if (r5 == 0) goto L5d
            goto L5c
        L56:
            int r5 = r4.intValue()     // Catch: java.lang.Exception -> L5d
            if (r5 == 0) goto L5d
        L5c:
            r2 = r4
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.FlutterError(android.content.Context, java.lang.String):java.lang.Integer");
    }

    public static final Integer ColorUtils(Context context, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, TtmlNode.ATTR_TTS_COLOR, context.getPackageName()));
            if (numValueOf.intValue() == 0) {
                return null;
            }
            int i4 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return numValueOf;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Integer IsEnabledMessage(Context context, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Integer num = null;
        try {
            Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, "dimen", context.getPackageName()));
            if (numValueOf.intValue() != 0) {
                num = numValueOf;
            }
        } catch (Exception unused) {
        }
        int i4 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }
}
