package androidx.compose.ui.text.android;

import io.ktor.http.LinkHeader;
import java.text.CharacterIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d"}, d2 = {"Landroidx/compose/ui/text/android/CharSequenceCharacterIterator;", "", "Ljava/text/CharacterIterator;", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/CharSequence;II)V", "clone", "()Ljava/lang/Object;", "", "current", "()C", "first", "getBeginIndex", "()I", "getEndIndex", "getIndex", "last", LinkHeader.Rel.Next, "previous", "setIndex", "(I)C", "IsEnabledMessageCompanion", "Ljava/lang/CharSequence;", "ColorUtils", "FlutterError", "I", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CharSequenceCharacterIterator implements CharacterIterator {
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CharSequence ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion = 0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessage = 0;

    public CharSequenceCharacterIterator(CharSequence charSequence, int i, int i2) {
        this.ColorUtils = charSequence;
        this.FlutterError = i2;
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.IsEnabledMessage = this.IsEnabledMessageCompanion;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.FlutterError;
        if (i == i2) {
            this.IsEnabledMessage = i2;
            return CharCompanionObject.MAX_VALUE;
        }
        int i3 = i2 - 1;
        this.IsEnabledMessage = i3;
        return this.ColorUtils.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.IsEnabledMessage;
        return i == this.FlutterError ? CharCompanionObject.MAX_VALUE : this.ColorUtils.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.IsEnabledMessage + 1;
        this.IsEnabledMessage = i;
        int i2 = this.FlutterError;
        if (i < i2) {
            return this.ColorUtils.charAt(i);
        }
        this.IsEnabledMessage = i2;
        return CharCompanionObject.MAX_VALUE;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.IsEnabledMessage;
        if (i <= this.IsEnabledMessageCompanion) {
            return CharCompanionObject.MAX_VALUE;
        }
        int i2 = i - 1;
        this.IsEnabledMessage = i2;
        return this.ColorUtils.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int p0) {
        int i = this.IsEnabledMessageCompanion;
        if (p0 <= this.FlutterError && i <= p0) {
            this.IsEnabledMessage = p0;
            return current();
        }
        throw new IllegalArgumentException("invalid position");
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.IsEnabledMessage;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.FlutterError;
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.IsEnabledMessageCompanion;
    }
}
