package io.flutter.plugins.camera.features.flash;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes10.dex */
public enum FlashMode {
    off("off"),
    auto(TtmlNode.TEXT_EMPHASIS_AUTO),
    always("always"),
    torch("torch");

    private final String strValue;

    FlashMode(String str) {
        this.strValue = str;
    }

    public static FlashMode getValueForString(String str) {
        for (FlashMode flashMode : values()) {
            if (flashMode.strValue.equals(str)) {
                return flashMode;
            }
        }
        return null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.strValue;
    }
}
