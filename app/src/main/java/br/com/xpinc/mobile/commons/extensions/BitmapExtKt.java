package br.com.xpinc.mobile.commons.extensions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.View;
import androidx.core.content.FileProvider;
import br.com.xpinc.mobile.commons.extensions.model.BitmapConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/view/View;", "p0", "Lbr/com/xpinc/mobile/commons/extensions/model/BitmapConfig;", "p1", "Landroid/net/Uri;", "IsEnabledMessage", "(Landroid/view/View;Lbr/com/xpinc/mobile/commons/extensions/model/BitmapConfig;)Landroid/net/Uri;", "Landroid/content/Context;", "Landroid/graphics/Bitmap;", "p2", "ColorUtils", "(Landroid/content/Context;Landroid/graphics/Bitmap;Lbr/com/xpinc/mobile/commons/extensions/model/BitmapConfig;)Landroid/net/Uri;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BitmapExtKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        if ((r4 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r4 = 39 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        throw new java.io.IOException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
    
        if (r3 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r3 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        r4 = br.com.xpinc.mobile.commons.extensions.BitmapExtKt.FlutterError + 123;
        br.com.xpinc.mobile.commons.extensions.BitmapExtKt.IsEnabledMessage = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final android.net.Uri IsEnabledMessageCompanion(android.view.View r3, br.com.xpinc.mobile.commons.extensions.model.BitmapConfig r4) throws java.io.IOException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.extensions.BitmapExtKt.IsEnabledMessage
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.extensions.BitmapExtKt.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            android.net.Uri r3 = IsEnabledMessage(r3, r4)
            r4 = 98
            int r4 = r4 / 0
            if (r3 == 0) goto L3d
            goto L2d
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            android.net.Uri r3 = IsEnabledMessage(r3, r4)
            if (r3 == 0) goto L3d
        L2d:
            int r4 = br.com.xpinc.mobile.commons.extensions.BitmapExtKt.FlutterError
            int r4 = r4 + 123
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.extensions.BitmapExtKt.IsEnabledMessage = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L3c
            r4 = 39
            int r4 = r4 / 0
        L3c:
            return r3
        L3d:
            java.io.IOException r3 = new java.io.IOException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.extensions.BitmapExtKt.IsEnabledMessageCompanion(android.view.View, br.com.xpinc.mobile.commons.extensions.model.BitmapConfig):android.net.Uri");
    }

    private static final Uri IsEnabledMessage(View view, BitmapConfig bitmapConfig) throws IOException {
        int i = 2 % 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        view.draw(canvas);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Uri uriColorUtils = ColorUtils(context, bitmapCreateBitmap, bitmapConfig);
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return uriColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Uri ColorUtils(Context context, Bitmap bitmap, BitmapConfig bitmapConfig) throws IOException {
        int i = 2 % 2;
        File externalCacheDir = context.getExternalCacheDir();
        String fileName = bitmapConfig.getFileName();
        String fileType = bitmapConfig.getFileType();
        StringBuilder sb = new StringBuilder();
        sb.append(fileName);
        sb.append(fileType);
        File file = new File(externalCacheDir, sb.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(bitmapConfig.getCompressFormat(), bitmapConfig.getCompressQuality(), fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        String packageName = context.getApplicationContext().getPackageName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(packageName);
        sb2.append(".provider");
        Uri uriForFile = FileProvider.getUriForFile(context, sb2.toString(), file);
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return uriForFile;
    }

    public static /* synthetic */ Uri FlutterError(View view, BitmapConfig bitmapConfig) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Uri uriIsEnabledMessageCompanion = IsEnabledMessageCompanion(view, bitmapConfig);
        int i4 = IsEnabledMessage + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return uriIsEnabledMessageCompanion;
    }
}
