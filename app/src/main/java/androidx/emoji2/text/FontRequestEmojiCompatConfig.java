package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.os.TraceCompat;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes6.dex */
public class FontRequestEmojiCompatConfig extends EmojiCompat.Config {
    private static final FontProviderHelper WakelockPlusApiCompanionExternalSyntheticLambda0 = new FontProviderHelper();

    public static abstract class RetryPolicy {
        public abstract long ColorUtilsCompanion();
    }

    public static class ExponentialBackoffRetryPolicy extends RetryPolicy {
        private final long ColorUtilsCompanion;
        private long FlutterError;

        @Override // androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy
        public long ColorUtilsCompanion() {
            if (this.FlutterError == 0) {
                this.FlutterError = SystemClock.uptimeMillis();
                return 0L;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.FlutterError;
            if (jUptimeMillis > this.ColorUtilsCompanion) {
                return -1L;
            }
            return Math.min(Math.max(jUptimeMillis, 1000L), this.ColorUtilsCompanion - jUptimeMillis);
        }
    }

    public FontRequestEmojiCompatConfig(Context context, FontRequest fontRequest) {
        super(new FontRequestMetadataLoader(context, fontRequest, WakelockPlusApiCompanionExternalSyntheticLambda0));
    }

    public FontRequestEmojiCompatConfig ColorUtils(Executor executor) {
        ((FontRequestMetadataLoader) ColorUtilsCompanion()).IsEnabledMessageCompanion(executor);
        return this;
    }

    static class FontRequestMetadataLoader implements EmojiCompat.MetadataRepoLoader {
        private Executor ColorUtils;
        private final Object ColorUtilsCompanion = new Object();
        EmojiCompat.MetadataRepoLoaderCallback FlutterError;
        private final FontProviderHelper IsEnabledMessage;
        private final Context IsEnabledMessageCompanion;
        private final FontRequest Messages_gKt;
        private Runnable ToggleMessage;
        private ContentObserver ToggleMessageCompanion;
        private ThreadPoolExecutor WakelockPlusApi;
        private RetryPolicy WakelockPlusApiCodec;
        private Handler WakelockPlusApiCompanion;

        FontRequestMetadataLoader(Context context, FontRequest fontRequest, FontProviderHelper fontProviderHelper) {
            Preconditions.IsEnabledMessageCompanion(context, "Context cannot be null");
            Preconditions.IsEnabledMessageCompanion(fontRequest, "FontRequest cannot be null");
            this.IsEnabledMessageCompanion = context.getApplicationContext();
            this.Messages_gKt = fontRequest;
            this.IsEnabledMessage = fontProviderHelper;
        }

        public void IsEnabledMessageCompanion(Executor executor) {
            synchronized (this.ColorUtilsCompanion) {
                this.ColorUtils = executor;
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public void ColorUtilsCompanion(EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback) {
            Preconditions.IsEnabledMessageCompanion(metadataRepoLoaderCallback, "LoaderCallback cannot be null");
            synchronized (this.ColorUtilsCompanion) {
                this.FlutterError = metadataRepoLoaderCallback;
            }
            ColorUtils();
        }

        void ColorUtils() {
            synchronized (this.ColorUtilsCompanion) {
                if (this.FlutterError == null) {
                    return;
                }
                if (this.ColorUtils == null) {
                    ThreadPoolExecutor threadPoolExecutorFlutterError = ConcurrencyHelpers.FlutterError("emojiCompat");
                    this.WakelockPlusApi = threadPoolExecutorFlutterError;
                    this.ColorUtils = threadPoolExecutorFlutterError;
                }
                this.ColorUtils.execute(new Runnable() { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.ColorUtils.ColorUtilsCompanion();
                    }
                });
            }
        }

        private FontsContractCompat.FontInfo IsEnabledMessageCompanion() {
            try {
                FontsContractCompat.FontFamilyResult fontFamilyResultIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, this.Messages_gKt);
                if (fontFamilyResultIsEnabledMessage.ColorUtils() != 0) {
                    StringBuilder sb = new StringBuilder("fetchFonts failed (");
                    sb.append(fontFamilyResultIsEnabledMessage.ColorUtils());
                    sb.append(")");
                    throw new RuntimeException(sb.toString());
                }
                FontsContractCompat.FontInfo[] fontInfoArrIsEnabledMessage = fontFamilyResultIsEnabledMessage.IsEnabledMessage();
                if (fontInfoArrIsEnabledMessage == null || fontInfoArrIsEnabledMessage.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return fontInfoArrIsEnabledMessage[0];
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }

        private void IsEnabledMessageCompanion(Uri uri, long j) {
            synchronized (this.ColorUtilsCompanion) {
                Handler handlerColorUtils = this.WakelockPlusApiCompanion;
                if (handlerColorUtils == null) {
                    handlerColorUtils = ConcurrencyHelpers.ColorUtils();
                    this.WakelockPlusApiCompanion = handlerColorUtils;
                }
                if (this.ToggleMessageCompanion == null) {
                    ContentObserver contentObserver = new ContentObserver(handlerColorUtils) { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.1
                        @Override // android.database.ContentObserver
                        public void onChange(boolean z, Uri uri2) {
                            FontRequestMetadataLoader.this.ColorUtils();
                        }
                    };
                    this.ToggleMessageCompanion = contentObserver;
                    this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, uri, contentObserver);
                }
                if (this.ToggleMessage == null) {
                    this.ToggleMessage = new Runnable() { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.IsEnabledMessage.ColorUtils();
                        }
                    };
                }
                handlerColorUtils.postDelayed(this.ToggleMessage, j);
            }
        }

        private void IsEnabledMessage() {
            synchronized (this.ColorUtilsCompanion) {
                this.FlutterError = null;
                ContentObserver contentObserver = this.ToggleMessageCompanion;
                if (contentObserver != null) {
                    this.IsEnabledMessage.ColorUtils(this.IsEnabledMessageCompanion, contentObserver);
                    this.ToggleMessageCompanion = null;
                }
                Handler handler = this.WakelockPlusApiCompanion;
                if (handler != null) {
                    handler.removeCallbacks(this.ToggleMessage);
                }
                this.WakelockPlusApiCompanion = null;
                ThreadPoolExecutor threadPoolExecutor = this.WakelockPlusApi;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.ColorUtils = null;
                this.WakelockPlusApi = null;
            }
        }

        void ColorUtilsCompanion() {
            synchronized (this.ColorUtilsCompanion) {
                if (this.FlutterError == null) {
                    return;
                }
                try {
                    FontsContractCompat.FontInfo fontInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                    int iColorUtils = fontInfoIsEnabledMessageCompanion.ColorUtils();
                    if (iColorUtils == 2) {
                        synchronized (this.ColorUtilsCompanion) {
                            RetryPolicy retryPolicy = this.WakelockPlusApiCodec;
                            if (retryPolicy != null) {
                                long jColorUtilsCompanion = retryPolicy.ColorUtilsCompanion();
                                if (jColorUtilsCompanion >= 0) {
                                    IsEnabledMessageCompanion(fontInfoIsEnabledMessageCompanion.ColorUtilsCompanion(), jColorUtilsCompanion);
                                    return;
                                }
                            }
                        }
                    }
                    if (iColorUtils != 0) {
                        StringBuilder sb = new StringBuilder("fetchFonts result is not OK. (");
                        sb.append(iColorUtils);
                        sb.append(")");
                        throw new RuntimeException(sb.toString());
                    }
                    try {
                        TraceCompat.IsEnabledMessage("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        Typeface typefaceIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, fontInfoIsEnabledMessageCompanion);
                        ByteBuffer byteBufferFlutterError = TypefaceCompatUtil.FlutterError(this.IsEnabledMessageCompanion, (CancellationSignal) null, fontInfoIsEnabledMessageCompanion.ColorUtilsCompanion());
                        if (byteBufferFlutterError == null || typefaceIsEnabledMessage == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        MetadataRepo metadataRepoColorUtilsCompanion = MetadataRepo.ColorUtilsCompanion(typefaceIsEnabledMessage, byteBufferFlutterError);
                        TraceCompat.FlutterError();
                        synchronized (this.ColorUtilsCompanion) {
                            EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback = this.FlutterError;
                            if (metadataRepoLoaderCallback != null) {
                                metadataRepoLoaderCallback.ColorUtilsCompanion(metadataRepoColorUtilsCompanion);
                            }
                        }
                        IsEnabledMessage();
                    } catch (Throwable th) {
                        TraceCompat.FlutterError();
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (this.ColorUtilsCompanion) {
                        EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback2 = this.FlutterError;
                        if (metadataRepoLoaderCallback2 != null) {
                            metadataRepoLoaderCallback2.ColorUtilsCompanion(th2);
                        }
                        IsEnabledMessage();
                    }
                }
            }
        }
    }

    public static class FontProviderHelper {
        public FontsContractCompat.FontFamilyResult IsEnabledMessage(Context context, FontRequest fontRequest) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.FlutterError(context, null, fontRequest);
        }

        public Typeface IsEnabledMessage(Context context, FontsContractCompat.FontInfo fontInfo) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.ColorUtilsCompanion(context, null, new FontsContractCompat.FontInfo[]{fontInfo});
        }

        public void IsEnabledMessage(Context context, Uri uri, ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void ColorUtils(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }
}
