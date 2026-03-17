package androidx.emoji2.text;

import androidx.emoji2.text.flatbuffer.MetadataItem;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class TypefaceEmojiRasterizer {
    private static final ThreadLocal<MetadataItem> FlutterError = new ThreadLocal<>();
    volatile int ColorUtilsCompanion = 0;
    final MetadataRepo IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HasGlyph {
    }

    TypefaceEmojiRasterizer(MetadataRepo metadataRepo, int i) {
        this.IsEnabledMessage = metadataRepo;
        this.IsEnabledMessageCompanion = i;
    }

    final MetadataItem ColorUtilsCompanion() {
        ThreadLocal<MetadataItem> threadLocal = FlutterError;
        MetadataItem metadataItem = threadLocal.get();
        if (metadataItem == null) {
            metadataItem = new MetadataItem();
            threadLocal.set(metadataItem);
        }
        this.IsEnabledMessage.IsEnabledMessage.ColorUtils(metadataItem, this.IsEnabledMessageCompanion);
        return metadataItem;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(ColorUtilsCompanion().ColorUtils()));
        sb.append(", codepoints:");
        int iIsEnabledMessage = ColorUtilsCompanion().IsEnabledMessage();
        for (int i = 0; i < iIsEnabledMessage; i++) {
            sb.append(Integer.toHexString(ColorUtilsCompanion().ColorUtils(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
