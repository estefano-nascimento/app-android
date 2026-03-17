package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class EmojiProcessor {
    private final MetadataRepo ColorUtils;
    private final int[] ColorUtilsCompanion;
    private final boolean FlutterError;
    private final EmojiCompat.SpanFactory IsEnabledMessage;
    private EmojiCompat.GlyphChecker IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    interface EmojiProcessCallback<T> {
        boolean ColorUtils(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer);

        T ColorUtilsCompanion();
    }

    EmojiProcessor(MetadataRepo metadataRepo, EmojiCompat.SpanFactory spanFactory, EmojiCompat.GlyphChecker glyphChecker, boolean z, int[] iArr, Set<int[]> set) {
        this.IsEnabledMessage = spanFactory;
        this.ColorUtils = metadataRepo;
        this.IsEnabledMessageCompanion = glyphChecker;
        this.FlutterError = z;
        this.ColorUtilsCompanion = iArr;
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr2 : set) {
            String str = new String(iArr2, 0, iArr2.length);
            IsEnabledMessage(str, 0, str.length(), 1, true, new MarkExclusionCallback(str));
        }
    }

    final CharSequence ColorUtilsCompanion(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        EmojiSpan[] emojiSpanArr;
        boolean z2 = charSequence instanceof SpannableBuilder;
        if (z2) {
            ((SpannableBuilder) charSequence).ColorUtils();
        }
        try {
            UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable = (z2 || (charSequence instanceof Spannable)) ? new UnprecomputeTextOnModificationSpannable((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i + (-1), i2 + 1, EmojiSpan.class) > i2) ? null : new UnprecomputeTextOnModificationSpannable(charSequence);
            if (unprecomputeTextOnModificationSpannable != null && (emojiSpanArr = (EmojiSpan[]) unprecomputeTextOnModificationSpannable.getSpans(i, i2, EmojiSpan.class)) != null && emojiSpanArr.length > 0) {
                for (EmojiSpan emojiSpan : emojiSpanArr) {
                    int spanStart = unprecomputeTextOnModificationSpannable.getSpanStart(emojiSpan);
                    int spanEnd = unprecomputeTextOnModificationSpannable.getSpanEnd(emojiSpan);
                    if (spanStart != i2) {
                        unprecomputeTextOnModificationSpannable.removeSpan(emojiSpan);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            int i4 = i;
            int i5 = i2;
            if (i4 != i5 && i4 < charSequence.length()) {
                if (i3 != Integer.MAX_VALUE && unprecomputeTextOnModificationSpannable != null) {
                    i3 -= ((EmojiSpan[]) unprecomputeTextOnModificationSpannable.getSpans(0, unprecomputeTextOnModificationSpannable.length(), EmojiSpan.class)).length;
                }
                UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable2 = (UnprecomputeTextOnModificationSpannable) IsEnabledMessage(charSequence, i4, i5, i3, z, new EmojiProcessAddSpanCallback(unprecomputeTextOnModificationSpannable, this.IsEnabledMessage));
                if (unprecomputeTextOnModificationSpannable2 != null) {
                    return unprecomputeTextOnModificationSpannable2.ColorUtils;
                }
                if (z2) {
                    SpannableBuilder spannableBuilder = (SpannableBuilder) charSequence;
                    spannableBuilder.IsEnabledMessageCompanion();
                    spannableBuilder.FlutterError();
                }
                return charSequence;
            }
            if (z2) {
                SpannableBuilder spannableBuilder2 = (SpannableBuilder) charSequence;
                spannableBuilder2.IsEnabledMessageCompanion();
                spannableBuilder2.FlutterError();
            }
            return charSequence;
        } finally {
            if (z2) {
                SpannableBuilder spannableBuilder3 = (SpannableBuilder) charSequence;
                spannableBuilder3.IsEnabledMessageCompanion();
                spannableBuilder3.FlutterError();
            }
        }
    }

    final <T> T IsEnabledMessage(CharSequence charSequence, int i, int i2, int i3, boolean z, EmojiProcessCallback<T> emojiProcessCallback) {
        int iCharCount;
        ProcessorSm processorSm = new ProcessorSm(this.ColorUtils.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtilsCompanion);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i4 = 0;
        boolean zColorUtils = true;
        loop0: while (true) {
            int iCodePointAt2 = iCodePointAt;
            iCharCount = i;
            while (i < i2 && i4 < i3 && zColorUtils) {
                int iIsEnabledMessage = processorSm.IsEnabledMessage(iCodePointAt2);
                if (iIsEnabledMessage == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i2) {
                        iCodePointAt2 = Character.codePointAt(charSequence, iCharCount);
                    }
                    i = iCharCount;
                } else if (iIsEnabledMessage == 2) {
                    i += Character.charCount(iCodePointAt2);
                    if (i < i2) {
                        iCodePointAt2 = Character.codePointAt(charSequence, i);
                    }
                } else if (iIsEnabledMessage == 3) {
                    if (z || !ColorUtils(charSequence, iCharCount, i, processorSm.IsEnabledMessageCompanion.ColorUtils)) {
                        zColorUtils = emojiProcessCallback.ColorUtils(charSequence, iCharCount, i, processorSm.IsEnabledMessageCompanion.ColorUtils);
                        i4++;
                    }
                    iCodePointAt = iCodePointAt2;
                }
            }
            break loop0;
        }
        if (processorSm.FlutterError() && i4 < i3 && zColorUtils && (z || !ColorUtils(charSequence, iCharCount, i, processorSm.ColorUtils.ColorUtils))) {
            emojiProcessCallback.ColorUtils(charSequence, iCharCount, i, processorSm.ColorUtils.ColorUtils);
        }
        return emojiProcessCallback.ColorUtilsCompanion();
    }

    static boolean FlutterError(Editable editable, int i, KeyEvent keyEvent) {
        boolean zColorUtilsCompanion;
        if (i != 67) {
            if (i == 112) {
                zColorUtilsCompanion = ColorUtilsCompanion(editable, keyEvent, true);
            }
            return false;
        }
        zColorUtilsCompanion = ColorUtilsCompanion(editable, keyEvent, false);
        if (zColorUtilsCompanion) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            return true;
        }
        return false;
    }

    static boolean ColorUtils(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    iMax = CodepointIndexFinder.IsEnabledMessage(editable, selectionStart, Math.max(i, 0));
                    iMin = CodepointIndexFinder.ColorUtils(editable, selectionEnd, Math.max(i2, 0));
                    if (iMax == -1 || iMin == -1) {
                        return false;
                    }
                } else {
                    iMax = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                EmojiSpan[] emojiSpanArr = (EmojiSpan[]) editable.getSpans(iMax, iMin, EmojiSpan.class);
                if (emojiSpanArr != null && emojiSpanArr.length > 0) {
                    for (EmojiSpan emojiSpan : emojiSpanArr) {
                        int spanStart = editable.getSpanStart(emojiSpan);
                        int spanEnd = editable.getSpanEnd(emojiSpan);
                        iMax = Math.min(spanStart, iMax);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax2 = Math.max(iMax, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    inputConnection.beginBatchEdit();
                    editable.delete(iMax2, iMin2);
                    inputConnection.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ProcessorSm {
        MetadataRepo.Node ColorUtils;
        private int ColorUtilsCompanion;
        private int FlutterError;
        private final int[] IsEnabledMessage;
        MetadataRepo.Node IsEnabledMessageCompanion;
        private final boolean Messages_gKt;
        private final MetadataRepo.Node ToggleMessage;
        private int WakelockPlusApiCompanion = 1;

        ProcessorSm(MetadataRepo.Node node, boolean z, int[] iArr) {
            this.ToggleMessage = node;
            this.ColorUtils = node;
            this.Messages_gKt = z;
            this.IsEnabledMessage = iArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x0068  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final int IsEnabledMessage(int r6) {
            /*
                r5 = this;
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ColorUtils
                android.util.SparseArray<androidx.emoji2.text.MetadataRepo$Node> r0 = r0.ColorUtilsCompanion
                if (r0 != 0) goto L8
                r0 = 0
                goto Le
            L8:
                java.lang.Object r0 = r0.get(r6)
                androidx.emoji2.text.MetadataRepo$Node r0 = (androidx.emoji2.text.MetadataRepo.Node) r0
            Le:
                int r1 = r5.WakelockPlusApiCompanion
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == r2) goto L1e
                if (r0 == 0) goto L68
                r5.WakelockPlusApiCompanion = r2
                r5.ColorUtils = r0
                r5.FlutterError = r4
                goto L71
            L1e:
                if (r0 == 0) goto L28
                r5.ColorUtils = r0
                int r0 = r5.FlutterError
                int r0 = r0 + r4
                r5.FlutterError = r0
                goto L71
            L28:
                r0 = 65038(0xfe0e, float:9.1138E-41)
                if (r6 != r0) goto L2e
                goto L68
            L2e:
                r0 = 65039(0xfe0f, float:9.1139E-41)
                if (r6 != r0) goto L34
                goto L71
            L34:
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ColorUtils
                androidx.emoji2.text.TypefaceEmojiRasterizer r0 = r0.ColorUtils
                if (r0 == 0) goto L68
                int r0 = r5.FlutterError
                if (r0 != r4) goto L5a
                boolean r0 = r5.ColorUtilsCompanion()
                if (r0 == 0) goto L51
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ColorUtils
                r5.IsEnabledMessageCompanion = r0
                r5.WakelockPlusApiCompanion = r4
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ToggleMessage
                r5.ColorUtils = r0
                r5.FlutterError = r3
                goto L66
            L51:
                r5.WakelockPlusApiCompanion = r4
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ToggleMessage
                r5.ColorUtils = r0
                r5.FlutterError = r3
                goto L70
            L5a:
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ColorUtils
                r5.IsEnabledMessageCompanion = r0
                r5.WakelockPlusApiCompanion = r4
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ToggleMessage
                r5.ColorUtils = r0
                r5.FlutterError = r3
            L66:
                r2 = 3
                goto L71
            L68:
                r5.WakelockPlusApiCompanion = r4
                androidx.emoji2.text.MetadataRepo$Node r0 = r5.ToggleMessage
                r5.ColorUtils = r0
                r5.FlutterError = r3
            L70:
                r2 = r4
            L71:
                r5.ColorUtilsCompanion = r6
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.ProcessorSm.IsEnabledMessage(int):int");
        }

        private boolean ColorUtilsCompanion() {
            if (this.ColorUtils.ColorUtils.ColorUtilsCompanion().ColorUtilsCompanion() || this.ColorUtilsCompanion == 65039) {
                return true;
            }
            if (this.Messages_gKt) {
                if (this.IsEnabledMessage == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.IsEnabledMessage, this.ColorUtils.ColorUtils.ColorUtilsCompanion().ColorUtils(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        final boolean FlutterError() {
            return this.WakelockPlusApiCompanion == 2 && this.ColorUtils.ColorUtils != null && (this.FlutterError > 1 || ColorUtilsCompanion());
        }
    }

    static final class CodepointIndexFinder {
        private CodepointIndexFinder() {
        }

        static int IsEnabledMessage(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    i--;
                    if (i < 0) {
                        return z ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i2--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z = true;
                    }
                }
                return i;
            }
        }

        static int ColorUtils(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    if (i >= length) {
                        if (z) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2--;
                        i++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i2--;
                        i++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i++;
                        z = true;
                    }
                }
                return i;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class EmojiProcessAddSpanCallback implements EmojiProcessCallback<UnprecomputeTextOnModificationSpannable> {
        private final EmojiCompat.SpanFactory ColorUtils;
        public UnprecomputeTextOnModificationSpannable ColorUtilsCompanion;

        EmojiProcessAddSpanCallback(UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable, EmojiCompat.SpanFactory spanFactory) {
            this.ColorUtilsCompanion = unprecomputeTextOnModificationSpannable;
            this.ColorUtils = spanFactory;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final /* bridge */ /* synthetic */ UnprecomputeTextOnModificationSpannable ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean ColorUtils(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            Spannable spannableString;
            if ((typefaceEmojiRasterizer.ColorUtilsCompanion & 4) > 0) {
                return true;
            }
            if (this.ColorUtilsCompanion == null) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                this.ColorUtilsCompanion = new UnprecomputeTextOnModificationSpannable(spannableString);
            }
            this.ColorUtilsCompanion.setSpan(this.ColorUtils.ColorUtils(typefaceEmojiRasterizer), i, i2, 33);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class EmojiProcessLookupCallback implements EmojiProcessCallback<EmojiProcessLookupCallback> {
        private final int ColorUtils;
        public int IsEnabledMessageCompanion = -1;
        public int IsEnabledMessage = -1;

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final /* bridge */ /* synthetic */ EmojiProcessLookupCallback ColorUtilsCompanion() {
            return this;
        }

        EmojiProcessLookupCallback(int i) {
            this.ColorUtils = i;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean ColorUtils(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            int i3 = this.ColorUtils;
            if (i > i3 || i3 >= i2) {
                return i2 <= i3;
            }
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i2;
            return false;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class MarkExclusionCallback implements EmojiProcessCallback<MarkExclusionCallback> {
        private final String ColorUtils;

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final /* bridge */ /* synthetic */ MarkExclusionCallback ColorUtilsCompanion() {
            return this;
        }

        MarkExclusionCallback(String str) {
            this.ColorUtils = str;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean ColorUtils(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (!TextUtils.equals(charSequence.subSequence(i, i2), this.ColorUtils)) {
                return true;
            }
            typefaceEmojiRasterizer.ColorUtilsCompanion = (typefaceEmojiRasterizer.ColorUtilsCompanion & 3) | 4;
            return false;
        }
    }

    private static boolean ColorUtilsCompanion(Editable editable, KeyEvent keyEvent, boolean z) {
        EmojiSpan[] emojiSpanArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (emojiSpanArr = (EmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, EmojiSpan.class)) != null && emojiSpanArr.length > 0) {
            for (EmojiSpan emojiSpan : emojiSpanArr) {
                int spanStart = editable.getSpanStart(emojiSpan);
                int spanEnd = editable.getSpanEnd(emojiSpan);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    private boolean ColorUtils(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.ColorUtilsCompanion & 3) == 0) {
            boolean zIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(charSequence, i, i2, typefaceEmojiRasterizer.ColorUtilsCompanion().FlutterError());
            int i3 = typefaceEmojiRasterizer.ColorUtilsCompanion & 4;
            typefaceEmojiRasterizer.ColorUtilsCompanion = zIsEnabledMessage ? i3 | 2 : i3 | 1;
        }
        return (typefaceEmojiRasterizer.ColorUtilsCompanion & 3) == 2;
    }
}
