package com.adobe.marketing.mobile.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.adobe.marketing.mobile.aepcomposeui.utils.UIUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J<\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardImageManager;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "imageBitmap", "", "imageName", "cacheName", "", "cacheImage", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)Z", "imageUrl", "Lkotlin/Function1;", "Lkotlin/Result;", "", "completion", "downloadAndCacheImageBitmap", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getContentCardImageBitmap$messaging_phoneRelease", "getImageBitmapFromCache", "isImageCached", "(Ljava/lang/String;Ljava/lang/String;)Z", "SELF_TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardImageManager {
    public static final int $stable = 0;
    public static final ContentCardImageManager INSTANCE = new ContentCardImageManager();
    private static final String SELF_TAG = "ContentCardManager";

    private ContentCardImageManager() {
    }

    public static /* synthetic */ void getContentCardImageBitmap$messaging_phoneRelease$default(ContentCardImageManager contentCardImageManager, String str, String str2, Function1 function1, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str2 = "contentCardImages";
        }
        contentCardImageManager.getContentCardImageBitmap$messaging_phoneRelease(str, str2, function1);
    }

    public final void getContentCardImageBitmap$messaging_phoneRelease(String imageUrl, String cacheName, Function1<? super Result<Bitmap>, Unit> completion) throws IOException {
        Intrinsics.checkNotNullParameter(imageUrl, "");
        Intrinsics.checkNotNullParameter(completion, "");
        if (cacheName == null) {
            cacheName = "contentCardImages";
        }
        if (isImageCached(imageUrl, cacheName)) {
            getImageBitmapFromCache(imageUrl, cacheName, completion);
        } else {
            downloadAndCacheImageBitmap(imageUrl, cacheName, completion);
        }
    }

    private final boolean isImageCached(String imageUrl, String cacheName) {
        CacheService cacheService = ServiceProvider.getInstance().getCacheService();
        return (cacheService != null ? cacheService.get(cacheName, imageUrl) : null) != null;
    }

    private final void getImageBitmapFromCache(String imageUrl, String cacheName, Function1<? super Result<Bitmap>, Unit> completion) throws IOException {
        CacheService cacheService = ServiceProvider.getInstance().getCacheService();
        CacheResult cacheResult = cacheService != null ? cacheService.get(cacheName, imageUrl) : null;
        InputStream data = cacheResult != null ? cacheResult.getData() : null;
        if (data == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "getImageBitmapFromCache - Unable to read cached data as the inputStream is null", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            StringBuilder sb = new StringBuilder("Unable to read cached bitmap data as the inputStream is null for the url: ");
            sb.append(imageUrl);
            sb.append(", cacheName: ");
            sb.append(cacheName);
            completion.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Exception(sb.toString())))));
            return;
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(data);
        data.close();
        if (bitmapDecodeStream == null) {
            String str = SELF_TAG;
            StringBuilder sb2 = new StringBuilder("getImageBitmapFromCache - Unable to convert the cached file input stream into a bitmap for the url: ");
            sb2.append(imageUrl);
            sb2.append('.');
            Log.warning(MessagingConstants.LOG_TAG, str, sb2.toString(), new Object[0]);
            Result.Companion companion2 = Result.INSTANCE;
            StringBuilder sb3 = new StringBuilder("Unable to convert the cached file input stream into a bitmap for the url: ");
            sb3.append(imageUrl);
            completion.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Exception(sb3.toString())))));
            return;
        }
        String str2 = SELF_TAG;
        StringBuilder sb4 = new StringBuilder("getImageBitmapFromCache - Image retrieved from cache for url: ");
        sb4.append(imageUrl);
        Log.trace(MessagingConstants.LOG_TAG, str2, sb4.toString(), new Object[0]);
        Result.Companion companion3 = Result.INSTANCE;
        completion.invoke(Result.m1871boximpl(Result.m1872constructorimpl(bitmapDecodeStream)));
    }

    private final void downloadAndCacheImageBitmap(final String imageUrl, final String cacheName, final Function1<? super Result<Bitmap>, Unit> completion) {
        UIUtils.INSTANCE.downloadImage(imageUrl, new Function1<Result<? extends Bitmap>, Unit>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardImageManager.downloadAndCacheImageBitmap.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Result<? extends Bitmap> result) {
                m507invoke(result.getValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m507invoke(Object obj) {
                Function1<Result<Bitmap>, Unit> function1 = completion;
                String str = imageUrl;
                String str2 = cacheName;
                if (Result.m1879isSuccessimpl(obj)) {
                    Bitmap bitmap = (Bitmap) obj;
                    Result.Companion companion = Result.INSTANCE;
                    function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(bitmap)));
                    if (!ContentCardImageManager.INSTANCE.cacheImage(bitmap, str, str2)) {
                        String str3 = ContentCardImageManager.SELF_TAG;
                        StringBuilder sb = new StringBuilder("downloadAndCacheImageBitmap - Image downloaded but failed to cache the image from url: ");
                        sb.append(str);
                        Log.warning(MessagingConstants.LOG_TAG, str3, sb.toString(), new Object[0]);
                    }
                }
                String str4 = imageUrl;
                Function1<Result<Bitmap>, Unit> function12 = completion;
                Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(obj);
                if (thM1875exceptionOrNullimpl != null) {
                    String str5 = ContentCardImageManager.SELF_TAG;
                    StringBuilder sb2 = new StringBuilder("downloadAndCacheImageBitmap - Unable to download image from url: ");
                    sb2.append(str4);
                    Log.warning(MessagingConstants.LOG_TAG, str5, sb2.toString(), new Object[0]);
                    Result.Companion companion2 = Result.INSTANCE;
                    function12.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(thM1875exceptionOrNullimpl))));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cacheImage(Bitmap imageBitmap, String imageName, String cacheName) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        try {
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
            CloseableKt.closeFinally(byteArrayOutputStream2, null);
            CacheEntry cacheEntry = new CacheEntry(byteArrayInputStream, CacheExpiry.after(604800000L), null);
            CacheService cacheService = ServiceProvider.getInstance().getCacheService();
            if (cacheService != null) {
                return cacheService.set(cacheName, imageName, cacheEntry);
            }
            return false;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream2, th);
                throw th2;
            }
        }
    }
}
