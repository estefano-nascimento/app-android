package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class PathKeyframeParser {
    private PathKeyframeParser() {
    }

    static PathKeyframe ColorUtils(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        return new PathKeyframe(lottieComposition, KeyframeParser.IsEnabledMessage(jsonReader, lottieComposition, Utils.IsEnabledMessageCompanion(), PathParser.IsEnabledMessage, jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_OBJECT));
    }
}
