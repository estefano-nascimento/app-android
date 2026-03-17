package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class KeyframeParser {
    private static final Interpolator FlutterError = new LinearInterpolator();
    static JsonReader.Options IsEnabledMessage = JsonReader.Options.FlutterError("t", "s", "e", "o", "i", "h", "to", "ti");
    private static SparseArrayCompat<WeakReference<Interpolator>> IsEnabledMessageCompanion;

    KeyframeParser() {
    }

    private static WeakReference<Interpolator> IsEnabledMessage(int i) {
        WeakReference<Interpolator> weakReferenceIsEnabledMessageCompanion;
        synchronized (KeyframeParser.class) {
            if (IsEnabledMessageCompanion == null) {
                IsEnabledMessageCompanion = new SparseArrayCompat<>();
            }
            weakReferenceIsEnabledMessageCompanion = IsEnabledMessageCompanion.IsEnabledMessageCompanion(i);
        }
        return weakReferenceIsEnabledMessageCompanion;
    }

    private static void ColorUtils(int i, WeakReference<Interpolator> weakReference) {
        synchronized (KeyframeParser.class) {
            IsEnabledMessageCompanion.ColorUtilsCompanion(i, weakReference);
        }
    }

    static <T> Keyframe<T> IsEnabledMessage(JsonReader jsonReader, LottieComposition lottieComposition, float f, ValueParser<T> valueParser, boolean z) throws IOException {
        if (z) {
            return FlutterError(lottieComposition, jsonReader, f, valueParser);
        }
        return new Keyframe<>(valueParser.ColorUtils(jsonReader, f));
    }

    private static <T> Keyframe<T> FlutterError(LottieComposition lottieComposition, JsonReader jsonReader, float f, ValueParser<T> valueParser) throws IOException {
        Interpolator interpolator;
        T t;
        jsonReader.ColorUtilsCompanion();
        float f2 = 0.0f;
        PointF pointFColorUtilsCompanion = null;
        PointF pointFColorUtilsCompanion2 = null;
        T tColorUtils = null;
        T t2 = null;
        PointF pointFColorUtilsCompanion3 = null;
        PointF pointFColorUtilsCompanion4 = null;
        while (true) {
            boolean z = false;
            float fWakelockPlusApi = f2;
            T tColorUtils2 = t2;
            while (jsonReader.IsEnabledMessageCompanion()) {
                switch (jsonReader.IsEnabledMessage(IsEnabledMessage)) {
                    case 0:
                        fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
                        break;
                    case 1:
                        tColorUtils2 = valueParser.ColorUtils(jsonReader, f);
                        break;
                    case 2:
                        tColorUtils = valueParser.ColorUtils(jsonReader, f);
                        break;
                    case 3:
                        pointFColorUtilsCompanion4 = JsonUtils.ColorUtilsCompanion(jsonReader, f);
                        break;
                    case 4:
                        pointFColorUtilsCompanion3 = JsonUtils.ColorUtilsCompanion(jsonReader, f);
                        break;
                    case 5:
                        z = true;
                        if (jsonReader.ToggleMessageCompanion() == 1) {
                        }
                        break;
                    case 6:
                        pointFColorUtilsCompanion2 = JsonUtils.ColorUtilsCompanion(jsonReader, f);
                        break;
                    case 7:
                        pointFColorUtilsCompanion = JsonUtils.ColorUtilsCompanion(jsonReader, f);
                        break;
                    default:
                        jsonReader.WakelockPlusApiCodec();
                        break;
                }
            }
            jsonReader.IsEnabledMessage();
            if (z) {
                interpolator = FlutterError;
                t = tColorUtils2;
            } else {
                if (pointFColorUtilsCompanion4 == null || pointFColorUtilsCompanion3 == null) {
                    interpolator = FlutterError;
                } else {
                    float f3 = -f;
                    pointFColorUtilsCompanion4.x = MiscUtils.IsEnabledMessage(pointFColorUtilsCompanion4.x, f3, f);
                    pointFColorUtilsCompanion4.y = MiscUtils.IsEnabledMessage(pointFColorUtilsCompanion4.y, -100.0f, 100.0f);
                    pointFColorUtilsCompanion3.x = MiscUtils.IsEnabledMessage(pointFColorUtilsCompanion3.x, f3, f);
                    pointFColorUtilsCompanion3.y = MiscUtils.IsEnabledMessage(pointFColorUtilsCompanion3.y, -100.0f, 100.0f);
                    int iIsEnabledMessageCompanion = Utils.IsEnabledMessageCompanion(pointFColorUtilsCompanion4.x, pointFColorUtilsCompanion4.y, pointFColorUtilsCompanion3.x, pointFColorUtilsCompanion3.y);
                    WeakReference<Interpolator> weakReferenceIsEnabledMessage = IsEnabledMessage(iIsEnabledMessageCompanion);
                    Interpolator interpolatorFlutterError = weakReferenceIsEnabledMessage != null ? weakReferenceIsEnabledMessage.get() : null;
                    if (weakReferenceIsEnabledMessage == null || interpolatorFlutterError == null) {
                        interpolatorFlutterError = PathInterpolatorCompat.FlutterError(pointFColorUtilsCompanion4.x / f, pointFColorUtilsCompanion4.y / f, pointFColorUtilsCompanion3.x / f, pointFColorUtilsCompanion3.y / f);
                        try {
                            ColorUtils(iIsEnabledMessageCompanion, new WeakReference(interpolatorFlutterError));
                        } catch (ArrayIndexOutOfBoundsException unused) {
                        }
                    }
                    interpolator = interpolatorFlutterError;
                }
                t = tColorUtils;
            }
            Keyframe<T> keyframe = new Keyframe<>(lottieComposition, tColorUtils2, t, interpolator, fWakelockPlusApi, null);
            keyframe.WakelockPlusApiCompanion = pointFColorUtilsCompanion2;
            keyframe.ToggleMessageCompanion = pointFColorUtilsCompanion;
            return keyframe;
            t2 = tColorUtils2;
            f2 = fWakelockPlusApi;
        }
    }
}
