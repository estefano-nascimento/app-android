package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class TitleTextOptions extends TextOptions implements Cloneable {
    TitleTextOptions() {
    }

    @Override // com.qualtrics.digital.TextOptions
    int getTextSize() {
        String str = this.Size;
        if (str == null) {
            return 17;
        }
        if (str.equals("large")) {
            return 21;
        }
        return !str.equals("small") ? 17 : 13;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TitleTextOptions m1249clone() {
        try {
            return (TitleTextOptions) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
