package androidx.camera.core;

import androidx.camera.core.ImageReaderFormatRecommender;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_ImageReaderFormatRecommender_FormatCombo extends ImageReaderFormatRecommender.FormatCombo {
    private final int ColorUtilsCompanion;
    private final int IsEnabledMessage;

    public final String toString() {
        StringBuilder sb = new StringBuilder("FormatCombo{imageCaptureFormat=");
        sb.append(this.IsEnabledMessage);
        sb.append(", imageAnalysisFormat=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageReaderFormatRecommender.FormatCombo)) {
            return false;
        }
        ImageReaderFormatRecommender.FormatCombo formatCombo = (ImageReaderFormatRecommender.FormatCombo) obj;
        return this.IsEnabledMessage == formatCombo.ColorUtils() && this.ColorUtilsCompanion == formatCombo.ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.ImageReaderFormatRecommender.FormatCombo
    final int ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.camera.core.ImageReaderFormatRecommender.FormatCombo
    final int ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final int hashCode() {
        return ((this.IsEnabledMessage ^ 1000003) * 1000003) ^ this.ColorUtilsCompanion;
    }
}
