package io.ktor.http.cio.internals;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"", "text", "Lio/ktor/http/cio/internals/MutableRange;", "range", "", "findSpaceOrEnd", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)I", "nextToken", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/CharSequence;", "", "skipSpaces", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)V", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "start", TtmlNode.END, "skipSpacesAndHorizontalTabs", "(Lio/ktor/http/cio/internals/CharArrayBuilder;II)I"}, k = 2, mv = {1, 4, 1})
public final class TokenizerKt {
    public static final CharSequence nextToken(CharSequence charSequence, MutableRange mutableRange) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(mutableRange, "");
        int iFindSpaceOrEnd = findSpaceOrEnd(charSequence, mutableRange);
        CharSequence charSequenceSubSequence = charSequence.subSequence(mutableRange.getStart(), iFindSpaceOrEnd);
        mutableRange.setStart(iFindSpaceOrEnd);
        return charSequenceSubSequence;
    }

    public static final int skipSpacesAndHorizontalTabs(CharArrayBuilder charArrayBuilder, int i, int i2) {
        Intrinsics.checkNotNullParameter(charArrayBuilder, "");
        while (i < i2) {
            char cCharAt = charArrayBuilder.charAt(i);
            if (!kotlin.text.CharsKt.isWhitespace(cCharAt) && cCharAt != '\t') {
                break;
            }
            i++;
        }
        return i;
    }

    public static final void skipSpaces(CharSequence charSequence, MutableRange mutableRange) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(mutableRange, "");
        int start = mutableRange.getStart();
        int end = mutableRange.getEnd();
        if (start >= end || !kotlin.text.CharsKt.isWhitespace(charSequence.charAt(start))) {
            return;
        }
        do {
            start++;
            if (start >= end) {
                break;
            }
        } while (kotlin.text.CharsKt.isWhitespace(charSequence.charAt(start)));
        mutableRange.setStart(start);
    }

    public static final int findSpaceOrEnd(CharSequence charSequence, MutableRange mutableRange) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(mutableRange, "");
        int start = mutableRange.getStart();
        int end = mutableRange.getEnd();
        if (start < end && !kotlin.text.CharsKt.isWhitespace(charSequence.charAt(start))) {
            do {
                start++;
                if (start >= end) {
                    break;
                }
            } while (!kotlin.text.CharsKt.isWhitespace(charSequence.charAt(start)));
        }
        return start;
    }
}
