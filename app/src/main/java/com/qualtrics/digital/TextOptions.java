package com.qualtrics.digital;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes10.dex */
abstract class TextOptions {
    String Alignment;
    boolean Bold;
    String Color;
    String Size;
    String Text;

    TextOptions() {
    }

    int getAlignment() {
        String str = this.Alignment;
        if (str.equals(TtmlNode.LEFT)) {
            return 2;
        }
        return !str.equals(TtmlNode.RIGHT) ? 4 : 3;
    }

    abstract int getTextSize();
}
