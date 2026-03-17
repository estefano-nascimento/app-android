package com.adobe.marketing.mobile.messaging;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes4.dex */
class MessagingPushUtils {
    private static final String SELF_TAG = "MessagingPushUtils";

    MessagingPushUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b A[PHI: r6 r7
      0x006b: PHI (r6v7 android.graphics.Bitmap) = (r6v12 android.graphics.Bitmap), (r6v10 android.graphics.Bitmap) binds: [B:29:0x0069, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r7v7 java.net.HttpURLConnection) = (r7v6 java.net.HttpURLConnection), (r7v10 java.net.HttpURLConnection) binds: [B:29:0x0069, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static android.graphics.Bitmap download(java.lang.String r12) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "IOException during closing Input stream while push notification image from url (%s). Exception: %s "
            java.lang.String r1 = "MessagingPushUtils"
            java.lang.String r2 = "Messaging"
            r3 = 1
            r4 = 0
            r5 = 2
            r6 = 0
            java.net.URL r7 = new java.net.URL     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L42
            r7.<init>(r12)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L42
            java.net.URLConnection r7 = r7.openConnection()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L42
            com.dynatrace.android.callback.Callback.openConnection(r7)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L42
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L42
            java.io.InputStream r8 = com.dynatrace.android.callback.Callback.getInputStream(r7)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeStream(r8)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L6f
            if (r8 == 0) goto L34
            r8.close()     // Catch: java.io.IOException -> L26
            goto L34
        L26:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r4] = r12
            r5[r3] = r8
            com.adobe.marketing.mobile.services.Log.warning(r2, r1, r0, r5)
        L34:
            if (r7 == 0) goto L6e
            goto L6b
        L37:
            r9 = move-exception
            goto L46
        L39:
            r8 = move-exception
            goto L73
        L3b:
            r9 = move-exception
            r8 = r6
            goto L46
        L3e:
            r7 = move-exception
            r8 = r7
            r7 = r6
            goto L73
        L42:
            r7 = move-exception
            r9 = r7
            r7 = r6
            r8 = r7
        L46:
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L6f
            r10[r4] = r12     // Catch: java.lang.Throwable -> L6f
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L6f
            r10[r3] = r9     // Catch: java.lang.Throwable -> L6f
            java.lang.String r9 = "Failed to download push notification image from url (%s). Exception: %s"
            com.adobe.marketing.mobile.services.Log.warning(r2, r1, r9, r10)     // Catch: java.lang.Throwable -> L6f
            if (r8 == 0) goto L69
            r8.close()     // Catch: java.io.IOException -> L5b
            goto L69
        L5b:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r4] = r12
            r5[r3] = r8
            com.adobe.marketing.mobile.services.Log.warning(r2, r1, r0, r5)
        L69:
            if (r7 == 0) goto L6e
        L6b:
            r7.disconnect()
        L6e:
            return r6
        L6f:
            r6 = move-exception
            r11 = r8
            r8 = r6
            r6 = r11
        L73:
            if (r6 == 0) goto L87
            r6.close()     // Catch: java.io.IOException -> L79
            goto L87
        L79:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r4] = r12
            r5[r3] = r6
            com.adobe.marketing.mobile.services.Log.warning(r2, r1, r0, r5)
        L87:
            if (r7 == 0) goto L8c
            r7.disconnect()
        L8c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingPushUtils.download(java.lang.String):android.graphics.Bitmap");
    }

    static int getDefaultAppIcon(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).icon;
        } catch (PackageManager.NameNotFoundException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Package manager NameNotFoundException while reading default application icon. Exception: %s", e.getMessage());
            return -1;
        }
    }

    static Uri getSoundUriForResourceName(String str, Context context) {
        StringBuilder sb = new StringBuilder("android.resource://");
        sb.append(context.getPackageName());
        sb.append("/raw/");
        sb.append(str);
        return Uri.parse(sb.toString());
    }

    static int getSmallIconWithResourceName(String str, Context context) {
        if (StringUtils.isNullOrEmpty(str)) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }

    static Uri getCachedRichMediaFileUri(CacheResult cacheResult) {
        if (cacheResult == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to get cached rich media file Uri. Cache result is null.", new Object[0]);
            return null;
        }
        Map<String, String> metadata = cacheResult.getMetadata();
        if (metadata == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to find metadata in cached rich media cache result.", new Object[0]);
            return null;
        }
        String str = metadata.get("pathToFile");
        if (str == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to find path to file in cached rich media cache result.", new Object[0]);
            return null;
        }
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to get application context. Can't create Uri for cached rich media file.", new Object[0]);
            return null;
        }
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        sb.append(applicationContext.getPackageName());
        sb.append(".messagingfileprovider");
        return MessagingFileProvider.getUriForFile(applicationContext, sb.toString(), file);
    }

    static boolean isGifContent(String str) {
        return str.endsWith(".gif");
    }

    static CompletableFuture<CacheResult> downloadAndCacheAsset(Executor executor, final String str, final int i) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.adobe.marketing.mobile.messaging.MessagingPushUtils$$ExternalSyntheticLambda2
            @Override // java.util.function.Supplier
            public final Object get() {
                return MessagingPushUtils.lambda$downloadAndCacheAsset$1(str, i);
            }
        }, executor);
    }

    static /* synthetic */ CacheResult lambda$downloadAndCacheAsset$1(String str, int i) {
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new MessageAssetDownloader().downloadAsset(str, new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.MessagingPushUtils$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                MessagingPushUtils.lambda$downloadAndCacheAsset$0(atomicReference, countDownLatch, (CacheResult) obj);
            }
        });
        try {
            countDownLatch.await(i, TimeUnit.MILLISECONDS);
            return (CacheResult) atomicReference.get();
        } catch (InterruptedException unused) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAndCacheAsset - Interrupted while waiting for asset to be downloaded and cached.", new Object[0]);
            return null;
        }
    }

    static /* synthetic */ void lambda$downloadAndCacheAsset$0(AtomicReference atomicReference, CountDownLatch countDownLatch, CacheResult cacheResult) {
        atomicReference.set(cacheResult);
        countDownLatch.countDown();
    }
}
