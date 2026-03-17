package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class LayerParser {
    private static final JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_TITLE, "w", "h", "ip", "op", "tm", "cl", "hd");
    private static final JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("d", "a");
    private static final JsonReader.Options ColorUtils = JsonReader.Options.FlutterError("nm");

    private LayerParser() {
    }

    public static Layer IsEnabledMessage(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        float f;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.ColorUtilsCompanion();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        String strWakelockPlusApiCompanion = "UNSET";
        Layer.MatteType matteType2 = matteType;
        float fWakelockPlusApi = 1.0f;
        String strWakelockPlusApiCompanion2 = null;
        AnimatableTransform animatableTransformColorUtilsCompanion = null;
        AnimatableTextFrame animatableTextFrameIsEnabledMessage = null;
        AnimatableTextProperties animatableTextPropertiesFlutterError = null;
        AnimatableFloatValue animatableFloatValueFlutterError = null;
        long jToggleMessageCompanion = 0;
        int iToggleMessageCompanion = 0;
        int iToggleMessageCompanion2 = 0;
        int color = 0;
        int iToggleMessageCompanion3 = 0;
        int iToggleMessageCompanion4 = 0;
        boolean zToggleMessage = false;
        float fWakelockPlusApi2 = 0.0f;
        float fWakelockPlusApi3 = 0.0f;
        float fWakelockPlusApi4 = 0.0f;
        long jToggleMessageCompanion2 = -1;
        String strWakelockPlusApiCompanion3 = null;
        Layer.LayerType layerType = null;
        while (jsonReader.IsEnabledMessageCompanion()) {
            switch (jsonReader.IsEnabledMessage(ColorUtilsCompanion)) {
                case 0:
                    strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 1:
                    jToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
                    break;
                case 2:
                    strWakelockPlusApiCompanion2 = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 3:
                    int iToggleMessageCompanion5 = jsonReader.ToggleMessageCompanion();
                    if (iToggleMessageCompanion5 < Layer.LayerType.UNKNOWN.ordinal()) {
                        layerType = Layer.LayerType.values()[iToggleMessageCompanion5];
                    } else {
                        layerType = Layer.LayerType.UNKNOWN;
                    }
                    break;
                case 4:
                    jToggleMessageCompanion2 = jsonReader.ToggleMessageCompanion();
                    break;
                case 5:
                    iToggleMessageCompanion = (int) (jsonReader.ToggleMessageCompanion() * Utils.IsEnabledMessageCompanion());
                    break;
                case 6:
                    iToggleMessageCompanion2 = (int) (jsonReader.ToggleMessageCompanion() * Utils.IsEnabledMessageCompanion());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.WakelockPlusApiCompanion());
                    break;
                case 8:
                    animatableTransformColorUtilsCompanion = AnimatableTransformParser.ColorUtilsCompanion(jsonReader, lottieComposition);
                    break;
                case 9:
                    matteType2 = Layer.MatteType.values()[jsonReader.ToggleMessageCompanion()];
                    lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda1++;
                    break;
                case 10:
                    jsonReader.FlutterError();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        arrayList3.add(MaskParser.ColorUtils(jsonReader, lottieComposition));
                    }
                    lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda1 += arrayList3.size();
                    jsonReader.ColorUtils();
                    break;
                case 11:
                    jsonReader.FlutterError();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        ContentModel contentModelColorUtilsCompanion = ContentModelParser.ColorUtilsCompanion(jsonReader, lottieComposition);
                        if (contentModelColorUtilsCompanion != null) {
                            arrayList4.add(contentModelColorUtilsCompanion);
                        }
                    }
                    jsonReader.ColorUtils();
                    break;
                case 12:
                    jsonReader.ColorUtilsCompanion();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
                        if (iIsEnabledMessage == 0) {
                            animatableTextFrameIsEnabledMessage = AnimatableValueParser.IsEnabledMessage(jsonReader, lottieComposition);
                        } else if (iIsEnabledMessage == 1) {
                            jsonReader.FlutterError();
                            if (jsonReader.IsEnabledMessageCompanion()) {
                                animatableTextPropertiesFlutterError = AnimatableTextPropertiesParser.FlutterError(jsonReader, lottieComposition);
                            }
                            while (jsonReader.IsEnabledMessageCompanion()) {
                                jsonReader.WakelockPlusApiCodec();
                            }
                            jsonReader.ColorUtils();
                        } else {
                            jsonReader.WakelockPlusApiCompanioncodec2();
                            jsonReader.WakelockPlusApiCodec();
                        }
                    }
                    jsonReader.IsEnabledMessage();
                    break;
                case 13:
                    jsonReader.FlutterError();
                    ArrayList arrayList5 = new ArrayList();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        jsonReader.ColorUtilsCompanion();
                        while (jsonReader.IsEnabledMessageCompanion()) {
                            if (jsonReader.IsEnabledMessage(ColorUtils) == 0) {
                                arrayList5.add(jsonReader.WakelockPlusApiCompanion());
                            } else {
                                jsonReader.WakelockPlusApiCompanioncodec2();
                                jsonReader.WakelockPlusApiCodec();
                            }
                        }
                        jsonReader.IsEnabledMessage();
                    }
                    jsonReader.ColorUtils();
                    StringBuilder sb = new StringBuilder("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ");
                    sb.append(arrayList5);
                    String string = sb.toString();
                    Logger.IsEnabledMessageCompanion(string);
                    lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda0.add(string);
                    break;
                case 14:
                    fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
                    break;
                case 15:
                    fWakelockPlusApi4 = (float) jsonReader.WakelockPlusApi();
                    break;
                case 16:
                    iToggleMessageCompanion3 = (int) (jsonReader.ToggleMessageCompanion() * Utils.IsEnabledMessageCompanion());
                    break;
                case 17:
                    iToggleMessageCompanion4 = (int) (jsonReader.ToggleMessageCompanion() * Utils.IsEnabledMessageCompanion());
                    break;
                case 18:
                    fWakelockPlusApi2 = (float) jsonReader.WakelockPlusApi();
                    break;
                case 19:
                    fWakelockPlusApi3 = (float) jsonReader.WakelockPlusApi();
                    break;
                case 20:
                    animatableFloatValueFlutterError = AnimatableValueParser.FlutterError(jsonReader, lottieComposition, false);
                    break;
                case 21:
                    strWakelockPlusApiCompanion3 = jsonReader.WakelockPlusApiCompanion();
                    break;
                case 22:
                    zToggleMessage = jsonReader.ToggleMessage();
                    break;
                default:
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                    break;
            }
        }
        jsonReader.IsEnabledMessage();
        float f2 = fWakelockPlusApi2 / fWakelockPlusApi;
        float f3 = fWakelockPlusApi3 / fWakelockPlusApi;
        ArrayList arrayList6 = new ArrayList();
        if (f2 > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f2)));
            f = 0.0f;
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            f = 0.0f;
        }
        if (f3 <= f) {
            f3 = lottieComposition.ColorUtilsCompanion;
        }
        arrayList2.add(new Keyframe(lottieComposition, fValueOf, fValueOf, null, f2, Float.valueOf(f3)));
        arrayList2.add(new Keyframe(lottieComposition, fValueOf2, fValueOf2, null, f3, Float.valueOf(Float.MAX_VALUE)));
        if (strWakelockPlusApiCompanion.endsWith(".ai") || "ai".equals(strWakelockPlusApiCompanion3)) {
            Logger.IsEnabledMessageCompanion("Convert your Illustrator layers to shape layers.");
            lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda0.add("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList4, lottieComposition, strWakelockPlusApiCompanion, jToggleMessageCompanion, layerType, jToggleMessageCompanion2, strWakelockPlusApiCompanion2, arrayList, animatableTransformColorUtilsCompanion, iToggleMessageCompanion, iToggleMessageCompanion2, color, fWakelockPlusApi, fWakelockPlusApi4, iToggleMessageCompanion3, iToggleMessageCompanion4, animatableTextFrameIsEnabledMessage, animatableTextPropertiesFlutterError, arrayList2, matteType2, animatableFloatValueFlutterError, zToggleMessage);
    }

    public static Layer IsEnabledMessage(LottieComposition lottieComposition) {
        Rect rect = lottieComposition.FlutterError;
        return new Layer(Collections.emptyList(), lottieComposition, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false);
    }
}
