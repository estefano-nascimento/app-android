package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiProcessor;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public class EmojiCompat {
    private static volatile EmojiCompat ToggleMessage;
    private final Set<InitCallback> ArtificialStackFrames;
    final MetadataRepoLoader ColorUtils;
    final boolean ColorUtilsCompanion;
    final boolean FlutterError;
    private final int ICustomTabsCallback;
    final int[] IsEnabledMessageCompanion;
    private final boolean Messages_gKt;
    private final int ToggleMessageCompanion;
    private final GlyphChecker WakelockPlusApi;
    private final CompatInternal WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final SpanFactory _CREATION;
    private static final Object WakelockPlusApiCompanion = new Object();
    private static final Object IsEnabledMessage = new Object();
    private final ReadWriteLock WakelockPlusApiCompanioncodec2 = new ReentrantReadWriteLock();
    private volatile int WakelockPlusApiCodec = 3;
    private final Handler WakelockPlusApiCompanionExternalSyntheticLambda1 = new Handler(Looper.getMainLooper());

    @Retention(RetentionPolicy.SOURCE)
    public @interface CodepointSequenceMatchResult {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface GlyphChecker {
        boolean IsEnabledMessage(CharSequence charSequence, int i, int i2, int i3);
    }

    public static abstract class InitCallback {
        public void onFailed(Throwable th) {
        }

        public void onInitialized() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadStrategy {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface MetadataRepoLoader {
        void ColorUtilsCompanion(MetadataRepoLoaderCallback metadataRepoLoaderCallback);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class MetadataRepoLoaderCallback {
        public abstract void ColorUtilsCompanion(MetadataRepo metadataRepo);

        public abstract void ColorUtilsCompanion(Throwable th);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ReplaceStrategy {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface SpanFactory {
        EmojiSpan ColorUtils(TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    private EmojiCompat(Config config) {
        this.FlutterError = config.WakelockPlusApiCompanion;
        this.ColorUtilsCompanion = config.ToggleMessage;
        this.IsEnabledMessageCompanion = config.IsEnabledMessage;
        this.Messages_gKt = config.IsEnabledMessageCompanion;
        this.ToggleMessageCompanion = config.ColorUtilsCompanion;
        this.ColorUtils = config.WakelockPlusApi;
        this.ICustomTabsCallback = config.Messages_gKt;
        this.WakelockPlusApi = config.ColorUtils;
        ArraySet arraySet = new ArraySet();
        this.ArtificialStackFrames = arraySet;
        SpanFactory spanFactory = config.ToggleMessageCompanion;
        this._CREATION = spanFactory == null ? new DefaultSpanFactory() : spanFactory;
        if (config.FlutterError != null && !config.FlutterError.isEmpty()) {
            arraySet.addAll(config.FlutterError);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new CompatInternal19(this);
        WakelockPlusApiCompanion();
    }

    public static EmojiCompat ColorUtils(Config config) {
        EmojiCompat emojiCompat;
        EmojiCompat emojiCompat2 = ToggleMessage;
        if (emojiCompat2 != null) {
            return emojiCompat2;
        }
        synchronized (WakelockPlusApiCompanion) {
            emojiCompat = ToggleMessage;
            if (emojiCompat == null) {
                emojiCompat = new EmojiCompat(config);
                ToggleMessage = emojiCompat;
            }
        }
        return emojiCompat;
    }

    public static EmojiCompat IsEnabledMessageCompanion() {
        EmojiCompat emojiCompat;
        synchronized (WakelockPlusApiCompanion) {
            emojiCompat = ToggleMessage;
            Preconditions.IsEnabledMessage(emojiCompat != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return emojiCompat;
    }

    public void ToggleMessage() {
        Preconditions.IsEnabledMessage(this.ICustomTabsCallback == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (WakelockPlusApi()) {
            return;
        }
        this.WakelockPlusApiCompanioncodec2.writeLock().lock();
        try {
            if (this.WakelockPlusApiCodec == 0) {
                return;
            }
            this.WakelockPlusApiCodec = 0;
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils();
        } finally {
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
        }
    }

    private void WakelockPlusApiCompanion() {
        this.WakelockPlusApiCompanioncodec2.writeLock().lock();
        try {
            if (this.ICustomTabsCallback == 0) {
                this.WakelockPlusApiCodec = 0;
            }
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            if (ColorUtils() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils();
            }
        } catch (Throwable th) {
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            throw th;
        }
    }

    void ToggleMessageCompanion() {
        ArrayList arrayList = new ArrayList();
        this.WakelockPlusApiCompanioncodec2.writeLock().lock();
        try {
            this.WakelockPlusApiCodec = 1;
            arrayList.addAll(this.ArtificialStackFrames);
            this.ArtificialStackFrames.clear();
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.post(new ListenerDispatcher(arrayList, this.WakelockPlusApiCodec));
        } catch (Throwable th) {
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            throw th;
        }
    }

    void FlutterError(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.WakelockPlusApiCompanioncodec2.writeLock().lock();
        try {
            this.WakelockPlusApiCodec = 2;
            arrayList.addAll(this.ArtificialStackFrames);
            this.ArtificialStackFrames.clear();
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.post(new ListenerDispatcher(arrayList, this.WakelockPlusApiCodec, th));
        } catch (Throwable th2) {
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
            throw th2;
        }
    }

    public void ColorUtils(InitCallback initCallback) {
        Preconditions.IsEnabledMessageCompanion(initCallback, "initCallback cannot be null");
        this.WakelockPlusApiCompanioncodec2.writeLock().lock();
        try {
            if (this.WakelockPlusApiCodec == 1 || this.WakelockPlusApiCodec == 2) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.post(new ListenerDispatcher(initCallback, this.WakelockPlusApiCodec));
            } else {
                this.ArtificialStackFrames.add(initCallback);
            }
        } finally {
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
        }
    }

    public void IsEnabledMessage(InitCallback initCallback) {
        Preconditions.IsEnabledMessageCompanion(initCallback, "initCallback cannot be null");
        this.WakelockPlusApiCompanioncodec2.writeLock().lock();
        try {
            this.ArtificialStackFrames.remove(initCallback);
        } finally {
            this.WakelockPlusApiCompanioncodec2.writeLock().unlock();
        }
    }

    public int ColorUtils() {
        this.WakelockPlusApiCompanioncodec2.readLock().lock();
        try {
            return this.WakelockPlusApiCodec;
        } finally {
            this.WakelockPlusApiCompanioncodec2.readLock().unlock();
        }
    }

    private boolean WakelockPlusApi() {
        return ColorUtils() == 1;
    }

    public int FlutterError(CharSequence charSequence, int i) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(charSequence, i);
    }

    public int IsEnabledMessage(CharSequence charSequence, int i) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(charSequence, i);
    }

    public static boolean ColorUtilsCompanion(Editable editable, int i, KeyEvent keyEvent) {
        return EmojiProcessor.FlutterError(editable, i, keyEvent);
    }

    public static boolean IsEnabledMessage(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        return EmojiProcessor.ColorUtils(inputConnection, editable, i, i2, z);
    }

    public CharSequence ColorUtilsCompanion(CharSequence charSequence) {
        return IsEnabledMessage(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence IsEnabledMessage(CharSequence charSequence, int i, int i2) {
        return FlutterError(charSequence, i, i2, Integer.MAX_VALUE);
    }

    public CharSequence FlutterError(CharSequence charSequence, int i, int i2, int i3) {
        return IsEnabledMessageCompanion(charSequence, i, i2, i3, 0);
    }

    public CharSequence IsEnabledMessageCompanion(CharSequence charSequence, int i, int i2, int i3, int i4) {
        boolean z;
        Preconditions.IsEnabledMessage(WakelockPlusApi(), "Not initialized yet");
        Preconditions.ColorUtilsCompanion(i, "start cannot be negative");
        Preconditions.ColorUtilsCompanion(i2, "end cannot be negative");
        Preconditions.ColorUtilsCompanion(i3, "maxEmojiCount cannot be negative");
        Preconditions.FlutterError(i <= i2, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        Preconditions.FlutterError(i <= charSequence.length(), "start should be < than charSequence length");
        Preconditions.FlutterError(i2 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        if (i4 != 1) {
            z = i4 != 2 ? this.FlutterError : false;
        } else {
            z = true;
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(charSequence, i, i2, i3, z);
    }

    public void IsEnabledMessageCompanion(EditorInfo editorInfo) {
        if (!WakelockPlusApi() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(editorInfo);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class DefaultSpanFactory implements SpanFactory {
        @Override // androidx.emoji2.text.EmojiCompat.SpanFactory
        public EmojiSpan ColorUtils(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            return new TypefaceEmojiSpan(typefaceEmojiRasterizer);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class Config {
        Set<InitCallback> FlutterError;
        int[] IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        boolean ToggleMessage;
        SpanFactory ToggleMessageCompanion;
        final MetadataRepoLoader WakelockPlusApi;
        boolean WakelockPlusApiCompanion;
        int ColorUtilsCompanion = -16711936;
        int Messages_gKt = 0;
        GlyphChecker ColorUtils = new DefaultGlyphChecker();

        protected Config(MetadataRepoLoader metadataRepoLoader) {
            Preconditions.IsEnabledMessageCompanion(metadataRepoLoader, "metadataLoader cannot be null.");
            this.WakelockPlusApi = metadataRepoLoader;
        }

        public Config IsEnabledMessage(InitCallback initCallback) {
            Preconditions.IsEnabledMessageCompanion(initCallback, "initCallback cannot be null");
            if (this.FlutterError == null) {
                this.FlutterError = new ArraySet();
            }
            this.FlutterError.add(initCallback);
            return this;
        }

        public Config ColorUtilsCompanion(boolean z) {
            this.WakelockPlusApiCompanion = z;
            return this;
        }

        public Config IsEnabledMessageCompanion(int i) {
            this.Messages_gKt = i;
            return this;
        }

        protected final MetadataRepoLoader ColorUtilsCompanion() {
            return this.WakelockPlusApi;
        }
    }

    static class ListenerDispatcher implements Runnable {
        private final List<InitCallback> ColorUtilsCompanion;
        private final Throwable FlutterError;
        private final int IsEnabledMessage;

        ListenerDispatcher(InitCallback initCallback, int i) {
            this(Arrays.asList((InitCallback) Preconditions.IsEnabledMessageCompanion(initCallback, "initCallback cannot be null")), i, null);
        }

        ListenerDispatcher(Collection<InitCallback> collection, int i) {
            this(collection, i, null);
        }

        ListenerDispatcher(Collection<InitCallback> collection, int i, Throwable th) {
            Preconditions.IsEnabledMessageCompanion(collection, "initCallbacks cannot be null");
            this.ColorUtilsCompanion = new ArrayList(collection);
            this.IsEnabledMessage = i;
            this.FlutterError = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.ColorUtilsCompanion.size();
            int i = 0;
            if (this.IsEnabledMessage != 1) {
                while (i < size) {
                    this.ColorUtilsCompanion.get(i).onFailed(this.FlutterError);
                    i++;
                }
            } else {
                while (i < size) {
                    this.ColorUtilsCompanion.get(i).onInitialized();
                    i++;
                }
            }
        }
    }

    static class CompatInternal {
        final EmojiCompat IsEnabledMessage;

        int ColorUtils(CharSequence charSequence, int i) {
            return -1;
        }

        int ColorUtilsCompanion(CharSequence charSequence, int i) {
            return -1;
        }

        CharSequence IsEnabledMessageCompanion(CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return charSequence;
        }

        void IsEnabledMessageCompanion(EditorInfo editorInfo) {
        }

        CompatInternal(EmojiCompat emojiCompat) {
            this.IsEnabledMessage = emojiCompat;
        }

        void ColorUtils() {
            this.IsEnabledMessage.ToggleMessageCompanion();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class CompatInternal19 extends CompatInternal {
        private volatile MetadataRepo ColorUtils;
        private volatile EmojiProcessor FlutterError;

        CompatInternal19(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        final void ColorUtils() {
            try {
                this.IsEnabledMessage.ColorUtils.ColorUtilsCompanion(new MetadataRepoLoaderCallback() { // from class: androidx.emoji2.text.EmojiCompat.CompatInternal19.1
                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    public void ColorUtilsCompanion(MetadataRepo metadataRepo) {
                        CompatInternal19.this.ColorUtils(metadataRepo);
                    }

                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    public void ColorUtilsCompanion(Throwable th) {
                        CompatInternal19.this.IsEnabledMessage.FlutterError(th);
                    }
                });
            } catch (Throwable th) {
                this.IsEnabledMessage.FlutterError(th);
            }
        }

        final void ColorUtils(MetadataRepo metadataRepo) {
            if (metadataRepo == null) {
                this.IsEnabledMessage.FlutterError(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.ColorUtils = metadataRepo;
            this.FlutterError = new EmojiProcessor(this.ColorUtils, this.IsEnabledMessage._CREATION, this.IsEnabledMessage.WakelockPlusApi, this.IsEnabledMessage.ColorUtilsCompanion, this.IsEnabledMessage.IsEnabledMessageCompanion, EmojiExclusions.IsEnabledMessage());
            this.IsEnabledMessage.ToggleMessageCompanion();
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        final CharSequence IsEnabledMessageCompanion(CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return this.FlutterError.ColorUtilsCompanion(charSequence, i, i2, i3, z);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        final void IsEnabledMessageCompanion(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.IsEnabledMessage.FlutterError);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        final int ColorUtilsCompanion(CharSequence charSequence, int i) {
            EmojiProcessor emojiProcessor = this.FlutterError;
            if (i < 0 || i >= charSequence.length()) {
                return -1;
            }
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spanned.getSpans(i, i + 1, EmojiSpan.class);
                if (emojiSpanArr.length > 0) {
                    return spanned.getSpanEnd(emojiSpanArr[0]);
                }
            }
            return ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.IsEnabledMessage(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).IsEnabledMessage;
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        final int ColorUtils(CharSequence charSequence, int i) {
            EmojiProcessor emojiProcessor = this.FlutterError;
            if (i < 0 || i >= charSequence.length()) {
                return -1;
            }
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spanned.getSpans(i, i + 1, EmojiSpan.class);
                if (emojiSpanArr.length > 0) {
                    return spanned.getSpanStart(emojiSpanArr[0]);
                }
            }
            return ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.IsEnabledMessage(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).IsEnabledMessageCompanion;
        }
    }

    public boolean FlutterError() {
        return this.Messages_gKt;
    }

    public int ColorUtilsCompanion() {
        return this.ToggleMessageCompanion;
    }

    public static boolean IsEnabledMessage() {
        return ToggleMessage != null;
    }
}
