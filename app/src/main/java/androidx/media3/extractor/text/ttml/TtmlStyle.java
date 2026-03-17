package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
final class TtmlStyle {
    String ColorUtils;
    float FlutterError;
    Layout.Alignment ICustomTabsCallbackDefault;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    boolean Messages_gKt;
    boolean ToggleMessage;
    String ToggleMessageCompanion;
    Layout.Alignment WakelockPlusApiCodec;
    TextEmphasis _CREATION;
    int WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
    int _BOUNDARY = -1;
    int ColorUtilsCompanion = -1;
    int WakelockPlusApi = -1;
    int WakelockPlusApiCompanion = -1;
    int WakelockPlusApiCompanioncodec2 = -1;
    int ArtificialStackFrames = -1;
    int ICustomTabsCallback = -1;
    float WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.MAX_VALUE;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RubyType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    final TtmlStyle ColorUtilsCompanion(TtmlStyle ttmlStyle) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ttmlStyle != null) {
            if (!this.ToggleMessage && ttmlStyle.ToggleMessage) {
                this.IsEnabledMessage = ttmlStyle.IsEnabledMessage;
                this.ToggleMessage = true;
            }
            if (this.ColorUtilsCompanion == -1) {
                this.ColorUtilsCompanion = ttmlStyle.ColorUtilsCompanion;
            }
            if (this.WakelockPlusApi == -1) {
                this.WakelockPlusApi = ttmlStyle.WakelockPlusApi;
            }
            if (this.ColorUtils == null && (str = ttmlStyle.ColorUtils) != null) {
                this.ColorUtils = str;
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == -1) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = ttmlStyle.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if (this._BOUNDARY == -1) {
                this._BOUNDARY = ttmlStyle._BOUNDARY;
            }
            if (this.ArtificialStackFrames == -1) {
                this.ArtificialStackFrames = ttmlStyle.ArtificialStackFrames;
            }
            if (this.ICustomTabsCallbackDefault == null && (alignment2 = ttmlStyle.ICustomTabsCallbackDefault) != null) {
                this.ICustomTabsCallbackDefault = alignment2;
            }
            if (this.WakelockPlusApiCodec == null && (alignment = ttmlStyle.WakelockPlusApiCodec) != null) {
                this.WakelockPlusApiCodec = alignment;
            }
            if (this.ICustomTabsCallback == -1) {
                this.ICustomTabsCallback = ttmlStyle.ICustomTabsCallback;
            }
            if (this.WakelockPlusApiCompanion == -1) {
                this.WakelockPlusApiCompanion = ttmlStyle.WakelockPlusApiCompanion;
                this.FlutterError = ttmlStyle.FlutterError;
            }
            if (this._CREATION == null) {
                this._CREATION = ttmlStyle._CREATION;
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == Float.MAX_VALUE) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ttmlStyle.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            if (!this.Messages_gKt && ttmlStyle.Messages_gKt) {
                this.IsEnabledMessageCompanion = ttmlStyle.IsEnabledMessageCompanion;
                this.Messages_gKt = true;
            }
            if (this.WakelockPlusApiCompanioncodec2 == -1 && (i = ttmlStyle.WakelockPlusApiCompanioncodec2) != -1) {
                this.WakelockPlusApiCompanioncodec2 = i;
            }
        }
        return this;
    }

    public final int IsEnabledMessage() {
        int i = this.ColorUtilsCompanion;
        if (i == -1 && this.WakelockPlusApi == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.WakelockPlusApi == 1 ? 2 : 0);
    }
}
