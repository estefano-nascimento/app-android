package io.flutter.plugins.camera.features.autofocus;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes10.dex */
public enum FocusMode {
    auto(TtmlNode.TEXT_EMPHASIS_AUTO),
    locked("locked");

    private final String strValue;

    FocusMode(String str) {
        this.strValue = str;
    }

    public static FocusMode getValueForString(String str) {
        for (FocusMode focusMode : values()) {
            if (focusMode.strValue.equals(str)) {
                return focusMode;
            }
        }
        return null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.strValue;
    }
}
