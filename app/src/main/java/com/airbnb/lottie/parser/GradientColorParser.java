package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class GradientColorParser implements ValueParser<GradientColor> {
    private int IsEnabledMessageCompanion;

    public GradientColorParser(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public final /* synthetic */ GradientColor ColorUtils(JsonReader jsonReader, float f) throws IOException {
        double dIsEnabledMessageCompanion;
        ArrayList arrayList = new ArrayList();
        boolean z = jsonReader.WakelockPlusApiCompanionExternalSyntheticLambda1() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.FlutterError();
        }
        while (jsonReader.IsEnabledMessageCompanion()) {
            arrayList.add(Float.valueOf((float) jsonReader.WakelockPlusApi()));
        }
        if (z) {
            jsonReader.ColorUtils();
        }
        if (this.IsEnabledMessageCompanion == -1) {
            this.IsEnabledMessageCompanion = arrayList.size() / 4;
        }
        int i = this.IsEnabledMessageCompanion;
        float[] fArr = new float[i];
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.IsEnabledMessageCompanion * 4; i4++) {
            int i5 = i4 / 4;
            double dFloatValue = ((Float) arrayList.get(i4)).floatValue();
            int i6 = i4 % 4;
            if (i6 == 0) {
                fArr[i5] = (float) dFloatValue;
            } else if (i6 == 1) {
                i2 = (int) (dFloatValue * 255.0d);
            } else if (i6 == 2) {
                i3 = (int) (dFloatValue * 255.0d);
            } else if (i6 == 3) {
                iArr[i5] = Color.argb(255, i2, i3, (int) (dFloatValue * 255.0d));
            }
        }
        GradientColor gradientColor = new GradientColor(fArr, iArr);
        int i7 = this.IsEnabledMessageCompanion * 4;
        if (arrayList.size() > i7) {
            int size = (arrayList.size() - i7) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i8 = 0;
            while (i7 < arrayList.size()) {
                if (i7 % 2 == 0) {
                    dArr[i8] = ((Float) arrayList.get(i7)).floatValue();
                } else {
                    dArr2[i8] = ((Float) arrayList.get(i7)).floatValue();
                    i8++;
                }
                i7++;
            }
            for (int i9 = 0; i9 < gradientColor.getSize(); i9++) {
                int i10 = gradientColor.getColors()[i9];
                double d = gradientColor.getPositions()[i9];
                int i11 = 1;
                while (true) {
                    if (i11 < size) {
                        int i12 = i11 - 1;
                        double d2 = dArr[i12];
                        double d3 = dArr[i11];
                        if (d3 >= d) {
                            dIsEnabledMessageCompanion = MiscUtils.IsEnabledMessageCompanion(dArr2[i12], dArr2[i11], (d - d2) / (d3 - d2));
                            break;
                        }
                        i11++;
                    } else {
                        dIsEnabledMessageCompanion = dArr2[size - 1];
                        break;
                    }
                }
                gradientColor.getColors()[i9] = Color.argb((int) (dIsEnabledMessageCompanion * 255.0d), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        return gradientColor;
    }
}
