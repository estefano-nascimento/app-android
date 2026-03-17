package com.appsamurai.storyly.util.share;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.util.h;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Context a;

    /* JADX INFO: renamed from: com.appsamurai.storyly.util.share.a$a, reason: collision with other inner class name */
    public final class C0206a {
        public final String a;
        public final /* synthetic */ a b;

        public C0206a(a aVar, String str) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.b = aVar;
            this.a = str;
        }

        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            Intent intent = new Intent();
            intent.setPackage(this.b.a.getPackageName());
            intent.setAction("android.intent.action.SEND");
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b.a, Integer.parseInt(str), intent, com.appsamurai.storyly.util.notification.b.a(C.BUFFER_FLAG_FIRST_SAMPLE));
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.SEND");
            intent2.putExtra("android.intent.extra.TEXT", this.a);
            intent2.setType("text/plain");
            ContextCompat.startActivity(this.b.a, Intent.createChooser(intent2, null, broadcast.getIntentSender()), null);
        }

        public final void b(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            Context context = this.b.a;
            Intent intentA = com.appsamurai.storyly.util.share.b.a(str, null, 2);
            intentA.putExtra("android.intent.extra.TEXT", this.a);
            Unit unit = Unit.INSTANCE;
            ContextCompat.startActivity(context, intentA, null);
        }
    }

    public final class b {
        public final Bitmap a;
        public final /* synthetic */ a b;

        public b(a aVar, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(aVar, "");
            this.b = aVar;
            this.a = bitmap;
        }

        public final void a(String str, boolean z) throws PackageManager.NameNotFoundException {
            Bitmap bitmapA;
            Intrinsics.checkNotNullParameter(str, "");
            if (z) {
                Drawable applicationIcon = this.b.a.getPackageManager().getApplicationIcon(this.b.a.getPackageName());
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "");
                bitmapA = com.appsamurai.storyly.util.share.b.a(DrawableKt.ColorUtils(applicationIcon, 125, 125, 4), 25);
            } else {
                bitmapA = null;
            }
            String strInsertImage = MediaStore.Images.Media.insertImage(this.b.a.getContentResolver(), com.appsamurai.storyly.util.share.b.a(this.a, bitmapA, 0.9f, 0.9f), Intrinsics.stringPlus("IMG_", Long.valueOf(System.currentTimeMillis())), (String) null);
            Intrinsics.checkNotNullExpressionValue(strInsertImage, "");
            Uri uri = Uri.parse(strInsertImage);
            Intent intent = new Intent();
            intent.setPackage(this.b.a.getPackageName());
            intent.setAction("android.intent.action.SEND");
            PendingIntent broadcast = PendingIntent.getBroadcast(this.b.a, Integer.parseInt(str), intent, com.appsamurai.storyly.util.notification.b.a(C.BUFFER_FLAG_FIRST_SAMPLE));
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.SEND");
            intent2.putExtra("android.intent.extra.STREAM", uri);
            intent2.setType("image/*");
            ContextCompat.startActivity(this.b.a, Intent.createChooser(intent2, null, broadcast.getIntentSender()), null);
        }

        public final void b(String str, boolean z) throws PackageManager.NameNotFoundException {
            Bitmap bitmapA;
            Intrinsics.checkNotNullParameter(str, "");
            if (z) {
                Drawable applicationIcon = this.b.a.getPackageManager().getApplicationIcon(this.b.a.getPackageName());
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "");
                bitmapA = com.appsamurai.storyly.util.share.b.a(DrawableKt.ColorUtils(applicationIcon, 125, 125, 4), 25);
            } else {
                bitmapA = null;
            }
            String strInsertImage = MediaStore.Images.Media.insertImage(this.b.a.getContentResolver(), com.appsamurai.storyly.util.share.b.a(this.a, bitmapA, 0.9f, 0.9f), Intrinsics.stringPlus("IMG_", Long.valueOf(System.currentTimeMillis())), (String) null);
            Intrinsics.checkNotNullExpressionValue(strInsertImage, "");
            Uri uri = Uri.parse(strInsertImage);
            Intent intent = new Intent("com.instagram.share.ADD_TO_STORY");
            intent.setFlags(1);
            intent.setDataAndType(uri, MimeTypes.IMAGE_JPEG);
            intent.putExtra("source_application", str);
            Activity activityA = h.a(this.b.a);
            if (activityA != null) {
                activityA.grantUriPermission("com.instagram.android", uri, 1);
            }
            if (activityA != null) {
                activityA.startActivity(intent);
            }
        }
    }

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
    }
}
