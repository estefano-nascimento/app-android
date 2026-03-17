package androidx.compose.foundation.text2.input.internal;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001J\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0096\u0002J2\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005J\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer;", "", "text", "(Ljava/lang/CharSequence;)V", "bufEnd", "", "bufStart", "buffer", "Landroidx/compose/foundation/text2/input/internal/GapBuffer;", "length", "getLength", "()I", "contentEquals", "", "other", "get", "", FirebaseAnalytics.Param.INDEX, "replace", "", "start", TtmlNode.END, "textStart", "textEnd", "subSequence", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PartialGapBuffer implements CharSequence {
    private int ColorUtils = -1;
    private int FlutterError = -1;
    private GapBuffer IsEnabledMessage;
    private CharSequence Messages_gKt;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    public static final int ColorUtilsCompanion = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PartialGapBuffer(CharSequence charSequence) {
        this.Messages_gKt = charSequence;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        GapBuffer gapBuffer = this.IsEnabledMessage;
        if (gapBuffer == null) {
            return this.Messages_gKt.charAt(i);
        }
        if (i < this.ColorUtils) {
            return this.Messages_gKt.charAt(i);
        }
        int i2 = gapBuffer.IsEnabledMessage - (gapBuffer.FlutterError - gapBuffer.ColorUtilsCompanion);
        int i3 = this.ColorUtils;
        if (i < i2 + i3) {
            int i4 = i - i3;
            int i5 = gapBuffer.ColorUtilsCompanion;
            if (i4 < i5) {
                return gapBuffer.ColorUtils[i4];
            }
            return gapBuffer.ColorUtils[(i4 - i5) + gapBuffer.FlutterError];
        }
        return this.Messages_gKt.charAt(i - ((i2 - this.FlutterError) + i3));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        GapBuffer gapBuffer = this.IsEnabledMessage;
        if (gapBuffer == null) {
            return this.Messages_gKt.length();
        }
        return (this.Messages_gKt.length() - (this.FlutterError - this.ColorUtils)) + (gapBuffer.IsEnabledMessage - (gapBuffer.FlutterError - gapBuffer.ColorUtilsCompanion));
    }

    public final void IsEnabledMessageCompanion(int i, int i2, CharSequence charSequence, int i3, int i4) {
        while (i <= i2) {
            if (i3 > i4) {
                StringBuilder sb = new StringBuilder("textStart=");
                sb.append(i3);
                sb.append(" > textEnd=");
                sb.append(i4);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (i < 0) {
                StringBuilder sb2 = new StringBuilder("start must be non-negative, but was ");
                sb2.append(i);
                throw new IllegalArgumentException(sb2.toString().toString());
            }
            if (i3 < 0) {
                StringBuilder sb3 = new StringBuilder("textStart must be non-negative, but was ");
                sb3.append(i3);
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            GapBuffer gapBuffer = this.IsEnabledMessage;
            int i5 = i4 - i3;
            if (gapBuffer == null) {
                int iMax = Math.max(255, i5 + 128);
                char[] cArr = new char[iMax];
                int iMin = Math.min(i, 64);
                int iMin2 = Math.min(this.Messages_gKt.length() - i2, 64);
                int i6 = i - iMin;
                ToCharArray_androidKt.IsEnabledMessageCompanion(this.Messages_gKt, cArr, 0, i6, i);
                int i7 = iMax - iMin2;
                int i8 = iMin2 + i2;
                ToCharArray_androidKt.IsEnabledMessageCompanion(this.Messages_gKt, cArr, i7, i2, i8);
                ToCharArray_androidKt.IsEnabledMessageCompanion(charSequence, cArr, iMin, i3, i4);
                this.IsEnabledMessage = new GapBuffer(cArr, iMin + i5, i7);
                this.ColorUtils = i6;
                this.FlutterError = i8;
                return;
            }
            int i9 = this.ColorUtils;
            int i10 = i - i9;
            int i11 = i2 - i9;
            if (i10 < 0 || i11 > gapBuffer.IsEnabledMessage - (gapBuffer.FlutterError - gapBuffer.ColorUtilsCompanion)) {
                this.Messages_gKt = toString();
                this.IsEnabledMessage = null;
                this.ColorUtils = -1;
                this.FlutterError = -1;
            } else {
                gapBuffer.ColorUtils(i10, i11, charSequence, i3, i4);
                return;
            }
        }
        StringBuilder sb4 = new StringBuilder("start=");
        sb4.append(i);
        sb4.append(" > end=");
        sb4.append(i2);
        throw new IllegalArgumentException(sb4.toString().toString());
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int startIndex, int endIndex) {
        return toString().subSequence(startIndex, endIndex);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        GapBuffer gapBuffer = this.IsEnabledMessage;
        if (gapBuffer == null) {
            return this.Messages_gKt.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.Messages_gKt, 0, this.ColorUtils);
        sb.append(gapBuffer.ColorUtils, 0, gapBuffer.ColorUtilsCompanion);
        char[] cArr = gapBuffer.ColorUtils;
        int i = gapBuffer.FlutterError;
        sb.append(cArr, i, gapBuffer.IsEnabledMessage - i);
        CharSequence charSequence = this.Messages_gKt;
        sb.append(charSequence, this.FlutterError, charSequence.length());
        return sb.toString();
    }
}
