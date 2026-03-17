package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class DescriptionTextOptions extends TextOptions implements Cloneable {
    DescriptionTextOptions() {
    }

    @Override // com.qualtrics.digital.TextOptions
    int getTextSize() {
        String str = this.Size;
        if (str == null) {
            return 13;
        }
        if (str.equals("medium")) {
            return 15;
        }
        return !str.equals("large") ? 13 : 17;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DescriptionTextOptions m1239clone() {
        try {
            return (DescriptionTextOptions) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
