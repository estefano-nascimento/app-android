package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class GaplessInfoHolder {
    private static final Pattern ColorUtilsCompanion = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int IsEnabledMessageCompanion = -1;
    public int IsEnabledMessage = -1;

    public final boolean ColorUtils(Metadata metadata) {
        for (int i = 0; i < metadata.entries.length; i++) {
            Metadata.Entry entry = metadata.entries[i];
            if (entry instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entry;
                if ("iTunSMPB".equals(commentFrame.description) && ColorUtils(commentFrame.text)) {
                    return true;
                }
            } else if (entry instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entry;
                if ("com.apple.iTunes".equals(internalFrame.domain) && "iTunSMPB".equals(internalFrame.description) && ColorUtils(internalFrame.text)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private boolean ColorUtils(String str) {
        Matcher matcher = ColorUtilsCompanion.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) Util.ColorUtilsCompanion(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) Util.ColorUtilsCompanion(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
