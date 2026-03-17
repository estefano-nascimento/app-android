package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class LottieCompositionMoshiParser {
    private static final JsonReader.Options IsEnabledMessage = JsonReader.Options.FlutterError("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    static JsonReader.Options FlutterError = JsonReader.Options.FlutterError("id", "layers", "w", "h", TtmlNode.TAG_P, "u");
    private static final JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError("list");
    private static final JsonReader.Options ColorUtilsCompanion = JsonReader.Options.FlutterError("cm", "tm", "dr");

    public static LottieComposition ColorUtils(JsonReader jsonReader) throws IOException {
        ArrayList arrayList;
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        float f3;
        float f4;
        float fIsEnabledMessageCompanion = Utils.IsEnabledMessageCompanion();
        LongSparseArray<Layer> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat<FontCharacter> sparseArrayCompat = new SparseArrayCompat<>();
        LottieComposition lottieComposition = new LottieComposition();
        jsonReader.ColorUtilsCompanion();
        float fWakelockPlusApi = 0.0f;
        int iToggleMessageCompanion = 0;
        int iToggleMessageCompanion2 = 0;
        float fWakelockPlusApi2 = 0.0f;
        float fWakelockPlusApi3 = 0.0f;
        while (jsonReader.IsEnabledMessageCompanion()) {
            float f5 = fWakelockPlusApi;
            switch (jsonReader.IsEnabledMessage(IsEnabledMessage)) {
                case 0:
                    iToggleMessageCompanion = jsonReader.ToggleMessageCompanion();
                    fWakelockPlusApi = f5;
                    break;
                case 1:
                    f4 = fWakelockPlusApi3;
                    iToggleMessageCompanion2 = jsonReader.ToggleMessageCompanion();
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi3 = f4;
                    break;
                case 2:
                    f4 = fWakelockPlusApi3;
                    fWakelockPlusApi2 = (float) jsonReader.WakelockPlusApi();
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi3 = f4;
                    break;
                case 3:
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi3 = ((float) jsonReader.WakelockPlusApi()) - 0.01f;
                    arrayList3 = arrayList3;
                    break;
                case 4:
                    f4 = fWakelockPlusApi3;
                    fWakelockPlusApi = (float) jsonReader.WakelockPlusApi();
                    fWakelockPlusApi3 = f4;
                    break;
                case 5:
                    arrayList = arrayList3;
                    i = iToggleMessageCompanion2;
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    i2 = iToggleMessageCompanion;
                    String[] strArrSplit = jsonReader.WakelockPlusApiCompanion().split("\\.");
                    if (!Utils.ColorUtilsCompanion(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]))) {
                        Logger.IsEnabledMessageCompanion("Lottie only supports bodymovin >= 4.4.0");
                        lottieComposition.WakelockPlusApiCompanionExternalSyntheticLambda0.add("Lottie only supports bodymovin >= 4.4.0");
                    }
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
                case 6:
                    arrayList = arrayList3;
                    i = iToggleMessageCompanion2;
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    i2 = iToggleMessageCompanion;
                    jsonReader.FlutterError();
                    int i5 = 0;
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        Layer layerIsEnabledMessage = LayerParser.IsEnabledMessage(jsonReader, lottieComposition);
                        if (layerIsEnabledMessage.getLayerType() == Layer.LayerType.IMAGE) {
                            i5++;
                        }
                        arrayList2.add(layerIsEnabledMessage);
                        longSparseArray.FlutterError(layerIsEnabledMessage.getId(), layerIsEnabledMessage);
                        if (i5 > 4) {
                            StringBuilder sb = new StringBuilder("You have ");
                            sb.append(i5);
                            sb.append(" images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                            Logger.IsEnabledMessageCompanion(sb.toString());
                        }
                    }
                    jsonReader.ColorUtils();
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
                case 7:
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    jsonReader.FlutterError();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        ArrayList arrayList4 = new ArrayList();
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        jsonReader.ColorUtilsCompanion();
                        String strWakelockPlusApiCompanion = null;
                        String strWakelockPlusApiCompanion2 = null;
                        String strWakelockPlusApiCompanion3 = null;
                        int iToggleMessageCompanion3 = 0;
                        int iToggleMessageCompanion4 = 0;
                        while (jsonReader.IsEnabledMessageCompanion()) {
                            int iIsEnabledMessage = jsonReader.IsEnabledMessage(FlutterError);
                            if (iIsEnabledMessage != 0) {
                                ArrayList arrayList5 = arrayList3;
                                if (iIsEnabledMessage != 1) {
                                    if (iIsEnabledMessage == 2) {
                                        iToggleMessageCompanion3 = jsonReader.ToggleMessageCompanion();
                                    } else if (iIsEnabledMessage == 3) {
                                        iToggleMessageCompanion4 = jsonReader.ToggleMessageCompanion();
                                    } else if (iIsEnabledMessage == 4) {
                                        strWakelockPlusApiCompanion2 = jsonReader.WakelockPlusApiCompanion();
                                    } else if (iIsEnabledMessage == 5) {
                                        strWakelockPlusApiCompanion3 = jsonReader.WakelockPlusApiCompanion();
                                    } else {
                                        jsonReader.WakelockPlusApiCompanioncodec2();
                                        jsonReader.WakelockPlusApiCodec();
                                        i3 = iToggleMessageCompanion;
                                        i4 = iToggleMessageCompanion2;
                                    }
                                    arrayList3 = arrayList5;
                                } else {
                                    jsonReader.FlutterError();
                                    while (jsonReader.IsEnabledMessageCompanion()) {
                                        Layer layerIsEnabledMessage2 = LayerParser.IsEnabledMessage(jsonReader, lottieComposition);
                                        longSparseArray2.FlutterError(layerIsEnabledMessage2.getId(), layerIsEnabledMessage2);
                                        arrayList4.add(layerIsEnabledMessage2);
                                        iToggleMessageCompanion = iToggleMessageCompanion;
                                        iToggleMessageCompanion2 = iToggleMessageCompanion2;
                                    }
                                    i3 = iToggleMessageCompanion;
                                    i4 = iToggleMessageCompanion2;
                                    jsonReader.ColorUtils();
                                }
                                iToggleMessageCompanion = i3;
                                arrayList3 = arrayList5;
                                iToggleMessageCompanion2 = i4;
                            } else {
                                strWakelockPlusApiCompanion = jsonReader.WakelockPlusApiCompanion();
                            }
                        }
                        ArrayList arrayList6 = arrayList3;
                        int i6 = iToggleMessageCompanion;
                        int i7 = iToggleMessageCompanion2;
                        jsonReader.IsEnabledMessage();
                        if (strWakelockPlusApiCompanion2 != null) {
                            LottieImageAsset lottieImageAsset = new LottieImageAsset(iToggleMessageCompanion3, iToggleMessageCompanion4, strWakelockPlusApiCompanion, strWakelockPlusApiCompanion2, strWakelockPlusApiCompanion3);
                            map2.put(lottieImageAsset.IsEnabledMessageCompanion, lottieImageAsset);
                        } else {
                            map.put(strWakelockPlusApiCompanion, arrayList4);
                        }
                        iToggleMessageCompanion = i6;
                        arrayList3 = arrayList6;
                        iToggleMessageCompanion2 = i7;
                    }
                    arrayList = arrayList3;
                    i2 = iToggleMessageCompanion;
                    i = iToggleMessageCompanion2;
                    jsonReader.ColorUtils();
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
                case 8:
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    jsonReader.ColorUtilsCompanion();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        if (jsonReader.IsEnabledMessage(IsEnabledMessageCompanion) == 0) {
                            jsonReader.FlutterError();
                            while (jsonReader.IsEnabledMessageCompanion()) {
                                Font fontColorUtilsCompanion = FontParser.ColorUtilsCompanion(jsonReader);
                                map3.put(fontColorUtilsCompanion.getName(), fontColorUtilsCompanion);
                            }
                            jsonReader.ColorUtils();
                        } else {
                            jsonReader.WakelockPlusApiCompanioncodec2();
                            jsonReader.WakelockPlusApiCodec();
                        }
                    }
                    jsonReader.IsEnabledMessage();
                    arrayList = arrayList3;
                    i2 = iToggleMessageCompanion;
                    i = iToggleMessageCompanion2;
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
                case 9:
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    jsonReader.FlutterError();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        FontCharacter fontCharacterColorUtils = FontCharacterParser.ColorUtils(jsonReader, lottieComposition);
                        sparseArrayCompat.ColorUtilsCompanion(fontCharacterColorUtils.hashCode(), fontCharacterColorUtils);
                    }
                    jsonReader.ColorUtils();
                    arrayList = arrayList3;
                    i2 = iToggleMessageCompanion;
                    i = iToggleMessageCompanion2;
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
                case 10:
                    jsonReader.FlutterError();
                    while (jsonReader.IsEnabledMessageCompanion()) {
                        jsonReader.ColorUtilsCompanion();
                        String strWakelockPlusApiCompanion4 = null;
                        float fWakelockPlusApi4 = 0.0f;
                        float fWakelockPlusApi5 = 0.0f;
                        while (jsonReader.IsEnabledMessageCompanion()) {
                            int iIsEnabledMessage2 = jsonReader.IsEnabledMessage(ColorUtilsCompanion);
                            if (iIsEnabledMessage2 != 0) {
                                float f6 = fWakelockPlusApi3;
                                if (iIsEnabledMessage2 == 1) {
                                    f3 = fWakelockPlusApi2;
                                    fWakelockPlusApi4 = (float) jsonReader.WakelockPlusApi();
                                } else if (iIsEnabledMessage2 == 2) {
                                    f3 = fWakelockPlusApi2;
                                    fWakelockPlusApi5 = (float) jsonReader.WakelockPlusApi();
                                } else {
                                    jsonReader.WakelockPlusApiCompanioncodec2();
                                    jsonReader.WakelockPlusApiCodec();
                                    fWakelockPlusApi3 = f6;
                                }
                                fWakelockPlusApi3 = f6;
                                fWakelockPlusApi2 = f3;
                            } else {
                                strWakelockPlusApiCompanion4 = jsonReader.WakelockPlusApiCompanion();
                            }
                        }
                        jsonReader.IsEnabledMessage();
                        arrayList3.add(new Marker(strWakelockPlusApiCompanion4, fWakelockPlusApi4, fWakelockPlusApi5));
                        fWakelockPlusApi2 = fWakelockPlusApi2;
                        fWakelockPlusApi3 = fWakelockPlusApi3;
                    }
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    jsonReader.ColorUtils();
                    arrayList = arrayList3;
                    i2 = iToggleMessageCompanion;
                    i = iToggleMessageCompanion2;
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
                default:
                    arrayList = arrayList3;
                    i = iToggleMessageCompanion2;
                    f = fWakelockPlusApi2;
                    f2 = fWakelockPlusApi3;
                    i2 = iToggleMessageCompanion;
                    jsonReader.WakelockPlusApiCompanioncodec2();
                    jsonReader.WakelockPlusApiCodec();
                    iToggleMessageCompanion = i2;
                    fWakelockPlusApi = f5;
                    fWakelockPlusApi2 = f;
                    arrayList3 = arrayList;
                    fWakelockPlusApi3 = f2;
                    iToggleMessageCompanion2 = i;
                    break;
            }
        }
        lottieComposition.FlutterError = new Rect(0, 0, (int) (iToggleMessageCompanion * fIsEnabledMessageCompanion), (int) (iToggleMessageCompanion2 * fIsEnabledMessageCompanion));
        lottieComposition.WakelockPlusApiCompanioncodec2 = fWakelockPlusApi2;
        lottieComposition.ColorUtilsCompanion = fWakelockPlusApi3;
        lottieComposition.IsEnabledMessageCompanion = fWakelockPlusApi;
        lottieComposition.Messages_gKt = arrayList2;
        lottieComposition.WakelockPlusApiCompanion = longSparseArray;
        lottieComposition.ArtificialStackFrames = map;
        lottieComposition.ToggleMessageCompanion = map2;
        lottieComposition.ColorUtils = sparseArrayCompat;
        lottieComposition.IsEnabledMessage = map3;
        lottieComposition.ToggleMessage = arrayList3;
        return lottieComposition;
    }
}
