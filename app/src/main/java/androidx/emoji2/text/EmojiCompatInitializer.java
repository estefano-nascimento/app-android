package androidx.emoji2.text;

import android.content.Context;
import androidx.core.os.TraceCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public class EmojiCompatInitializer implements Initializer<Boolean> {
    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public Boolean create(Context context) {
        EmojiCompat.ColorUtils(new BackgroundDefaultConfig(context));
        ColorUtilsCompanion(context);
        return Boolean.TRUE;
    }

    void ColorUtilsCompanion(Context context) {
        final Lifecycle lifecycle = ((LifecycleOwner) AppInitializer.ColorUtils(context).IsEnabledMessage(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.addObserver(new DefaultLifecycleObserver() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.view.DefaultLifecycleObserver
            public void onResume(LifecycleOwner lifecycleOwner) {
                EmojiCompatInitializer.this.IsEnabledMessageCompanion();
                lifecycle.removeObserver(this);
            }

            @Override // androidx.view.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "");
            }

            @Override // androidx.view.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "");
            }

            @Override // androidx.view.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "");
            }

            @Override // androidx.view.DefaultLifecycleObserver
            public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "");
            }

            @Override // androidx.view.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "");
            }
        });
    }

    void IsEnabledMessageCompanion() {
        ConcurrencyHelpers.ColorUtils().postDelayed(new LoadEmojiCompatRunnable(), 500L);
    }

    @Override // androidx.startup.Initializer
    public List<Class<? extends Initializer<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    static class LoadEmojiCompatRunnable implements Runnable {
        LoadEmojiCompatRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TraceCompat.IsEnabledMessage("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.IsEnabledMessage()) {
                    EmojiCompat.IsEnabledMessageCompanion().ToggleMessage();
                }
            } finally {
                TraceCompat.FlutterError();
            }
        }
    }

    static class BackgroundDefaultConfig extends EmojiCompat.Config {
        protected BackgroundDefaultConfig(Context context) {
            super(new BackgroundDefaultLoader(context));
            IsEnabledMessageCompanion(1);
        }
    }

    static class BackgroundDefaultLoader implements EmojiCompat.MetadataRepoLoader {
        private final Context FlutterError;

        BackgroundDefaultLoader(Context context) {
            this.FlutterError = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public void ColorUtilsCompanion(final EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback) {
            final ThreadPoolExecutor threadPoolExecutorFlutterError = ConcurrencyHelpers.FlutterError("EmojiCompatInitializer");
            threadPoolExecutorFlutterError.execute(new Runnable() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.IsEnabledMessage(metadataRepoLoaderCallback, threadPoolExecutorFlutterError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public void IsEnabledMessage(final EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback, final ThreadPoolExecutor threadPoolExecutor) {
            try {
                FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigFlutterError = DefaultEmojiCompatConfig.FlutterError(this.FlutterError);
                if (fontRequestEmojiCompatConfigFlutterError == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                fontRequestEmojiCompatConfigFlutterError.ColorUtils(threadPoolExecutor);
                fontRequestEmojiCompatConfigFlutterError.ColorUtilsCompanion().ColorUtilsCompanion(new EmojiCompat.MetadataRepoLoaderCallback() { // from class: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.1
                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    public void ColorUtilsCompanion(MetadataRepo metadataRepo) {
                        try {
                            metadataRepoLoaderCallback.ColorUtilsCompanion(metadataRepo);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }

                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    public void ColorUtilsCompanion(Throwable th) {
                        try {
                            metadataRepoLoaderCallback.ColorUtilsCompanion(th);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }
                });
            } catch (Throwable th) {
                metadataRepoLoaderCallback.ColorUtilsCompanion(th);
                threadPoolExecutor.shutdown();
            }
        }
    }
}
