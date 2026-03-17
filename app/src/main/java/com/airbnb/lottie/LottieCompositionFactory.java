package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.parser.LottieCompositionMoshiParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.Okio;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LottieCompositionFactory {
    private static final Map<String, LottieTask<LottieComposition>> ColorUtils = new HashMap();

    private LottieCompositionFactory() {
    }

    public static LottieTask<LottieComposition> IsEnabledMessageCompanion(final Context context, final String str) {
        StringBuilder sb = new StringBuilder("url_");
        sb.append(str);
        return ColorUtils(sb.toString(), new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
                return NetworkFetcher.ColorUtilsCompanion(context, str);
            }
        });
    }

    public static LottieTask<LottieComposition> ColorUtilsCompanion(Context context, final String str) {
        final Context applicationContext = context.getApplicationContext();
        return ColorUtils(str, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.IsEnabledMessage(applicationContext, str);
            }
        });
    }

    public static LottieResult<LottieComposition> IsEnabledMessage(Context context, String str) {
        try {
            StringBuilder sb = new StringBuilder("asset_");
            sb.append(str);
            String string = sb.toString();
            if (str.endsWith(".zip")) {
                return FlutterError(new ZipInputStream(context.getAssets().open(str)), string);
            }
            return ColorUtils(context.getAssets().open(str), string);
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieTask<LottieComposition> ColorUtils(Context context, final int i) {
        final Context applicationContext = context.getApplicationContext();
        StringBuilder sb = new StringBuilder("rawRes_");
        sb.append(i);
        return ColorUtils(sb.toString(), new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.IsEnabledMessageCompanion(applicationContext, i);
            }
        });
    }

    public static LottieResult<LottieComposition> IsEnabledMessageCompanion(Context context, int i) {
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            StringBuilder sb = new StringBuilder("rawRes_");
            sb.append(i);
            return ColorUtils(inputStreamOpenRawResource, sb.toString());
        } catch (Resources.NotFoundException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieCompositionFactory$4, reason: invalid class name */
    static final class AnonymousClass4 implements Callable<LottieResult<LottieComposition>> {
        final /* synthetic */ String ColorUtilsCompanion;
        final /* synthetic */ InputStream FlutterError;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
            return LottieCompositionFactory.FlutterError(this.FlutterError, this.ColorUtilsCompanion);
        }
    }

    public static LottieResult<LottieComposition> FlutterError(InputStream inputStream, String str) {
        return ColorUtils(inputStream, str);
    }

    private static LottieResult<LottieComposition> ColorUtils(InputStream inputStream, String str) {
        try {
            return IsEnabledMessage(JsonReader.IsEnabledMessage(Okio.IsEnabledMessage(Okio.FlutterError(inputStream))), str, true);
        } finally {
            Utils.IsEnabledMessage(inputStream);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieCompositionFactory$5, reason: invalid class name */
    static final class AnonymousClass5 implements Callable<LottieResult<LottieComposition>> {
        final /* synthetic */ JSONObject ColorUtils;
        final /* synthetic */ String IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
            return LottieCompositionFactory.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion);
        }
    }

    @Deprecated
    public static LottieResult<LottieComposition> IsEnabledMessageCompanion(JSONObject jSONObject, String str) {
        return IsEnabledMessage(JsonReader.IsEnabledMessage(Okio.IsEnabledMessage(Okio.FlutterError(new ByteArrayInputStream(jSONObject.toString().getBytes())))), str, true);
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieCompositionFactory$6, reason: invalid class name */
    static final class AnonymousClass6 implements Callable<LottieResult<LottieComposition>> {
        final /* synthetic */ String ColorUtils;
        final /* synthetic */ String IsEnabledMessageCompanion;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
            return LottieCompositionFactory.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils);
        }
    }

    public static LottieResult<LottieComposition> IsEnabledMessageCompanion(String str, String str2) {
        return IsEnabledMessage(JsonReader.IsEnabledMessage(Okio.IsEnabledMessage(Okio.FlutterError(new ByteArrayInputStream(str.getBytes())))), str2, true);
    }

    public static LottieTask<LottieComposition> FlutterError(final JsonReader jsonReader, final String str) {
        return ColorUtils(str, new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.7
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
                return LottieCompositionFactory.ColorUtilsCompanion(jsonReader, str);
            }
        });
    }

    public static LottieResult<LottieComposition> ColorUtilsCompanion(JsonReader jsonReader, String str) {
        return IsEnabledMessage(jsonReader, str, true);
    }

    private static LottieResult<LottieComposition> IsEnabledMessage(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                LottieComposition lottieCompositionColorUtils = LottieCompositionMoshiParser.ColorUtils(jsonReader);
                LottieCompositionCache.getInstance().put(str, lottieCompositionColorUtils);
                LottieResult<LottieComposition> lottieResult = new LottieResult<>(lottieCompositionColorUtils);
                if (z) {
                    Utils.IsEnabledMessage(jsonReader);
                }
                return lottieResult;
            } catch (Exception e) {
                LottieResult<LottieComposition> lottieResult2 = new LottieResult<>(e);
                if (z) {
                    Utils.IsEnabledMessage(jsonReader);
                }
                return lottieResult2;
            }
        } catch (Throwable th) {
            if (z) {
                Utils.IsEnabledMessage(jsonReader);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieCompositionFactory$8, reason: invalid class name */
    static final class AnonymousClass8 implements Callable<LottieResult<LottieComposition>> {
        final /* synthetic */ ZipInputStream ColorUtils;
        final /* synthetic */ String IsEnabledMessage;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
            return LottieCompositionFactory.FlutterError(this.ColorUtils, this.IsEnabledMessage);
        }
    }

    public static LottieResult<LottieComposition> FlutterError(ZipInputStream zipInputStream, String str) {
        try {
            return IsEnabledMessageCompanion(zipInputStream, str);
        } finally {
            Utils.IsEnabledMessage(zipInputStream);
        }
    }

    private static LottieResult<LottieComposition> IsEnabledMessageCompanion(ZipInputStream zipInputStream, String str) {
        LottieImageAsset next;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieComposition = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (!nextEntry.getName().contains(".json")) {
                    if (name.contains(".png") || name.contains(".webp")) {
                        map.put(name.split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    } else {
                        zipInputStream.closeEntry();
                    }
                } else {
                    lottieComposition = IsEnabledMessage(JsonReader.IsEnabledMessage(Okio.IsEnabledMessage(Okio.FlutterError(zipInputStream))), null, false).IsEnabledMessageCompanion;
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieComposition == null) {
                return new LottieResult<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<LottieImageAsset> it = lottieComposition.ToggleMessageCompanion.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.ColorUtilsCompanion.equals(str2)) {
                        break;
                    }
                }
                if (next != null) {
                    next.ColorUtils = Utils.IsEnabledMessage((Bitmap) entry.getValue(), next.FlutterError, next.IsEnabledMessage);
                }
            }
            for (Map.Entry<String, LottieImageAsset> entry2 : lottieComposition.ToggleMessageCompanion.entrySet()) {
                if (entry2.getValue().ColorUtils == null) {
                    StringBuilder sb = new StringBuilder("There is no image for ");
                    sb.append(entry2.getValue().ColorUtilsCompanion);
                    return new LottieResult<>((Throwable) new IllegalStateException(sb.toString()));
                }
            }
            LottieCompositionCache.getInstance().put(str, lottieComposition);
            return new LottieResult<>(lottieComposition);
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    private static LottieTask<LottieComposition> ColorUtils(final String str, Callable<LottieResult<LottieComposition>> callable) {
        final LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (lottieComposition != null) {
            return new LottieTask<>(new Callable<LottieResult<LottieComposition>>() { // from class: com.airbnb.lottie.LottieCompositionFactory.9
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ LottieResult<LottieComposition> call() throws Exception {
                    return new LottieResult<>(lottieComposition);
                }
            });
        }
        if (str != null) {
            Map<String, LottieTask<LottieComposition>> map = ColorUtils;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        LottieTask<LottieComposition> lottieTask = new LottieTask<>(callable);
        lottieTask.ColorUtilsCompanion(new LottieListener<LottieComposition>() { // from class: com.airbnb.lottie.LottieCompositionFactory.10
            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(LottieComposition lottieComposition2) {
                LottieComposition lottieComposition3 = lottieComposition2;
                if (str != null) {
                    LottieCompositionCache.getInstance().put(str, lottieComposition3);
                }
                LottieCompositionFactory.ColorUtils.remove(str);
            }
        });
        lottieTask.ColorUtils(new LottieListener<Throwable>() { // from class: com.airbnb.lottie.LottieCompositionFactory.11
            @Override // com.airbnb.lottie.LottieListener
            public final /* synthetic */ void IsEnabledMessageCompanion(Throwable th) {
                LottieCompositionFactory.ColorUtils.remove(str);
            }
        });
        ColorUtils.put(str, lottieTask);
        return lottieTask;
    }
}
