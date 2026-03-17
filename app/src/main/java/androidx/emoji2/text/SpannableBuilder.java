package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.core.util.Preconditions;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class SpannableBuilder extends SpannableStringBuilder {
    private final Class<?> ColorUtils;
    private final List<WatcherWrapper> IsEnabledMessage;

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Editable append(char c) {
        return append(c);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Editable append(CharSequence charSequence) {
        return append(charSequence);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Editable append(CharSequence charSequence, int i, int i2) {
        return append(charSequence, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(char c) throws IOException {
        return append(c);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) throws IOException {
        return append(charSequence);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        return append(charSequence, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable delete(int i, int i2) {
        return delete(i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable insert(int i, CharSequence charSequence) {
        return insert(i, charSequence);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        return insert(i, charSequence, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        return replace(i, i2, charSequence);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        return replace(i, i2, charSequence, i3, i4);
    }

    private SpannableBuilder(Class<?> cls, CharSequence charSequence) {
        super(charSequence);
        this.IsEnabledMessage = new ArrayList();
        Preconditions.IsEnabledMessageCompanion(cls, "watcherClass cannot be null");
        this.ColorUtils = cls;
    }

    private SpannableBuilder(Class<?> cls, CharSequence charSequence, int i, int i2) {
        super(charSequence, i, i2);
        this.IsEnabledMessage = new ArrayList();
        Preconditions.IsEnabledMessageCompanion(cls, "watcherClass cannot be null");
        this.ColorUtils = cls;
    }

    public static SpannableBuilder ColorUtils(Class<?> cls, CharSequence charSequence) {
        return new SpannableBuilder(cls, charSequence);
    }

    private boolean ColorUtilsCompanion(Object obj) {
        if (obj != null) {
            if (this.ColorUtils == obj.getClass()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new SpannableBuilder(this.ColorUtils, this, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (ColorUtilsCompanion(obj)) {
            WatcherWrapper watcherWrapper = new WatcherWrapper(obj);
            this.IsEnabledMessage.add(watcherWrapper);
            obj = watcherWrapper;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        WatcherWrapper watcherWrapperIsEnabledMessage;
        if (ColorUtilsCompanion(obj)) {
            watcherWrapperIsEnabledMessage = IsEnabledMessage(obj);
            if (watcherWrapperIsEnabledMessage != null) {
                obj = watcherWrapperIsEnabledMessage;
            }
        } else {
            watcherWrapperIsEnabledMessage = null;
        }
        super.removeSpan(obj);
        if (watcherWrapperIsEnabledMessage != null) {
            this.IsEnabledMessage.remove(watcherWrapperIsEnabledMessage);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        WatcherWrapper watcherWrapperIsEnabledMessage;
        if (ColorUtilsCompanion(obj) && (watcherWrapperIsEnabledMessage = IsEnabledMessage(obj)) != null) {
            obj = watcherWrapperIsEnabledMessage;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        WatcherWrapper watcherWrapperIsEnabledMessage;
        if (ColorUtilsCompanion(obj) && (watcherWrapperIsEnabledMessage = IsEnabledMessage(obj)) != null) {
            obj = watcherWrapperIsEnabledMessage;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        WatcherWrapper watcherWrapperIsEnabledMessage;
        if (ColorUtilsCompanion(obj) && (watcherWrapperIsEnabledMessage = IsEnabledMessage(obj)) != null) {
            obj = watcherWrapperIsEnabledMessage;
        }
        return super.getSpanFlags(obj);
    }

    private WatcherWrapper IsEnabledMessage(Object obj) {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            WatcherWrapper watcherWrapper = this.IsEnabledMessage.get(i);
            if (watcherWrapper.ColorUtils == obj) {
                return watcherWrapper;
            }
        }
        return null;
    }

    final void ColorUtils() {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            this.IsEnabledMessage.get(i).ColorUtilsCompanion.incrementAndGet();
        }
    }

    final void IsEnabledMessageCompanion() {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            this.IsEnabledMessage.get(i).ColorUtilsCompanion.decrementAndGet();
        }
    }

    final void FlutterError() {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            this.IsEnabledMessage.get(i).onTextChanged(this, 0, length(), length());
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        ColorUtils();
        super.replace(i, i2, charSequence);
        IsEnabledMessageCompanion();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        ColorUtils();
        super.replace(i, i2, charSequence, i3, i4);
        IsEnabledMessageCompanion();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }

    static class WatcherWrapper implements TextWatcher, SpanWatcher {
        final Object ColorUtils;
        final AtomicInteger ColorUtilsCompanion = new AtomicInteger(0);

        WatcherWrapper(Object obj) {
            this.ColorUtils = obj;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ((TextWatcher) this.ColorUtils).beforeTextChanged(charSequence, i, i2, i3);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ((TextWatcher) this.ColorUtils).onTextChanged(charSequence, i, i2, i3);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.ColorUtils).afterTextChanged(editable);
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
            if (this.ColorUtilsCompanion.get() <= 0 || !(obj instanceof EmojiSpan)) {
                ((SpanWatcher) this.ColorUtils).onSpanAdded(spannable, obj, i, i2);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
            if (this.ColorUtilsCompanion.get() <= 0 || !(obj instanceof EmojiSpan)) {
                ((SpanWatcher) this.ColorUtils).onSpanRemoved(spannable, obj, i, i2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001c A[PHI: r10
          0x001c: PHI (r10v1 int) = (r10v0 int), (r10v3 int) binds: [B:8:0x0011, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.text.SpanWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onSpanChanged(android.text.Spannable r8, java.lang.Object r9, int r10, int r11, int r12, int r13) {
            /*
                r7 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r7.ColorUtilsCompanion
                int r0 = r0.get()
                if (r0 <= 0) goto Ld
                boolean r0 = r9 instanceof androidx.emoji2.text.EmojiSpan
                if (r0 == 0) goto Ld
                return
            Ld:
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 28
                if (r0 >= r1) goto L1c
                r0 = 0
                if (r10 <= r11) goto L17
                r10 = r0
            L17:
                if (r12 <= r13) goto L1c
                r3 = r10
                r5 = r0
                goto L1e
            L1c:
                r3 = r10
                r5 = r12
            L1e:
                java.lang.Object r10 = r7.ColorUtils
                r0 = r10
                android.text.SpanWatcher r0 = (android.text.SpanWatcher) r0
                r1 = r8
                r2 = r9
                r4 = r11
                r6 = r13
                r0.onSpanChanged(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.SpannableBuilder.WatcherWrapper.onSpanChanged(android.text.Spannable, java.lang.Object, int, int, int, int):void");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (this.ColorUtils == cls) {
            WatcherWrapper[] watcherWrapperArr = (WatcherWrapper[]) super.getSpans(i, i2, WatcherWrapper.class);
            T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, watcherWrapperArr.length));
            for (int i3 = 0; i3 < watcherWrapperArr.length; i3++) {
                tArr[i3] = watcherWrapperArr[i3].ColorUtils;
            }
            return tArr;
        }
        return (T[]) super.getSpans(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.ColorUtils == cls) {
            cls = WatcherWrapper.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }
}
