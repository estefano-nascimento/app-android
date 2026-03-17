package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.appsamurai.storyly.util.ui.blur.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeDataParser implements ValueParser<ShapeData> {
    public static final ShapeDataParser IsEnabledMessage = new ShapeDataParser();
    private static final JsonReader.Options IsEnabledMessageCompanion = JsonReader.Options.FlutterError(c.c, "v", "i", "o");

    private ShapeDataParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ ShapeData ColorUtils(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.FlutterError();
        }
        jsonReader.ColorUtilsCompanion();
        List<PointF> listColorUtils = null;
        List<PointF> listColorUtils2 = null;
        List<PointF> listColorUtils3 = null;
        boolean zToggleMessage = false;
        while (jsonReader.IsEnabledMessageCompanion()) {
            int iIsEnabledMessage = jsonReader.IsEnabledMessage(IsEnabledMessageCompanion);
            if (iIsEnabledMessage == 0) {
                zToggleMessage = jsonReader.ToggleMessage();
            } else if (iIsEnabledMessage == 1) {
                listColorUtils = JsonUtils.ColorUtils(jsonReader, f);
            } else if (iIsEnabledMessage == 2) {
                listColorUtils2 = JsonUtils.ColorUtils(jsonReader, f);
            } else if (iIsEnabledMessage == 3) {
                listColorUtils3 = JsonUtils.ColorUtils(jsonReader, f);
            } else {
                jsonReader.WakelockPlusApiCompanioncodec2();
                jsonReader.WakelockPlusApiCodec();
            }
        }
        jsonReader.IsEnabledMessage();
        if (jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.END_ARRAY) {
            jsonReader.ColorUtils();
        }
        if (listColorUtils == null || listColorUtils2 == null || listColorUtils3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listColorUtils.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.emptyList());
        }
        int size = listColorUtils.size();
        PointF pointF = listColorUtils.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listColorUtils.get(i);
            int i2 = i - 1;
            arrayList.add(new CubicCurveData(MiscUtils.IsEnabledMessage(listColorUtils.get(i2), listColorUtils3.get(i2)), MiscUtils.IsEnabledMessage(pointF2, listColorUtils2.get(i)), pointF2));
        }
        if (zToggleMessage) {
            PointF pointF3 = listColorUtils.get(0);
            int i3 = size - 1;
            arrayList.add(new CubicCurveData(MiscUtils.IsEnabledMessage(listColorUtils.get(i3), listColorUtils3.get(i3)), MiscUtils.IsEnabledMessage(pointF3, listColorUtils2.get(0)), pointF3));
        }
        return new ShapeData(pointF, zToggleMessage, arrayList);
    }
}
