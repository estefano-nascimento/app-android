package com.adobe.marketing.mobile.aepcomposeui.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/utils/UIUtils;", "", "<init>", "()V", "", "url", "Lkotlin/Function1;", "Lkotlin/Result;", "Landroid/graphics/Bitmap;", "", "completion", "downloadImage", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "DOWNLOAD_TIMEOUT_SECS", "I", "SELF_TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UIUtils {
    private static final int DOWNLOAD_TIMEOUT_SECS = 10;
    public static final UIUtils INSTANCE = new UIUtils();
    private static final String SELF_TAG = "UIUtils";

    private UIUtils() {
    }

    public final void downloadImage(final String url, final Function1<? super Result<Bitmap>, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "");
        if (!UrlUtils.isValidUrl(url)) {
            Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, "Failed to download image, the URL is null, empty or invalid.", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            completion.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Exception("Failed to download image, the URL is null or empty.")))));
        } else {
            ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(url, HttpMethod.GET, null, null, 10, 10), new NetworkCallback() { // from class: com.adobe.marketing.mobile.aepcomposeui.utils.UIUtils$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    UIUtils.downloadImage$lambda$1(url, completion, httpConnecting);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadImage$lambda$1(String str, Function1 function1, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(function1, "");
        try {
            if (httpConnecting == null) {
                StringBuilder sb = new StringBuilder("Failed to download image from url (");
                sb.append(str);
                sb.append("), received a null connection.");
                Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
                Result.Companion companion = Result.INSTANCE;
                StringBuilder sb2 = new StringBuilder("Failed to download image from url (");
                sb2.append(str);
                sb2.append("), received a null connection.");
                function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Exception(sb2.toString())))));
                return;
            }
            try {
                if (httpConnecting.getResponseCode() == 200) {
                    InputStream inputStream = httpConnecting.getInputStream();
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                        if (bitmapDecodeStream == null) {
                            StringBuilder sb3 = new StringBuilder("Failed to download image from url (");
                            sb3.append(str);
                            sb3.append("), decode image from input stream failed.");
                            Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, sb3.toString(), new Object[0]);
                            Result.Companion companion2 = Result.INSTANCE;
                            StringBuilder sb4 = new StringBuilder("Failed to download image from url (");
                            sb4.append(str);
                            sb4.append("), decode image from input stream failed.");
                            function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Exception(sb4.toString())))));
                        } else {
                            Result.Companion companion3 = Result.INSTANCE;
                            function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(bitmapDecodeStream)));
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, null);
                    } finally {
                    }
                } else {
                    StringBuilder sb5 = new StringBuilder("Failed to download image from url (");
                    sb5.append(str);
                    sb5.append("). Response code was: ");
                    sb5.append(httpConnecting.getResponseCode());
                    sb5.append('.');
                    Log.debug(AepUIConstants.LOG_TAG, SELF_TAG, sb5.toString(), new Object[0]);
                    Result.Companion companion4 = Result.INSTANCE;
                    StringBuilder sb6 = new StringBuilder("Failed to download image from url (");
                    sb6.append(str);
                    sb6.append("). Response code was: ");
                    sb6.append(httpConnecting.getResponseCode());
                    sb6.append('.');
                    function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Exception(sb6.toString())))));
                }
            } catch (Exception e) {
                StringBuilder sb7 = new StringBuilder("Exception while processing image download: ");
                sb7.append(e.getLocalizedMessage());
                Log.warning(AepUIConstants.LOG_TAG, SELF_TAG, sb7.toString(), new Object[0]);
                Result.Companion companion5 = Result.INSTANCE;
                function1.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(e))));
            }
        } finally {
            httpConnecting.close();
        }
    }
}
