package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.core.os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class MetadataRepo {
    final char[] ColorUtils;
    final Typeface FlutterError;
    final MetadataList IsEnabledMessage;
    final Node IsEnabledMessageCompanion = new Node(1024);

    private MetadataRepo(Typeface typeface, MetadataList metadataList) {
        this.FlutterError = typeface;
        this.IsEnabledMessage = metadataList;
        this.ColorUtils = new char[metadataList.ColorUtilsCompanion() * 2];
        int iColorUtilsCompanion = metadataList.ColorUtilsCompanion();
        for (int i = 0; i < iColorUtilsCompanion; i++) {
            TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i);
            Character.toChars(typefaceEmojiRasterizer.ColorUtilsCompanion().ColorUtils(), this.ColorUtils, i * 2);
            Preconditions.IsEnabledMessageCompanion(typefaceEmojiRasterizer, "emoji metadata cannot be null");
            Preconditions.FlutterError(typefaceEmojiRasterizer.ColorUtilsCompanion().IsEnabledMessage() > 0, "invalid metadata codepoint length");
            this.IsEnabledMessageCompanion.ColorUtils(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.ColorUtilsCompanion().IsEnabledMessage() - 1);
        }
    }

    public static MetadataRepo ColorUtilsCompanion(Typeface typeface, ByteBuffer byteBuffer) throws IOException {
        try {
            TraceCompat.IsEnabledMessage("EmojiCompat.MetadataRepo.create");
            return new MetadataRepo(typeface, MetadataListReader.ColorUtils(byteBuffer));
        } finally {
            TraceCompat.FlutterError();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Node {
        TypefaceEmojiRasterizer ColorUtils;
        final SparseArray<Node> ColorUtilsCompanion;

        private Node() {
            this(1);
        }

        Node(int i) {
            this.ColorUtilsCompanion = new SparseArray<>(i);
        }

        final void ColorUtils(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i, int i2) {
            Node node = this;
            while (true) {
                int iColorUtils = typefaceEmojiRasterizer.ColorUtilsCompanion().ColorUtils(i);
                SparseArray<Node> sparseArray = node.ColorUtilsCompanion;
                Node node2 = sparseArray == null ? null : sparseArray.get(iColorUtils);
                if (node2 == null) {
                    node2 = new Node();
                    node.ColorUtilsCompanion.put(typefaceEmojiRasterizer.ColorUtilsCompanion().ColorUtils(i), node2);
                }
                node = node2;
                if (i2 <= i) {
                    node.ColorUtils = typefaceEmojiRasterizer;
                    return;
                }
                i++;
            }
        }
    }
}
