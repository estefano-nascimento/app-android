package io.flutter.plugins.camera.features.exposurelock;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes10.dex */
public enum ExposureMode {
    auto(TtmlNode.TEXT_EMPHASIS_AUTO),
    locked("locked");

    private final String strValue;

    ExposureMode(String str) {
        this.strValue = str;
    }

    public static ExposureMode getValueForString(String str) {
        for (ExposureMode exposureMode : values()) {
            if (exposureMode.strValue.equals(str)) {
                return exposureMode;
            }
        }
        return null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.strValue;
    }
}
